package com.disney.wdpro.support.radial_spinner;

import com.disney.wdpro.analytics.t;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class j implements sk0.b<VistaRadialLoader> {
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<t> timeTrackerProvider;

    @Named("ioDispatcher")
    public static void a(VistaRadialLoader vistaRadialLoader, l0 l0Var) {
        vistaRadialLoader.ioDispatcher = l0Var;
    }

    public static void b(VistaRadialLoader vistaRadialLoader, t tVar) {
        vistaRadialLoader.timeTracker = tVar;
    }
}
