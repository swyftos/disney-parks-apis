package com.allegion.accessblecredential.communication;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.allegion.alsecurity.interfaces.IAlKeyManagement;
import com.allegion.alsecurity.interfaces.IAlSecureStorage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", "", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "deviceKeyReference", "", "getDeviceKeyReference", "()Ljava/lang/String;", "keyManager", "Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "getKeyManager", "()Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "secureStorage", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "getSecureStorage", "()Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "sessionKeyReference", "getSessionKeyReference", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IAlBLEConfig {
    @NotNull
    Context getContext();

    @NotNull
    String getDeviceKeyReference();

    @NotNull
    IAlKeyManagement getKeyManager();

    @NotNull
    IAlSecureStorage getSecureStorage();

    @NotNull
    String getSessionKeyReference();
}
