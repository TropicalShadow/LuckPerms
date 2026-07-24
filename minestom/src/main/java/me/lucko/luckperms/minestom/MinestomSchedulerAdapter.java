package me.lucko.luckperms.minestom;

import me.lucko.luckperms.common.plugin.bootstrap.LuckPermsBootstrap;
import me.lucko.luckperms.common.plugin.scheduler.JavaSchedulerAdapter;
import me.lucko.luckperms.common.plugin.scheduler.SchedulerAdapter;

public final class MinestomSchedulerAdapter extends JavaSchedulerAdapter implements SchedulerAdapter {


    public MinestomSchedulerAdapter(LuckPermsBootstrap bootstrap) {
        super(bootstrap);
    }

}
