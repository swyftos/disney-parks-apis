package com.allegion.accesssdk.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/allegion/accesssdk/models/NoTourPayload;", "Lcom/allegion/accesssdk/models/Payload;", "rightID", "Ljava/util/UUID;", LiveUpdateRequest.CONTENT, "", "deviceID", "", "(Ljava/util/UUID;[BLjava/lang/String;)V", "getContent", "()[B", "getDeviceID", "()Ljava/lang/String;", "getRightID", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class NoTourPayload extends Payload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final byte[] content;

    @NotNull
    private final String deviceID;

    @NotNull
    private final UUID rightID;

    public static /* synthetic */ NoTourPayload copy$default(NoTourPayload noTourPayload, UUID uuid, byte[] bArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = noTourPayload.rightID;
        }
        if ((i & 2) != 0) {
            bArr = noTourPayload.content;
        }
        if ((i & 4) != 0) {
            str = noTourPayload.deviceID;
        }
        return noTourPayload.copy(uuid, bArr, str);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    @NotNull
    public final NoTourPayload copy(@JsonProperty("rightID") @NotNull UUID rightID, @JsonProperty(LiveUpdateRequest.CONTENT) @NotNull byte[] content, @JsonProperty("deviceID") @NotNull String deviceID) {
        Intrinsics.checkNotNullParameter(rightID, "rightID");
        Intrinsics.checkNotNullParameter(content, LiveUpdateRequest.CONTENT);
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        return new NoTourPayload(rightID, content, deviceID);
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

    @NotNull
    public final String getDeviceID() {
        return this.deviceID;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/allegion/accesssdk/models/NoTourPayload$Companion;", "", "()V", "copy", "Lcom/allegion/accesssdk/models/NoTourPayload;", "noTourPayloadToCopy", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final NoTourPayload copy(@NotNull NoTourPayload noTourPayloadToCopy) {
            Intrinsics.checkNotNullParameter(noTourPayloadToCopy, "noTourPayloadToCopy");
            return new NoTourPayload(noTourPayloadToCopy.getRightID(), noTourPayloadToCopy.getContent(), noTourPayloadToCopy.getDeviceID());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoTourPayload(@JsonProperty("rightID") @NotNull UUID uuid, @JsonProperty(LiveUpdateRequest.CONTENT) @NotNull byte[] bArr, @JsonProperty("deviceID") @NotNull String str) {
        super(uuid, bArr);
        Intrinsics.checkNotNullParameter(uuid, "rightID");
        Intrinsics.checkNotNullParameter(bArr, LiveUpdateRequest.CONTENT);
        Intrinsics.checkNotNullParameter(str, "deviceID");
        this.rightID = uuid;
        this.content = bArr;
        this.deviceID = str;
    }

    @Override // com.allegion.accesssdk.models.Payload
    @NotNull
    public String toString() {
        return "NoTourPayload: rightID: " + getRightID() + ", content: length: " + getContent().length + ", deviceID: " + this.deviceID;
    }

    @Override // com.allegion.accesssdk.models.Payload
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(NoTourPayload.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.allegion.accesssdk.models.NoTourPayload");
        if (Intrinsics.areEqual(this.deviceID, ((NoTourPayload) other).deviceID)) {
            return super.equals(other);
        }
        return false;
    }

    @Override // com.allegion.accesssdk.models.Payload
    public int hashCode() {
        return (super.hashCode() * 31) + this.deviceID.hashCode();
    }
}
