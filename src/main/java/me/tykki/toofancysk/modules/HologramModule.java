package me.tykki.toofancysk.modules;

import me.tykki.toofancysk.elements.Types;
import me.tykki.toofancysk.elements.effects.holograms.EffAddLineToHologram;
import me.tykki.toofancysk.elements.effects.holograms.EffRemoveLineFromHologram;
import me.tykki.toofancysk.elements.effects.holograms.EffSetHologramLine;
import me.tykki.toofancysk.elements.effects.holograms.EffSetHologramScale;
import me.tykki.toofancysk.elements.effects.holograms.EffSetHologramText;
import me.tykki.toofancysk.elements.effects.holograms.EffTeleportHologram;
import me.tykki.toofancysk.elements.expressions.ExprHologram;
import me.tykki.toofancysk.elements.sections.SecHologram;
import org.bukkit.Bukkit;
import org.skriptlang.skript.addon.AddonModule;
import org.skriptlang.skript.addon.SkriptAddon;

public class HologramModule implements AddonModule {

    @Override
    public boolean canLoad(SkriptAddon addon) {
        return Bukkit.getPluginManager().isPluginEnabled("FancyHolograms");
    }

    @Override
    public void init(SkriptAddon addon) {
        Types.register();
    }

    @Override
    public void load(SkriptAddon addon) {
        register(addon,
                EffAddLineToHologram::register,
                EffRemoveLineFromHologram::register,
                EffSetHologramLine::register,
                EffSetHologramScale::register,
                EffSetHologramText::register,
                EffTeleportHologram::register,
                ExprHologram::register,
                SecHologram::register
        );
    }

    @Override
    public String name() {
        return "holograms";
    }

}
