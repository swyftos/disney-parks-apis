package com.disney.wdpro.hansel;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"isProviderInstalled", StringUtils.EMPTY, "context", "Landroid/content/Context;", "hansel_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "GretelContentProviderChecker")
@SourceDebugExtension({"SMAP\nGretelContentProviderChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GretelContentProviderChecker.kt\ncom/disney/wdpro/hansel/GretelContentProviderChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,37:1\n774#2:38\n865#2,2:39\n1869#2:41\n1870#2:44\n13805#3,2:42\n*S KotlinDebug\n*F\n+ 1 GretelContentProviderChecker.kt\ncom/disney/wdpro/hansel/GretelContentProviderChecker\n*L\n23#1:38\n23#1:39,2\n26#1:41\n26#1:44\n27#1:42,2\n*E\n"})
public final class GretelContentProviderChecker {
    public static final boolean isProviderInstalled(@NotNull Context context) {
        ProviderInfo[] providerInfoArr;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.gretel_uri_authority);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() == 0) {
            return false;
        }
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(8);
            Intrinsics.checkNotNullExpressionValue(installedPackages, "getInstalledPackages(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : installedPackages) {
                String str = ((PackageInfo) obj).packageName;
                Intrinsics.checkNotNullExpressionValue(str, "packageName");
                if (StringsKt.contains(str, "gretel", true)) {
                    arrayList.add(obj);
                }
            }
            boolean z = false;
            for (PackageInfo packageInfo : CollectionsKt.toList(arrayList)) {
                try {
                    if (packageInfo != null && (providerInfoArr = packageInfo.providers) != null) {
                        for (ProviderInfo providerInfo : providerInfoArr) {
                            String str2 = providerInfo.authority;
                            Intrinsics.checkNotNullExpressionValue(str2, "authority");
                            if (StringsKt.contains(string, str2, true)) {
                                z = true;
                            }
                        }
                    }
                } catch (Exception unused) {
                    return z;
                }
            }
            return z;
        } catch (Exception unused2) {
            return false;
        }
    }
}
