package me.tykki.toofancysk.elements.expressions;

import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.hologram.Hologram;
import org.bukkit.event.Event;
import org.jetbrains.annotations.NotNull;
import org.skriptlang.skript.registration.DefaultSyntaxInfos;
import org.skriptlang.skript.registration.SyntaxInfo;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.ArrayList;
import java.util.List;

public class ExprHologram extends SimpleExpression<Hologram> {

    public static void register(SyntaxRegistry registry) {
        registry.register(SyntaxRegistry.EXPRESSION, DefaultSyntaxInfos.Expression.builder(ExprHologram.class, Hologram.class)
                .addPatterns("[the] hologram[s] (named|with name[s]) %strings%")
                .supplier(ExprHologram::new)
                .priority(SyntaxInfo.SIMPLE)
                .build());
    }

    private Expression<String> names;

    @Override
    @SuppressWarnings("unchecked")
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        this.names = (Expression<String>) exprs[0];
        return true;
    }

    @Override
    protected Hologram[] get(Event event) {
        List<Hologram> holograms = new ArrayList<>();
        for (String name : names.getAll(event)) {
            Hologram hologram = FancyHologramsPlugin.get().getHologramManager().getHologram(name).orElse(null);
            if (hologram != null) {
                holograms.add(hologram);
            }
        }
        return holograms.toArray(new Hologram[0]);
    }

    @Override
    public boolean isSingle() {
        return names.isSingle();
    }

    @Override
    public Class<? extends Hologram> getReturnType() {
        return Hologram.class;
    }

    @Override
    public @NotNull String toString(Event event, boolean debug) {
        return "the hologram(s) named " + names.toString(event, debug);
    }

}
