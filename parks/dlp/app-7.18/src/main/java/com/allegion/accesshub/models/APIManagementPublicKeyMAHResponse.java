package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/allegion/accesshub/models/APIManagementPublicKeyMAHResponse;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getPublicKey0", "()Ljava/lang/String;", "publicKey0", "b", "getPublicKey1", "publicKey1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class APIManagementPublicKeyMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("publicKey0")
    @NotNull
    private final String publicKey0;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("publicKey1")
    @NotNull
    private final String publicKey1;

    public APIManagementPublicKeyMAHResponse(@JsonProperty("publicKey0") @NotNull String str, @JsonProperty("publicKey1") @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "publicKey0");
        Intrinsics.checkNotNullParameter(str2, "publicKey1");
        this.publicKey0 = str;
        this.publicKey1 = str2;
    }

    @NotNull
    public final String getPublicKey0() {
        return this.publicKey0;
    }

    @NotNull
    public final String getPublicKey1() {
        return this.publicKey1;
    }
}
