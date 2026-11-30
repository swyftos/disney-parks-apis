package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.views.CallToAction;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\f\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\u0007H\u0016R\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "Lcom/disney/wdpro/support/views/CallToAction;", "entry", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "txt", "", "icon", "isSelectable", "", "accessibilityHint", "analyticsText", "", "animationAsset", "animationDelay", "", "<init>", "(Ljavax/inject/Provider;IIZILjava/lang/String;Ljava/lang/String;J)V", "getTxt", "()I", "getIcon", "setIcon", "(I)V", "()Z", "getAccessibilityHint", "getAnalyticsText", "()Ljava/lang/String;", "getAnimationAsset", "getAnimationDelay", "()J", "getNavigationEntry", "textResource", "iconResource", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BottomTabBarItem extends CallToAction {
    private final int accessibilityHint;
    private final String analyticsText;
    private final String animationAsset;
    private final long animationDelay;
    private final Provider<NavigationEntry> entry;
    private int icon;
    private final boolean isSelectable;
    private final int txt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry) {
        this(entry, 0, 0, false, 0, null, null, 0L, 254, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i) {
        this(entry, i, 0, false, 0, null, null, 0L, 252, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2) {
        this(entry, i, i2, false, 0, null, null, 0L, 248, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2, boolean z) {
        this(entry, i, i2, z, 0, null, null, 0L, 240, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2, boolean z, int i3) {
        this(entry, i, i2, z, i3, null, null, 0L, 224, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2, boolean z, int i3, String analyticsText) {
        this(entry, i, i2, z, i3, analyticsText, null, 0L, 192, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(analyticsText, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2, boolean z, int i3, String analyticsText, String str) {
        this(entry, i, i2, z, i3, analyticsText, str, 0L, 128, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(analyticsText, "analyticsText");
    }

    public BottomTabBarItem(Provider<NavigationEntry> entry, int i, int i2, boolean z, int i3, String analyticsText, String str, long j) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(analyticsText, "analyticsText");
        this.entry = entry;
        this.txt = i;
        this.icon = i2;
        this.isSelectable = z;
        this.accessibilityHint = i3;
        this.analyticsText = analyticsText;
        this.animationAsset = str;
        this.animationDelay = j;
    }

    public /* synthetic */ BottomTabBarItem(Provider provider, int i, int i2, boolean z, int i3, String str, String str2, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, (i4 & 2) != 0 ? -1 : i, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? true : z, (i4 & 16) != 0 ? -1 : i3, (i4 & 32) != 0 ? "" : str, (i4 & 64) != 0 ? null : str2, (i4 & 128) != 0 ? 0L : j);
    }

    public final int getAccessibilityHint() {
        return this.accessibilityHint;
    }

    public final String getAnalyticsText() {
        return this.analyticsText;
    }

    public final String getAnimationAsset() {
        return this.animationAsset;
    }

    public final long getAnimationDelay() {
        return this.animationDelay;
    }

    public final int getIcon() {
        return this.icon;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry */
    public NavigationEntry getNavigation() {
        NavigationEntry navigationEntry = this.entry.get();
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "get(...)");
        return navigationEntry;
    }

    public final int getTxt() {
        return this.txt;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconResource() {
        return this.icon;
    }

    /* JADX INFO: renamed from: isSelectable, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    public final void setIcon(int i) {
        this.icon = i;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource */
    public int getTxt() {
        return this.txt;
    }
}
