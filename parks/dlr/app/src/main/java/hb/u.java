package hb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u0018\u0010\u0014\u001a\u00020\b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lhb/l$c;", "", "a", "Lhb/l$c;", "bitmapFactoryMaxParallelismKey", "Llb/o;", "b", "bitmapFactoryExifOrientationStrategyKey", "", "c", "imageDecoderEnabledKey", "", "d", "memoryCacheMaxSizePercentWhileInBackgroundKey", "Lhb/w$a;", "(Lhb/w$a;)I", "bitmapFactoryMaxParallelism", "(Lhb/w$a;)Llb/o;", "bitmapFactoryExifOrientationStrategy", "(Lhb/w$a;)Z", "imageDecoderEnabled", "(Lhb/w$a;)D", "memoryCacheMaxSizePercentWhileInBackground", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nimageLoaders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageLoaders.android.kt\ncoil3/ImageLoaders_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class u {

    @NotNull
    private static final Extras.c<Integer> a = new Extras.c<>(4);

    @NotNull
    private static final Extras.c<p000lb.o> b = new Extras.c<>(p000lb.o.c);

    @NotNull
    private static final Extras.c<Boolean> c = new Extras.c<>(Boolean.TRUE);

    @NotNull
    private static final Extras.c<Double> d = new Extras.c<>(Double.valueOf(1.0d));

    @NotNull
    public static final p000lb.o a(@NotNull w.Options options) {
        return (p000lb.o) m.c(options.getDefaults().getExtras(), b);
    }

    public static final int b(@NotNull w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), a)).intValue();
    }

    public static final boolean c(@NotNull w.Options options) {
        return ((Boolean) m.c(options.getDefaults().getExtras(), c)).booleanValue();
    }

    public static final double d(@NotNull w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), d)).doubleValue();
    }
}
