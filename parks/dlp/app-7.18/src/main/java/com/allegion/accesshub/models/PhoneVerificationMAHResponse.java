package com.allegion.accesshub.models;

import com.amplitude.android.migration.DatabaseConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesshub/models/PhoneVerificationMAHResponse;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getPhoneNumber", "()Ljava/lang/String;", "phoneNumber", "b", "getId", DatabaseConstants.ID_FIELD, "c", "getCreatedTime", "createdTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class PhoneVerificationMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("phoneNumber")
    @NotNull
    private final String phoneNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(DatabaseConstants.ID_FIELD)
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("createdTime")
    @NotNull
    private final String createdTime;

    public PhoneVerificationMAHResponse(@JsonProperty("phoneNumber") @NotNull String str, @JsonProperty(DatabaseConstants.ID_FIELD) @NotNull String str2, @JsonProperty("createdTime") @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        Intrinsics.checkNotNullParameter(str2, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(str3, "createdTime");
        this.phoneNumber = str;
        this.id = str2;
        this.createdTime = str3;
    }

    @NotNull
    public final String getCreatedTime() {
        return this.createdTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }
}
