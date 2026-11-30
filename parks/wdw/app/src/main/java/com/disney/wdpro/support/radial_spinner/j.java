package com.disney.wdpro.support.radial_spinner;

import com.disney.wdpro.analytics.t;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes12.dex */
public final class j implements im0.b<VistaRadialLoader> {
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<t> timeTrackerProvider;

    @Named("ioDispatcher")
    public static void a(VistaRadialLoader vistaRadialLoader, l0 l0Var) {
        vistaRadialLoader.ioDispatcher = l0Var;
    }

    public static void b(VistaRadialLoader vistaRadialLoader, t tVar) {
        vistaRadialLoader.timeTracker = tVar;
    }
}
