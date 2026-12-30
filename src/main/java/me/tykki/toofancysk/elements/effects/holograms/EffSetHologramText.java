package me.tykki.toofancysk.elements.effects.holograms;

import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import de.oliver.fancyholograms.api.data.TextHologramData;
import de.oliver.fancyholograms.api.hologram.Hologram;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.jetbrains.annotations.NotNull;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.List;

public class EffSetHologramText extends Effect {

    public static void register(SyntaxRegistry registry) {
        registry.register(SyntaxRegistry.EFFECT, SyntaxInfo.builder(EffSetHologramText.class)
                .addPatterns(
                        "set holo[gram] text of %hologram% to %string%",
                        "set %hologram%['s] holo[gram] text to %string%"
                )
                .supplier(EffSetHologramText::new)
                .build());
    }

    private Expression<Hologram> hologramExpression;
    private Expression<String> textExpression;

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, @NotNull Kleenean isDelayed, @NotNull SkriptParser.ParseResult parseResult) {
        hologramExpression = (Expression<Hologram>) exprs[0];
        textExpression = (Expression<String>) exprs[1];
        return true;
    }

    @Override
    protected void execute(@NotNull Event event) {
        Hologram hologram = hologramExpression.getSingle(event);
        if (hologram == null) return;

        String text = textExpression.getSingle(event);
        if (text == null) return;

        TextHologramData hologramData = (TextHologramData) hologram.getData();
        hologramData.setText(List.of(text));

        hologram.forceUpdate();
        for (Player player : Bukkit.getOnlinePlayers()) {
            hologram.refreshHologram(player);
        }
    }

    @Override
    public @NotNull String toString(Event event, boolean b) {
        return "set text of hologram " + hologramExpression.toString(event, b) + " to " + textExpression.toString(event, b);
    }

}
