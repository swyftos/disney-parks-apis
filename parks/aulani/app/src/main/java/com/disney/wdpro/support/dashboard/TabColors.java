package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabColors.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TabColors;", "", "backgroundColorActive", "", "backgroundColorInactive", "tabBarColorActive", "tabBarColorInactive", "textColorActive", "textColorInactive", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundColorActive", "()Ljava/lang/String;", "getBackgroundColorInactive", "getTabBarColorActive", "getTabBarColorInactive", "getTextColorActive", "getTextColorInactive", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TabColors {
    private final String backgroundColorActive;
    private final String backgroundColorInactive;
    private final String tabBarColorActive;
    private final String tabBarColorInactive;
    private final String textColorActive;
    private final String textColorInactive;

    public TabColors() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ TabColors copy$default(TabColors tabColors, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tabColors.backgroundColorActive;
        }
        if ((i & 2) != 0) {
            str2 = tabColors.backgroundColorInactive;
        }
        if ((i & 4) != 0) {
            str3 = tabColors.tabBarColorActive;
        }
        if ((i & 8) != 0) {
            str4 = tabColors.tabBarColorInactive;
        }
        if ((i & 16) != 0) {
            str5 = tabColors.textColorActive;
        }
        if ((i & 32) != 0) {
            str6 = tabColors.textColorInactive;
        }
        String str7 = str5;
        String str8 = str6;
        return tabColors.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColorActive() {
        return this.backgroundColorActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColorInactive() {
        return this.backgroundColorInactive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabBarColorActive() {
        return this.tabBarColorActive;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTabBarColorInactive() {
        return this.tabBarColorInactive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColorActive() {
        return this.textColorActive;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextColorInactive() {
        return this.textColorInactive;
    }

    public final TabColors copy(String backgroundColorActive, String backgroundColorInactive, String tabBarColorActive, String tabBarColorInactive, String textColorActive, String textColorInactive) {
        return new TabColors(backgroundColorActive, backgroundColorInactive, tabBarColorActive, tabBarColorInactive, textColorActive, textColorInactive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabColors)) {
            return false;
        }
        TabColors tabColors = (TabColors) other;
        return Intrinsics.areEqual(this.backgroundColorActive, tabColors.backgroundColorActive) && Intrinsics.areEqual(this.backgroundColorInactive, tabColors.backgroundColorInactive) && Intrinsics.areEqual(this.tabBarColorActive, tabColors.tabBarColorActive) && Intrinsics.areEqual(this.tabBarColorInactive, tabColors.tabBarColorInactive) && Intrinsics.areEqual(this.textColorActive, tabColors.textColorActive) && Intrinsics.areEqual(this.textColorInactive, tabColors.textColorInactive);
    }

    public int hashCode() {
        String str = this.backgroundColorActive;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColorInactive;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tabBarColorActive;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tabBarColorInactive;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColorActive;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.textColorInactive;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TabColors(backgroundColorActive=" + this.backgroundColorActive + ", backgroundColorInactive=" + this.backgroundColorInactive + ", tabBarColorActive=" + this.tabBarColorActive + ", tabBarColorInactive=" + this.tabBarColorInactive + ", textColorActive=" + this.textColorActive + ", textColorInactive=" + this.textColorInactive + ')';
    }

    public TabColors(String str, String str2, String str3, String str4, String str5, String str6) {
        this.backgroundColorActive = str;
        this.backgroundColorInactive = str2;
        this.tabBarColorActive = str3;
        this.tabBarColorInactive = str4;
        this.textColorActive = str5;
        this.textColorInactive = str6;
    }

    public /* synthetic */ TabColors(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getBackgroundColorActive() {
        return this.backgroundColorActive;
    }

    public final String getBackgroundColorInactive() {
        return this.backgroundColorInactive;
    }

    public final String getTabBarColorActive() {
        return this.tabBarColorActive;
    }

    public final String getTabBarColorInactive() {
        return this.tabBarColorInactive;
    }

    public final String getTextColorActive() {
        return this.textColorActive;
    }

    public final String getTextColorInactive() {
        return this.textColorInactive;
    }
}
