package com.disney.wdpro.support.views;

import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleCallToAction.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\b\u0010\r\u001a\u00020\u0003H\u0016J\f\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/views/SimpleCallToAction;", "Lcom/disney/wdpro/support/views/CallToAction;", "txt", "", "navigation", "Lcom/disney/wdpro/aligator/NavigationEntry;", "analyticsAction", "", "contentDescription", "(ILcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/lang/Integer;)V", "getAnalyticsAction", "()Ljava/lang/String;", "Ljava/lang/Integer;", "contentDescriptionResource", "getNavigationEntry", "textResource", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SimpleCallToAction extends CallToAction {
    private final String analyticsAction;
    private final Integer contentDescription;
    private final NavigationEntry<?> navigation;
    private final int txt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleCallToAction(int i, NavigationEntry<?> navigationEntry) {
        this(i, navigationEntry, null, null, 12, null);
        Intrinsics.checkNotNullParameter(navigationEntry, "navigation");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleCallToAction(int i, NavigationEntry<?> navigationEntry, String str) {
        this(i, navigationEntry, str, null, 8, null);
        Intrinsics.checkNotNullParameter(navigationEntry, "navigation");
    }

    public /* synthetic */ SimpleCallToAction(int i, NavigationEntry navigationEntry, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, navigationEntry, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num);
    }

    public final String getAnalyticsAction() {
        return this.analyticsAction;
    }

    public SimpleCallToAction(int i, NavigationEntry<?> navigationEntry, String str, Integer num) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigation");
        this.txt = i;
        this.navigation = navigationEntry;
        this.analyticsAction = str;
        this.contentDescription = num;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource, reason: from getter */
    public int getTxt() {
        return this.txt;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int contentDescriptionResource() {
        Integer num = this.contentDescription;
        return num != null ? num.intValue() : super.contentDescriptionResource();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public NavigationEntry<?> getNavigationEntry() {
        return this.navigation;
    }
}
