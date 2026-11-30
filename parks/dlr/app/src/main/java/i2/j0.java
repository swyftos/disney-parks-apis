package i2;

import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Li2/j0;", "Li2/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/i0;", "n", "(FFFFLi2/c;)J", "b", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nXyz.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Xyz.kt\nandroidx/compose/ui/graphics/colorspace/Xyz\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,74:1\n71#1:75\n71#1:86\n71#1:97\n71#1:108\n71#1:122\n71#1:133\n71#1:144\n71#1:155\n71#1:166\n65#2,10:76\n65#2,10:87\n65#2,10:98\n65#2,10:109\n65#2,10:123\n65#2,10:134\n65#2,10:145\n65#2,10:156\n65#2,10:167\n65#2,10:177\n53#3,3:119\n*S KotlinDebug\n*F\n+ 1 Xyz.kt\nandroidx/compose/ui/graphics/colorspace/Xyz\n*L\n38#1:75\n39#1:86\n40#1:97\n45#1:108\n49#1:122\n59#1:133\n63#1:144\n64#1:155\n65#1:166\n38#1:76,10\n39#1:87,10\n40#1:98,10\n45#1:109,10\n49#1:123,10\n59#1:134,10\n63#1:145,10\n64#1:156,10\n65#1:167,10\n71#1:177,10\n45#1:119,3\n*E\n"})
public final class j0 extends c {
    public j0(@NotNull String str, int i6) {
        super(str, b.INSTANCE.c(), i6, null);
    }

    @Override // i2.c
    @NotNull
    public float[] b(@NotNull float[] v5) {
        float f6 = v5[0];
        if (f6 < -2.0f) {
            f6 = -2.0f;
        }
        if (f6 > 2.0f) {
            f6 = 2.0f;
        }
        v5[0] = f6;
        float f7 = v5[1];
        if (f7 < -2.0f) {
            f7 = -2.0f;
        }
        if (f7 > 2.0f) {
            f7 = 2.0f;
        }
        v5[1] = f7;
        float f8 = v5[2];
        float f9 = f8 >= -2.0f ? f8 : -2.0f;
        v5[2] = f9 <= 2.0f ? f9 : 2.0f;
        return v5;
    }

    @Override // i2.c
    public float e(int component) {
        return 2.0f;
    }

    @Override // i2.c
    public float f(int component) {
        return -2.0f;
    }

    @Override // i2.c
    public long j(float v5, float v6, float v7) {
        if (v5 < -2.0f) {
            v5 = -2.0f;
        }
        if (v5 > 2.0f) {
            v5 = 2.0f;
        }
        if (v6 < -2.0f) {
            v6 = -2.0f;
        }
        return (((long) Float.floatToRawIntBits(v5)) << 32) | (((long) Float.floatToRawIntBits(v6 <= 2.0f ? v6 : 2.0f)) & 4294967295L);
    }

    @Override // i2.c
    @NotNull
    public float[] l(@NotNull float[] v5) {
        float f6 = v5[0];
        if (f6 < -2.0f) {
            f6 = -2.0f;
        }
        if (f6 > 2.0f) {
            f6 = 2.0f;
        }
        v5[0] = f6;
        float f7 = v5[1];
        if (f7 < -2.0f) {
            f7 = -2.0f;
        }
        if (f7 > 2.0f) {
            f7 = 2.0f;
        }
        v5[1] = f7;
        float f8 = v5[2];
        float f9 = f8 >= -2.0f ? f8 : -2.0f;
        v5[2] = f9 <= 2.0f ? f9 : 2.0f;
        return v5;
    }

    @Override // i2.c
    public float m(float v5, float v6, float v7) {
        if (v7 < -2.0f) {
            v7 = -2.0f;
        }
        if (v7 > 2.0f) {
            return 2.0f;
        }
        return v7;
    }

    @Override // i2.c
    public long n(float x5, float y5, float z5, float a6, @NotNull c colorSpace) {
        if (x5 < -2.0f) {
            x5 = -2.0f;
        }
        if (x5 > 2.0f) {
            x5 = 2.0f;
        }
        if (y5 < -2.0f) {
            y5 = -2.0f;
        }
        if (y5 > 2.0f) {
            y5 = 2.0f;
        }
        if (z5 < -2.0f) {
            z5 = -2.0f;
        }
        return k0.a(x5, y5, z5 <= 2.0f ? z5 : 2.0f, a6, colorSpace);
    }
}
