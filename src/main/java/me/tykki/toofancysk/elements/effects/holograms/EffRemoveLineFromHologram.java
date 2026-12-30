package me.tykki.toofancysk.elements.effects.holograms;

import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import de.oliver.fancyholograms.api.data.TextHologramData;
import de.oliver.fancyholograms.api.hologram.Hologram;
import org.bukkit.event.Event;
import org.jetbrains.annotations.NotNull;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

public class EffRemoveLineFromHologram extends Effect {

    public static void register(SyntaxRegistry registry) {
        registry.register(SyntaxRegistry.EFFECT, SyntaxInfo.builder(EffRemoveLineFromHologram.class)
                .addPatterns("remove line [number] %integer% from %hologram%")
                .supplier(EffRemoveLineFromHologram::new)
                .build());
    }

    private Expression<Integer> lineNumberExpression;
    private Expression<Hologram> hologramExpression;

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, @NotNull Kleenean isDelayed, @NotNull SkriptParser.ParseResult parseResult) {
        lineNumberExpression = (Expression<Integer>) exprs[0];
        hologramExpression = (Expression<Hologram>) exprs[1];
        return true;
    }

    @Override
    protected void execute(@NotNull Event event) {
        Hologram hologram = hologramExpression.getSingle(event);
        if (hologram == null) return;

        Integer lineNumber = lineNumberExpression.getSingle(event);
        if (lineNumber == null) return;

        TextHologramData hologramData = (TextHologramData) hologram.getData();
        int lineCount = hologramData.getText().size();
        if (lineNumber < 0 || lineNumber >= lineCount) return;

        hologramData.removeLine(lineNumber);

        hologram.forceUpdate();
    }

    @Override
    public @NotNull String toString(@NotNull Event event, boolean b) {
        return "remove line " + lineNumberExpression.toString(event, b) + " from " + hologramExpression.toString(event, b);
    }

}
