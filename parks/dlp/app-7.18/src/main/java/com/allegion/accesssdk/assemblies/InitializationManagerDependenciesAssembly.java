package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.interfaces.InitializableRightsManagement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/allegion/accesssdk/assemblies/InitializationManagerDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;)V", "<set-?>", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "initializableAccountManager", "getInitializableAccountManager", "()Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "initializablePayloadManager", "getInitializablePayloadManager", "()Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "initializableRightsManager", "getInitializableRightsManager", "()Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InitializationManagerDependenciesAssembly extends ManagerDependenciesAssembly {

    @NotNull
    private InitializableAccountManagement initializableAccountManager;

    @NotNull
    private InitializableNoTourPayloadManagement initializablePayloadManager;

    @NotNull
    private InitializableRightsManagement initializableRightsManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializationManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory) {
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        this.initializableAccountManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableAccountManager();
        this.initializableRightsManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableRightsManager();
        this.initializablePayloadManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableNoTourPayloadManager();
    }

    @NotNull
    public final InitializableAccountManagement getInitializableAccountManager() {
        return this.initializableAccountManager;
    }

    @NotNull
    public final InitializableRightsManagement getInitializableRightsManager() {
        return this.initializableRightsManager;
    }

    @NotNull
    public final InitializableNoTourPayloadManagement getInitializablePayloadManager() {
        return this.initializablePayloadManager;
    }
}
