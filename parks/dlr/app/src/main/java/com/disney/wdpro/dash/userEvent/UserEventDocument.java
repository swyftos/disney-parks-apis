package com.disney.wdpro.dash.userEvent;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: renamed from: com.disney.wdpro.dash.userEvent.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J´\u0001\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b*\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b.\u0010\u0019R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b5\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b6\u0010\u0019¨\u00067"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/g;", "", "", "appId", "swid", "brand", "deviceOs", "appVersion", "", "channels", "timestamp", "Lcom/disney/wdpro/dash/userEvent/e;", "location", "eventType", "", "eventData", "Lcom/disney/wdpro/dash/userEvent/d;", "dashMeta", "sessionStartTime", "sessionEndTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/dash/userEvent/e;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/dash/userEvent/d;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/dash/userEvent/e;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/dash/userEvent/d;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dash/userEvent/g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAppId", "getSwid", "getBrand", "getDeviceOs", "getAppVersion", "Ljava/util/List;", "getChannels", "()Ljava/util/List;", "getTimestamp", "Lcom/disney/wdpro/dash/userEvent/e;", "getLocation", "()Lcom/disney/wdpro/dash/userEvent/e;", "getEventType", "Ljava/util/Map;", "getEventData", "()Ljava/util/Map;", "Lcom/disney/wdpro/dash/userEvent/d;", "getDashMeta", "()Lcom/disney/wdpro/dash/userEvent/d;", "getSessionStartTime", "getSessionEndTime", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserEventDocument {

    @NotNull
    private final String appId;

    @NotNull
    private final String appVersion;

    @Nullable
    private final String brand;

    @NotNull
    private final List<String> channels;

    @Nullable
    private final DashMeta dashMeta;

    @Nullable
    private final String deviceOs;

    @Nullable
    private final Map<String, Object> eventData;

    @NotNull
    private final String eventType;

    @Nullable
    private final Location location;

    @Nullable
    private final String sessionEndTime;

    @Nullable
    private final String sessionStartTime;

    @Nullable
    private final String swid;

    @NotNull
    private final String timestamp;

    public UserEventDocument(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull List<String> list, @NotNull String str6, @Nullable Location location, @NotNull String str7, @Nullable Map<String, ? extends Object> map, @Nullable DashMeta dashMeta, @Nullable String str8, @Nullable String str9) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str5, "appVersion");
        Intrinsics.checkNotNullParameter(list, "channels");
        Intrinsics.checkNotNullParameter(str6, "timestamp");
        Intrinsics.checkNotNullParameter(str7, "eventType");
        this.appId = str;
        this.swid = str2;
        this.brand = str3;
        this.deviceOs = str4;
        this.appVersion = str5;
        this.channels = list;
        this.timestamp = str6;
        this.location = location;
        this.eventType = str7;
        this.eventData = map;
        this.dashMeta = dashMeta;
        this.sessionStartTime = str8;
        this.sessionEndTime = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserEventDocument b(UserEventDocument userEventDocument, String str, String str2, String str3, String str4, String str5, List list, String str6, Location location, String str7, Map map, DashMeta dashMeta, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userEventDocument.appId;
        }
        return userEventDocument.a(str, (i & 2) != 0 ? userEventDocument.swid : str2, (i & 4) != 0 ? userEventDocument.brand : str3, (i & 8) != 0 ? userEventDocument.deviceOs : str4, (i & 16) != 0 ? userEventDocument.appVersion : str5, (i & 32) != 0 ? userEventDocument.channels : list, (i & 64) != 0 ? userEventDocument.timestamp : str6, (i & Uuid.SIZE_BITS) != 0 ? userEventDocument.location : location, (i & 256) != 0 ? userEventDocument.eventType : str7, (i & 512) != 0 ? userEventDocument.eventData : map, (i & 1024) != 0 ? userEventDocument.dashMeta : dashMeta, (i & 2048) != 0 ? userEventDocument.sessionStartTime : str8, (i & 4096) != 0 ? userEventDocument.sessionEndTime : str9);
    }

    @NotNull
    public final UserEventDocument a(@NotNull String appId, @Nullable String swid, @Nullable String brand, @Nullable String deviceOs, @NotNull String appVersion, @NotNull List<String> channels, @NotNull String timestamp, @Nullable Location location, @NotNull String eventType, @Nullable Map<String, ? extends Object> eventData, @Nullable DashMeta dashMeta, @Nullable String sessionStartTime, @Nullable String sessionEndTime) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new UserEventDocument(appId, swid, brand, deviceOs, appVersion, channels, timestamp, location, eventType, eventData, dashMeta, sessionStartTime, sessionEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEventDocument)) {
            return false;
        }
        UserEventDocument userEventDocument = (UserEventDocument) other;
        return Intrinsics.areEqual(this.appId, userEventDocument.appId) && Intrinsics.areEqual(this.swid, userEventDocument.swid) && Intrinsics.areEqual(this.brand, userEventDocument.brand) && Intrinsics.areEqual(this.deviceOs, userEventDocument.deviceOs) && Intrinsics.areEqual(this.appVersion, userEventDocument.appVersion) && Intrinsics.areEqual(this.channels, userEventDocument.channels) && Intrinsics.areEqual(this.timestamp, userEventDocument.timestamp) && Intrinsics.areEqual(this.location, userEventDocument.location) && Intrinsics.areEqual(this.eventType, userEventDocument.eventType) && Intrinsics.areEqual(this.eventData, userEventDocument.eventData) && Intrinsics.areEqual(this.dashMeta, userEventDocument.dashMeta) && Intrinsics.areEqual(this.sessionStartTime, userEventDocument.sessionStartTime) && Intrinsics.areEqual(this.sessionEndTime, userEventDocument.sessionEndTime);
    }

    public int hashCode() {
        int iHashCode = this.appId.hashCode() * 31;
        String str = this.swid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.brand;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceOs;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.appVersion.hashCode()) * 31) + this.channels.hashCode()) * 31) + this.timestamp.hashCode()) * 31;
        Location location = this.location;
        int iHashCode5 = (((iHashCode4 + (location == null ? 0 : location.hashCode())) * 31) + this.eventType.hashCode()) * 31;
        Map<String, Object> map = this.eventData;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        DashMeta dashMeta = this.dashMeta;
        int iHashCode7 = (iHashCode6 + (dashMeta == null ? 0 : dashMeta.hashCode())) * 31;
        String str4 = this.sessionStartTime;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sessionEndTime;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserEventDocument(appId=" + this.appId + ", swid=" + this.swid + ", brand=" + this.brand + ", deviceOs=" + this.deviceOs + ", appVersion=" + this.appVersion + ", channels=" + this.channels + ", timestamp=" + this.timestamp + ", location=" + this.location + ", eventType=" + this.eventType + ", eventData=" + this.eventData + ", dashMeta=" + this.dashMeta + ", sessionStartTime=" + this.sessionStartTime + ", sessionEndTime=" + this.sessionEndTime + ")";
    }

    public /* synthetic */ UserEventDocument(String str, String str2, String str3, String str4, String str5, List list, String str6, Location location, String str7, Map map, DashMeta dashMeta, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, list, str6, (i & Uuid.SIZE_BITS) != 0 ? null : location, str7, (i & 512) != 0 ? null : map, (i & 1024) != 0 ? null : dashMeta, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : str9);
    }
}
