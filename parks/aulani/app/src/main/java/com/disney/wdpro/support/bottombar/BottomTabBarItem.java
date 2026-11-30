package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.views.CallToAction;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomTabBarItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\f\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "Lcom/disney/wdpro/support/views/CallToAction;", "entry", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "txt", "", "icon", "isSelectable", "", "accessibilityHint", "analyticsText", "", "animationAsset", "animationDelay", "", "(Ljavax/inject/Provider;IIZILjava/lang/String;Ljava/lang/String;J)V", "getAccessibilityHint", "()I", "getAnalyticsText", "()Ljava/lang/String;", "getAnimationAsset", "getAnimationDelay", "()J", "getIcon", "setIcon", "(I)V", "()Z", "getTxt", "getNavigationEntry", "iconResource", "textResource", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BottomTabBarItem extends CallToAction {
    private final int accessibilityHint;
    private final String analyticsText;
    private final String animationAsset;
    private final long animationDelay;
    private final Provider<NavigationEntry<? extends Object>> entry;
    private int icon;
    private final boolean isSelectable;
    private final int txt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry<? extends Object>> provider, int i, int i2, String str) {
        this(provider, i, i2, false, 0, str, null, 0L, 216, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, int i3, String str) {
        this(provider, i, i2, z, i3, str, null, 0L, PsExtractor.AUDIO_STREAM, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, int i3, String str, String str2) {
        this(provider, i, i2, z, i3, str, str2, 0L, 128, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomTabBarItem(Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, String str) {
        this(provider, i, i2, z, 0, str, null, 0L, 208, null);
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
    }

    public /* synthetic */ BottomTabBarItem(Provider provider, int i, int i2, boolean z, int i3, String str, String str2, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, i, i2, (i4 & 8) != 0 ? true : z, (i4 & 16) != 0 ? -1 : i3, str, (i4 & 64) != 0 ? null : str2, (i4 & 128) != 0 ? 0L : j);
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getTxt() {
        return this.txt;
    }

    /* JADX INFO: renamed from: isSelectable, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    public final void setIcon(int i) {
        this.icon = i;
    }

    public BottomTabBarItem(Provider<NavigationEntry<? extends Object>> provider, int i, int i2, boolean z, int i3, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(provider, "entry");
        Intrinsics.checkNotNullParameter(str, "analyticsText");
        this.entry = provider;
        this.txt = i;
        this.icon = i2;
        this.isSelectable = z;
        this.accessibilityHint = i3;
        this.analyticsText = str;
        this.animationAsset = str2;
        this.animationDelay = j;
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

    @Override // com.disney.wdpro.support.views.CallToAction
    public NavigationEntry<?> getNavigationEntry() {
        Object obj = this.entry.get();
        Intrinsics.checkNotNullExpressionValue(obj, "entry.get()");
        return (NavigationEntry) obj;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int textResource() {
        return this.txt;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconResource() {
        return this.icon;
    }
}
