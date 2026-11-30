package com.disney.wdpro.glimmer.ui.binding;

import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class GlimmerBindingTicketsActivity_MembersInjector implements MembersInjector {
    public static void injectAcpUtils(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, ACPUtils aCPUtils) {
        glimmerBindingTicketsActivity.acpUtils = aCPUtils;
    }

    public static void injectGlimmerProvider(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, GlimmerProvider glimmerProvider) {
        glimmerBindingTicketsActivity.glimmerProvider = glimmerProvider;
    }

    public static void injectGlimmerService(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, GlimmerService glimmerService) {
        glimmerBindingTicketsActivity.glimmerService = glimmerService;
    }

    public static void injectNavigationEntriesProvider(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider) {
        glimmerBindingTicketsActivity.navigationEntriesProvider = glimmerNavigationEntriesProvider;
    }
}
