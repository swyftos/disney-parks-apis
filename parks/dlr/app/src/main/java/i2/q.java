package i2;

import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Li2/q;", "Li2/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/i0;", "n", "(FFFFLi2/c;)J", "b", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOklab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Oklab.kt\nandroidx/compose/ui/graphics/colorspace/Oklab\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,172:1\n65#2,10:173\n65#2,10:183\n65#2,10:193\n65#2,10:203\n65#2,10:213\n65#2,10:223\n65#2,10:241\n65#2,10:251\n65#2,10:261\n638#3:233\n653#3:234\n668#3:235\n638#3:236\n653#3:237\n638#3:271\n653#3:272\n668#3:273\n668#3:274\n638#3:275\n653#3:276\n668#3:277\n638#3:278\n653#3:279\n668#3:280\n53#4,3:238\n*S KotlinDebug\n*F\n+ 1 Oklab.kt\nandroidx/compose/ui/graphics/colorspace/Oklab\n*L\n39#1:173,10\n40#1:183,10\n41#1:193,10\n53#1:203,10\n54#1:213,10\n55#1:223,10\n72#1:241,10\n73#1:251,10\n74#1:261,10\n57#1:233\n58#1:234\n59#1:235\n65#1:236\n66#1:237\n76#1:271\n77#1:272\n78#1:273\n84#1:274\n96#1:275\n97#1:276\n98#1:277\n104#1:278\n105#1:279\n106#1:280\n68#1:238,3\n*E\n"})
public final class q extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final float[] f16100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final float[] f16101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final float[] f16102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final float[] f16103i;

    static {
        float[] transform = a.INSTANCE.a().getTransform();
        o oVar = o.f16087a;
        float[] fArrL = d.l(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, d.e(transform, oVar.b().c(), oVar.e().c()));
        f16100f = fArrL;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f16101g = fArr;
        f16102h = d.k(fArrL);
        f16103i = d.k(fArr);
    }

    public q(@NotNull String str, int i6) {
        super(str, b.INSTANCE.a(), i6, null);
    }

    @Override // i2.c
    @NotNull
    public float[] b(@NotNull float[] v5) {
        d.n(f16100f, v5);
        v5[0] = z3.c.a(v5[0]);
        v5[1] = z3.c.a(v5[1]);
        v5[2] = z3.c.a(v5[2]);
        d.n(f16101g, v5);
        return v5;
    }

    @Override // i2.c
    public float e(int component) {
        return component == 0 ? 1.0f : 0.5f;
    }

    @Override // i2.c
    public float f(int component) {
        return component == 0 ? 0.0f : -0.5f;
    }

    @Override // i2.c
    public long j(float v5, float v6, float v7) {
        if (v5 < 0.0f) {
            v5 = 0.0f;
        }
        if (v5 > 1.0f) {
            v5 = 1.0f;
        }
        if (v6 < -0.5f) {
            v6 = -0.5f;
        }
        if (v6 > 0.5f) {
            v6 = 0.5f;
        }
        if (v7 < -0.5f) {
            v7 = -0.5f;
        }
        float f6 = v7 <= 0.5f ? v7 : 0.5f;
        float[] fArr = f16103i;
        float f7 = (fArr[0] * v5) + (fArr[3] * v6) + (fArr[6] * f6);
        float f8 = (fArr[1] * v5) + (fArr[4] * v6) + (fArr[7] * f6);
        float f9 = (fArr[2] * v5) + (fArr[5] * v6) + (fArr[8] * f6);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float[] fArr2 = f16102h;
        return (((long) Float.floatToRawIntBits(((fArr2[0] * f10) + (fArr2[3] * f11)) + (fArr2[6] * f12))) << 32) | (((long) Float.floatToRawIntBits((fArr2[1] * f10) + (fArr2[4] * f11) + (fArr2[7] * f12))) & 4294967295L);
    }

    @Override // i2.c
    @NotNull
    public float[] l(@NotNull float[] v5) {
        float f6 = v5[0];
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        v5[0] = f6;
        float f7 = v5[1];
        if (f7 < -0.5f) {
            f7 = -0.5f;
        }
        if (f7 > 0.5f) {
            f7 = 0.5f;
        }
        v5[1] = f7;
        float f8 = v5[2];
        float f9 = f8 >= -0.5f ? f8 : -0.5f;
        v5[2] = f9 <= 0.5f ? f9 : 0.5f;
        d.n(f16103i, v5);
        float f10 = v5[0];
        v5[0] = f10 * f10 * f10;
        float f11 = v5[1];
        v5[1] = f11 * f11 * f11;
        float f12 = v5[2];
        v5[2] = f12 * f12 * f12;
        d.n(f16102h, v5);
        return v5;
    }

    @Override // i2.c
    public float m(float v5, float v6, float v7) {
        if (v5 < 0.0f) {
            v5 = 0.0f;
        }
        if (v5 > 1.0f) {
            v5 = 1.0f;
        }
        if (v6 < -0.5f) {
            v6 = -0.5f;
        }
        if (v6 > 0.5f) {
            v6 = 0.5f;
        }
        if (v7 < -0.5f) {
            v7 = -0.5f;
        }
        float f6 = v7 <= 0.5f ? v7 : 0.5f;
        float[] fArr = f16103i;
        float f7 = (fArr[0] * v5) + (fArr[3] * v6) + (fArr[6] * f6);
        float f8 = (fArr[1] * v5) + (fArr[4] * v6) + (fArr[7] * f6);
        float f9 = (fArr[2] * v5) + (fArr[5] * v6) + (fArr[8] * f6);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float[] fArr2 = f16102h;
        return (fArr2[2] * f10) + (fArr2[5] * f11) + (fArr2[8] * f9 * f9 * f9);
    }

    @Override // i2.c
    public long n(float x5, float y5, float z5, float a6, @NotNull c colorSpace) {
        float[] fArr = f16100f;
        float f6 = (fArr[0] * x5) + (fArr[3] * y5) + (fArr[6] * z5);
        float f7 = (fArr[1] * x5) + (fArr[4] * y5) + (fArr[7] * z5);
        float f8 = (fArr[2] * x5) + (fArr[5] * y5) + (fArr[8] * z5);
        float fA = z3.c.a(f6);
        float fA2 = z3.c.a(f7);
        float fA3 = z3.c.a(f8);
        float[] fArr2 = f16101g;
        return k0.a((fArr2[0] * fA) + (fArr2[3] * fA2) + (fArr2[6] * fA3), (fArr2[1] * fA) + (fArr2[4] * fA2) + (fArr2[7] * fA3), (fArr2[2] * fA) + (fArr2[5] * fA2) + (fArr2[8] * fA3), a6, colorSpace);
    }
}
