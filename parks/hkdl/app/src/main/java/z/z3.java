package z;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BE\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00101R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010-R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00106R\u0018\u00109\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00108R\u0018\u0010:\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0018\u0010;\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00108R\u0018\u0010=\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00106R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lz/z3;", "Lz/s;", "V", "Lz/t3;", "Landroidx/collection/p;", "timestamps", "Landroidx/collection/r;", "Lz/y3;", "keyframes", "", "durationMillis", "delayMillis", "Lz/e0;", "defaultEasing", "Lz/v;", "initialArcMode", "<init>", "(Landroidx/collection/p;Landroidx/collection/r;IILz/e0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "initialValue", "targetValue", "initialVelocity", "", "k", "(Lz/s;Lz/s;Lz/s;)V", "timeMillis", "", "i", "(I)F", "index", "", "asFraction", "j", "(IIZ)F", "h", "(I)I", "", "playTimeNanos", "e", "(JLz/s;Lz/s;Lz/s;)Lz/s;", "g", "a", "Landroidx/collection/p;", "b", "Landroidx/collection/r;", "c", "I", "()I", "d", "f", "Lz/e0;", "", "[I", "modes", "", "[F", "times", "Lz/s;", "valueVector", "velocityVector", "lastInitialValue", "l", "lastTargetValue", "m", "posArray", "n", "slopeArray", "Lz/w;", "o", "Lz/w;", "arcSpline", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,1038:1\n216#2,2:1039\n216#2,2:1041\n65#3:1043\n65#3:1044\n65#3:1045\n70#3:1047\n71#4:1046\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n246#1:1039,2\n259#1:1041,2\n301#1:1043\n304#1:1044\n335#1:1045\n469#1:1047\n418#1:1046\n*E\n"})
public final class z3<V extends s> implements t3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.p timestamps;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.r<VectorizedKeyframeSpecElementInfo<V>> keyframes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int delayMillis;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e0 defaultEasing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int initialArcMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int[] modes;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float[] times;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private V valueVector;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private V velocityVector;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private V lastInitialValue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private V lastTargetValue;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float[] posArray;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float[] slopeArray;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private w arcSpline;

    public /* synthetic */ z3(androidx.collection.p pVar, androidx.collection.r rVar, int i6, int i7, e0 e0Var, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, rVar, i6, i7, e0Var, i8);
    }

    private final int h(int timeMillis) {
        int iB = androidx.collection.p.b(this.timestamps, timeMillis, 0, 0, 6, null);
        return iB < -1 ? -(iB + 2) : iB;
    }

    private final float i(int timeMillis) {
        return j(h(timeMillis), timeMillis, false);
    }

    private final float j(int index, int timeMillis, boolean asFraction) {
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

    private final void k(V initialValue, V targetValue, V initialVelocity) {
        float[] fArr;
        boolean z6 = this.arcSpline != r3.f24390c;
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
                    z6 = true;
                }
                iArr[i9] = arcMode;
            }
            this.modes = iArr;
        }
        if (z6) {
            if (this.arcSpline != r3.f24390c && Intrinsics.areEqual(this.lastInitialValue, initialValue) && Intrinsics.areEqual(this.lastTargetValue, targetValue)) {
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

    @Override // z.t3
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getDurationMillis() {
        return this.durationMillis;
    }

    @Override // z.q3
    public V e(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        s sVarC;
        s sVarC2;
        int iE = (int) r3.e(this, playTimeNanos / 1000000);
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
        k(initialValue, targetValue, initialVelocity);
        V v6 = this.valueVector;
        Intrinsics.checkNotNull(v6);
        int i6 = 0;
        if (this.arcSpline != r3.f24390c) {
            float fI = i(iE);
            float[] fArr = this.posArray;
            this.arcSpline.a(fI, fArr);
            int length = fArr.length;
            while (i6 < length) {
                v6.e(i6, fArr[i6]);
                i6++;
            }
            return v6;
        }
        int iH = h(iE);
        float fJ = j(iH, iE, true);
        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB2 = this.keyframes.b(this.timestamps.e(iH));
        if (vectorizedKeyframeSpecElementInfoB2 != null && (sVarC2 = vectorizedKeyframeSpecElementInfoB2.c()) != null) {
            initialValue = (V) sVarC2;
        }
        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoB3 = this.keyframes.b(this.timestamps.e(iH + 1));
        if (vectorizedKeyframeSpecElementInfoB3 != null && (sVarC = vectorizedKeyframeSpecElementInfoB3.c()) != null) {
            targetValue = (V) sVarC;
        }
        int size = v6.getSize();
        while (i6 < size) {
            v6.e(i6, (initialValue.a(i6) * (1 - fJ)) + (targetValue.a(i6) * fJ));
            i6++;
        }
        return v6;
    }

    @Override // z.t3
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // z.q3
    public V g(long playTimeNanos, V initialValue, V targetValue, V initialVelocity) {
        long jE = r3.e(this, playTimeNanos / 1000000);
        if (jE < 0) {
            return initialVelocity;
        }
        k(initialValue, targetValue, initialVelocity);
        V v6 = this.velocityVector;
        Intrinsics.checkNotNull(v6);
        int i6 = 0;
        if (this.arcSpline != r3.f24390c) {
            float fI = i((int) jE);
            float[] fArr = this.slopeArray;
            this.arcSpline.b(fI, fArr);
            int length = fArr.length;
            while (i6 < length) {
                v6.e(i6, fArr[i6]);
                i6++;
            }
        } else {
            s sVarG = r3.g(this, jE - 1, initialValue, targetValue, initialVelocity);
            s sVarG2 = r3.g(this, jE, initialValue, targetValue, initialVelocity);
            int size = sVarG.getSize();
            while (i6 < size) {
                v6.e(i6, (sVarG.a(i6) - sVarG2.a(i6)) * 1000.0f);
                i6++;
            }
        }
        return v6;
    }

    private z3(androidx.collection.p pVar, androidx.collection.r<VectorizedKeyframeSpecElementInfo<V>> rVar, int i6, int i7, e0 e0Var, int i8) {
        this.timestamps = pVar;
        this.keyframes = rVar;
        this.durationMillis = i6;
        this.delayMillis = i7;
        this.defaultEasing = e0Var;
        this.initialArcMode = i8;
        this.modes = r3.f24388a;
        this.times = r3.f24389b;
        this.posArray = r3.f24389b;
        this.slopeArray = r3.f24389b;
        this.arcSpline = r3.f24390c;
    }
}
