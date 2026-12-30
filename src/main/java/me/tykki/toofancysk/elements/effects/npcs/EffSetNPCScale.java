package me.tykki.toofancysk.elements.effects.npcs;

import ch.njol.skript.lang.Effect;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.util.Kleenean;
import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.Npc;
import org.bukkit.event.Event;
import org.jetbrains.annotations.NotNull;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

public class EffSetNPCScale extends Effect {

    public static void register(SyntaxRegistry registry) {
        registry.register(SyntaxRegistry.EFFECT, SyntaxInfo.builder(EffSetNPCScale.class)
                .addPatterns("set [the] scale of [the] npc [named] %string% to %number%")
                .supplier(EffSetNPCScale::new)
                .build());
    }

    private Expression<String> targetNpcExpression;
    private Expression<Number> scaleExpression;

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, @NotNull Kleenean isDelayed, @NotNull SkriptParser.ParseResult parseResult) {
        targetNpcExpression = (Expression<String>) exprs[0];
        scaleExpression = (Expression<Number>) exprs[1];
        return true;
    }

    @Override
    protected void execute(@NotNull Event event) {
        Npc npc = FancyNpcsPlugin.get().getNpcManager().getNpc(targetNpcExpression.getSingle(event));
        if (npc == null) return;
        npc.getData().setScale(scaleExpression.getSingle(event).floatValue());

        npc.updateForAll();
    }

    @Override
    public @NotNull String toString(Event event, boolean b) {
        return "set " + targetNpcExpression.toString(event, b) + "'s scale to " + scaleExpression.toString(event, b);
    }

}
