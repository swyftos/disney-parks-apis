package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u0017*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\r\u001a\u0017\u0010\u001e\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u001e\u0010\u0014\u001a\u001f\u0010\u001f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001f\u0010\u0016\u001a\u0017\u0010!\u001a\u00020 *\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020 H\u0000¢\u0006\u0004\b#\u0010\r\u001a\u0017\u0010%\u001a\u00020$*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b%\u0010\"\u001a\u001f\u0010&\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010\r\u001a\u0017\u0010'\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b'\u0010\u0014\u001a\u001f\u0010(\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b(\u0010\u0016\u001a\u0017\u0010*\u001a\u00020)*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b*\u0010\"\u001a\u001f\u0010+\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010\r\u001a'\u0010.\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u000e\u0010\u000f\u001a\n\u0018\u00010,j\u0004\u0018\u0001`-H\u0000¢\u0006\u0004\b.\u0010/\u001a!\u00101\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b1\u00102*\n\u00103\"\u00020\u00032\u00020\u0003¨\u00064"}, d2 = {"Landroidx/compose/ui/graphics/i1;", "a", "()Landroidx/compose/ui/graphics/i1;", "Landroid/graphics/Paint;", "b", "(Landroid/graphics/Paint;)Landroidx/compose/ui/graphics/i1;", "j", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "Landroidx/compose/ui/graphics/x;", "mode", "", "l", "(Landroid/graphics/Paint;I)V", "Landroidx/compose/ui/graphics/j0;", "value", "n", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/j0;)V", "", "c", "(Landroid/graphics/Paint;)F", "k", "(Landroid/graphics/Paint;F)V", "Landroidx/compose/ui/graphics/i0;", "d", "(Landroid/graphics/Paint;)J", "m", "(Landroid/graphics/Paint;J)V", "Landroidx/compose/ui/graphics/j1;", "v", "i", "u", "Landroidx/compose/ui/graphics/z1;", "f", "(Landroid/graphics/Paint;)I", "r", "Landroidx/compose/ui/graphics/a2;", "g", "s", "h", "t", "Landroidx/compose/ui/graphics/t0;", "e", "o", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "q", "(Landroid/graphics/Paint;Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/l1;", "p", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/l1;)V", "NativePaint", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f5182c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5180a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f5181b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f5182c = iArr3;
        }
    }

    @NotNull
    public static final i1 a() {
        return new l();
    }

    @NotNull
    public static final i1 b(@NotNull Paint paint) {
        return new l(paint);
    }

    public static final float c(@NotNull Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final long d(@NotNull Paint paint) {
        return k0.b(paint.getColor());
    }

    public static final int e(@NotNull Paint paint) {
        return !paint.isFilterBitmap() ? t0.INSTANCE.b() : t0.INSTANCE.a();
    }

    public static final int f(@NotNull Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i6 = strokeCap == null ? -1 : a.f5181b[strokeCap.ordinal()];
        if (i6 == 1) {
            return z1.INSTANCE.a();
        }
        if (i6 != 2) {
            return i6 != 3 ? z1.INSTANCE.a() : z1.INSTANCE.c();
        }
        return z1.INSTANCE.b();
    }

    public static final int g(@NotNull Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i6 = strokeJoin == null ? -1 : a.f5182c[strokeJoin.ordinal()];
        if (i6 == 1) {
            return a2.INSTANCE.b();
        }
        if (i6 != 2) {
            return i6 != 3 ? a2.INSTANCE.b() : a2.INSTANCE.c();
        }
        return a2.INSTANCE.a();
    }

    public static final float h(@NotNull Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float i(@NotNull Paint paint) {
        return paint.getStrokeWidth();
    }

    @NotNull
    public static final Paint j() {
        return new Paint(7);
    }

    public static final void k(@NotNull Paint paint, float f6) {
        paint.setAlpha((int) Math.rint(f6 * 255.0f));
    }

    public static final void l(@NotNull Paint paint, int i6) {
        i2.f5167a.a(paint, i6);
    }

    public static final void m(@NotNull Paint paint, long j6) {
        paint.setColor(k0.j(j6));
    }

    public static final void n(@NotNull Paint paint, @Nullable j0 j0Var) {
        paint.setColorFilter(j0Var != null ? d.b(j0Var) : null);
    }

    public static final void o(@NotNull Paint paint, int i6) {
        paint.setFilterBitmap(!t0.f(i6, t0.INSTANCE.b()));
    }

    public static final void p(@NotNull Paint paint, @Nullable l1 l1Var) {
        o oVar = (o) l1Var;
        paint.setPathEffect(oVar != null ? oVar.getNativePathEffect() : null);
    }

    public static final void q(@NotNull Paint paint, @Nullable Shader shader) {
        paint.setShader(shader);
    }

    public static final void r(@NotNull Paint paint, int i6) {
        Paint.Cap cap;
        z1.Companion companion = z1.INSTANCE;
        if (z1.e(i6, companion.c())) {
            cap = Paint.Cap.SQUARE;
        } else if (z1.e(i6, companion.b())) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = z1.e(i6, companion.a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public static final void s(@NotNull Paint paint, int i6) {
        Paint.Join join;
        a2.Companion companion = a2.INSTANCE;
        if (a2.e(i6, companion.b())) {
            join = Paint.Join.MITER;
        } else if (a2.e(i6, companion.a())) {
            join = Paint.Join.BEVEL;
        } else {
            join = a2.e(i6, companion.c()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public static final void t(@NotNull Paint paint, float f6) {
        paint.setStrokeMiter(f6);
    }

    public static final void u(@NotNull Paint paint, float f6) {
        paint.setStrokeWidth(f6);
    }

    public static final void v(@NotNull Paint paint, int i6) {
        paint.setStyle(j1.d(i6, j1.INSTANCE.b()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
