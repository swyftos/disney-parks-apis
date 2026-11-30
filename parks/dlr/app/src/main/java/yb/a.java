package yb;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import apptentive.com.android.feedback.Apptentive;
import hb.BitmapImage;
import hb.Extras;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import okio.a0;
import okio.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010:R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010=¨\u0006?"}, d2 = {"Lyb/a;", "Lyb/r;", "Lhb/s;", "imageLoader", "Ldc/a0;", "systemCallbacks", "Ldc/r;", "logger", "<init>", "(Lhb/s;Ldc/a0;Ldc/r;)V", "Lyb/f;", "Landroidx/lifecycle/u;", "f", "(Lyb/f;)Landroidx/lifecycle/u;", "Lzb/j;", "m", "(Lyb/f;)Lzb/j;", "Lzb/f;", "l", "(Lyb/f;)Lzb/f;", "sizeResolver", "Lzb/c;", "k", "(Lyb/f;Lzb/j;)Lzb/c;", "Lzb/h;", "size", "Lhb/l;", "j", "(Lyb/f;Lzb/h;)Lhb/l;", "request", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", "i", "(Lyb/f;Landroid/graphics/Bitmap$Config;)Z", "g", "(Lyb/f;Lzb/h;)Z", "Lyb/p;", "options", "h", "(Lyb/p;)Z", "Lkotlinx/coroutines/f2;", "job", "findLifecycle", "Lyb/q;", "e", "(Lyb/f;Lkotlinx/coroutines/f2;Z)Lyb/q;", "a", "(Lyb/f;)Lyb/f;", "d", "(Lyb/f;Lzb/h;)Lyb/p;", "c", "(Lyb/p;)Lyb/p;", "Ltb/d$c;", "cacheValue", "b", "(Lyb/f;Ltb/d$c;)Z", "Lhb/s;", "Ldc/a0;", "Ldc/r;", "Ldc/m;", "Ldc/m;", "hardwareBitmapService", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRequestService.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestService.android.kt\ncoil3/request/AndroidRequestService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1#2:259\n*E\n"})
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final hb.s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final okio.r logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final okio.m hardwareBitmapService;

    public a(@NotNull hb.s sVar, @NotNull a0 a0Var, @Nullable okio.r rVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = a0Var;
        this.logger = rVar;
        this.hardwareBitmapService = okio.n.a(rVar);
    }

    private final androidx.lifecycle.u f(ImageRequest imageRequest) {
        ac.a target = imageRequest.getTarget();
        return okio.d.e(target instanceof ac.b ? ((ac.b) target).getView().getContext() : imageRequest.getContext());
    }

    private final boolean g(ImageRequest request, Size size) {
        return (g.f(request).isEmpty() || ArraysKt.contains(f0.f(), j.j(request))) && (!okio.b.d(j.j(request)) || (i(request, j.j(request)) && this.hardwareBitmapService.a(size)));
    }

    private final boolean h(Options options) {
        return !okio.b.d(j.k(options)) || this.hardwareBitmapService.getAllowHardware();
    }

    private final boolean i(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!okio.b.d(requestedConfig)) {
            return true;
        }
        if (!j.f(request)) {
            return false;
        }
        ac.a target = request.getTarget();
        if (target instanceof ac.b) {
            View view = ((ac.b) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    private final Extras j(ImageRequest imageRequest, Size size) {
        Bitmap.Config configJ = j.j(imageRequest);
        boolean zH = j.h(imageRequest);
        if (!g(imageRequest, size)) {
            configJ = Bitmap.Config.ARGB_8888;
        }
        boolean z = zH && g.f(imageRequest).isEmpty() && configJ != Bitmap.Config.ALPHA_8;
        Extras.a aVar = new Extras.a((Map<Extras.c<?>, ? extends Object>) MapsKt.plus(imageRequest.getDefaults().getExtras().b(), imageRequest.getExtras().b()));
        if (configJ != j.j(imageRequest)) {
            aVar = aVar.b(j.l(Extras.c.INSTANCE), configJ);
        }
        if (z != j.h(imageRequest)) {
            aVar = aVar.b(j.g(Extras.c.INSTANCE), Boolean.valueOf(z));
        }
        return aVar.a();
    }

    private final zb.c k(ImageRequest imageRequest, zb.j jVar) {
        if (imageRequest.getDefined().getSizeResolver() == null && Intrinsics.areEqual(jVar, zb.j.c)) {
            return zb.c.INEXACT;
        }
        return ((imageRequest.getTarget() instanceof ac.b) && (jVar instanceof zb.l) && (((ac.b) imageRequest.getTarget()).getView() instanceof ImageView) && ((ac.b) imageRequest.getTarget()).getView() == ((zb.l) jVar).getView()) ? zb.c.INEXACT : zb.c.EXACT;
    }

    private final zb.f l(ImageRequest imageRequest) {
        ac.a target = imageRequest.getTarget();
        ac.b bVar = target instanceof ac.b ? (ac.b) target : null;
        View view = bVar != null ? bVar.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        return imageView != null ? f0.e(imageView) : imageRequest.getScale();
    }

    private final zb.j m(ImageRequest imageRequest) {
        ImageView.ScaleType scaleType;
        if (!(imageRequest.getTarget() instanceof ac.b)) {
            return zb.j.c;
        }
        View view = ((ac.b) imageRequest.getTarget()).getView();
        return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? zb.j.c : zb.m.b(view, false, 2, null);
    }

    @Override // yb.r
    @NotNull
    public ImageRequest a(@NotNull ImageRequest request) {
        ImageRequest.a aVarD = ImageRequest.A(request, null, 1, null).d(this.imageLoader.c());
        zb.j sizeResolver = request.getDefined().getSizeResolver();
        if (sizeResolver == null) {
            sizeResolver = m(request);
            aVarD.n(sizeResolver);
        }
        if (request.getDefined().getScale() == null) {
            aVarD.l(l(request));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarD.k(k(request, sizeResolver));
        }
        return aVarD.a();
    }

    @Override // yb.r
    public boolean b(@NotNull ImageRequest request, @NotNull tb.d.Value cacheValue) {
        hb.n image = cacheValue.getImage();
        BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
        if (bitmapImage == null) {
            return true;
        }
        return i(request, okio.b.c(bitmapImage.getBitmap()));
    }

    @Override // yb.r
    @NotNull
    public Options c(@NotNull Options options) {
        boolean z;
        Extras extras = options.getExtras();
        if (h(options)) {
            z = false;
        } else {
            extras = extras.d().b(j.l(Extras.c.INSTANCE), Bitmap.Config.ARGB_8888).a();
            z = true;
        }
        return z ? Options.b(options, null, null, null, null, null, null, null, null, null, extras, 511, null) : options;
    }

    @Override // yb.r
    @NotNull
    public Options d(@NotNull ImageRequest request, @NotNull Size size) {
        return new Options(request.getContext(), size, request.getScale(), request.getPrecision(), request.getDiskCacheKey(), request.getFileSystem(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy(), j(request, size));
    }

    @Override // yb.r
    @NotNull
    public q e(@NotNull ImageRequest request, @NotNull f2 job, boolean findLifecycle) {
        ac.a target = request.getTarget();
        if (target instanceof ac.b) {
            androidx.lifecycle.u uVarN = j.n(request);
            if (uVarN == null) {
                uVarN = f(request);
            }
            return new v(this.imageLoader, request, (ac.b) target, uVarN, job);
        }
        androidx.lifecycle.u uVarN2 = j.n(request);
        if (uVarN2 == null) {
            uVarN2 = findLifecycle ? f(request) : null;
        }
        return uVarN2 != null ? new l(uVarN2, job) : b.d(b.e(job));
    }
}
