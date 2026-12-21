package com.allegion.accesssdk.configuration;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accessblecredential.communication.IAlBLEConfig;
import com.allegion.alsecurity.interfaces.IAlKeyManagement;
import com.allegion.alsecurity.interfaces.IAlSecureStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, d2 = {"Lcom/allegion/accesssdk/configuration/ALBLEConfig;", "Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "deviceKeyReference", "", "keyManager", "Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "secureStorage", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "sessionKeyReference", "(Landroid/content/Context;Ljava/lang/String;Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getDeviceKeyReference", "()Ljava/lang/String;", "getKeyManager", "()Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "getSecureStorage", "()Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "getSessionKeyReference", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ALBLEConfig implements IAlBLEConfig {

    @NotNull
    private final Context context;

    @NotNull
    private final String deviceKeyReference;

    @NotNull
    private final IAlKeyManagement keyManager;

    @NotNull
    private final IAlSecureStorage secureStorage;

    @NotNull
    private final String sessionKeyReference;

    public static /* synthetic */ ALBLEConfig copy$default(ALBLEConfig aLBLEConfig, Context context, String str, IAlKeyManagement iAlKeyManagement, IAlSecureStorage iAlSecureStorage, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            context = aLBLEConfig.context;
        }
        if ((i & 2) != 0) {
            str = aLBLEConfig.deviceKeyReference;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            iAlKeyManagement = aLBLEConfig.keyManager;
        }
        IAlKeyManagement iAlKeyManagement2 = iAlKeyManagement;
        if ((i & 8) != 0) {
            iAlSecureStorage = aLBLEConfig.secureStorage;
        }
        IAlSecureStorage iAlSecureStorage2 = iAlSecureStorage;
        if ((i & 16) != 0) {
            str2 = aLBLEConfig.sessionKeyReference;
        }
        return aLBLEConfig.copy(context, str3, iAlKeyManagement2, iAlSecureStorage2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceKeyReference() {
        return this.deviceKeyReference;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IAlKeyManagement getKeyManager() {
        return this.keyManager;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IAlSecureStorage getSecureStorage() {
        return this.secureStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionKeyReference() {
        return this.sessionKeyReference;
    }

    @NotNull
    public final ALBLEConfig copy(@NotNull Context context, @NotNull String deviceKeyReference, @NotNull IAlKeyManagement keyManager, @NotNull IAlSecureStorage secureStorage, @NotNull String sessionKeyReference) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(deviceKeyReference, "deviceKeyReference");
        Intrinsics.checkNotNullParameter(keyManager, "keyManager");
        Intrinsics.checkNotNullParameter(secureStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(sessionKeyReference, "sessionKeyReference");
        return new ALBLEConfig(context, deviceKeyReference, keyManager, secureStorage, sessionKeyReference);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ALBLEConfig)) {
            return false;
        }
        ALBLEConfig aLBLEConfig = (ALBLEConfig) other;
        return Intrinsics.areEqual(this.context, aLBLEConfig.context) && Intrinsics.areEqual(this.deviceKeyReference, aLBLEConfig.deviceKeyReference) && Intrinsics.areEqual(this.keyManager, aLBLEConfig.keyManager) && Intrinsics.areEqual(this.secureStorage, aLBLEConfig.secureStorage) && Intrinsics.areEqual(this.sessionKeyReference, aLBLEConfig.sessionKeyReference);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.deviceKeyReference.hashCode()) * 31) + this.keyManager.hashCode()) * 31) + this.secureStorage.hashCode()) * 31) + this.sessionKeyReference.hashCode();
    }

    @NotNull
    public String toString() {
        return "ALBLEConfig(context=" + this.context + ", deviceKeyReference=" + this.deviceKeyReference + ", keyManager=" + this.keyManager + ", secureStorage=" + this.secureStorage + ", sessionKeyReference=" + this.sessionKeyReference + ")";
    }

    public ALBLEConfig(@NotNull Context context, @NotNull String str, @NotNull IAlKeyManagement iAlKeyManagement, @NotNull IAlSecureStorage iAlSecureStorage, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(str, "deviceKeyReference");
        Intrinsics.checkNotNullParameter(iAlKeyManagement, "keyManager");
        Intrinsics.checkNotNullParameter(iAlSecureStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(str2, "sessionKeyReference");
        this.context = context;
        this.deviceKeyReference = str;
        this.keyManager = iAlKeyManagement;
        this.secureStorage = iAlSecureStorage;
        this.sessionKeyReference = str2;
    }

    @Override // com.allegion.accessblecredential.communication.IAlBLEConfig
    @NotNull
    public Context getContext() {
        return this.context;
    }

    @Override // com.allegion.accessblecredential.communication.IAlBLEConfig
    @NotNull
    public String getDeviceKeyReference() {
        return this.deviceKeyReference;
    }

    @Override // com.allegion.accessblecredential.communication.IAlBLEConfig
    @NotNull
    public IAlKeyManagement getKeyManager() {
        return this.keyManager;
    }

    @Override // com.allegion.accessblecredential.communication.IAlBLEConfig
    @NotNull
    public IAlSecureStorage getSecureStorage() {
        return this.secureStorage;
    }

    @Override // com.allegion.accessblecredential.communication.IAlBLEConfig
    @NotNull
    public String getSessionKeyReference() {
        return this.sessionKeyReference;
    }
}
