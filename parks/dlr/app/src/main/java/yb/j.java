package yb;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import apptentive.com.android.feedback.Apptentive;
import hb.Extras;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import okio.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010\"\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010\"\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010\"\u0015\u0010#\u001a\u00020\b*\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010&\u001a\u00020\u0012*\u00020 8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0015\u0010&\u001a\u00020\u0012*\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e*\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0015*\u00020'8G¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0015\u00102\u001a\u00020\u0017*\u00020'8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0017\u00105\u001a\u0004\u0018\u00010\u0019*\u00020 8F¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0015\u00107\u001a\u00020\u0017*\u00020 8F¢\u0006\u0006\u001a\u0004\b\u001c\u00106\"\u0015\u00109\u001a\u00020\u0017*\u00020 8F¢\u0006\u0006\u001a\u0004\b8\u00106\"\u0015\u00109\u001a\u00020\u0017*\u00020'8F¢\u0006\u0006\u001a\u0004\b:\u00101\"\u001b\u00109\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e*\u00020*8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010,¨\u0006;"}, d2 = {"Lyb/f$a;", "", "drawableResId", "r", "(Lyb/f$a;I)Lyb/f$a;", "d", "durationMillis", "c", "Lcc/d$a;", "q", "(I)Lcc/d$a;", "factory", "t", "(Lyb/f$a;Lcc/d$a;)Lyb/f$a;", "Lhb/l$c;", "a", "Lhb/l$c;", "transitionFactoryKey", "Landroid/graphics/Bitmap$Config;", "b", "bitmapConfigKey", "Landroid/graphics/ColorSpace;", "colorSpaceKey", "", "premultipliedAlphaKey", "Landroidx/lifecycle/u;", "e", "lifecycleKey", "f", "allowHardwareKey", "g", "allowRgb565Key", "Lyb/f;", "p", "(Lyb/f;)Lcc/d$a;", "transitionFactory", "j", "(Lyb/f;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Lyb/p;", "k", "(Lyb/p;)Landroid/graphics/Bitmap$Config;", "Lhb/l$c$a;", "l", "(Lhb/l$c$a;)Lhb/l$c;", "m", "(Lyb/p;)Landroid/graphics/ColorSpace;", "colorSpace", "o", "(Lyb/p;)Z", "premultipliedAlpha", "n", "(Lyb/f;)Landroidx/lifecycle/u;", "lifecycle", "(Lyb/f;)Z", "allowHardware", "h", "allowRgb565", "i", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class j {

    @NotNull
    private static final Extras.c<cc.d.a> a = new Extras.c<>(cc.d.a.b);

    @NotNull
    private static final Extras.c<Bitmap.Config> b = new Extras.c<>(f0.a());

    @NotNull
    private static final Extras.c<ColorSpace> c = new Extras.c<>(f0.c());

    @NotNull
    private static final Extras.c<Boolean> d;

    @NotNull
    private static final Extras.c<androidx.lifecycle.u> e;

    @NotNull
    private static final Extras.c<Boolean> f;

    @NotNull
    private static final Extras.c<Boolean> g;

    static {
        Boolean bool = Boolean.TRUE;
        d = new Extras.c<>(bool);
        e = new Extras.c<>(null);
        f = new Extras.c<>(bool);
        g = new Extras.c<>(Boolean.FALSE);
    }

    @NotNull
    public static final ImageRequest.a c(@NotNull ImageRequest.a aVar, int i) {
        return t(aVar, q(i));
    }

    @NotNull
    public static final ImageRequest.a d(@NotNull ImageRequest.a aVar, final int i) {
        return aVar.e(new Function1() { // from class: yb.h
            public final Object invoke(Object obj) {
                return j.e(i, (ImageRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hb.n e(int i, ImageRequest imageRequest) {
        return hb.v.c(okio.d.c(imageRequest.getContext(), i));
    }

    public static final boolean f(@NotNull ImageRequest imageRequest) {
        return ((Boolean) hb.m.a(imageRequest, f)).booleanValue();
    }

    @NotNull
    public static final Extras.c<Boolean> g(@NotNull Extras.c.Companion companion) {
        return g;
    }

    public static final boolean h(@NotNull ImageRequest imageRequest) {
        return ((Boolean) hb.m.a(imageRequest, g)).booleanValue();
    }

    public static final boolean i(@NotNull Options options) {
        return ((Boolean) hb.m.b(options, g)).booleanValue();
    }

    @NotNull
    public static final Bitmap.Config j(@NotNull ImageRequest imageRequest) {
        return (Bitmap.Config) hb.m.a(imageRequest, b);
    }

    @NotNull
    public static final Bitmap.Config k(@NotNull Options options) {
        return (Bitmap.Config) hb.m.b(options, b);
    }

    @NotNull
    public static final Extras.c<Bitmap.Config> l(@NotNull Extras.c.Companion companion) {
        return b;
    }

    @Nullable
    public static final ColorSpace m(@NotNull Options options) {
        return (ColorSpace) hb.m.b(options, c);
    }

    @Nullable
    public static final androidx.lifecycle.u n(@NotNull ImageRequest imageRequest) {
        return (androidx.lifecycle.u) hb.m.a(imageRequest, e);
    }

    public static final boolean o(@NotNull Options options) {
        return ((Boolean) hb.m.b(options, d)).booleanValue();
    }

    @NotNull
    public static final cc.d.a p(@NotNull ImageRequest imageRequest) {
        return (cc.d.a) hb.m.a(imageRequest, a);
    }

    private static final cc.d.a q(int i) {
        if (i <= 0) {
            return cc.d.a.b;
        }
        return new cc.b.a(i, false, 2, null);
    }

    @NotNull
    public static final ImageRequest.a r(@NotNull ImageRequest.a aVar, final int i) {
        return aVar.j(new Function1() { // from class: yb.i
            public final Object invoke(Object obj) {
                return j.s(i, (ImageRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hb.n s(int i, ImageRequest imageRequest) {
        return hb.v.c(okio.d.c(imageRequest.getContext(), i));
    }

    @NotNull
    public static final ImageRequest.a t(@NotNull ImageRequest.a aVar, @NotNull cc.d.a aVar2) {
        aVar.f().b(a, aVar2);
        return aVar;
    }
}
