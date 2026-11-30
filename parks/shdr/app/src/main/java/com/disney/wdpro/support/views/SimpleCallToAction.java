package com.disney.wdpro.support.views;

import androidx.core.app.NotificationCompat;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\f\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/views/SimpleCallToAction;", "Lcom/disney/wdpro/support/views/CallToAction;", "txt", "", NotificationCompat.CATEGORY_NAVIGATION, "Lcom/disney/wdpro/aligator/NavigationEntry;", "analyticsAction", "", "contentDescription", "<init>", "(ILcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/lang/Integer;)V", "getAnalyticsAction", "()Ljava/lang/String;", "Ljava/lang/Integer;", "textResource", "contentDescriptionResource", "getNavigationEntry", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleCallToAction extends CallToAction {
    private final String analyticsAction;
    private final Integer contentDescription;
    private final NavigationEntry navigation;
    private final int txt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleCallToAction(int i, NavigationEntry navigation) {
        this(i, navigation, null, null, 12, null);
        Intrinsics.checkNotNullParameter(navigation, "navigation");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleCallToAction(int i, NavigationEntry navigation, String str) {
        this(i, navigation, str, null, 8, null);
        Intrinsics.checkNotNullParameter(navigation, "navigation");
    }

    public SimpleCallToAction(int i, NavigationEntry navigation, String str, Integer num) {
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        this.txt = i;
        this.navigation = navigation;
        this.analyticsAction = str;
        this.contentDescription = num;
    }

    public /* synthetic */ SimpleCallToAction(int i, NavigationEntry navigationEntry, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, navigationEntry, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num);
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int contentDescriptionResource() {
        Integer num = this.contentDescription;
        return num != null ? num.intValue() : super.contentDescriptionResource();
    }

    public final String getAnalyticsAction() {
        return this.analyticsAction;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry, reason: from getter */
    public NavigationEntry getNavigation() {
        return this.navigation;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource, reason: from getter */
    public int getTxt() {
        return this.txt;
    }
}
