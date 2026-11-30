package com.disney.wdpro.park.analytics;

import android.location.Location;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.MobileCore;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 (2\u00020\u0001:\u0001\u001dB7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0016J+\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/analytics/q;", "Lcom/disney/wdpro/analytics/l;", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lcom/disney/wdpro/park/analytics/l;", "feedbackConfig", "Lcom/disney/wdpro/park/tutorial/a;", "apptentiveSignInHandler", "Lsk0/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "<init>", "(Lcom/disney/wdpro/park/analytics/n;Lcom/disney/wdpro/park/analytics/l;Lcom/disney/wdpro/park/tutorial/a;Lsk0/a;Lcom/disney/wdpro/commons/monitor/l;)V", "", "trackAction", "", "", "context", "", "e", "(Ljava/lang/String;Ljava/util/Map;)V", "", "g", "()Z", "d", "()V", "actionName", "a", "stateName", "b", "Lcom/disney/wdpro/park/analytics/n;", "Lcom/disney/wdpro/park/analytics/l;", "Lcom/disney/wdpro/park/tutorial/a;", "Lsk0/a;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/maps/r;", "mMapConfiguration", "Lcom/disney/wdpro/facilityui/maps/r;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkAppsAnalyticsListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkAppsAnalyticsListener.kt\ncom/disney/wdpro/park/analytics/ParkAppsAnalyticsListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1869#3,2:108\n*S KotlinDebug\n*F\n+ 1 ParkAppsAnalyticsListener.kt\ncom/disney/wdpro/park/analytics/ParkAppsAnalyticsListener\n*L\n86#1:108,2\n*E\n"})
public class q implements com.disney.wdpro.analytics.l {

    @NotNull
    private static final String ADOBE_VISITOR_KEY = "ADBVisitorID";

    @NotNull
    private static final String MAGIC_ACCESS_ID_KEY = "magicAccessId";

    @NotNull
    private static final String MY_PURCHASES = "MyPurchases";

    @NotNull
    private static final String RESTAURANT_NAME = "restaurantName";

    @NotNull
    private static final String SWID_KEY = "swid";

    @NotNull
    private final com.disney.wdpro.park.tutorial.a apptentiveSignInHandler;

    @NotNull
    private final sk0.a<com.disney.wdpro.httpclient.authentication.f> authenticationManager;

    @NotNull
    private final l feedbackConfig;

    @NotNull
    private final n feedbackHandler;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    private com.disney.wdpro.facilityui.maps.r mMapConfiguration;
    public static final int $stable = 8;

    @Inject
    public q(@NotNull n nVar, @NotNull l lVar, @NotNull com.disney.wdpro.park.tutorial.a aVar, @NotNull sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar2, @NotNull com.disney.wdpro.commons.monitor.l lVar2) {
        Intrinsics.checkNotNullParameter(nVar, "feedbackHandler");
        Intrinsics.checkNotNullParameter(lVar, "feedbackConfig");
        Intrinsics.checkNotNullParameter(aVar, "apptentiveSignInHandler");
        Intrinsics.checkNotNullParameter(aVar2, "authenticationManager");
        Intrinsics.checkNotNullParameter(lVar2, "locationMonitor");
        this.feedbackHandler = nVar;
        this.feedbackConfig = lVar;
        this.apptentiveSignInHandler = aVar;
        this.authenticationManager = aVar2;
        this.locationMonitor = lVar2;
    }

    private final void d() {
        com.disney.wdpro.facilityui.b bVarG = MobileCore.g();
        Intrinsics.checkNotNull(bVarG, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        com.disney.wdpro.facilityui.maps.r rVarC = bVarG.m().c();
        Intrinsics.checkNotNullExpressionValue(rVarC, "getMapConfiguration(...)");
        this.mMapConfiguration = rVarC;
    }

    private final void e(final String trackAction, final Map<String, ? extends Object> context) {
        if (!this.apptentiveSignInHandler.c() || ((com.disney.wdpro.httpclient.authentication.f) this.authenticationManager.get()).isUserAuthenticated()) {
            final List<String> listA = this.feedbackConfig.a(trackAction, context);
            if (listA.isEmpty()) {
                return;
            }
            com.adobe.marketing.mobile.edge.identity.d.b(new AdobeCallback() { // from class: com.disney.wdpro.park.analytics.p
                public final void b(Object obj) {
                    q.f(this.a, context, trackAction, listA, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(q qVar, Map map, String str, List list, String str2) {
        Object obj;
        Object obj2;
        if (((com.disney.wdpro.httpclient.authentication.f) qVar.authenticationManager.get()).isUserAuthenticated()) {
            String userSwid = ((com.disney.wdpro.httpclient.authentication.f) qVar.authenticationManager.get()).getUserSwid();
            if (userSwid != null) {
                qVar.feedbackHandler.d("swid", userSwid);
            }
            String strD = qVar.apptentiveSignInHandler.d();
            if (strD != null) {
                qVar.feedbackHandler.d(MAGIC_ACCESS_ID_KEY, strD);
            }
        } else {
            qVar.feedbackHandler.b("swid");
            qVar.feedbackHandler.b(MAGIC_ACCESS_ID_KEY);
        }
        n nVar = qVar.feedbackHandler;
        Intrinsics.checkNotNull(str2);
        nVar.d(ADOBE_VISITOR_KEY, str2);
        if (qVar.apptentiveSignInHandler.a()) {
            qVar.d();
            qVar.feedbackHandler.d(a.GUEST_LOCATION, qVar.g() ? a.IN_PARK : a.OFF_PARK);
        }
        if (qVar.apptentiveSignInHandler.e() && Intrinsics.areEqual(map.get("link.category"), MY_PURCHASES) && (obj2 = map.get(a.ONE_SOURCE_ID)) != null) {
            qVar.feedbackHandler.d(a.ONE_SOURCE_ID, obj2.toString());
        }
        if (qVar.apptentiveSignInHandler.b() && StringsKt.contains$default(str, a.ORDER_CONFIRMATION, false, 2, (Object) null) && (obj = map.get(a.PAGE_DETAILNAME)) != null) {
            qVar.feedbackHandler.d(RESTAURANT_NAME, obj.toString());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qVar.feedbackHandler.c((String) it.next(), map);
        }
    }

    private final boolean g() {
        Location locationC = this.locationMonitor.c(true);
        if (locationC == null) {
            return false;
        }
        com.disney.wdpro.commons.k kVar = this.mMapConfiguration;
        if (kVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMapConfiguration");
            kVar = null;
        }
        return com.disney.wdpro.commons.utils.t.c(kVar.getDestinationPropertyBounds(), locationC);
    }

    public void a(@NotNull String actionName, @NotNull Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(context, "context");
        e(actionName, context);
    }

    public void b(@NotNull String stateName, @NotNull Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(context, "context");
        e(stateName, context);
    }
}
