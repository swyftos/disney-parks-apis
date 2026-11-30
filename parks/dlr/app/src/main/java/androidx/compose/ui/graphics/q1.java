package androidx.compose.ui.graphics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\" \u0010\u0006\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "a", "Landroidx/compose/ui/graphics/x1;", "()Landroidx/compose/ui/graphics/x1;", "getRectangleShape$annotations", "()V", "RectangleShape", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final x1 f5201a = new a();

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/graphics/q1$a", "Landroidx/compose/ui/graphics/x1;", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1$b;", "b", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1$b;", "", "toString", "()Ljava/lang/String;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements x1 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.x1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g1.b a(long size, x3.t layoutDirection, x3.d density) {
            return new g1.b(h2.l.c(size));
        }

        public String toString() {
            return "RectangleShape";
        }
    }

    @NotNull
    public static final x1 a() {
        return f5201a;
    }
}
