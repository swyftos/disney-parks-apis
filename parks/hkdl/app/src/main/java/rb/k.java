package rb;

import ab.Extras;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p002wb.f0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011\"\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011\"\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011\"\u0015\u0010#\u001a\u00020\t*\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010&\u001a\u00020\u0013*\u00020 8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0015\u0010&\u001a\u00020\u0013*\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f*\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0016*\u00020'8G¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0015\u00102\u001a\u00020\u0019*\u00020'8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0017\u00105\u001a\u0004\u0018\u00010\u001b*\u00020 8F¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0015\u00108\u001a\u00020\u0019*\u00020 8F¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0015\u0010:\u001a\u00020\u0019*\u00020 8F¢\u0006\u0006\u001a\u0004\b9\u00107\"\u0015\u0010:\u001a\u00020\u0019*\u00020'8F¢\u0006\u0006\u001a\u0004\b;\u00101\"\u001b\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f*\u00020*8F¢\u0006\u0006\u001a\u0004\b<\u0010,¨\u0006="}, d2 = {"Lrb/f$a;", "", "drawableResId", "u", "(Lrb/f$a;I)Lrb/f$a;", "e", "g", "durationMillis", "d", "Lvb/d$a;", "t", "(I)Lvb/d$a;", "factory", "w", "(Lrb/f$a;Lvb/d$a;)Lrb/f$a;", "Lab/l$c;", "a", "Lab/l$c;", "transitionFactoryKey", "Landroid/graphics/Bitmap$Config;", "b", "bitmapConfigKey", "Landroid/graphics/ColorSpace;", "c", "colorSpaceKey", "", "premultipliedAlphaKey", "Landroidx/lifecycle/u;", "lifecycleKey", "f", "allowHardwareKey", "allowRgb565Key", "Lrb/f;", "s", "(Lrb/f;)Lvb/d$a;", "transitionFactory", "n", "(Lrb/f;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Lrb/q;", "o", "(Lrb/q;)Landroid/graphics/Bitmap$Config;", "Lab/l$c$a;", "m", "(Lab/l$c$a;)Lab/l$c;", "p", "(Lrb/q;)Landroid/graphics/ColorSpace;", "colorSpace", "r", "(Lrb/q;)Z", "premultipliedAlpha", "q", "(Lrb/f;)Landroidx/lifecycle/u;", "lifecycle", "i", "(Lrb/f;)Z", "allowHardware", "k", "allowRgb565", "l", "j", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class k {
    private static final Extras.c<vb.d.a> a = new Extras.c<>(vb.d.a.b);
    private static final Extras.c<Bitmap.Config> b = new Extras.c<>(f0.a());
    private static final Extras.c<ColorSpace> c = new Extras.c<>(f0.c());
    private static final Extras.c<Boolean> d;
    private static final Extras.c<androidx.lifecycle.u> e;
    private static final Extras.c<Boolean> f;
    private static final Extras.c<Boolean> g;

    static {
        Boolean bool = Boolean.TRUE;
        d = new Extras.c<>(bool);
        e = new Extras.c<>(null);
        f = new Extras.c<>(bool);
        g = new Extras.c<>(Boolean.FALSE);
    }

    public static final ImageRequest.a d(ImageRequest.a aVar, int i) {
        return w(aVar, t(i));
    }

    public static final ImageRequest.a e(ImageRequest.a aVar, final int i) {
        return aVar.g(new Function1() { // from class: rb.i
            public final Object invoke(Object obj) {
                return k.f(i, (ImageRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ab.n f(int i, ImageRequest imageRequest) {
        return ab.v.c(p002wb.d.c(imageRequest.getContext(), i));
    }

    public static final ImageRequest.a g(ImageRequest.a aVar, final int i) {
        return aVar.h(new Function1() { // from class: rb.h
            public final Object invoke(Object obj) {
                return k.h(i, (ImageRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ab.n h(int i, ImageRequest imageRequest) {
        return ab.v.c(p002wb.d.c(imageRequest.getContext(), i));
    }

    public static final boolean i(ImageRequest imageRequest) {
        return ((Boolean) ab.m.a(imageRequest, f)).booleanValue();
    }

    public static final Extras.c<Boolean> j(Extras.c.Companion companion) {
        return g;
    }

    public static final boolean k(ImageRequest imageRequest) {
        return ((Boolean) ab.m.a(imageRequest, g)).booleanValue();
    }

    public static final boolean l(Options options) {
        return ((Boolean) ab.m.b(options, g)).booleanValue();
    }

    public static final Extras.c<Bitmap.Config> m(Extras.c.Companion companion) {
        return b;
    }

    public static final Bitmap.Config n(ImageRequest imageRequest) {
        return (Bitmap.Config) ab.m.a(imageRequest, b);
    }

    public static final Bitmap.Config o(Options options) {
        return (Bitmap.Config) ab.m.b(options, b);
    }

    public static final ColorSpace p(Options options) {
        return (ColorSpace) ab.m.b(options, c);
    }

    public static final androidx.lifecycle.u q(ImageRequest imageRequest) {
        return (androidx.lifecycle.u) ab.m.a(imageRequest, e);
    }

    public static final boolean r(Options options) {
        return ((Boolean) ab.m.b(options, d)).booleanValue();
    }

    public static final vb.d.a s(ImageRequest imageRequest) {
        return (vb.d.a) ab.m.a(imageRequest, a);
    }

    private static final vb.d.a t(int i) {
        if (i <= 0) {
            return vb.d.a.b;
        }
        return new vb.b.a(i, false, 2, null);
    }

    public static final ImageRequest.a u(ImageRequest.a aVar, final int i) {
        return aVar.o(new Function1() { // from class: rb.j
            public final Object invoke(Object obj) {
                return k.v(i, (ImageRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ab.n v(int i, ImageRequest imageRequest) {
        return ab.v.c(p002wb.d.c(imageRequest.getContext(), i));
    }

    public static final ImageRequest.a w(ImageRequest.a aVar, vb.d.a aVar2) {
        aVar.i().b(a, aVar2);
        return aVar;
    }
}
