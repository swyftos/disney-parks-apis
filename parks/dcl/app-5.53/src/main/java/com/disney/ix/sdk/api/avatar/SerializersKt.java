package com.disney.ix.sdk.api.avatar;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.avatar.model.request.AvatarAddOutfitRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarCloseRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarGetDataRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarGetItemInfoRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarInitRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarMarkInventoryItemAsSeenRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarOpenRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarRemoveOutfitRequest;
import com.disney.ix.sdk.api.avatar.model.request.AvatarSetDnaRequest;
import com.disney.ix.sdk.api.avatar.model.response.AvatarAddOutfitResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarCloseResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarGetDataResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarGetItemInfoResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarInitResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarMarkInventoryItemAsSeenResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarOpenResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarRemoveOutfitResponse;
import com.disney.ix.sdk.api.avatar.model.response.AvatarSetDnaResponse;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"%\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"avatarRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getAvatarRequestSerializers", "()Ljava/util/Map;", "avatarResponseSerializers", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getAvatarResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SerializersKt {
    private static final Map<String, KSerializer<? extends ApiRequestPayload>> avatarRequestSerializers = MapsKt.mapOf(new Pair[]{TuplesKt.to("AVATAR_CLOSE_EDITOR", AvatarCloseRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_OPEN_EDITOR", AvatarOpenRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_GET_DATA", AvatarGetDataRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_INIT", AvatarInitRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_SET_DNA", AvatarSetDnaRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_ADD_OUTFIT", AvatarAddOutfitRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_REMOVE_OUTFIT", AvatarRemoveOutfitRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_MARK_INVENTORY_ITEM_AS_SEEN", AvatarMarkInventoryItemAsSeenRequest.INSTANCE.serializer()), TuplesKt.to("AVATAR_GET_ITEM_INFO", AvatarGetItemInfoRequest.INSTANCE.serializer())});
    private static final Map<String, KSerializer<? extends ApiResponsePayload>> avatarResponseSerializers = MapsKt.mapOf(new Pair[]{TuplesKt.to("AVATAR_CLOSE_EDITOR", AvatarCloseResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_OPEN_EDITOR", AvatarOpenResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_GET_DATA", AvatarGetDataResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_INIT", AvatarInitResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_SET_DNA", AvatarSetDnaResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_ADD_OUTFIT", AvatarAddOutfitResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_REMOVE_OUTFIT", AvatarRemoveOutfitResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_MARK_INVENTORY_ITEM_AS_SEEN", AvatarMarkInventoryItemAsSeenResponse.INSTANCE.serializer()), TuplesKt.to("AVATAR_GET_ITEM_INFO", AvatarGetItemInfoResponse.INSTANCE.serializer())});

    public static final Map<String, KSerializer<? extends ApiRequestPayload>> getAvatarRequestSerializers() {
        return avatarRequestSerializers;
    }

    public static final Map<String, KSerializer<? extends ApiResponsePayload>> getAvatarResponseSerializers() {
        return avatarResponseSerializers;
    }
}
