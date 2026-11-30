package a0;

import a0.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BE\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b/\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00106R\u0018\u00109\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0018\u0010:\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00108R\u0018\u0010<\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00108R\u0018\u0010>\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00108R\u0016\u0010@\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00106R\u0016\u0010B\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00106R\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"La0/a4;", "La0/s;", "V", "La0/u3;", "Landroidx/collection/p;", "timestamps", "Landroidx/collection/r;", "La0/z3;", "keyframes", "", "durationMillis", "delayMillis", "La0/e0;", "defaultEasing", "La0/v;", "initialArcMode", "<init>", "(Landroidx/collection/p;Landroidx/collection/r;IILa0/e0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "initialValue", "targetValue", "initialVelocity", "", "j", "(La0/s;La0/s;La0/s;)V", "timeMillis", "", "h", "(I)F", "index", "", "asFraction", "i", "(IIZ)F", "g", "(I)I", "", "playTimeNanos", "c", "(JLa0/s;La0/s;La0/s;)La0/s;", "d", "a", "Landroidx/collection/p;", "b", "Landroidx/collection/r;", "I", "getDurationMillis", "()I", "f", "e", "La0/e0;", "", "[I", "modes", "", "[F", "times", "La0/s;", "valueVector", "velocityVector", "k", "lastInitialValue", "l", "lastTargetValue", "m", "posArray", "n", "slopeArray", "La0/w;", "o", "La0/w;", "arcSpline", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,1038:1\n216#2,2:1039\n216#2,2:1041\n65#3:1043\n65#3:1044\n65#3:1045\n70#3:1047\n71#4:1046\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n246#1:1039,2\n259#1:1041,2\n301#1:1043\n304#1:1044\n335#1:1045\n469#1:1047\n418#1:1046\n*E\n"})
public final class a4<V extends s> implements u3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.p timestamps;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.r<VectorizedKeyframeSpecElementInfo<V>> keyframes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int delayMillis;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e0 defaultEasing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int initialArcMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] modes;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private float[] times;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private V valueVector;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private V velocityVector;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private V lastInitialValue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private V lastTargetValue;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private float[] posArray;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private float[] slopeArray;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private w arcSpline;

    public /* synthetic */ a4(androidx.collection.p pVar, androidx.collection.r rVar, int i6, int i7, e0 e0Var, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, rVar, i6, i7, e0Var, i8);
    }

    private final int g(int timeMillis) {
        int iB = androidx.collection.p.b(this.timestamps, timeMillis, 0, 0, 6, null);
        return iB < -1 ? -(iB + 2) : iB;
    }

    private final float h(int timeMillis) {
        return i(g(timeMillis), timeMillis, false);
    }

    private final float i(int index, int timeMillis, boolean asFraction) {
        e0 easing;
        float f6;
        androidx.collection.p pVar = this.timestamps;
        if (index >= pVar._size - 1) {
            f6 = timeMillis;
        } else {
            int iE = pVar.e(index);
            int iE2 = this.timestamps.e(index + 1);
            if (timeMillis != iE) {
                int i6 = iE2 - iE;
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB = this.keyframes.b(iE);
                if (vectorizedKeyframeSpecElementInfoB == null || (easing = vectorizedKeyframeSpecElementInfoB.getEasing()) == null) {
                    easing = this.defaultEasing;
                }
                float f7 = i6;
                float fA = easing.a((timeMillis - iE) / f7);
                return asFraction ? fA : ((f7 * fA) + iE) / 1000;
            }
            f6 = iE;
        }
        return f6 / 1000;
    }

    private final void j(V initialValue, V targetValue, V initialVelocity) {
        float[] fArr;
        boolean z5 = this.arcSpline != s3.f374c;
        if (this.valueVector == null) {
            this.valueVector = (V) t.g(initialValue);
            this.velocityVector = (V) t.g(initialVelocity);
            int i6 = this.timestamps._size;
            float[] fArr2 = new float[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                fArr2[i7] = this.timestamps.e(i7) / 1000;
            }
            this.times = fArr2;
            int i8 = this.timestamps._size;
            int[] iArr = new int[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB = this.keyframes.b(this.timestamps.e(i9));
                int arcMode = vectorizedKeyframeSpecElementInfoB != null ? vectorizedKeyframeSpecElementInfoB.getArcMode() : this.initialArcMode;
                if (!v.c(arcMode, v.INSTANCE.a())) {
                    z5 = true;
                }
                iArr[i9] = arcMode;
            }
            this.modes = iArr;
        }
        if (z5) {
            if (this.arcSpline != s3.f374c && Intrinsics.areEqual(this.lastInitialValue, initialValue) && Intrinsics.areEqual(this.lastTargetValue, targetValue)) {
                return;
            }
            this.lastInitialValue = initialValue;
            this.lastTargetValue = targetValue;
            int size = (initialValue.getSize() % 2) + initialValue.getSize();
            this.posArray = new float[size];
            this.slopeArray = new float[size];
            int i10 = this.timestamps._size;
            float[][] fArr3 = new float[i10][];
            for (int i11 = 0; i11 < i10; i11++) {
                int iE = this.timestamps.e(i11);
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB2 = this.keyframes.b(iE);
                if (iE == 0 && vectorizedKeyframeSpecElementInfoB2 == null) {
                    fArr = new float[size];
                    for (int i12 = 0; i12 < size; i12++) {
                        fArr[i12] = initialValue.a(i12);
                    }
                } else if (iE == getDurationMillis() && vectorizedKeyframeSpecElementInfoB2 == null) {
                    fArr = new float[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        fArr[i13] = targetValue.a(i13);
                    }
                } else {
                    Intrinsics.checkNotNull(vectorizedKeyframeSpecElementInfoB2);
                    s sVarC = vectorizedKeyframeSpecElementInfoB2.c();
                    float[] fArr4 = new float[size];
                    for (int i14 = 0; i14 < size; i14++) {
                        fArr4[i14] = sVarC.a(i14);
                    }
                    fArr = fArr4;
                }
                fArr3[i11] = fArr;
            }
            this.arcSpline = new w(this.modes, this.times, fArr3);
        }
    }

    @Override // a0.r3
    @NotNull
    public V c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        s sVarC;
        s sVarC2;
        int iE = (int) s3.e(this, playTimeNanos / 1000000);
        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB = this.keyframes.b(iE);
        if (vectorizedKeyframeSpecElementInfoB != null) {
            return (V) vectorizedKeyframeSpecElementInfoB.c();
        }
        if (iE >= getDurationMillis()) {
            return targetValue;
        }
        if (iE <= 0) {
            return initialValue;
        }
        j(initialValue, targetValue, initialVelocity);
        V v5 = this.valueVector;
        Intrinsics.checkNotNull(v5);
        int i6 = 0;
        if (this.arcSpline != s3.f374c) {
            float fH = h(iE);
            float[] fArr = this.posArray;
            this.arcSpline.a(fH, fArr);
            int length = fArr.length;
            while (i6 < length) {
                v5.e(i6, fArr[i6]);
                i6++;
            }
            return v5;
        }
        int iG = g(iE);
        float fI = i(iG, iE, true);
        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB2 = this.keyframes.b(this.timestamps.e(iG));
        if (vectorizedKeyframeSpecElementInfoB2 != null && (sVarC2 = vectorizedKeyframeSpecElementInfoB2.c()) != null) {
            initialValue = (V) sVarC2;
        }
        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB3 = this.keyframes.b(this.timestamps.e(iG + 1));
        if (vectorizedKeyframeSpecElementInfoB3 != null && (sVarC = vectorizedKeyframeSpecElementInfoB3.c()) != null) {
            targetValue = (V) sVarC;
        }
        int size = v5.getSize();
        while (i6 < size) {
            v5.e(i6, (initialValue.a(i6) * (1 - fI)) + (targetValue.a(i6) * fI));
            i6++;
        }
        return v5;
    }

    @Override // a0.r3
    @NotNull
    public V d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        long jE = s3.e(this, playTimeNanos / 1000000);
        if (jE < 0) {
            return initialVelocity;
        }
        j(initialValue, targetValue, initialVelocity);
        V v5 = this.velocityVector;
        Intrinsics.checkNotNull(v5);
        int i6 = 0;
        if (this.arcSpline != s3.f374c) {
            float fH = h((int) jE);
            float[] fArr = this.slopeArray;
            this.arcSpline.b(fH, fArr);
            int length = fArr.length;
            while (i6 < length) {
                v5.e(i6, fArr[i6]);
                i6++;
            }
        } else {
            s sVarG = s3.g(this, jE - 1, initialValue, targetValue, initialVelocity);
            s sVarG2 = s3.g(this, jE, initialValue, targetValue, initialVelocity);
            int size = sVarG.getSize();
            while (i6 < size) {
                v5.e(i6, (sVarG.a(i6) - sVarG2.a(i6)) * 1000.0f);
                i6++;
            }
        }
        return v5;
    }

    @Override // a0.u3
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // a0.u3
    public int getDurationMillis() {
        return this.durationMillis;
    }

    private a4(androidx.collection.p pVar, androidx.collection.r<VectorizedKeyframeSpecElementInfo<V>> rVar, int i6, int i7, e0 e0Var, int i8) {
        this.timestamps = pVar;
        this.keyframes = rVar;
        this.durationMillis = i6;
        this.delayMillis = i7;
        this.defaultEasing = e0Var;
        this.initialArcMode = i8;
        this.modes = s3.f372a;
        this.times = s3.f373b;
        this.posArray = s3.f373b;
        this.slopeArray = s3.f373b;
        this.arcSpline = s3.f374c;
    }
}
