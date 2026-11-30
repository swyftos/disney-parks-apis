package u2;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t2.HistoricalChange;
import t2.PointerInputChange;
import t2.p;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\u001a3\u0010\t\u001a\u00020\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013\u001a9\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0006*\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%\"(\u0010-\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*\"(\u00102\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010&\u0012\u0004\b1\u0010,\u001a\u0004\b/\u0010(\"\u0004\b0\u0010**\f\b\u0002\u00103\"\u00020\u00162\u00020\u0016*\u0018\b\u0002\u00104\"\b\u0012\u0004\u0012\u00020\u00160\u00002\b\u0012\u0004\u0012\u00020\u00160\u0000¨\u00065"}, d2 = {"", "Lu2/a;", "", "index", "", "time", "", "dataPoint", "", "k", "([Lu2/a;IJF)V", "Lu2/d;", "Lt2/a0;", NotificationCompat.CATEGORY_EVENT, "c", "(Lu2/d;Lt2/a0;)V", "Lh2/e;", "offset", "d", "(Lu2/d;Lt2/a0;J)V", "e", "f", "", "x", "y", "sampleCount", "degree", "coefficients", "j", "([F[FII[F)[F", "dataPoints", "", "isDataDifferential", "g", "([F[FIZ)F", "a", "h", "([F[F)F", "Z", "getVelocityTrackerAddPointsFix", "()Z", "setVelocityTrackerAddPointsFix", "(Z)V", "getVelocityTrackerAddPointsFix$annotations", "()V", "VelocityTrackerAddPointsFix", "b", "i", "setVelocityTrackerStrategyUseImpulse", "getVelocityTrackerStrategyUseImpulse$annotations", "VelocityTrackerStrategyUseImpulse", "Vector", "Matrix", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,725:1\n687#1:736\n694#1,2:737\n690#1,6:739\n687#1:745\n687#1:746\n682#1:747\n669#1:749\n669#1:750\n35#2,5:726\n35#2,5:731\n69#3:748\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n*L\n506#1:736\n508#1:737,2\n510#1:739,6\n517#1:745\n519#1:746\n532#1:747\n654#1:749\n660#1:750\n403#1:726,5\n441#1:731,5\n532#1:748\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f22119a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f22120b;

    public static final void c(@NotNull d dVar, @NotNull PointerInputChange pointerInputChange) {
        d(dVar, pointerInputChange, h2.e.INSTANCE.c());
    }

    public static final void d(@NotNull d dVar, @NotNull PointerInputChange pointerInputChange, long j6) {
        if (f22119a) {
            f(dVar, pointerInputChange, j6);
        } else {
            e(dVar, pointerInputChange, j6);
        }
    }

    private static final void e(d dVar, PointerInputChange pointerInputChange, long j6) {
        if (p.b(pointerInputChange)) {
            dVar.g(pointerInputChange.getPosition());
            dVar.f();
        }
        long previousPosition = pointerInputChange.getPreviousPosition();
        List<HistoricalChange> listE = pointerInputChange.e();
        int size = listE.size();
        int i6 = 0;
        while (i6 < size) {
            HistoricalChange historicalChange = listE.get(i6);
            long jP = h2.e.p(historicalChange.getPosition(), previousPosition);
            long position = historicalChange.getPosition();
            dVar.g(h2.e.q(dVar.getCurrentPointerPositionAccumulator(), jP));
            dVar.a(historicalChange.getUptimeMillis(), h2.e.q(dVar.getCurrentPointerPositionAccumulator(), j6));
            i6++;
            previousPosition = position;
        }
        dVar.g(h2.e.q(dVar.getCurrentPointerPositionAccumulator(), h2.e.p(pointerInputChange.getPosition(), previousPosition)));
        dVar.a(pointerInputChange.getUptimeMillis(), h2.e.q(dVar.getCurrentPointerPositionAccumulator(), j6));
    }

    private static final void f(d dVar, PointerInputChange pointerInputChange, long j6) {
        if (p.b(pointerInputChange)) {
            dVar.f();
        }
        if (!p.d(pointerInputChange)) {
            List<HistoricalChange> listE = pointerInputChange.e();
            int size = listE.size();
            for (int i6 = 0; i6 < size; i6++) {
                HistoricalChange historicalChange = listE.get(i6);
                dVar.a(historicalChange.getUptimeMillis(), h2.e.q(historicalChange.getOriginalEventPosition(), j6));
            }
            dVar.a(pointerInputChange.getUptimeMillis(), h2.e.q(pointerInputChange.getOriginalEventPosition(), j6));
        }
        if (p.d(pointerInputChange) && pointerInputChange.getUptimeMillis() - dVar.getLastMoveEventTimeStamp() > 40) {
            dVar.f();
        }
        dVar.h(pointerInputChange.getUptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(float[] fArr, float[] fArr2, int i6, boolean z5) {
        int i7 = i6 - 1;
        float f6 = fArr2[i7];
        float fSignum = 0.0f;
        int i8 = i7;
        while (i8 > 0) {
            int i9 = i8 - 1;
            float f7 = fArr2[i9];
            if (f6 != f7) {
                float f8 = (z5 ? -fArr[i9] : fArr[i8] - fArr[i9]) / (f6 - f7);
                fSignum += (f8 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f8);
                if (i8 == i7) {
                    fSignum *= 0.5f;
                }
            }
            i8--;
            f6 = f7;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    private static final float h(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < length; i6++) {
            f6 += fArr[i6] * fArr2[i6];
        }
        return f6;
    }

    public static final boolean i() {
        return f22120b;
    }

    @NotNull
    public static final float[] j(@NotNull float[] fArr, @NotNull float[] fArr2, int i6, int i7, @NotNull float[] fArr3) {
        int i8 = i7;
        if (i8 < 1) {
            w2.a.a("The degree must be at positive integer");
        }
        if (i6 == 0) {
            w2.a.a("At least one point must be provided");
        }
        if (i8 >= i6) {
            i8 = i6 - 1;
        }
        int i9 = i8 + 1;
        float[][] fArr4 = new float[i9][];
        for (int i10 = 0; i10 < i9; i10++) {
            fArr4[i10] = new float[i6];
        }
        for (int i11 = 0; i11 < i6; i11++) {
            fArr4[0][i11] = 1.0f;
            for (int i12 = 1; i12 < i9; i12++) {
                fArr4[i12][i11] = fArr4[i12 - 1][i11] * fArr[i11];
            }
        }
        float[][] fArr5 = new float[i9][];
        for (int i13 = 0; i13 < i9; i13++) {
            fArr5[i13] = new float[i6];
        }
        float[][] fArr6 = new float[i9][];
        for (int i14 = 0; i14 < i9; i14++) {
            fArr6[i14] = new float[i9];
        }
        int i15 = 0;
        while (i15 < i9) {
            float[] fArr7 = fArr5[i15];
            ArraysKt.copyInto(fArr4[i15], fArr7, 0, 0, i6);
            for (int i16 = 0; i16 < i15; i16++) {
                float[] fArr8 = fArr5[i16];
                float fH = h(fArr7, fArr8);
                for (int i17 = 0; i17 < i6; i17++) {
                    fArr7[i17] = fArr7[i17] - (fArr8[i17] * fH);
                }
            }
            float fSqrt = (float) Math.sqrt(h(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f6 = 1.0f / fSqrt;
            for (int i18 = 0; i18 < i6; i18++) {
                fArr7[i18] = fArr7[i18] * f6;
            }
            float[] fArr9 = fArr6[i15];
            int i19 = 0;
            while (i19 < i9) {
                fArr9[i19] = i19 < i15 ? 0.0f : h(fArr7, fArr4[i19]);
                i19++;
            }
            i15++;
        }
        for (int i20 = i8; -1 < i20; i20--) {
            float fH2 = h(fArr5[i20], fArr2);
            float[] fArr10 = fArr6[i20];
            int i21 = i20 + 1;
            if (i21 <= i8) {
                int i22 = i8;
                while (true) {
                    fH2 -= fArr10[i22] * fArr3[i22];
                    if (i22 != i21) {
                        i22--;
                    }
                }
            }
            fArr3[i20] = fH2 / fArr10[i20];
        }
        return fArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(DataPointAtTime[] dataPointAtTimeArr, int i6, long j6, float f6) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i6];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i6] = new DataPointAtTime(j6, f6);
        } else {
            dataPointAtTime.d(j6);
            dataPointAtTime.c(f6);
        }
    }
}
