package xv;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.commerce.hkdlcommercelib.HKDLCommerceSDK;
import com.disney.hkdlar.HKDLARConfiguration;
import com.disney.hkdlar.activities.HKDLARUnityActivity;
import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FlexibleListActivity;
import com.disney.wdpro.hkdl.braze.BrazeContentCardActivity;
import com.disney.wdpro.hkdl.cta.CallDialogActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.FinderActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lxv/c7;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/hkdlar/HKDLARConfiguration;", "arConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlar/HKDLARConfiguration;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeepLinkModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkModule.kt\ncom/disney/wdpro/hkdl/di/HkdlDefaultDeepLinkProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n1586#2:196\n1661#2,3:197\n1205#2,2:200\n1282#2,4:202\n1586#2:206\n1661#2,3:207\n1205#2,2:210\n1282#2,4:212\n1586#2:216\n1661#2,3:217\n1205#2,2:220\n1282#2,4:222\n1586#2:226\n1661#2,3:227\n1205#2,2:230\n1282#2,4:232\n1915#2,2:236\n*S KotlinDebug\n*F\n+ 1 DeepLinkModule.kt\ncom/disney/wdpro/hkdl/di/HkdlDefaultDeepLinkProvider\n*L\n115#1:196\n115#1:197,3\n115#1:200,2\n115#1:202,4\n132#1:206\n132#1:207,3\n132#1:210,2\n132#1:212,4\n140#1:216\n140#1:217,3\n140#1:220,2\n140#1:222,4\n148#1:226\n148#1:227,3\n148#1:230,2\n148#1:232,4\n172#1:236,2\n*E\n"})
public final class c7 extends com.disney.wdpro.commons.deeplink.b {
    private final AuthenticationManager authenticationManager;
    private final Context context;

