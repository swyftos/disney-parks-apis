package com.disney.wdpro.park.deeplink;

import android.net.Uri;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/deeplink/a0;", "", "", "Lcom/disney/wdpro/commons/deeplink/v;", "interceptors", "<init>", "(Ljava/util/Set;)V", "Landroid/net/Uri;", "uri", "a", "(Landroid/net/Uri;)Landroid/net/Uri;", "Ljava/util/Set;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterceptorHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterceptorHandler.kt\ncom/disney/wdpro/park/deeplink/InterceptorHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1869#2,2:32\n*S KotlinDebug\n*F\n+ 1 InterceptorHandler.kt\ncom/disney/wdpro/park/deeplink/InterceptorHandler\n*L\n23#1:32,2\n*E\n"})
public final class a0 {
    public static final int $stable = 8;

    @NotNull
    private final Set<com.disney.wdpro.commons.deeplink.v> interceptors;

    @Inject
    public a0(@NotNull Set<? extends com.disney.wdpro.commons.deeplink.v> set) {
        Intrinsics.checkNotNullParameter(set, "interceptors");
        this.interceptors = set;
    }

    @NotNull
    public final Uri a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = this.interceptors.iterator();
        while (it.hasNext()) {
            Uri uriA = ((com.disney.wdpro.commons.deeplink.v) it.next()).a(uri);
            if (uriA != null) {
                return uriA;
            }
        }
        return uri;
    }
}
