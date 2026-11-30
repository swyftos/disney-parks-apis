package com.disney.id.android.telemetry;

import bl0.b;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.FEETService;
import com.google.gson.Gson;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FEETSender_MembersInjector implements b<FEETSender> {
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<FEETService> feetServiceProvider;
    private final j<Gson> gsonProvider;
    private final j<Stumper> stumperProvider;

    private FEETSender_MembersInjector(j<FEETService> jVar, j<Gson> jVar2, j<Stumper> jVar3, j<ConnectivityMonitor> jVar4) {
        this.feetServiceProvider = jVar;
        this.gsonProvider = jVar2;
        this.stumperProvider = jVar3;
        this.connectivityMonitorProvider = jVar4;
    }

    public static b<FEETSender> create(j<FEETService> jVar, j<Gson> jVar2, j<Stumper> jVar3, j<ConnectivityMonitor> jVar4) {
        return new FEETSender_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectConnectivityMonitor(FEETSender fEETSender, ConnectivityMonitor connectivityMonitor) {
        fEETSender.connectivityMonitor = connectivityMonitor;
    }

    public static void injectFeetService(FEETSender fEETSender, FEETService fEETService) {
        fEETSender.feetService = fEETService;
    }

    public static void injectGson(FEETSender fEETSender, Gson gson) {
        fEETSender.gson = gson;
    }

    public static void injectStumper(FEETSender fEETSender, Stumper stumper) {
        fEETSender.stumper = stumper;
    }

    public void injectMembers(FEETSender fEETSender) {
        injectFeetService(fEETSender, (FEETService) this.feetServiceProvider.get());
        injectGson(fEETSender, (Gson) this.gsonProvider.get());
        injectStumper(fEETSender, (Stumper) this.stumperProvider.get());
        injectConnectivityMonitor(fEETSender, (ConnectivityMonitor) this.connectivityMonitorProvider.get());
    }
}
