package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0011\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u001e\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\u001c\u0010\"\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010&\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010)\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\u001c\u0010-\u001a\u00020*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R$\u00104\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010:\u001a\u0004\u0018\u0001058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/i1;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "r", "()Landroid/graphics/Paint;", "", "a", "()F", "c", "(F)V", "alpha", "Landroidx/compose/ui/graphics/i0;", "g", "()J", "o", "(J)V", "color", "Landroidx/compose/ui/graphics/x;", "j", "()I", "d", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/j1;", "getStyle-TiuSbCo", "u", "style", "w", "v", "strokeWidth", "Landroidx/compose/ui/graphics/z1;", "m", "k", "strokeCap", "Landroidx/compose/ui/graphics/a2;", "p", "n", "strokeJoin", "q", "t", "strokeMiterLimit", "Landroidx/compose/ui/graphics/t0;", "A", "l", "filterQuality", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "s", "()Landroid/graphics/Shader;", "z", "(Landroid/graphics/Shader;)V", "shader", "Landroidx/compose/ui/graphics/j0;", "e", "()Landroidx/compose/ui/graphics/j0;", "f", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "Landroidx/compose/ui/graphics/l1;", "y", "()Landroidx/compose/ui/graphics/l1;", "x", "(Landroidx/compose/ui/graphics/l1;)V", "pathEffect", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface i1 {
    int A();

    float a();

    void c(float f6);

    void d(int i6);

    j0 e();

    void f(j0 j0Var);

    long g();

    int j();

    void k(int i6);

    void l(int i6);

    int m();

    void n(int i6);

    void o(long j6);

    int p();

    float q();

    Paint r();

    Shader s();

    void t(float f6);

    void u(int i6);

    void v(float f6);

    float w();

    void x(l1 l1Var);

    l1 y();

    void z(Shader shader);
}
