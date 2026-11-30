package com.salesforce.android.smi.remote.internal.dto.request;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.squareup.moshi.JsonClass;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "", "conversationId", "Ljava/util/UUID;", "channelAddressIdentifier", "", "routingAttributes", "", "language", "conversationModes", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getConversationId", "()Ljava/util/UUID;", "getChannelAddressIdentifier", "()Ljava/lang/String;", "getRoutingAttributes", "()Ljava/util/Map;", "getLanguage", "getConversationModes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateConversationRequest {

    @Nullable
    private final String channelAddressIdentifier;

    @NotNull
    private final UUID conversationId;

    @NotNull
    private final List<Modality> conversationModes;

    @Nullable
    private final String language;

    @Nullable
    private final Map<String, Object> routingAttributes;

    /* JADX WARN: Multi-variable type inference failed */
    public CreateConversationRequest(@NotNull UUID uuid, @Nullable String str, @Nullable Map<String, ? extends Object> map, @Nullable String str2, @NotNull List<? extends Modality> list) {
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(list, "conversationModes");
        this.conversationId = uuid;
        this.channelAddressIdentifier = str;
        this.routingAttributes = map;
        this.language = str2;
        this.conversationModes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateConversationRequest copy$default(CreateConversationRequest createConversationRequest, UUID uuid, String str, Map map, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = createConversationRequest.conversationId;
        }
        if ((i & 2) != 0) {
            str = createConversationRequest.channelAddressIdentifier;
        }
        if ((i & 4) != 0) {
            map = createConversationRequest.routingAttributes;
        }
        if ((i & 8) != 0) {
            str2 = createConversationRequest.language;
        }
        if ((i & 16) != 0) {
            list = createConversationRequest.conversationModes;
        }
        List list2 = list;
        Map map2 = map;
        return createConversationRequest.copy(uuid, str, map2, str2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @Nullable
    public final Map<String, Object> component3() {
        return this.routingAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final List<Modality> component5() {
        return this.conversationModes;
    }

    @NotNull
    public final CreateConversationRequest copy(@NotNull UUID conversationId, @Nullable String channelAddressIdentifier, @Nullable Map<String, ? extends Object> routingAttributes, @Nullable String language, @NotNull List<? extends Modality> conversationModes) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversationModes, "conversationModes");
        return new CreateConversationRequest(conversationId, channelAddressIdentifier, routingAttributes, language, conversationModes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateConversationRequest)) {
            return false;
        }
        CreateConversationRequest createConversationRequest = (CreateConversationRequest) other;
        return Intrinsics.areEqual(this.conversationId, createConversationRequest.conversationId) && Intrinsics.areEqual(this.channelAddressIdentifier, createConversationRequest.channelAddressIdentifier) && Intrinsics.areEqual(this.routingAttributes, createConversationRequest.routingAttributes) && Intrinsics.areEqual(this.language, createConversationRequest.language) && Intrinsics.areEqual(this.conversationModes, createConversationRequest.conversationModes);
    }

    @Nullable
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @NotNull
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final List<Modality> getConversationModes() {
        return this.conversationModes;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final Map<String, Object> getRoutingAttributes() {
        return this.routingAttributes;
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        String str = this.channelAddressIdentifier;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.routingAttributes;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.language;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.conversationModes.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateConversationRequest(conversationId=" + this.conversationId + ", channelAddressIdentifier=" + this.channelAddressIdentifier + ", routingAttributes=" + this.routingAttributes + ", language=" + this.language + ", conversationModes=" + this.conversationModes + ")";
    }

    public /* synthetic */ CreateConversationRequest(UUID uuid, String str, Map map, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? CollectionsKt.listOf(Modality.Messaging) : list);
    }
}
