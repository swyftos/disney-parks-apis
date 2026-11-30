package com.lyokone.location;

import androidx.media3.container.NalUnitUtil;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterLocationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JZ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/lyokone/location/NotificationOptions;", "", "channelName", "", "title", "iconName", "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "color", "", "onTapBringToFront", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "getChannelName", "()Ljava/lang/String;", "getTitle", "getIconName", "getSubtitle", "getDescription", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOnTapBringToFront", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/lyokone/location/NotificationOptions;", "equals", "other", "hashCode", "toString", "location_release"}, k = 1, mv = {2, 2, 0}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final /* data */ class NotificationOptions {
    private final String channelName;
    private final Integer color;
    private final String description;
    private final String iconName;
    private final boolean onTapBringToFront;
    private final String subtitle;
    private final String title;

    public NotificationOptions() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public static /* synthetic */ NotificationOptions copy$default(NotificationOptions notificationOptions, String str, String str2, String str3, String str4, String str5, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = notificationOptions.channelName;
        }
        if ((i & 2) != 0) {
            str2 = notificationOptions.title;
        }
        if ((i & 4) != 0) {
            str3 = notificationOptions.iconName;
        }
        if ((i & 8) != 0) {
            str4 = notificationOptions.subtitle;
        }
        if ((i & 16) != 0) {
            str5 = notificationOptions.description;
        }
        if ((i & 32) != 0) {
            num = notificationOptions.color;
        }
        if ((i & 64) != 0) {
            z = notificationOptions.onTapBringToFront;
        }
        Integer num2 = num;
        boolean z2 = z;
        String str6 = str5;
        String str7 = str3;
        return notificationOptions.copy(str, str2, str7, str4, str6, num2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getOnTapBringToFront() {
        return this.onTapBringToFront;
    }

    public final NotificationOptions copy(String channelName, String title, String iconName, String subtitle, String description, Integer color, boolean onTapBringToFront) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        return new NotificationOptions(channelName, title, iconName, subtitle, description, color, onTapBringToFront);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationOptions)) {
            return false;
        }
        NotificationOptions notificationOptions = (NotificationOptions) other;
        return Intrinsics.areEqual(this.channelName, notificationOptions.channelName) && Intrinsics.areEqual(this.title, notificationOptions.title) && Intrinsics.areEqual(this.iconName, notificationOptions.iconName) && Intrinsics.areEqual(this.subtitle, notificationOptions.subtitle) && Intrinsics.areEqual(this.description, notificationOptions.description) && Intrinsics.areEqual(this.color, notificationOptions.color) && this.onTapBringToFront == notificationOptions.onTapBringToFront;
    }

    public int hashCode() {
        int iHashCode = ((((this.channelName.hashCode() * 31) + this.title.hashCode()) * 31) + this.iconName.hashCode()) * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.color;
        return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.onTapBringToFront);
    }

    public String toString() {
        return "NotificationOptions(channelName=" + this.channelName + ", title=" + this.title + ", iconName=" + this.iconName + ", subtitle=" + this.subtitle + ", description=" + this.description + ", color=" + this.color + ", onTapBringToFront=" + this.onTapBringToFront + ")";
    }

    public NotificationOptions(String str, String str2, String str3, String str4, String str5, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(str, "channelName");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "iconName");
        this.channelName = str;
        this.title = str2;
        this.iconName = str3;
        this.subtitle = str4;
        this.description = str5;
        this.color = num;
        this.onTapBringToFront = z;
    }

    public /* synthetic */ NotificationOptions(String str, String str2, String str3, String str4, String str5, Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FlutterLocationServiceKt.kDefaultChannelName : str, (i & 2) != 0 ? FlutterLocationServiceKt.kDefaultNotificationTitle : str2, (i & 4) != 0 ? FlutterLocationServiceKt.kDefaultNotificationIconName : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num, (i & 64) != 0 ? false : z);
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final boolean getOnTapBringToFront() {
        return this.onTapBringToFront;
    }
}
