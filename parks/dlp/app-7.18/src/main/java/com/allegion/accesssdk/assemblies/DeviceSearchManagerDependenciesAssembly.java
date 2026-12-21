package com.allegion.accesssdk.assemblies;

import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/allegion/accesssdk/assemblies/DeviceSearchManagerDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "getManagerFactory", "()Lcom/allegion/accesssdk/actions/BLEManagerFactory;", "getSdkConfiguration", "()Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceSearchManagerDependenciesAssembly extends ManagerDependenciesAssembly {

    @NotNull
    private final BLEManagerFactory managerFactory;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @NotNull
    public final BLEManagerFactory getManagerFactory() {
        return this.managerFactory;
    }

    @NotNull
    public final SDKConfiguration getSdkConfiguration() {
        return this.sdkConfiguration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSearchManagerDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory, @NotNull SDKConfiguration sDKConfiguration) {
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.managerFactory = bLEManagerFactory;
        this.sdkConfiguration = sDKConfiguration;
    }
}
