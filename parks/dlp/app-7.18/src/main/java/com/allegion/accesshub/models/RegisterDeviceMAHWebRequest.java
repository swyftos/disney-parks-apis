package com.allegion.accesshub.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getDevicePublicKey", "()Ljava/lang/String;", "devicePublicKey", "<init>", "(Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class RegisterDeviceMAHWebRequest implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("devicePublicKey")
    @NotNull
    private final String devicePublicKey;

    public RegisterDeviceMAHWebRequest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "devicePublicKey");
        this.devicePublicKey = str;
    }

    @NotNull
    public final String getDevicePublicKey() {
        return this.devicePublicKey;
    }
}
