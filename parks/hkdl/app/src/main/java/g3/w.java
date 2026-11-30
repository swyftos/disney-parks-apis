package g3;

import androidx.compose.ui.graphics.Shadow;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0016H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\rH&¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b1\u0010\u000bJ)\u00107\u001a\u0002062\u0006\u00102\u001a\u00020.2\u0006\u00104\u001a\u0002032\b\b\u0001\u00105\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020.2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b9\u0010:JO\u0010G\u001a\u0002062\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010HJW\u0010L\u001a\u0002062\u0006\u0010<\u001a\u00020;2\u0006\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010F\u001a\u00020EH&¢\u0006\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0014\u0010T\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010OR\u0014\u0010V\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010OR\u0014\u0010X\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010OR\u0014\u0010Z\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010OR\u0014\u0010]\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c\u0082\u0001\u0001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006fÀ\u0006\u0003"}, d2 = {"Lg3/w;", "", "", "start", "end", "Landroidx/compose/ui/graphics/k1;", "w", "(II)Landroidx/compose/ui/graphics/k1;", "offset", "Le2/g;", "r", "(I)Le2/g;", "lineIndex", "", "n", "(I)F", "t", "d", "q", "l", "j", "(I)I", "", "visibleEnd", "k", "(IZ)I", "A", "usePrimaryDirection", "x", "(IZ)F", "Lr3/i;", "c", "(I)Lr3/i;", "B", "vertical", "m", "(F)I", "Le2/e;", "position", "i", "(J)I", "rect", "Lg3/o2;", "granularity", "Lg3/s2;", "inclusionStrategy", "Lg3/x2;", "h", "(Le2/g;ILg3/s2;)J", "C", "range", "", "array", "arrayStart", "", "p", "(J[FI)V", "f", "(I)J", "Landroidx/compose/ui/graphics/c0;", "canvas", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lr3/k;", "textDecoration", "Lg2/g;", "drawStyle", "Landroidx/compose/ui/graphics/x;", "blendMode", "y", "(Landroidx/compose/ui/graphics/c0;JLandroidx/compose/ui/graphics/v1;Lr3/k;Lg2/g;I)V", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "e", "(Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/v1;Lr3/k;Lg2/g;I)V", "getWidth", "()F", "width", "getHeight", "height", "a", "minIntrinsicWidth", "b", "maxIntrinsicWidth", "g", "firstBaseline", "z", "lastBaseline", "v", "()Z", "didExceedMaxLines", "s", "()I", "lineCount", "", "D", "()Ljava/util/List;", "placeholderRects", "Lg3/b;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface w {
    static /* synthetic */ void o(w wVar, androidx.compose.ui.graphics.c0 c0Var, androidx.compose.ui.graphics.a0 a0Var, float f6, Shadow v1Var, r3.k kVar, g2.g gVar, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        if ((i7 & 4) != 0) {
            f6 = Float.NaN;
        }
        wVar.e(c0Var, a0Var, f6, (i7 & 8) != 0 ? null : v1Var, (i7 & 16) != 0 ? null : kVar, (i7 & 32) != 0 ? null : gVar, (i7 & 64) != 0 ? g2.f.INSTANCE.a() : i6);
    }

    static /* synthetic */ void u(w wVar, androidx.compose.ui.graphics.c0 c0Var, long j6, Shadow v1Var, r3.k kVar, g2.g gVar, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        wVar.y(c0Var, (i7 & 2) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j6, (i7 & 4) != 0 ? null : v1Var, (i7 & 8) != 0 ? null : kVar, (i7 & 16) == 0 ? gVar : null, (i7 & 32) != 0 ? g2.f.INSTANCE.a() : i6);
    }

    int A(int offset);

    r3.i B(int offset);

    e2.g C(int offset);

    List<e2.g> D();

    float a();

    float b();

    r3.i c(int offset);

    float d(int lineIndex);

    void e(androidx.compose.ui.graphics.c0 canvas, androidx.compose.ui.graphics.a0 brush, float alpha, Shadow shadow, r3.k textDecoration, g2.g drawStyle, int blendMode);

    long f(int offset);

    float g();

    float getHeight();

    float getWidth();

    long h(e2.g rect, int granularity, s2 inclusionStrategy);

    int i(long position);

    int j(int lineIndex);

    int k(int lineIndex, boolean visibleEnd);

    float l(int lineIndex);

    int m(float vertical);

    float n(int lineIndex);

    void p(long range, float[] array, int arrayStart);

    float q(int lineIndex);

    e2.g r(int offset);

    int s();

    float t(int lineIndex);

    boolean v();

    androidx.compose.ui.graphics.k1 w(int start, int end);

    float x(int offset, boolean usePrimaryDirection);

    void y(androidx.compose.ui.graphics.c0 canvas, long color, Shadow shadow, r3.k textDecoration, g2.g drawStyle, int blendMode);

    float z();
}
