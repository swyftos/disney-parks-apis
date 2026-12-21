package com.allegion.accesssdk.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/models/AccessPayload;", "Lcom/allegion/accesssdk/models/Payload;", "rightID", "Ljava/util/UUID;", LiveUpdateRequest.CONTENT, "", "(Ljava/util/UUID;[B)V", "getContent", "()[B", "getRightID", "()Ljava/util/UUID;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AccessPayload extends Payload {

    @NotNull
    private final byte[] content;

    @NotNull
    private final UUID rightID;

    public static /* synthetic */ AccessPayload copy$default(AccessPayload accessPayload, UUID uuid, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = accessPayload.rightID;
        }
        if ((i & 2) != 0) {
            bArr = accessPayload.content;
        }
        return accessPayload.copy(uuid, bArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getRightID() {
        return this.rightID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getContent() {
        return this.content;
    }

    @NotNull
    public final AccessPayload copy(@JsonProperty("rightID") @NotNull UUID rightID, @JsonProperty(LiveUpdateRequest.CONTENT) @NotNull byte[] content) {
        Intrinsics.checkNotNullParameter(rightID, "rightID");
        Intrinsics.checkNotNullParameter(content, LiveUpdateRequest.CONTENT);
        return new AccessPayload(rightID, content);
    }

    @Override // com.allegion.accesssdk.models.Payload
    @NotNull
    public UUID getRightID() {
        return this.rightID;
    }

    @Override // com.allegion.accesssdk.models.Payload
    @NotNull
    public byte[] getContent() {
        return this.content;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessPayload(@JsonProperty("rightID") @NotNull UUID uuid, @JsonProperty(LiveUpdateRequest.CONTENT) @NotNull byte[] bArr) {
        super(uuid, bArr);
        Intrinsics.checkNotNullParameter(uuid, "rightID");
        Intrinsics.checkNotNullParameter(bArr, LiveUpdateRequest.CONTENT);
        this.rightID = uuid;
        this.content = bArr;
    }

    @Override // com.allegion.accesssdk.models.Payload
    @NotNull
    public String toString() {
        return "AccessPayload: rightID: " + getRightID() + ", content: length: " + getContent().length;
    }

    @Override // com.allegion.accesssdk.models.Payload
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual(AccessPayload.class, other != null ? other.getClass() : null)) {
            return super.equals(other);
        }
        return false;
    }

    @Override // com.allegion.accesssdk.models.Payload
    public int hashCode() {
        return super.hashCode();
    }
}
