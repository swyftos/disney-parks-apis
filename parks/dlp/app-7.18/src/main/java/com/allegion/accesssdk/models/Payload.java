package com.allegion.accesssdk.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesssdk/models/Payload;", "Ljava/io/Serializable;", "rightID", "Ljava/util/UUID;", LiveUpdateRequest.CONTENT, "", "(Ljava/util/UUID;[B)V", "getContent", "()[B", "getRightID", "()Ljava/util/UUID;", "equals", "", "other", "", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class Payload implements Serializable {

    @NotNull
    private final byte[] content;

    @NotNull
    private final UUID rightID;

    public Payload(@JsonProperty("rightID") @NotNull UUID uuid, @JsonProperty(LiveUpdateRequest.CONTENT) @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(uuid, "rightID");
        Intrinsics.checkNotNullParameter(bArr, LiveUpdateRequest.CONTENT);
        this.rightID = uuid;
        this.content = bArr;
    }

    @NotNull
    public UUID getRightID() {
        return this.rightID;
    }

    @NotNull
    public byte[] getContent() {
        return this.content;
    }

    @NotNull
    public String toString() {
        return "Payload: rightID: " + getRightID() + ", content: length: " + getContent().length;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.allegion.accesssdk.models.Payload");
        Payload payload = (Payload) other;
        return Intrinsics.areEqual(getRightID(), payload.getRightID()) && Arrays.equals(getContent(), payload.getContent());
    }

    public int hashCode() {
        return (getRightID().hashCode() * 31) + Arrays.hashCode(getContent());
    }
}
