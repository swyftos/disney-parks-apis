package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.android.mdx.activities.myplans.DetailActivity;
import com.disney.wdpro.android.mdx.fragments.my_plans.add_to_my_plans.SelectDateAndTimeActivity;
import com.disney.wdpro.android.mdx.morescreen.landing.ResortReservationLandingActivity;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.activities.FlexibleListActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.reservations_linking_ui.activity.LinkDineReservationActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bBG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/c2;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/android/mdx/application/di/c5;", "mdxConfig", "Lim0/a;", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lcom/disney/wdpro/park/finder/b;", "finderConfiguration", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/android/mdx/application/di/c5;Lim0/a;Lcom/disney/wdpro/facilityui/manager/m;Lcom/disney/wdpro/park/finder/b;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "Lim0/a;", "Lcom/disney/wdpro/facilityui/manager/m;", "Lcom/disney/wdpro/park/finder/b;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "a", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDeepLinkModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkModule.kt\ncom/disney/wdpro/android/mdx/application/di/DLRDefaultDeeplinkProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class c2 extends com.disney.wdpro.commons.deeplink.b {

    @NotNull
    private static final String FACILITY_ID_KEY = "facilityId";

    @NotNull
    private static final String TARGET_TYPE_KEY = "targetScreenType";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final im0.a<oo.m> facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final com.disney.wdpro.park.finder.b finderConfiguration;

    @NotNull
    private final c5 mdxConfig;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public c2(@NotNull Context context, @NotNull c5 c5Var, @NotNull im0.a<oo.m> aVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar, @NotNull com.disney.wdpro.park.finder.b bVar, @NotNull com.disney.wdpro.commons.n nVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(c5Var, "mdxConfig");
        Intrinsics.checkNotNullParameter(aVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(bVar, "finderConfiguration");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.context = context;
        this.mdxConfig = c5Var;
        this.facilityRepository = aVar;
        this.facilityTypeContainer = mVar;
        this.finderConfiguration = bVar;
        this.parkAppConfiguration = nVar;
        this.authenticationManager = authenticationManager;
        String link = com.disney.wdpro.commons.deeplink.r.MY_PLANS.getLink();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MyPlansLandingActivity.Companion.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        register(link, intentNavigationEntryM);
        register(com.disney.wdpro.commons.deeplink.a0.NOTE_DETAILS.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.w1
            public final Object invoke(Object obj) {
                return c2.h(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.p.LIST.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.x1
            public final Object invoke(Object obj) {
                return c2.i(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.r.ADD_PLAN.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.y1
            public final Object invoke(Object obj) {
                return c2.j(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.r.NBE.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.z1
            public final Object invoke(Object obj) {
                return c2.k(this.a, (Uri) obj);
            }
        });
        String link2 = com.disney.wdpro.commons.deeplink.h0.ROOT_MEMORY_MAKER.getLink();
        IntentNavigationEntry.b bVar2 = new IntentNavigationEntry.b(com.disney.wdpro.android.mdx.photopass.f.e(context, c5Var));
        com.disney.wdpro.aligator.d dVar = com.disney.wdpro.aligator.d.STACK;
        IntentNavigationEntry intentNavigationEntryM2 = bVar2.w(dVar).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        register(link2, intentNavigationEntryM2);
        String link3 = com.disney.wdpro.commons.deeplink.h0.MEMORY_MAKER.getLink();
        IntentNavigationEntry intentNavigationEntryM3 = new IntentNavigationEntry.b(com.disney.wdpro.android.mdx.photopass.f.e(context, c5Var)).w(dVar).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM3, "build(...)");
        register(link3, intentNavigationEntryM3);
        register(com.disney.wdpro.commons.deeplink.k0.RESORT_DETAILS.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.a2
            public final Object invoke(Object obj) {
                return c2.l(this.a, (Uri) obj);
            }
        });
        String link4 = com.disney.wdpro.commons.deeplink.l.LINK.getLink();
        IntentNavigationEntry intentNavigationEntryM4 = new IntentNavigationEntry.b(LinkDineReservationActivity.j1(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM4, "build(...)");
        register(link4, intentNavigationEntryM4);
        String link5 = com.disney.wdpro.commons.deeplink.l.MAP_VIEW.getLink();
        MobileOrderHomeActivity.Companion companion = MobileOrderHomeActivity.Companion;
        IntentNavigationEntry intentNavigationEntryM5 = new IntentNavigationEntry.b(companion.createMapViewIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM5, "build(...)");
        register(link5, intentNavigationEntryM5);
        register(com.disney.wdpro.commons.deeplink.l.RESTAURANT_LIST.getLink(), MobileOrderHomeActivity.Companion.createIntentNavigation$default(companion, context, false, false, 6, (Object) null));
        String link6 = com.disney.wdpro.commons.deeplink.j.DEVICE_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM6 = new IntentNavigationEntry.b(new Intent("android.settings.SETTINGS")).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM6, "build(...)");
        register(link6, intentNavigationEntryM6);
        String link7 = com.disney.wdpro.commons.deeplink.j.APP_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM7 = new IntentNavigationEntry.b(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addCategory("android.intent.category.DEFAULT").setData(Uri.parse("package:" + context.getPackageName()))).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM7, "build(...)");
        register(link7, intentNavigationEntryM7);
        String link8 = com.disney.wdpro.commons.deeplink.j.LOCATION_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM8 = new IntentNavigationEntry.b(new Intent("android.settings.LOCATION_SOURCE_SETTINGS")).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM8, "build(...)");
        register(link8, intentNavigationEntryM8);
        String link9 = com.disney.wdpro.commons.deeplink.j.NOTIFICATION_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM9 = new IntentNavigationEntry.b(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName())).q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM9, "build(...)");
        register(link9, intentNavigationEntryM9);
        String link10 = com.disney.wdpro.commons.deeplink.o.MY_RESERVATION.getLink();
        IntentNavigationEntry intentNavigationEntryM10 = new IntentNavigationEntry.b(ResortReservationLandingActivity.Companion.a(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM10, "build(...)");
        register(link10, intentNavigationEntryM10);
        register(com.disney.wdpro.commons.deeplink.r.DIRECTIONS.getLink(), new Function1() { // from class: com.disney.wdpro.android.mdx.application.di.b2
            public final Object invoke(Object obj) {
                return c2.m(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry h(c2 c2Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("planId");
        if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
            queryParameter = null;
        }
        if (queryParameter != null) {
            return new IntentNavigationEntry.b(DetailActivity.i1(c2Var.context, queryParameter)).withLoginCheck().q().m();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("NOTE_DETAILS missing planId. uri=");
        sb.append(uri);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry i(c2 c2Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return new IntentNavigationEntry.b(FlexibleListActivity.Companion.a(c2Var.context, com.disney.wdpro.park.viewmodels.c.class)).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry j(c2 c2Var, Uri uri) {
        Facility facilityFindWithId;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null || (facilityFindWithId = ((oo.m) c2Var.facilityRepository.get()).findWithId(queryParameter)) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(SelectDateAndTimeActivity.Companion.a(c2Var.context, new gp.v(facilityFindWithId, facilityFindWithId.getFacets(), c2Var.facilityTypeContainer.d(facilityFindWithId)), false)).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry k(c2 c2Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(MethodChannelParams.ID);
        if (queryParameter != null) {
            return new IntentNavigationEntry.b(DetailActivity.createIntent(c2Var.context, queryParameter)).withLoginCheck().m();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry l(c2 c2Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(ResortReservationDetailsActivity.Companion.createIntentForReservation(c2Var.context, uri, am.d.c(am.d.d(c2Var.context, false)))).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry m(c2 c2Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("facilityId");
        String queryParameter2 = uri.getQueryParameter("presentationStyle");
        if (queryParameter == null) {
            return null;
        }
        IntentNavigationEntry intentNavigationEntryA = new com.disney.wdpro.wayfindingui.ui.ctas.b().a(queryParameter, c2Var.context, new gp.q.a().h(), Intrinsics.areEqual(queryParameter2, "STACK"));
        Intrinsics.checkNotNull(intentNavigationEntryA, "null cannot be cast to non-null type com.disney.wdpro.aligator.IntentNavigationEntry");
        return intentNavigationEntryA;
    }
}
