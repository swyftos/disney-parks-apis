package ab;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w0;
import rb.ImageRequest;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lrb/f;", "request", "", "d", "(Lrb/f;)Z", "Lkotlinx/coroutines/w0;", "Lrb/l;", "job", "Lrb/d;", "c", "(Lrb/f;Lkotlinx/coroutines/w0;)Lrb/d;", "Lab/h$a;", "Lab/w$a;", "options", "a", "(Lab/h$a;Lab/w$a;)Lab/h$a;", "b", "(Lab/w$a;)Z", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n+ 2 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n1#1,111:1\n149#2:112\n149#2:113\n157#2:114\n165#2:115\n165#2:116\n165#2:117\n165#2:118\n165#2:119\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n76#1:112\n77#1:113\n80#1:114\n83#1:115\n84#1:116\n85#1:117\n86#1:118\n87#1:119\n*E\n"})
public final class a0 {
    public static final h.a a(h.a aVar, w.Options options) {
        aVar.k(new lb.a(), Reflection.getOrCreateKotlinClass(Uri.class));
        aVar.k(new lb.e(), Reflection.getOrCreateKotlinClass(Integer.class));
        aVar.j(new kb.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new gb.a.C0045a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new gb.f.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new gb.n.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new gb.h.a(), Reflection.getOrCreateKotlinClass(Drawable.class));
        aVar.h(new gb.b.a(), Reflection.getOrCreateKotlinClass(Bitmap.class));
        rn0.h hVarB = rn0.l.b(u.b(options), 0, 2, (Object) null);
        if (b(options)) {
            aVar.g(new eb.x.a(hVarB));
        }
        aVar.g(new okio.c.C0039c(hVarB, u.a(options)));
        return aVar;
    }

    private static final boolean b(w.Options options) {
        return u.c(options) && Intrinsics.areEqual(u.a(options), okio.o.c);
    }

    public static final rb.d c(ImageRequest imageRequest, w0<? extends rb.l> w0Var) {
        return imageRequest.getTarget() instanceof tb.b ? rb.y.a(((tb.b) imageRequest.getTarget()).getView()).b(w0Var) : new rb.p(w0Var);
    }

    public static final boolean d(ImageRequest imageRequest) {
        return (imageRequest.getTarget() instanceof tb.b) || (imageRequest.getSizeResolver() instanceof sb.l) || rb.k.q(imageRequest) != null;
    }
}
