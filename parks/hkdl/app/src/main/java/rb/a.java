package rb;

import ab.BitmapImage;
import ab.Extras;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import p002wb.a0;
import p002wb.f0;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010:R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010=¨\u0006?"}, d2 = {"Lrb/a;", "Lrb/s;", "Lab/s;", "imageLoader", "Lwb/a0;", "systemCallbacks", "Lwb/r;", "logger", "<init>", "(Lab/s;Lwb/a0;Lwb/r;)V", "Lrb/f;", "Landroidx/lifecycle/u;", "f", "(Lrb/f;)Landroidx/lifecycle/u;", "Lsb/j;", "m", "(Lrb/f;)Lsb/j;", "Lsb/f;", "l", "(Lrb/f;)Lsb/f;", "sizeResolver", "Lsb/c;", "k", "(Lrb/f;Lsb/j;)Lsb/c;", "Lsb/h;", "size", "Lab/l;", "j", "(Lrb/f;Lsb/h;)Lab/l;", "request", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", "i", "(Lrb/f;Landroid/graphics/Bitmap$Config;)Z", "g", "(Lrb/f;Lsb/h;)Z", "Lrb/q;", "options", "h", "(Lrb/q;)Z", "Lkotlinx/coroutines/f2;", "job", "findLifecycle", "Lrb/r;", "e", "(Lrb/f;Lkotlinx/coroutines/f2;Z)Lrb/r;", "b", "(Lrb/f;)Lrb/f;", "a", "(Lrb/f;Lsb/h;)Lrb/q;", "d", "(Lrb/q;)Lrb/q;", "Lmb/d$c;", "cacheValue", "c", "(Lrb/f;Lmb/d$c;)Z", "Lab/s;", "Lwb/a0;", "Lwb/r;", "Lwb/m;", "Lwb/m;", "hardwareBitmapService", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequestService.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestService.android.kt\ncoil3/request/AndroidRequestService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1#2:259\n*E\n"})
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ab.s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p002wb.r logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p002wb.m hardwareBitmapService;

    public a(ab.s sVar, a0 a0Var, p002wb.r rVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = a0Var;
        this.logger = rVar;
        this.hardwareBitmapService = p002wb.n.a(rVar);
    }

    private final androidx.lifecycle.u f(ImageRequest imageRequest) {
        tb.a target = imageRequest.getTarget();
        return p002wb.d.e(target instanceof tb.b ? ((tb.b) target).getView().getContext() : imageRequest.getContext());
    }

    private final boolean g(ImageRequest request, Size size) {
        return (g.f(request).isEmpty() || ArraysKt.contains(f0.f(), k.n(request))) && (!p002wb.b.d(k.n(request)) || (i(request, k.n(request)) && this.hardwareBitmapService.b(size)));
    }

    private final boolean h(Options options) {
        return !p002wb.b.d(k.o(options)) || this.hardwareBitmapService.getAllowHardware();
    }

    private final boolean i(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!p002wb.b.d(requestedConfig)) {
            return true;
        }
        if (!k.i(request)) {
            return false;
        }
        tb.a target = request.getTarget();
        if (target instanceof tb.b) {
            View view = ((tb.b) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    private final Extras j(ImageRequest imageRequest, Size size) {
        Bitmap.Config configN = k.n(imageRequest);
        boolean zK = k.k(imageRequest);
        if (!g(imageRequest, size)) {
            configN = Bitmap.Config.ARGB_8888;
        }
        boolean z = zK && g.f(imageRequest).isEmpty() && configN != Bitmap.Config.ALPHA_8;
        Extras.a aVar = new Extras.a((Map<Extras.c<?>, ? extends Object>) MapsKt.plus(imageRequest.getDefaults().getExtras().b(), imageRequest.getExtras().b()));
        if (configN != k.n(imageRequest)) {
            aVar = aVar.b(k.m(Extras.c.INSTANCE), configN);
        }
        if (z != k.k(imageRequest)) {
            aVar = aVar.b(k.j(Extras.c.INSTANCE), Boolean.valueOf(z));
        }
        return aVar.a();
    }

    private final sb.c k(ImageRequest imageRequest, sb.j jVar) {
        if (imageRequest.getDefined().getSizeResolver() == null && Intrinsics.areEqual(jVar, sb.j.c)) {
            return sb.c.INEXACT;
        }
        return ((imageRequest.getTarget() instanceof tb.b) && (jVar instanceof sb.l) && (((tb.b) imageRequest.getTarget()).getView() instanceof ImageView) && ((tb.b) imageRequest.getTarget()).getView() == ((sb.l) jVar).getView()) ? sb.c.INEXACT : sb.c.EXACT;
    }

    private final sb.f l(ImageRequest imageRequest) {
        tb.a target = imageRequest.getTarget();
        tb.b bVar = target instanceof tb.b ? (tb.b) target : null;
        View view = bVar != null ? bVar.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        return imageView != null ? f0.e(imageView) : imageRequest.getScale();
    }

    private final sb.j m(ImageRequest imageRequest) {
        ImageView.ScaleType scaleType;
        if (!(imageRequest.getTarget() instanceof tb.b)) {
            return sb.j.c;
        }
        View view = ((tb.b) imageRequest.getTarget()).getView();
        return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? sb.j.c : sb.m.b(view, false, 2, null);
    }

    @Override // rb.s
    public Options a(ImageRequest request, Size size) {
        return new Options(request.getContext(), size, request.getScale(), request.getPrecision(), request.getDiskCacheKey(), request.getFileSystem(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy(), j(request, size));
    }

    @Override // rb.s
    public ImageRequest b(ImageRequest request) {
        ImageRequest.a aVarD = ImageRequest.A(request, null, 1, null).d(this.imageLoader.b());
        sb.j sizeResolver = request.getDefined().getSizeResolver();
        if (sizeResolver == null) {
            sizeResolver = m(request);
            aVarD.s(sizeResolver);
        }
        if (request.getDefined().getScale() == null) {
            aVarD.q(l(request));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarD.p(k(request, sizeResolver));
        }
        return aVarD.a();
    }

    @Override // rb.s
    public boolean c(ImageRequest request, mb.d.Value cacheValue) {
        ab.n image = cacheValue.getImage();
        BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
        if (bitmapImage == null) {
            return true;
        }
        return i(request, p002wb.b.c(bitmapImage.getBitmap()));
    }

    @Override // rb.s
    public Options d(Options options) {
        boolean z;
        Extras extras = options.getExtras();
        if (h(options)) {
            z = false;
        } else {
            extras = extras.d().b(k.m(Extras.c.INSTANCE), Bitmap.Config.ARGB_8888).a();
            z = true;
        }
        return z ? Options.b(options, null, null, null, null, null, null, null, null, null, extras, 511, null) : options;
    }

    @Override // rb.s
    public r e(ImageRequest request, f2 job, boolean findLifecycle) {
        tb.a target = request.getTarget();
        if (target instanceof tb.b) {
            androidx.lifecycle.u uVarQ = k.q(request);
            if (uVarQ == null) {
                uVarQ = f(request);
            }
            return new w(this.imageLoader, request, (tb.b) target, uVarQ, job);
        }
        androidx.lifecycle.u uVarQ2 = k.q(request);
        if (uVarQ2 == null) {
            uVarQ2 = findLifecycle ? f(request) : null;
        }
        return uVarQ2 != null ? new m(uVarQ2, job) : b.d(b.e(job));
    }
}