    @Inject
    public c7(Context context, HKDLARConfiguration hKDLARConfiguration, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hKDLARConfiguration, "arConfiguration");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.context = context;
        this.authenticationManager = authenticationManager;
        String link = com.disney.wdpro.commons.deeplink.v.MORE_SCREEN.getLink();
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(FinderActivity.createIntent(context).putExtra("MORE_FRAGMENT", 4)).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        register(link, intentNavigationEntryM);
        String link2 = com.disney.wdpro.commons.deeplink.h.DASHBOARD.getLink();
        IntentNavigationEntry intentNavigationEntryM2 = new IntentNavigationEntry.b(FinderActivity.createIntent(context).putExtra("DASHBOARD_FRAGMENT", 0)).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        register(link2, intentNavigationEntryM2);
        register(com.disney.wdpro.commons.deeplink.l.RESERVE.getLink(), new Function1() { // from class: xv.u6
            public final Object invoke(Object obj) {
                return c7.j(this.a, (Uri) obj);
            }
        });
        String link3 = com.disney.wdpro.commons.deeplink.j.DEVICE_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM3 = new IntentNavigationEntry.b(new Intent("android.settings.SETTINGS")).p().build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM3, "build(...)");
        register(link3, intentNavigationEntryM3);
        String link4 = com.disney.wdpro.commons.deeplink.j.APP_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM4 = new IntentNavigationEntry.b(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addCategory("android.intent.category.DEFAULT").setData(Uri.parse("package:" + context.getPackageName()))).p().build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM4, "build(...)");
        register(link4, intentNavigationEntryM4);
        String link5 = com.disney.wdpro.commons.deeplink.j.LOCATION_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM5 = new IntentNavigationEntry.b(new Intent("android.settings.LOCATION_SOURCE_SETTINGS")).p().build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM5, "build(...)");
        register(link5, intentNavigationEntryM5);
        register("hkdlar", new Function1() { // from class: xv.v6
            public final Object invoke(Object obj) {
                return c7.k(this.a, (Uri) obj);
            }
        });
        String link6 = com.disney.wdpro.commons.deeplink.j.NOTIFICATION_SETTINGS.getLink();
        IntentNavigationEntry intentNavigationEntryM6 = new IntentNavigationEntry.b(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName())).p().build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM6, "build(...)");
        register(link6, intentNavigationEntryM6);
        register("reservation", new Function1() { // from class: xv.w6
            public final Object invoke(Object obj) {
                return c7.l(this.a, (Uri) obj);
            }
        });
        register("commerce", new Function1() { // from class: xv.x6
            public final Object invoke(Object obj) {
                return c7.m(this.a, (Uri) obj);
            }
        });
        register("fulfillment", new Function1() { // from class: xv.y6
            public final Object invoke(Object obj) {
                return c7.n(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.i0.BRAZE_NOTIFICATIONS.getLink(), new Function1() { // from class: xv.z6
            public final Object invoke(Object obj) {
                return c7.o(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.m.LIST.getLink(), new Function1() { // from class: xv.a7
            public final Object invoke(Object obj) {
                return c7.p(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.g.a("magicaccess", "das"), new Function1() { // from class: xv.b7
            public final Object invoke(Object obj) {
                return c7.q(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry j(c7 c7Var, Uri uri) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("uri", uri);
        return new IntentNavigationEntry.b(new Intent(c7Var.context, (Class<?>) CallDialogActivity.class).putExtras(bundle)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry k(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String path = uri.getPath();
        String strValueOf = String.valueOf(path != null ? StringsKt.replace$default(path, "/", "", false, 4, (Object) null) : null);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> set = queryParameterNames;
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            arrayList.add(TuplesKt.to(str, uri.getQueryParameter(str)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), String.valueOf(pair.getSecond()));
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return new IntentNavigationEntry.b(HKDLARUnityActivity.Companion.createIntent(c7Var.context, strValueOf, linkedHashMap)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry l(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String path = uri.getPath();
        String strReplace$default = path != null ? StringsKt.replace$default(path, "/", "", false, 4, (Object) null) : null;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> set = queryParameterNames;
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            arrayList.add(TuplesKt.to(str, uri.getQueryParameter(str)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return new IntentNavigationEntry.b(ReservationHybridWebViewActivity.createIntent(c7Var.context, strReplace$default, linkedHashMap)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry m(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String path = uri.getPath();
        String strReplace$default = path != null ? StringsKt.replace$default(path, "/", "", false, 4, (Object) null) : null;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> set = queryParameterNames;
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            arrayList.add(TuplesKt.to(str, uri.getQueryParameter(str)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return new IntentNavigationEntry.b(HKDLCommerceSDK.Companion.createCommerceIntent(c7Var.context, strReplace$default, linkedHashMap)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry n(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String path = uri.getPath();
        String strReplace$default = path != null ? StringsKt.replace$default(path, "/", "", false, 4, (Object) null) : null;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Set<String> set = queryParameterNames;
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            arrayList.add(TuplesKt.to(str, uri.getQueryParameter(str)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return new IntentNavigationEntry.b(ll.a.a.a(c7Var.context, strReplace$default, linkedHashMap)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry o(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        String queryParameter = uri.getQueryParameter("title");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return new IntentNavigationEntry.b(BrazeContentCardActivity.INSTANCE.a(c7Var.context, queryParameter)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry p(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return new IntentNavigationEntry.b(FlexibleListActivity.INSTANCE.a(c7Var.context, c30.c.class)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry q(c7 c7Var, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri.Builder builderBuildUpon = com.disney.wdpro.commons.deeplink.g0.a(c7Var.context, com.disney.wdpro.commons.deeplink.u.FDS_SELECTION.getLink()).buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                builderBuildUpon.appendQueryParameter(str, queryParameter);
            }
        }
        if (uri.getQueryParameter("completionDeepLink") == null) {
            builderBuildUpon.appendQueryParameter("completionDeepLink", com.disney.wdpro.commons.deeplink.g0.a(c7Var.context, com.disney.wdpro.commons.deeplink.h.DASHBOARD.getLink()).toString());
        }
        return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", builderBuildUpon.build())).build();
    }
}
