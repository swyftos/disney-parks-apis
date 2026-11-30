package o0;

import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.x1;
import h2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006!"}, d2 = {"Lo0/a;", "Landroidx/compose/ui/graphics/x1;", "Lo0/b;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Lo0/b;Lo0/b;Lo0/b;Lo0/b;)V", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1;", "", "e", "(JFFFFLx3/t;)Landroidx/compose/ui/graphics/g1;", "c", "(Lo0/b;Lo0/b;Lo0/b;Lo0/b;)Lo0/a;", "all", "b", "(Lo0/b;)Lo0/a;", "Lo0/b;", "i", "()Lo0/b;", "h", "f", "d", "g", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCornerBasedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerBasedShape.kt\nandroidx/compose/foundation/shape/CornerBasedShape\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,119:1\n97#2,4:120\n*S KotlinDebug\n*F\n+ 1 CornerBasedShape.kt\nandroidx/compose/foundation/shape/CornerBasedShape\n*L\n62#1:120,4\n*E\n"})
public abstract class a implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b topStart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b topEnd;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b bottomEnd;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b bottomStart;

    public a(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
        this.topStart = bVar;
        this.topEnd = bVar2;
        this.bottomEnd = bVar3;
        this.bottomStart = bVar4;
    }

    public static /* synthetic */ a d(a aVar, b bVar, b bVar2, b bVar3, b bVar4, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i6 & 1) != 0) {
            bVar = aVar.topStart;
        }
        if ((i6 & 2) != 0) {
            bVar2 = aVar.topEnd;
        }
        if ((i6 & 4) != 0) {
            bVar3 = aVar.bottomEnd;
        }
        if ((i6 & 8) != 0) {
            bVar4 = aVar.bottomStart;
        }
        return aVar.c(bVar, bVar2, bVar3, bVar4);
    }

    @Override // androidx.compose.ui.graphics.x1
    @NotNull
    public final g1 a(long size, @NotNull t layoutDirection, @NotNull x3.d density) {
        float fB = this.topStart.b(size, density);
        float fB2 = this.topEnd.b(size, density);
        float fB3 = this.bottomEnd.b(size, density);
        float fB4 = this.bottomStart.b(size, density);
        float fJ = k.j(size);
        float f6 = fB + fB4;
        if (f6 > fJ) {
            float f7 = fJ / f6;
            fB *= f7;
            fB4 *= f7;
        }
        float f8 = fB2 + fB3;
        if (f8 > fJ) {
            float f9 = fJ / f8;
            fB2 *= f9;
            fB3 *= f9;
        }
        if (!(fB >= 0.0f && fB2 >= 0.0f && fB3 >= 0.0f && fB4 >= 0.0f)) {
            g0.e.a("Corner size in Px can't be negative(topStart = " + fB + ", topEnd = " + fB2 + ", bottomEnd = " + fB3 + ", bottomStart = " + fB4 + ")!");
        }
        return e(size, fB, fB2, fB3, fB4, layoutDirection);
    }

    @NotNull
    public final a b(@NotNull b all) {
        return c(all, all, all, all);
    }

    @NotNull
    public abstract a c(@NotNull b topStart, @NotNull b topEnd, @NotNull b bottomEnd, @NotNull b bottomStart);

    @NotNull
    public abstract g1 e(long size, float topStart, float topEnd, float bottomEnd, float bottomStart, @NotNull t layoutDirection);

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getBottomEnd() {
        return this.bottomEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final b getBottomStart() {
        return this.bottomStart;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final b getTopEnd() {
        return this.topEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final b getTopStart() {
        return this.topStart;
    }
}
