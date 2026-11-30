package com.salesforce.android.smi.remote.internal.dto.request;

import com.squareup.moshi.JsonClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJv\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/FileEntryRequest;", "", "id", "", "fileId", "channelAddressIdentifier", "message", "inReplyToMessageId", "routingAttributes", "", "language", "isNewMessagingSession", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getFileId", "getChannelAddressIdentifier", "getMessage", "getInReplyToMessageId", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/salesforce/android/smi/remote/internal/dto/request/FileEntryRequest;", "equals", "other", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FileEntryRequest {

    @Nullable
    private final String channelAddressIdentifier;

    @NotNull
    private final String fileId;

    @NotNull
    private final String id;

    @Nullable
    private final String inReplyToMessageId;

    @Nullable
    private Boolean isNewMessagingSession;

    @Nullable
    private String language;

    @Nullable
    private final String message;

    @Nullable
    private Map<String, ? extends Object> routingAttributes;

    public FileEntryRequest(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, ? extends Object> map, @Nullable String str6, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "fileId");
        this.id = str;
        this.fileId = str2;
        this.channelAddressIdentifier = str3;
        this.message = str4;
        this.inReplyToMessageId = str5;
        this.routingAttributes = map;
        this.language = str6;
        this.isNewMessagingSession = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileEntryRequest copy$default(FileEntryRequest fileEntryRequest, String str, String str2, String str3, String str4, String str5, Map map, String str6, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fileEntryRequest.id;
        }
        if ((i & 2) != 0) {
            str2 = fileEntryRequest.fileId;
        }
        if ((i & 4) != 0) {
            str3 = fileEntryRequest.channelAddressIdentifier;
        }
        if ((i & 8) != 0) {
            str4 = fileEntryRequest.message;
        }
        if ((i & 16) != 0) {
            str5 = fileEntryRequest.inReplyToMessageId;
        }
        if ((i & 32) != 0) {
            map = fileEntryRequest.routingAttributes;
        }
        if ((i & 64) != 0) {
            str6 = fileEntryRequest.language;
        }
        if ((i & 128) != 0) {
            bool = fileEntryRequest.isNewMessagingSession;
        }
        String str7 = str6;
        Boolean bool2 = bool;
        String str8 = str5;
        Map map2 = map;
        return fileEntryRequest.copy(str, str2, str3, str4, str8, map2, str7, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInReplyToMessageId() {
        return this.inReplyToMessageId;
    }

    @Nullable
    public final Map<String, Object> component6() {
        return this.routingAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsNewMessagingSession() {
        return this.isNewMessagingSession;
    }

    @NotNull
    public final FileEntryRequest copy(@NotNull String id, @NotNull String fileId, @Nullable String channelAddressIdentifier, @Nullable String message, @Nullable String inReplyToMessageId, @Nullable Map<String, ? extends Object> routingAttributes, @Nullable String language, @Nullable Boolean isNewMessagingSession) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fileId, "fileId");
        return new FileEntryRequest(id, fileId, channelAddressIdentifier, message, inReplyToMessageId, routingAttributes, language, isNewMessagingSession);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileEntryRequest)) {
            return false;
        }
        FileEntryRequest fileEntryRequest = (FileEntryRequest) other;
        return Intrinsics.areEqual(this.id, fileEntryRequest.id) && Intrinsics.areEqual(this.fileId, fileEntryRequest.fileId) && Intrinsics.areEqual(this.channelAddressIdentifier, fileEntryRequest.channelAddressIdentifier) && Intrinsics.areEqual(this.message, fileEntryRequest.message) && Intrinsics.areEqual(this.inReplyToMessageId, fileEntryRequest.inReplyToMessageId) && Intrinsics.areEqual(this.routingAttributes, fileEntryRequest.routingAttributes) && Intrinsics.areEqual(this.language, fileEntryRequest.language) && Intrinsics.areEqual(this.isNewMessagingSession, fileEntryRequest.isNewMessagingSession);
    }

    @Nullable
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @NotNull
    public final String getFileId() {
        return this.fileId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getInReplyToMessageId() {
        return this.inReplyToMessageId;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Map<String, Object> getRoutingAttributes() {
        return this.routingAttributes;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.fileId.hashCode()) * 31;
        String str = this.channelAddressIdentifier;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inReplyToMessageId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, ? extends Object> map = this.routingAttributes;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.language;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isNewMessagingSession;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isNewMessagingSession() {
        return this.isNewMessagingSession;
    }

    public final void setLanguage(@Nullable String str) {
        this.language = str;
    }

    public final void setNewMessagingSession(@Nullable Boolean bool) {
        this.isNewMessagingSession = bool;
    }

    public final void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
        this.routingAttributes = map;
    }

    @NotNull
    public String toString() {
        return "FileEntryRequest(id=" + this.id + ", fileId=" + this.fileId + ", channelAddressIdentifier=" + this.channelAddressIdentifier + ", message=" + this.message + ", inReplyToMessageId=" + this.inReplyToMessageId + ", routingAttributes=" + this.routingAttributes + ", language=" + this.language + ", isNewMessagingSession=" + this.isNewMessagingSession + ")";
    }

    public /* synthetic */ FileEntryRequest(String str, String str2, String str3, String str4, String str5, Map map, String str6, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? Boolean.FALSE : bool);
    }
}
