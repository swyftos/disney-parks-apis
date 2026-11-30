package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FlexibleListActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dlr/di/b0;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dlr/l;", "dlrNavigationEntriesProvider", "Lhn/a;", "myPlansNavigationEntryProvider", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dlr/l;Lhn/a;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "d", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/dlr/l;", "getDlrNavigationEntriesProvider", "()Lcom/disney/wdpro/dlr/l;", "Lhn/a;", "getMyPlansNavigationEntryProvider", "()Lhn/a;", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 extends com.disney.wdpro.commons.deeplink.b {

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.dlr.l dlrNavigationEntriesProvider;

    @NotNull
    private final hn.a myPlansNavigationEntryProvider;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public b0(@NotNull Context context, @NotNull com.disney.wdpro.dlr.l lVar, @NotNull hn.a aVar, @NotNull com.disney.wdpro.commons.n nVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "dlrNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(aVar, "myPlansNavigationEntryProvider");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.context = context;
        this.dlrNavigationEntriesProvider = lVar;
        this.myPlansNavigationEntryProvider = aVar;
        this.parkAppConfiguration = nVar;
        this.authenticationManager = fVar;
        String link = com.disney.wdpro.commons.deeplink.q.MY_PLANS.getLink();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(aVar.a(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        register(link, intentNavigationEntryM);
        register(com.disney.wdpro.commons.deeplink.o.LIST.getLink(), new Function1() { // from class: com.disney.wdpro.dlr.di.a0
            public final Object invoke(Object obj) {
                return b0.c(this.a, (Uri) obj);
            }
        });
        String link2 = com.disney.wdpro.commons.deeplink.j.DEVICE_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM2 = new IntentNavigationEntry.b(new Intent("android.settings.SETTINGS")).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        register(link2, intentNavigationEntryM2);
        String link3 = com.disney.wdpro.commons.deeplink.j.APP_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM3 = new IntentNavigationEntry.b(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addCategory("android.intent.category.DEFAULT").setData(Uri.parse("package:" + context.getPackageName()))).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM3, "build(...)");
        register(link3, intentNavigationEntryM3);
        String link4 = com.disney.wdpro.commons.deeplink.j.LOCATION_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM4 = new IntentNavigationEntry.b(new Intent("android.settings.LOCATION_SOURCE_SETTINGS")).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM4, "build(...)");
        register(link4, intentNavigationEntryM4);
        register(com.disney.wdpro.commons.deeplink.j.NOTIFICATION_SETTINGS.getLink(), d());
        String link5 = com.disney.wdpro.commons.deeplink.l.MAP_VIEW.getLink();
        MobileOrderHomeActivity.Companion companion = MobileOrderHomeActivity.Companion;
        IntentNavigationEntry intentNavigationEntryM5 = new IntentNavigationEntry.b(companion.createMapViewIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM5, "build(...)");
        register(link5, intentNavigationEntryM5);
        register(com.disney.wdpro.commons.deeplink.l.RESTAURANT_LIST.getLink(), MobileOrderHomeActivity.Companion.createIntentNavigation$default(companion, context, true, false, 4, (Object) null));
        String link6 = com.disney.wdpro.commons.deeplink.f0.BUY_PHOTOS.getLink();
        GalleryActivity.Companion companion2 = GalleryActivity.Companion;
        IntentNavigationEntry intentNavigationEntryM6 = new IntentNavigationEntry.b(lVar.a(null, companion2.createIntent(context, PhotoPassEntries.PURCHASE_FLOW), PhotoPassLinkingHubActivity.Companion.createIntent(context), companion2.createIntent(context), -1)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM6, "build(...)");
        register(link6, intentNavigationEntryM6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry c(b0 b0Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return new IntentNavigationEntry.b(FlexibleListActivity.Companion.a(b0Var.context, com.disney.wdpro.park.viewmodels.c.class)).m();
    }

    private final IntentNavigationEntry d() {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", this.context.getPackageName())).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }
}
