package androidx.compose.foundation;

import android.view.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\n\"\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lu3/d;", "density", "", "velocity", "b", "(Lu3/d;F)F", "a", "F", "PlatformFlingScrollFriction", "", "D", "DecelerationRate", "c", "DecelMinusOne", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4022a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f4023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f4024c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f4023b = dLog;
        f4024c = dLog - 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(u3.d dVar, float f6) {
        double density = dVar.getDensity() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f6) * 0.35f;
        float f7 = f4022a;
        return (float) (((double) f7) * density * Math.exp((f4023b / f4024c) * Math.log(dAbs / (((double) f7) * density))));
    }
}
