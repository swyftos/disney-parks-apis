package com.disney.hkdluilib.view;

import ab.d0;
import ab.s;
import android.content.Context;
import com.disney.hkdluilib.view.AsyncImageExKt;
import fb.a;
import fb.b;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.g0;
import rb.c;
import rb.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/content/Context;", "", "url", "Lrb/f$a;", "getImageRequestFromCache", "(Landroid/content/Context;Ljava/lang/String;)Lrb/f$a;", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImageEx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImageEx.kt\ncom/disney/hkdluilib/view/AsyncImageExKt\n+ 2 singletonImageLoaders.android.kt\ncoil3/SingletonImageLoaders_androidKt\n*L\n1#1,35:1\n17#2:36\n*S KotlinDebug\n*F\n+ 1 AsyncImageEx.kt\ncom/disney/hkdluilib/view/AsyncImageExKt\n*L\n13#1:36\n*E\n"})
public final class AsyncImageExKt {
    public static final f.a getImageRequestFromCache(final Context context, String str) {
        a.c cVarB;
        g0 data;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        s.a aVarJ = d0.a(context).c().j(new Function0() { // from class: yl.a
            public final Object invoke() {
                return AsyncImageExKt.getImageRequestFromCache$lambda$0(context);
            }
        });
        c cVar = c.ENABLED;
        a aVarA = aVarJ.k(cVar).m(cVar).d().a();
        return new f.a(context).c((aVarA == null || (cVarB = aVarA.b(str)) == null || (data = cVarB.getData()) == null) ? null : data.toString()).e(str).f(cVar).m(cVar).n(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a getImageRequestFromCache$lambda$0(Context context) {
        a.a aVar = new a.a();
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        return b.a(aVar, FilesKt.resolve(cacheDir, "image_cache")).c(104857600L).a();
    }
}
