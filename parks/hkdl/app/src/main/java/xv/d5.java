package xv;

import android.content.Context;
import android.net.Uri;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.NavigationEntry;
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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lxv/d5;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "getHkdlProfileConfiguration", "()Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHKDLProfileDeepLinkNavigationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProfileDeepLinkNavigationProvider.kt\ncom/disney/wdpro/hkdl/di/HKDLProfileDeepLinkNavigationProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1586#2:49\n1661#2,3:50\n1205#2,2:53\n1282#2,4:55\n*S KotlinDebug\n*F\n+ 1 HKDLProfileDeepLinkNavigationProvider.kt\ncom/disney/wdpro/hkdl/di/HKDLProfileDeepLinkNavigationProvider\n*L\n24#1:49\n24#1:50,3\n25#1:53,2\n25#1:55,4\n*E\n"})
public final class d5 extends com.disney.wdpro.commons.deeplink.b {
    private final Context context;
    private final HKDLProfileConfiguration hkdlProfileConfiguration;

    @Inject
    public d5(Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hkdlProfileConfiguration");
        this.context = context;
        this.hkdlProfileConfiguration = hKDLProfileConfiguration;
        registerFunction("hkdlprofile", new Function1() { // from class: xv.c5
            public final Object invoke(Object obj) {
                return d5.c(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry c(d5 d5Var, Uri uri) {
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
        return d5Var.hkdlProfileConfiguration.getHkdllProfileServiceProvider().getProfileDeeplinkNavigationEntry(d5Var.context, strReplace$default, linkedHashMap);
    }
}
