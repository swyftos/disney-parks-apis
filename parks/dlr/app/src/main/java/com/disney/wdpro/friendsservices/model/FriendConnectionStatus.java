package com.disney.wdpro.friendsservices.model;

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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "ALREADY_CONNECTED", "INVITATION_PENDING", "NOT_CONNECTED", "NONE", "FriendConnectionStatusDeserializer", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FriendConnectionStatus {
    ALREADY_CONNECTED,
    INVITATION_PENDING,
    NOT_CONNECTED,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "entitlementStatusMap", StringUtils.EMPTY, StringUtils.EMPTY, "<init>", "(Ljava/util/Map;)V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOF", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFriendConnectionStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n13805#2,2:39\n*S KotlinDebug\n*F\n+ 1 FriendConnectionStatus.kt\ncom/disney/wdpro/friendsservices/model/FriendConnectionStatus$FriendConnectionStatusDeserializer\n*L\n32#1:39,2\n*E\n"})
    public static final class FriendConnectionStatusDeserializer implements JsonDeserializer<FriendConnectionStatus> {

        @NotNull
        private final Map<String, FriendConnectionStatus> entitlementStatusMap;

        /* JADX WARN: Illegal instructions before constructor call */
        public FriendConnectionStatusDeserializer() {
            Map map = null;
            this(map, 1, map);
        }

        public FriendConnectionStatusDeserializer(@NotNull Map<String, FriendConnectionStatus> map) {
            Intrinsics.checkNotNullParameter(map, "entitlementStatusMap");
            this.entitlementStatusMap = map;
            for (FriendConnectionStatus friendConnectionStatus : FriendConnectionStatus.values()) {
                this.entitlementStatusMap.put(friendConnectionStatus.name(), friendConnectionStatus);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public FriendConnectionStatus m16deserialize(@NotNull JsonElement json, @NotNull Type typeOF, @NotNull JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOF, "typeOF");
            Intrinsics.checkNotNullParameter(context, "context");
            FriendConnectionStatus friendConnectionStatus = this.entitlementStatusMap.get(json.getAsString());
            return friendConnectionStatus == null ? FriendConnectionStatus.NONE : friendConnectionStatus;
        }

        public /* synthetic */ FriendConnectionStatusDeserializer(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new HashMap() : map);
        }
    }

    @NotNull
    public static EnumEntries<FriendConnectionStatus> getEntries() {
        return $ENTRIES;
    }
}
