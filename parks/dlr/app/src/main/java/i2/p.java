package i2;

import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Li2/p;", "Li2/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/i0;", "n", "(FFFFLi2/c;)J", "b", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lab.kt\nandroidx/compose/ui/graphics/colorspace/Lab\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,133:1\n65#2,10:134\n65#2,10:144\n65#2,10:154\n65#2,10:164\n65#2,10:174\n65#2,10:187\n65#2,10:197\n65#2,10:207\n65#2,10:217\n65#2,10:227\n65#2,10:237\n65#2,10:247\n65#2,10:257\n53#3,3:184\n*S KotlinDebug\n*F\n+ 1 Lab.kt\nandroidx/compose/ui/graphics/colorspace/Lab\n*L\n39#1:134,10\n40#1:144,10\n41#1:154,10\n58#1:164,10\n59#1:174,10\n70#1:187,10\n71#1:197,10\n98#1:207,10\n99#1:217,10\n100#1:227,10\n119#1:237,10\n120#1:247,10\n121#1:257,10\n66#1:184,3\n*E\n"})
public final class p extends c {
    public p(@NotNull String str, int i6) {
        super(str, b.INSTANCE.a(), i6, null);
    }

    @Override // i2.c
    @NotNull
    public float[] b(@NotNull float[] v5) {
        float f6 = v5[0];
        o oVar = o.f16087a;
        float f7 = f6 / oVar.c()[0];
        float f8 = v5[1] / oVar.c()[1];
        float f9 = v5[2] / oVar.c()[2];
        float fCbrt = f7 > 0.008856452f ? (float) Math.cbrt(f7) : (f7 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f8 > 0.008856452f ? (float) Math.cbrt(f8) : (f8 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f9 > 0.008856452f ? (float) Math.cbrt(f9) : (f9 * 7.787037f) + 0.13793103f;
        float f10 = (116.0f * fCbrt2) - 16.0f;
        float f11 = (fCbrt - fCbrt2) * 500.0f;
        float f12 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        v5[0] = f10;
        if (f11 < -128.0f) {
            f11 = -128.0f;
        }
        if (f11 > 128.0f) {
            f11 = 128.0f;
        }
        v5[1] = f11;
        if (f12 < -128.0f) {
            f12 = -128.0f;
        }
        v5[2] = f12 <= 128.0f ? f12 : 128.0f;
        return v5;
    }

    @Override // i2.c
    public float e(int component) {
        return component == 0 ? 100.0f : 128.0f;
    }

    @Override // i2.c
    public float f(int component) {
        return component == 0 ? 0.0f : -128.0f;
    }

    @Override // i2.c
    public long j(float v5, float v6, float v7) {
        if (v5 < 0.0f) {
            v5 = 0.0f;
        }
        if (v5 > 100.0f) {
            v5 = 100.0f;
        }
        if (v6 < -128.0f) {
            v6 = -128.0f;
        }
        if (v6 > 128.0f) {
            v6 = 128.0f;
        }
        float f6 = (v5 + 16.0f) / 116.0f;
        float f7 = (v6 * 0.002f) + f6;
        float f8 = f7 > 0.20689656f ? f7 * f7 * f7 : (f7 - 0.13793103f) * 0.12841855f;
        float f9 = f6 > 0.20689656f ? f6 * f6 * f6 : (f6 - 0.13793103f) * 0.12841855f;
        o oVar = o.f16087a;
        return (((long) Float.floatToRawIntBits(f8 * oVar.c()[0])) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f9 * oVar.c()[1])));
    }

    @Override // i2.c
    @NotNull
    public float[] l(@NotNull float[] v5) {
        float f6 = v5[0];
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > 100.0f) {
            f6 = 100.0f;
        }
        v5[0] = f6;
        float f7 = v5[1];
        if (f7 < -128.0f) {
            f7 = -128.0f;
        }
        if (f7 > 128.0f) {
            f7 = 128.0f;
        }
        v5[1] = f7;
        float f8 = v5[2];
        float f9 = f8 >= -128.0f ? f8 : -128.0f;
        float f10 = f9 <= 128.0f ? f9 : 128.0f;
        v5[2] = f10;
        float f11 = (f6 + 16.0f) / 116.0f;
        float f12 = (f7 * 0.002f) + f11;
        float f13 = f11 - (f10 * 0.005f);
        float f14 = f12 > 0.20689656f ? f12 * f12 * f12 : (f12 - 0.13793103f) * 0.12841855f;
        float f15 = f11 > 0.20689656f ? f11 * f11 * f11 : (f11 - 0.13793103f) * 0.12841855f;
        float f16 = f13 > 0.20689656f ? f13 * f13 * f13 : (f13 - 0.13793103f) * 0.12841855f;
        o oVar = o.f16087a;
        v5[0] = f14 * oVar.c()[0];
        v5[1] = f15 * oVar.c()[1];
        v5[2] = f16 * oVar.c()[2];
        return v5;
    }

    @Override // i2.c
    public float m(float v5, float v6, float v7) {
        if (v5 < 0.0f) {
            v5 = 0.0f;
        }
        if (v5 > 100.0f) {
            v5 = 100.0f;
        }
        if (v7 < -128.0f) {
            v7 = -128.0f;
        }
        if (v7 > 128.0f) {
            v7 = 128.0f;
        }
        float f6 = ((v5 + 16.0f) / 116.0f) - (v7 * 0.005f);
        return (f6 > 0.20689656f ? f6 * f6 * f6 : 0.12841855f * (f6 - 0.13793103f)) * o.f16087a.c()[2];
    }

    @Override // i2.c
    public long n(float x5, float y5, float z5, float a6, @NotNull c colorSpace) {
        o oVar = o.f16087a;
        float f6 = x5 / oVar.c()[0];
        float f7 = y5 / oVar.c()[1];
        float f8 = z5 / oVar.c()[2];
        float fCbrt = f6 > 0.008856452f ? (float) Math.cbrt(f6) : (f6 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f7 > 0.008856452f ? (float) Math.cbrt(f7) : (f7 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f8 > 0.008856452f ? (float) Math.cbrt(f8) : (f8 * 7.787037f) + 0.13793103f;
        float f9 = (116.0f * fCbrt2) - 16.0f;
        float f10 = (fCbrt - fCbrt2) * 500.0f;
        float f11 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f9 < 0.0f) {
            f9 = 0.0f;
        }
        if (f9 > 100.0f) {
            f9 = 100.0f;
        }
        if (f10 < -128.0f) {
            f10 = -128.0f;
        }
        if (f10 > 128.0f) {
            f10 = 128.0f;
        }
        if (f11 < -128.0f) {
            f11 = -128.0f;
        }
        return k0.a(f9, f10, f11 <= 128.0f ? f11 : 128.0f, a6, colorSpace);
    }
}
