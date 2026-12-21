package com.disney.wdpro.friendsservices.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FriendConnectionStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "", "(Ljava/lang/String;I)V", "ALREADY_CONNECTED", "INVITATION_PENDING", "NOT_CONNECTED", "NONE", "FriendConnectionStatusDeserializer", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum FriendConnectionStatus {
    ALREADY_CONNECTED,
    INVITATION_PENDING,
    NOT_CONNECTED,
    NONE;

    /* JADX INFO: compiled from: FriendConnectionStatus.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "entitlementStatusMap", "", "", "(Ljava/util/Map;)V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOF", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFriendConnectionStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n13579#2,2:39\n*S KotlinDebug\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n*L\n32#1:39,2\n*E\n"})
    public static final class FriendConnectionStatusDeserializer implements JsonDeserializer<FriendConnectionStatus> {
        private final Map<String, FriendConnectionStatus> entitlementStatusMap;

        /* JADX WARN: Illegal instructions before constructor call */
        public FriendConnectionStatusDeserializer() {
            Map map = null;
            this(map, 1, map);
        }

        public FriendConnectionStatusDeserializer(Map<String, FriendConnectionStatus> map) {
            Intrinsics.checkNotNullParameter(map, "entitlementStatusMap");
            this.entitlementStatusMap = map;
            for (FriendConnectionStatus friendConnectionStatus : FriendConnectionStatus.values()) {
                this.entitlementStatusMap.put(friendConnectionStatus.name(), friendConnectionStatus);
            }
        }

        public /* synthetic */ FriendConnectionStatusDeserializer(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new HashMap() : map);
        }

        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public FriendConnectionStatus m1127deserialize(JsonElement json, Type typeOF, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOF, "typeOF");
            Intrinsics.checkNotNullParameter(context, "context");
            FriendConnectionStatus friendConnectionStatus = this.entitlementStatusMap.get(json.getAsString());
            return friendConnectionStatus == null ? FriendConnectionStatus.NONE : friendConnectionStatus;
        }
    }
}
