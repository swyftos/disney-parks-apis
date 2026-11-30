package com.disney.wdpro.park.model;

import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b \b\u0017\u0018\u00002\u00020\u0001B\u008d\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010/\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R!\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/model/ActionItem;", "", "title", "", "subTitle", "contentDescription", "icon", "", "messages", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "analyticsText", "bookingWindow", "badgingEnabled", "", "actionAnalytics", "", "maxMessageString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;IZLjava/util/Map;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getContentDescription", "getIcon", "()I", "setIcon", "(I)V", "getMessages", "()Ljava/lang/Integer;", "setMessages", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "getAnalyticsText", "getBookingWindow", "setBookingWindow", "getBadgingEnabled", "()Z", "setBadgingEnabled", "(Z)V", "getActionAnalytics", "()Ljava/util/Map;", "getMaxMessageString", "setMaxMessageString", "(Ljava/lang/String;)V", "getAccessibilityText", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ActionItem {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, String> actionAnalytics;

    @NotNull
    private final String analyticsText;
    private boolean badgingEnabled;
    private int bookingWindow;

    @Nullable
    private final String contentDescription;
    private int icon;

    @NotNull
    private String maxMessageString;

    @Nullable
    private Integer messages;

    @Nullable
    private final NavigationEntry<?> navigationEntry;

    @Nullable
    private final String subTitle;

    @NotNull
    private final String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str2) {
        this(str, null, null, 0, null, navigationEntry, str2, 0, false, null, null, 1950, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "analyticsText");
    }

    @NotNull
    public final String getAccessibilityText() {
        String str = this.contentDescription;
        return str == null ? this.title : str;
    }

    @NotNull
    public final Map<String, String> getActionAnalytics() {
        return this.actionAnalytics;
    }

    @NotNull
    public final String getAnalyticsText() {
        return this.analyticsText;
    }

    public final boolean getBadgingEnabled() {
        return this.badgingEnabled;
    }

    public final int getBookingWindow() {
        return this.bookingWindow;
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getMaxMessageString() {
        return this.maxMessageString;
    }

    @Nullable
    public final Integer getMessages() {
        return this.messages;
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        return this.navigationEntry;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setBadgingEnabled(boolean z) {
        this.badgingEnabled = z;
    }

    public final void setBookingWindow(int i) {
        this.bookingWindow = i;
    }

    public final void setIcon(int i) {
        this.icon = i;
    }

    public final void setMaxMessageString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxMessageString = str;
    }

    public final void setMessages(@Nullable Integer num) {
        this.messages = num;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str3) {
        this(str, str2, null, 0, null, navigationEntry, str3, 0, false, null, null, 1948, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str3, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4) {
        this(str, str2, str3, i, null, navigationEntry, str4, 0, false, null, null, 1936, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4) {
        this(str, str2, str3, i, num, navigationEntry, str4, 0, false, null, null, 1920, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4, int i2) {
        this(str, str2, str3, i, num, navigationEntry, str4, i2, false, null, null, 1792, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4, int i2, boolean z) {
        this(str, str2, str3, i, num, navigationEntry, str4, i2, z, null, null, 1536, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4, int i2, boolean z, @NotNull Map<String, String> map) {
        this(str, str2, str3, i, num, navigationEntry, str4, i2, z, map, null, 1024, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
        Intrinsics.checkNotNullParameter(map, "actionAnalytics");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4) {
        this(str, str2, str3, 0, null, navigationEntry, str4, 0, false, null, null, 1944, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    @JvmOverloads
    public ActionItem(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @Nullable Integer num, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str4, int i2, boolean z, @NotNull Map<String, String> map, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
        Intrinsics.checkNotNullParameter(map, "actionAnalytics");
        Intrinsics.checkNotNullParameter(str5, "maxMessageString");
        this.title = str;
        this.subTitle = str2;
        this.contentDescription = str3;
        this.icon = i;
        this.messages = num;
        this.navigationEntry = navigationEntry;
        this.analyticsText = str4;
        this.bookingWindow = i2;
        this.badgingEnabled = z;
        this.actionAnalytics = map;
        this.maxMessageString = str5;
    }

    public /* synthetic */ ActionItem(String str, String str2, String str3, int i, Integer num, NavigationEntry navigationEntry, String str4, int i2, boolean z, Map map, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? 0 : num, navigationEntry, str4, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? MapsKt.emptyMap() : map, (i3 & 1024) != 0 ? "" : str5);
    }
}
