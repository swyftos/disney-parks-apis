package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.RightsProvidable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/assemblies/RightsManagerDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "bleRightsPersister", "Lcom/allegion/accesssdk/interfaces/BLEConnectedAccountRightPersistence;", "rightsProvidable", "Lcom/allegion/accesssdk/interfaces/RightsProvidable;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;Lcom/allegion/accesssdk/interfaces/BLEConnectedAccountRightPersistence;Lcom/allegion/accesssdk/interfaces/RightsProvidable;)V", "accountManager", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "getAccountManager", "()Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "getBleRightsPersister", "()Lcom/allegion/accesssdk/interfaces/BLEConnectedAccountRightPersistence;", "getRightsProvidable", "()Lcom/allegion/accesssdk/interfaces/RightsProvidable;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RightsManagerDependenciesAssembly extends ManagerDependenciesAssembly {

    @NotNull
    private final InitializableAccountManagement accountManager;

    @NotNull
    private final BLEConnectedAccountRightPersistence bleRightsPersister;

    @NotNull
    private final RightsProvidable rightsProvidable;

    @NotNull
    public final BLEConnectedAccountRightPersistence getBleRightsPersister() {
        return this.bleRightsPersister;
    }

    @NotNull
    public final RightsProvidable getRightsProvidable() {
        return this.rightsProvidable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightsManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory, @NotNull BLEConnectedAccountRightPersistence bLEConnectedAccountRightPersistence, @NotNull RightsProvidable rightsProvidable) {
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        Intrinsics.checkNotNullParameter(bLEConnectedAccountRightPersistence, "bleRightsPersister");
        Intrinsics.checkNotNullParameter(rightsProvidable, "rightsProvidable");
        this.bleRightsPersister = bLEConnectedAccountRightPersistence;
        this.rightsProvidable = rightsProvidable;
        this.accountManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableAccountManager();
    }

    @NotNull
    public final InitializableAccountManagement getAccountManager() {
        return this.accountManager;
    }
}
