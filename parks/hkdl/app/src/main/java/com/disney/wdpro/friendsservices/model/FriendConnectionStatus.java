package com.disney.wdpro.friendsservices.model;

import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ALREADY_CONNECTED", "INVITATION_PENDING", "NOT_CONNECTED", "NONE", "FriendConnectionStatusDeserializer", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FriendConnectionStatus {
    ALREADY_CONNECTED,
    INVITATION_PENDING,
    NOT_CONNECTED,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "", "", "entitlementStatusMap", "<init>", "(Ljava/util/Map;)V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOF", "Lcom/google/gson/JsonDeserializationContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "Ljava/util/Map;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFriendConnectionStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n13805#2,2:39\n*S KotlinDebug\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n*L\n32#1:39,2\n*E\n"})
    public static final class FriendConnectionStatusDeserializer implements JsonDeserializer<FriendConnectionStatus> {
        private final Map<String, FriendConnectionStatus> entitlementStatusMap;

        /* JADX WARN: Illegal instructions before constructor call */
        public FriendConnectionStatusDeserializer() {
            Map map = null;
            this(map, 1, map);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendConnectionStatus deserialize(JsonElement json, Type typeOF, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOF, "typeOF");
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            FriendConnectionStatus friendConnectionStatus = this.entitlementStatusMap.get(json.getAsString());
            return friendConnectionStatus == null ? FriendConnectionStatus.NONE : friendConnectionStatus;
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
    }

    public static EnumEntries<FriendConnectionStatus> getEntries() {
        return $ENTRIES;
    }
}
