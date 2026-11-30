package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideMigrationHandlerFactory implements e<MigrationHandler> {
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<Context> contextProvider;
    private final j<OrchestrationGraphService> graphServiceProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final DIModule module;
    private final j<LocalStorage> secureStorageProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private DIModule_ProvideMigrationHandlerFactory(DIModule dIModule, j<Context> jVar, j<OrchestrationGraphService> jVar2, j<LocalStorage> jVar3, j<LocalStorage> jVar4, j<IdentityConfig> jVar5, j<Telemetry> jVar6, j<Stumper> jVar7, j<ConnectivityMonitor> jVar8, j<ServerTimeHolder> jVar9) {
        this.module = dIModule;
        this.contextProvider = jVar;
        this.graphServiceProvider = jVar2;
        this.secureStorageProvider = jVar3;
        this.unsecureStorageProvider = jVar4;
        this.identityConfigProvider = jVar5;
        this.telemetryProvider = jVar6;
        this.stumperProvider = jVar7;
        this.connectivityMonitorProvider = jVar8;
        this.serverTimeHolderProvider = jVar9;
    }

    public static DIModule_ProvideMigrationHandlerFactory create(DIModule dIModule, j<Context> jVar, j<OrchestrationGraphService> jVar2, j<LocalStorage> jVar3, j<LocalStorage> jVar4, j<IdentityConfig> jVar5, j<Telemetry> jVar6, j<Stumper> jVar7, j<ConnectivityMonitor> jVar8, j<ServerTimeHolder> jVar9) {
        return new DIModule_ProvideMigrationHandlerFactory(dIModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static MigrationHandler provideMigrationHandler(DIModule dIModule, Context context, OrchestrationGraphService orchestrationGraphService, LocalStorage localStorage, LocalStorage localStorage2, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper, ConnectivityMonitor connectivityMonitor, ServerTimeHolder serverTimeHolder) {
        return (MigrationHandler) i.e(dIModule.provideMigrationHandler(context, orchestrationGraphService, localStorage, localStorage2, identityConfig, telemetry, stumper, connectivityMonitor, serverTimeHolder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MigrationHandler m79get() {
        return provideMigrationHandler(this.module, (Context) this.contextProvider.get(), (OrchestrationGraphService) this.graphServiceProvider.get(), (LocalStorage) this.secureStorageProvider.get(), (LocalStorage) this.unsecureStorageProvider.get(), (IdentityConfig) this.identityConfigProvider.get(), (Telemetry) this.telemetryProvider.get(), (Stumper) this.stumperProvider.get(), (ConnectivityMonitor) this.connectivityMonitorProvider.get(), (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
