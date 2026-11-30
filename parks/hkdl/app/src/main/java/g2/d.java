package g2;

import androidx.compose.ui.graphics.c0;
import kotlin.Metadata;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Lg2/d;", "", "Le2/k;", "b", "()J", "f", "(J)V", "size", "Landroidx/compose/ui/graphics/c0;", "_", "e", "()Landroidx/compose/ui/graphics/c0;", "j", "(Landroidx/compose/ui/graphics/c0;)V", "canvas", "Lg2/h;", "i", "()Lg2/h;", "transform", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "c", "(Lu3/t;)V", "layoutDirection", "Lu3/d;", "getDensity", "()Lu3/d;", "d", "(Lu3/d;)V", "density", "Lh2/c;", "g", "()Lh2/c;", "h", "(Lh2/c;)V", "graphicsLayer", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {
    long b();

    default void c(t tVar) {
    }

    default void d(u3.d dVar) {
    }

    default c0 e() {
        return i.f15661a;
    }

    void f(long j6);

    /* JADX INFO: renamed from: g */
    default h2.c getGraphicsLayer() {
        return null;
    }

    default u3.d getDensity() {
        return e.a();
    }

    default t getLayoutDirection() {
        return t.Ltr;
    }

    default void h(h2.c cVar) {
    }

    /* JADX INFO: renamed from: i */
    h getTransform();

    default void j(c0 c0Var) {
    }
}
