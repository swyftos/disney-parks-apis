package hb;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import yb.ImageRequest;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lyb/f;", "request", "", "d", "(Lyb/f;)Z", "Lkotlinx/coroutines/w0;", "Lyb/k;", "job", "Lyb/d;", "c", "(Lyb/f;Lkotlinx/coroutines/w0;)Lyb/d;", "Lhb/h$a;", "Lhb/w$a;", "options", "a", "(Lhb/h$a;Lhb/w$a;)Lhb/h$a;", "b", "(Lhb/w$a;)Z", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n+ 2 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n1#1,111:1\n149#2:112\n149#2:113\n157#2:114\n165#2:115\n165#2:116\n165#2:117\n165#2:118\n165#2:119\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n76#1:112\n77#1:113\n80#1:114\n83#1:115\n84#1:116\n85#1:117\n86#1:118\n87#1:119\n*E\n"})
public final class a0 {
    @NotNull
    public static final h.a a(@NotNull h.a aVar, @NotNull w.Options options) {
        aVar.k(new sb.a(), Reflection.getOrCreateKotlinClass(Uri.class));
        aVar.k(new sb.e(), Reflection.getOrCreateKotlinClass(Integer.class));
        aVar.j(new rb.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new nb.a.C0064a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new nb.f.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new nb.n.a(), Reflection.getOrCreateKotlinClass(h0.class));
        aVar.h(new nb.h.a(), Reflection.getOrCreateKotlinClass(Drawable.class));
        aVar.h(new nb.b.a(), Reflection.getOrCreateKotlinClass(Bitmap.class));
        gn0.h hVarB = gn0.l.b(u.b(options), 0, 2, (Object) null);
        if (b(options)) {
            aVar.g(new lb.x.a(hVarB));
        }
        aVar.g(new p000lb.c.C0058c(hVarB, u.a(options)));
        return aVar;
    }

    private static final boolean b(w.Options options) {
        return u.c(options) && Intrinsics.areEqual(u.a(options), p000lb.o.c);
    }

    @NotNull
    public static final yb.d c(@NotNull ImageRequest imageRequest, @NotNull w0<? extends yb.k> w0Var) {
        return imageRequest.getTarget() instanceof ac.b ? yb.x.a(((ac.b) imageRequest.getTarget()).getView()).b(w0Var) : new yb.o(w0Var);
    }

    public static final boolean d(@NotNull ImageRequest imageRequest) {
        return (imageRequest.getTarget() instanceof ac.b) || (imageRequest.getSizeResolver() instanceof zb.l) || yb.j.n(imageRequest) != null;
    }
}
