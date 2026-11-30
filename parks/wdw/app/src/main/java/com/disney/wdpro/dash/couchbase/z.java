package com.disney.wdpro.dash.couchbase;

import android.net.Uri;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroid/net/Uri$Builder;", "Landroid/net/Uri;", "uri", "a", "(Landroid/net/Uri$Builder;Landroid/net/Uri;)Landroid/net/Uri$Builder;", "", "uriString", "", "c", "(Ljava/lang/String;)Z", "param", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUriUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriUtil.kt\ncom/disney/wdpro/park/util/UriUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,42:1\n1869#2,2:43\n29#3:45\n*S KotlinDebug\n*F\n+ 1 UriUtil.kt\ncom/disney/wdpro/park/util/UriUtilKt\n*L\n13#1:43,2\n40#1:45\n*E\n"})
public final class z {
    @NotNull
    public static final Uri.Builder a(@NotNull Uri.Builder builder, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            builder.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        return builder;
    }

    @Nullable
    public static final String b(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "param");
        return Uri.parse(str).getQueryParameter(str2);
    }

    public static final boolean c(@Nullable String str) {
        try {
            return Uri.parse(str).isHierarchical();
        } catch (Exception unused) {
            return false;
        }
    }
}
