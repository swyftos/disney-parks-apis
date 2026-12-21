package com.allegion.accesshub.models;

import com.amplitude.android.migration.DatabaseConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/allegion/accesshub/models/RegisterDeviceMAHResponse;", "Ljava/io/Serializable;", "Ljava/util/UUID;", "a", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", DatabaseConstants.ID_FIELD, "<init>", "(Ljava/util/UUID;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class RegisterDeviceMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(DatabaseConstants.ID_FIELD)
    @NotNull
    private final UUID id;

    public RegisterDeviceMAHResponse(@JsonProperty(DatabaseConstants.ID_FIELD) @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, DatabaseConstants.ID_FIELD);
        this.id = uuid;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }
}
