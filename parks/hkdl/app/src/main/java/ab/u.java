package ab;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u0018\u0010\u0014\u001a\u00020\b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lab/l$c;", "", "a", "Lab/l$c;", "bitmapFactoryMaxParallelismKey", "Leb/o;", "b", "bitmapFactoryExifOrientationStrategyKey", "", "c", "imageDecoderEnabledKey", "", "d", "memoryCacheMaxSizePercentWhileInBackgroundKey", "Lab/w$a;", "(Lab/w$a;)I", "bitmapFactoryMaxParallelism", "(Lab/w$a;)Leb/o;", "bitmapFactoryExifOrientationStrategy", "(Lab/w$a;)Z", "imageDecoderEnabled", "(Lab/w$a;)D", "memoryCacheMaxSizePercentWhileInBackground", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nimageLoaders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageLoaders.android.kt\ncoil3/ImageLoaders_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class u {
    private static final Extras.c<Integer> a = new Extras.c<>(4);
    private static final Extras.c<okio.o> b = new Extras.c<>(okio.o.c);
    private static final Extras.c<Boolean> c = new Extras.c<>(Boolean.TRUE);
    private static final Extras.c<Double> d = new Extras.c<>(Double.valueOf(1.0d));

    public static final okio.o a(w.Options options) {
        return (okio.o) m.c(options.getDefaults().getExtras(), b);
    }

    public static final int b(w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), a)).intValue();
    }

    public static final boolean c(w.Options options) {
        return ((Boolean) m.c(options.getDefaults().getExtras(), c)).booleanValue();
    }

    public static final double d(w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), d)).doubleValue();
    }
}
