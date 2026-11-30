package a0;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, d2 = {"La0/w;", "", "", "arcModes", "", "timePoints", "", "y", "<init>", "([I[F[[F)V", "", "time", "v", "", "a", "(F[F)V", "b", "La0/w$a;", "[[La0/w$a;", "arcs", "", "Z", "isExtrapolate", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArcSpline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline\n+ 2 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,393:1\n222#2:394\n225#2:395\n273#2:396\n277#2:397\n273#2:398\n277#2:399\n222#2:410\n225#2:411\n65#3,10:400\n*S KotlinDebug\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline\n*L\n115#1:394\n116#1:395\n119#1:396\n120#1:397\n145#1:398\n146#1:399\n174#1:410\n175#1:411\n162#1:400,10\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a[][] arcs;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isExtrapolate = true;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u000fJ\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u000fJ/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0014\u0010,\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001cR\u0014\u0010.\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001cR\u0014\u00102\u001a\u00020/8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001cR\u0014\u00106\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001c¨\u00067"}, d2 = {"La0/w$a;", "", "", "mode", "", "time1", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "v", "j", "(F)F", "time", "", "k", "(F)V", "d", "()F", "e", "f", "g", "c", "(FFFF)V", "a", "F", "h", "b", "i", "arcDistance", "tmpSinAngle", "tmpCosAngle", "", "[F", "lut", "oneOverDeltaTime", "l", "arcVelocity", "m", "vertical", "n", "ellipseA", "o", "ellipseB", "", "p", "Z", "isLinear", "q", "ellipseCenterX", "r", "ellipseCenterY", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArcSpline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n+ 2 ArcSpline.jvm.kt\nandroidx/compose/animation/core/ArcSpline_jvmKt\n*L\n1#1,393:1\n268#1,2:394\n21#2:396\n26#2:397\n*S KotlinDebug\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n*L\n262#1:394,2\n334#1:396\n353#1:397\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float time1;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final float time2;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final float x1;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final float y1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final float x2;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final float y2;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private float arcDistance;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private float tmpSinAngle;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private float tmpCosAngle;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final float[] lut;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final float oneOverDeltaTime;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final float arcVelocity;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final float vertical;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        @JvmField
        public final float ellipseA;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        @JvmField
        public final float ellipseB;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        @JvmField
        public final boolean isLinear;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        @JvmField
        public final float ellipseCenterX;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        @JvmField
        public final float ellipseCenterY;

        public a(int i6, float f6, float f7, float f8, float f9, float f10, float f11) {
            this.time1 = f6;
            this.time2 = f7;
            this.x1 = f8;
            this.y1 = f9;
            this.x2 = f10;
            this.y2 = f11;
            float f12 = f10 - f8;
            float f13 = f11 - f9;
            boolean z5 = true;
            boolean z6 = i6 == 1 || (i6 == 4 ? f13 > 0.0f : !(i6 != 5 || f13 >= 0.0f));
            float f14 = z6 ? -1.0f : 1.0f;
            this.vertical = f14;
            float f15 = 1 / (f7 - f6);
            this.oneOverDeltaTime = f15;
            this.lut = new float[101];
            boolean z7 = i6 == 3;
            if (z7 || Math.abs(f12) < 0.001f || Math.abs(f13) < 0.001f) {
                float fHypot = (float) Math.hypot(f13, f12);
                this.arcDistance = fHypot;
                this.arcVelocity = fHypot * f15;
                this.ellipseCenterX = f12 * f15;
                this.ellipseCenterY = f13 * f15;
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
            } else {
                this.ellipseA = f12 * f14;
                this.ellipseB = f13 * (-f14);
                this.ellipseCenterX = z6 ? f10 : f8;
                this.ellipseCenterY = z6 ? f9 : f11;
                c(f8, f9, f10, f11);
                this.arcVelocity = this.arcDistance * f15;
                z5 = z7;
            }
            this.isLinear = z5;
        }

        private final float j(float v5) {
            if (v5 <= 0.0f) {
                return 0.0f;
            }
            if (v5 >= 1.0f) {
                return 1.0f;
            }
            float f6 = v5 * 100;
            int i6 = (int) f6;
            float f7 = f6 - i6;
            float[] fArr = this.lut;
            float f8 = fArr[i6];
            return f8 + (f7 * (fArr[i6 + 1] - f8));
        }

        public final void c(float x5, float y5, float x6, float y6) {
            float f6;
            float f7;
            float fHypot;
            float f8 = x6 - x5;
            float f9 = y5 - y6;
            float[] fArr = x.f444a;
            int length = fArr.length - 1;
            float f10 = length;
            float[] fArr2 = this.lut;
            if (1 <= length) {
                float f11 = f9;
                int i6 = 1;
                fHypot = 0.0f;
                float f12 = 0.0f;
                while (true) {
                    f7 = 0.0f;
                    double radians = (float) Math.toRadians((((double) i6) * 90.0d) / ((double) length));
                    float fSin = ((float) Math.sin(radians)) * f8;
                    float fCos = ((float) Math.cos(radians)) * f9;
                    f6 = f10;
                    fHypot += (float) Math.hypot(fSin - f12, fCos - f11);
                    fArr[i6] = fHypot;
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    f11 = fCos;
                    f10 = f6;
                    f12 = fSin;
                }
            } else {
                f6 = f10;
                f7 = 0.0f;
                fHypot = 0.0f;
            }
            this.arcDistance = fHypot;
            if (1 <= length) {
                int i7 = 1;
                while (true) {
                    fArr[i7] = fArr[i7] / fHypot;
                    if (i7 == length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            int length2 = fArr2.length;
            for (int i8 = 0; i8 < length2; i8++) {
                float f13 = i8 / 100.0f;
                int iBinarySearch$default = ArraysKt.binarySearch$default(fArr, f13, 0, 0, 6, (Object) null);
                if (iBinarySearch$default >= 0) {
                    fArr2[i8] = iBinarySearch$default / f6;
                } else {
                    if (iBinarySearch$default == -1) {
                        fArr2[i8] = f7;
                    } else {
                        int i9 = -iBinarySearch$default;
                        int i10 = i9 - 2;
                        float f14 = i10;
                        float f15 = fArr[i10];
                        fArr2[i8] = (f14 + ((f13 - f15) / (fArr[i9 - 1] - f15))) / f6;
                    }
                }
            }
        }

        public final float d() {
            float f6 = this.ellipseA * this.tmpCosAngle;
            return f6 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f6, (-this.ellipseB) * this.tmpSinAngle)));
        }

        public final float e() {
            float f6 = this.ellipseA * this.tmpCosAngle;
            float f7 = (-this.ellipseB) * this.tmpSinAngle;
            return f7 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f6, f7)));
        }

        public final float f(float time) {
            float f6 = (time - this.time1) * this.oneOverDeltaTime;
            float f7 = this.x1;
            return f7 + (f6 * (this.x2 - f7));
        }

        public final float g(float time) {
            float f6 = (time - this.time1) * this.oneOverDeltaTime;
            float f7 = this.y1;
            return f7 + (f6 * (this.y2 - f7));
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final float getTime1() {
            return this.time1;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final float getTime2() {
            return this.time2;
        }

        public final void k(float time) {
            double dJ = j((this.vertical == -1.0f ? this.time2 - time : time - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(dJ);
            this.tmpCosAngle = (float) Math.cos(dJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[PHI: r10
  0x0028: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public w(@NotNull int[] iArr, @NotNull float[] fArr, @NotNull float[][] fArr2) {
        int i6;
        int i7 = 1;
        int length = fArr.length - 1;
        a[][] aVarArr = new a[length][];
        int i8 = 1;
        int i9 = 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = iArr[i10];
            int i12 = 3;
            if (i11 == 0) {
                i6 = i12;
            } else if (i11 == i7) {
                i8 = i7;
                i6 = i8;
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        i12 = 4;
                        if (i11 != 4) {
                            i12 = 5;
                            if (i11 != 5) {
                                i6 = i9;
                            } else {
                                i6 = i12;
                            }
                        } else {
                            i6 = i12;
                        }
                    } else {
                        if (i8 != i7) {
                            i8 = i7;
                        }
                        i6 = i8;
                    }
                }
                i8 = 2;
                i6 = i8;
            }
            float[] fArr3 = fArr2[i10];
            int i13 = i10 + 1;
            float[] fArr4 = fArr2[i13];
            float f6 = fArr[i10];
            float f7 = fArr[i13];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            a[] aVarArr2 = new a[length2];
            int i14 = 0;
            while (i14 < length2) {
                int i15 = i14 * 2;
                int i16 = i14;
                int i17 = i15 + 1;
                aVarArr2[i16] = new a(i6, f6, f7, fArr3[i15], fArr3[i17], fArr4[i15], fArr4[i17]);
                i14 = i16 + 1;
            }
            aVarArr[i10] = aVarArr2;
            i10 = i13;
            i9 = i6;
            i7 = 1;
        }
        this.arcs = aVarArr;
    }

    public final void a(float time, @NotNull float[] v5) {
        a[][] aVarArr = this.arcs;
        int length = aVarArr.length - 1;
        int i6 = 0;
        float time1 = aVarArr[0][0].getTime1();
        float time2 = aVarArr[length][0].getTime2();
        int length2 = v5.length;
        if (!this.isExtrapolate) {
            time = Math.min(Math.max(time, time1), time2);
        } else if (time < time1 || time > time2) {
            if (time > time2) {
                time1 = time2;
            } else {
                length = 0;
            }
            float f6 = time - time1;
            int i7 = 0;
            while (i6 < length2 - 1) {
                a aVar = aVarArr[length][i7];
                if (aVar.isLinear) {
                    v5[i6] = aVar.f(time1) + (aVar.ellipseCenterX * f6);
                    v5[i6 + 1] = aVar.g(time1) + (aVar.ellipseCenterY * f6);
                } else {
                    aVar.k(time1);
                    v5[i6] = aVar.ellipseCenterX + (aVar.ellipseA * aVar.tmpSinAngle) + (aVar.d() * f6);
                    v5[i6 + 1] = aVar.ellipseCenterY + (aVar.ellipseB * aVar.tmpCosAngle) + (aVar.e() * f6);
                }
                i6 += 2;
                i7++;
            }
            return;
        }
        boolean z5 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < length2 - 1) {
                a aVar2 = aVarArr2[i9];
                if (time <= aVar2.getTime2()) {
                    if (aVar2.isLinear) {
                        v5[i8] = aVar2.f(time);
                        v5[i8 + 1] = aVar2.g(time);
                    } else {
                        aVar2.k(time);
                        v5[i8] = aVar2.ellipseCenterX + (aVar2.ellipseA * aVar2.tmpSinAngle);
                        v5[i8 + 1] = aVar2.ellipseCenterY + (aVar2.ellipseB * aVar2.tmpCosAngle);
                    }
                    z5 = true;
                }
                i8 += 2;
                i9++;
            }
            if (z5) {
                return;
            }
        }
    }

    public final void b(float time, @NotNull float[] v5) {
        a[][] aVarArr = this.arcs;
        float time1 = aVarArr[0][0].getTime1();
        float time2 = aVarArr[aVarArr.length - 1][0].getTime2();
        if (time < time1) {
            time = time1;
        }
        if (time <= time2) {
            time2 = time;
        }
        int length = v5.length;
        boolean z5 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < length - 1) {
                a aVar = aVarArr2[i7];
                if (time2 <= aVar.getTime2()) {
                    if (aVar.isLinear) {
                        v5[i6] = aVar.ellipseCenterX;
                        v5[i6 + 1] = aVar.ellipseCenterY;
                    } else {
                        aVar.k(time2);
                        v5[i6] = aVar.d();
                        v5[i6 + 1] = aVar.e();
                    }
                    z5 = true;
                }
                i6 += 2;
                i7++;
            }
            if (z5) {
                return;
            }
        }
    }
}
