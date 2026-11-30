package com.disney.wdpro.park.deeplink;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/deeplink/d0;", "Lcom/disney/wdpro/commons/deeplink/v;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "b", "(Landroid/net/Uri;)Ljava/util/Map;", "a", "(Landroid/net/Uri;)Landroid/net/Uri;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionsDeepLinkInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsDeepLinkInterceptor.kt\ncom/disney/wdpro/park/deeplink/PermissionsDeepLinkInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,59:1\n774#2:60\n865#2,2:61\n1869#2:63\n1870#2:65\n1#3:64\n216#4,2:66\n*S KotlinDebug\n*F\n+ 1 PermissionsDeepLinkInterceptor.kt\ncom/disney/wdpro/park/deeplink/PermissionsDeepLinkInterceptor\n*L\n24#1:60\n24#1:61,2\n24#1:63\n24#1:65\n40#1:66,2\n*E\n"})
public final class d0 implements com.disney.wdpro.commons.deeplink.v {
    public static final int $stable = 0;

    private final Map<String, String> b(Uri uri) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!Intrinsics.areEqual((String) obj, "permissions")) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                Intrinsics.checkNotNull(str);
                linkedHashMap.put(str, queryParameter);
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public Uri a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("permissions");
        if (queryParameter == null) {
            return null;
        }
        Map<String, String> mapB = b(uri);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (Map.Entry<String, String> entry : mapB.entrySet()) {
            builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = builderClearQuery.build();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("//%s?feature=%s", Arrays.copyOf(new Object[]{"permissions", queryParameter}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Uri.parse(str).buildUpon().appendQueryParameter("success", uriBuild.toString()).build();
    }
}
