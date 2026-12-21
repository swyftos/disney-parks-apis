package com.disney.wdpro.support.bottombar;

import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.views.CallToAction;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomTabBarItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007R\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b%\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "Lcom/disney/wdpro/support/views/CallToAction;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "", "textResource", "()I", "Ljavax/inject/Provider;", "", "entry", "Ljavax/inject/Provider;", "txt", "I", "getTxt", InAppMessageBase.ICON, "getIcon", "setIcon", "(I)V", "", "isSelectable", "Z", "()Z", "accessibilityHint", "getAccessibilityHint", "", "analyticsText", "Ljava/lang/String;", "getAnalyticsText", "()Ljava/lang/String;", "animationAsset", "getAnimationAsset", "", "animationDelay", "J", "getAnimationDelay", "()J", "isTabVisible", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BottomTabBarItem extends CallToAction {
    private final int accessibilityHint;
    private final String analyticsText;
    private final String animationAsset;
    private final long animationDelay;
    private final Provider<NavigationEntry<? extends Object>> entry;
    private int icon;
    private final boolean isSelectable;
    private final boolean isTabVisible;
    private final int txt;

    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: isSelectable, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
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

    /* JADX INFO: renamed from: isTabVisible, reason: from getter */
    public final boolean getIsTabVisible() {
        return this.isTabVisible;
    }

    public NavigationEntry<?> getNavigationEntry() {
        NavigationEntry<? extends Object> navigationEntry = this.entry.get();
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "entry.get()");
        return navigationEntry;
    }

    /* JADX INFO: renamed from: textResource, reason: from getter */
    public int getTxt() {
        return this.txt;
    }
}
