package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.interfaces.BLEPayloadPersistence;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.PayloadsProvidable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/assemblies/PayloadManagerDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "payloadsPersister", "Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;", "payloadsProvidable", "Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "<set-?>", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "initializableAccountManager", "getInitializableAccountManager", "()Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "getPayloadsPersister", "()Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;", "getPayloadsProvidable", "()Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;", "getSdkConfiguration", "()Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PayloadManagerDependenciesAssembly extends ManagerDependenciesAssembly {

    @NotNull
    private InitializableAccountManagement initializableAccountManager;

    @NotNull
    private final BLEPayloadPersistence payloadsPersister;

    @NotNull
    private final PayloadsProvidable payloadsProvidable;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @NotNull
    public final BLEPayloadPersistence getPayloadsPersister() {
        return this.payloadsPersister;
    }

    @NotNull
    public final PayloadsProvidable getPayloadsProvidable() {
        return this.payloadsProvidable;
    }

    @NotNull
    public final SDKConfiguration getSdkConfiguration() {
        return this.sdkConfiguration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayloadManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory, @NotNull BLEPayloadPersistence bLEPayloadPersistence, @NotNull PayloadsProvidable payloadsProvidable, @NotNull SDKConfiguration sDKConfiguration) {
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        Intrinsics.checkNotNullParameter(bLEPayloadPersistence, "payloadsPersister");
        Intrinsics.checkNotNullParameter(payloadsProvidable, "payloadsProvidable");
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.payloadsPersister = bLEPayloadPersistence;
        this.payloadsProvidable = payloadsProvidable;
        this.sdkConfiguration = sDKConfiguration;
        this.initializableAccountManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableAccountManager();
    }

    @NotNull
    public final InitializableAccountManagement getInitializableAccountManager() {
        return this.initializableAccountManager;
    }
}
