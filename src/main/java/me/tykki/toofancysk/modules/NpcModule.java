package me.tykki.toofancysk.modules;

import me.tykki.toofancysk.elements.effects.npcs.EffCreateNPC;
import me.tykki.toofancysk.elements.effects.npcs.EffRefreshNPC;
import me.tykki.toofancysk.elements.effects.npcs.EffRemoveNPC;
import me.tykki.toofancysk.elements.effects.npcs.EffSetNPCAttribute;
import me.tykki.toofancysk.elements.effects.npcs.EffSetNPCDisplayName;
import me.tykki.toofancysk.elements.effects.npcs.EffSetNPCScale;
import me.tykki.toofancysk.elements.effects.npcs.EffSetNPCSkin;
import me.tykki.toofancysk.elements.effects.npcs.EffTeleportNPC;
import org.bukkit.Bukkit;
import org.skriptlang.skript.addon.AddonModule;
import org.skriptlang.skript.addon.SkriptAddon;

public class NpcModule implements AddonModule {

    @Override
    public boolean canLoad(SkriptAddon addon) {
        return Bukkit.getPluginManager().isPluginEnabled("FancyNpcs");
    }

    @Override
    public void load(SkriptAddon addon) {
        register(addon,
                EffCreateNPC::register,
                EffRefreshNPC::register,
                EffRemoveNPC::register,
                EffSetNPCAttribute::register,
                EffSetNPCDisplayName::register,
                EffSetNPCScale::register,
                EffSetNPCSkin::register,
                EffTeleportNPC::register
        );
    }

    @Override
    public String name() {
        return "npcs";
    }

}
