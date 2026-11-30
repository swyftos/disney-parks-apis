package com.disney.wdpro.support.bottombar;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB1\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/bottombar/GeneralBottomTabBarItem;", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "entry", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "tabItem", "Lcom/disney/wdpro/support/bottombar/GeneralBottomTabBarItem$TabItem;", "iconLoadRequest", "Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "<init>", "(Ljavax/inject/Provider;Lcom/disney/wdpro/support/bottombar/GeneralBottomTabBarItem$TabItem;Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;)V", "getTabItem", "()Lcom/disney/wdpro/support/bottombar/GeneralBottomTabBarItem$TabItem;", "getIconLoadRequest", "()Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "TabItem", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GeneralBottomTabBarItem extends BottomTabBarItem {
    private final Provider<NavigationEntry> entry;
    private final LoadDrawableRequest iconLoadRequest;
    private final TabItem tabItem;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/bottombar/GeneralBottomTabBarItem$TabItem;", "", "txt", "", "icon", "Landroid/graphics/drawable/Drawable;", "<init>", "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;)V", "getTxt", "()Ljava/lang/CharSequence;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TabItem {
        private final Drawable icon;
        private final CharSequence txt;

        /* JADX WARN: Multi-variable type inference failed */
        public TabItem() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public TabItem(CharSequence txt, Drawable drawable) {
            Intrinsics.checkNotNullParameter(txt, "txt");
            this.txt = txt;
            this.icon = drawable;
        }

        public /* synthetic */ TabItem(String str, Drawable drawable, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : drawable);
        }

        public static /* synthetic */ TabItem copy$default(TabItem tabItem, CharSequence charSequence, Drawable drawable, int i, Object obj) {
            if ((i & 1) != 0) {
                charSequence = tabItem.txt;
            }
            if ((i & 2) != 0) {
                drawable = tabItem.icon;
            }
            return tabItem.copy(charSequence, drawable);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CharSequence getTxt() {
            return this.txt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Drawable getIcon() {
            return this.icon;
        }

        public final TabItem copy(CharSequence txt, Drawable icon) {
            Intrinsics.checkNotNullParameter(txt, "txt");
            return new TabItem(txt, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabItem)) {
                return false;
            }
            TabItem tabItem = (TabItem) other;
            return Intrinsics.areEqual(this.txt, tabItem.txt) && Intrinsics.areEqual(this.icon, tabItem.icon);
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final CharSequence getTxt() {
            return this.txt;
        }

        public int hashCode() {
            int iHashCode = this.txt.hashCode() * 31;
            Drawable drawable = this.icon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            CharSequence charSequence = this.txt;
            return "TabItem(txt=" + ((Object) charSequence) + ", icon=" + this.icon + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralBottomTabBarItem(Provider<NavigationEntry> entry, TabItem tabItem, LoadDrawableRequest loadDrawableRequest) {
        super(entry, 0, 0, false, 0, null, null, 0L, 254, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        this.entry = entry;
        this.tabItem = tabItem;
        this.iconLoadRequest = loadDrawableRequest;
    }

    public /* synthetic */ GeneralBottomTabBarItem(Provider provider, TabItem tabItem, LoadDrawableRequest loadDrawableRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, tabItem, (i & 4) != 0 ? null : loadDrawableRequest);
    }

    private final Provider<NavigationEntry> component1() {
        return this.entry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeneralBottomTabBarItem copy$default(GeneralBottomTabBarItem generalBottomTabBarItem, Provider provider, TabItem tabItem, LoadDrawableRequest loadDrawableRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            provider = generalBottomTabBarItem.entry;
        }
        if ((i & 2) != 0) {
            tabItem = generalBottomTabBarItem.tabItem;
        }
        if ((i & 4) != 0) {
            loadDrawableRequest = generalBottomTabBarItem.iconLoadRequest;
        }
        return generalBottomTabBarItem.copy(provider, tabItem, loadDrawableRequest);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TabItem getTabItem() {
        return this.tabItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LoadDrawableRequest getIconLoadRequest() {
        return this.iconLoadRequest;
    }

    public final GeneralBottomTabBarItem copy(Provider<NavigationEntry> entry, TabItem tabItem, LoadDrawableRequest iconLoadRequest) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        return new GeneralBottomTabBarItem(entry, tabItem, iconLoadRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneralBottomTabBarItem)) {
            return false;
        }
        GeneralBottomTabBarItem generalBottomTabBarItem = (GeneralBottomTabBarItem) other;
        return Intrinsics.areEqual(this.entry, generalBottomTabBarItem.entry) && Intrinsics.areEqual(this.tabItem, generalBottomTabBarItem.tabItem) && Intrinsics.areEqual(this.iconLoadRequest, generalBottomTabBarItem.iconLoadRequest);
    }

    public final LoadDrawableRequest getIconLoadRequest() {
        return this.iconLoadRequest;
    }

    public final TabItem getTabItem() {
        return this.tabItem;
    }

    public int hashCode() {
        int iHashCode = ((this.entry.hashCode() * 31) + this.tabItem.hashCode()) * 31;
        LoadDrawableRequest loadDrawableRequest = this.iconLoadRequest;
        return iHashCode + (loadDrawableRequest == null ? 0 : loadDrawableRequest.hashCode());
    }

    public String toString() {
        return "GeneralBottomTabBarItem(entry=" + this.entry + ", tabItem=" + this.tabItem + ", iconLoadRequest=" + this.iconLoadRequest + ")";
    }
}
