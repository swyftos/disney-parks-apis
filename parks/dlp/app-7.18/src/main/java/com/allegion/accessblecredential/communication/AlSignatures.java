package com.allegion.accessblecredential.communication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlSignatures;", "", "()V", AlCBORMessage.KEY_ID, "", "getKeyId", "()Ljava/lang/String;", "setKeyId", "(Ljava/lang/String;)V", AlCBORMessage.SIGNATURE, "", "getSignature", "()[B", "setSignature", "([B)V", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlSignatures {
    public String keyId;
    public byte[] signature;

    @NotNull
    public final String getKeyId() {
        String str = this.keyId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AlCBORMessage.KEY_ID);
        return null;
    }

    @NotNull
    public final byte[] getSignature() {
        byte[] bArr = this.signature;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AlCBORMessage.SIGNATURE);
        return null;
    }

    public final void setKeyId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyId = str;
    }

    public final void setSignature(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.signature = bArr;
    }
}
