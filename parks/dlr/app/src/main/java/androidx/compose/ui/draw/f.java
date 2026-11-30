package androidx.compose.ui.draw;

import androidx.collection.b1;
import androidx.collection.q0;
import androidx.compose.ui.graphics.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/draw/f;", "Landroidx/compose/ui/graphics/v0;", "<init>", "()V", "Lk2/c;", "b", "()Lk2/c;", "layer", "", "a", "(Lk2/c;)V", "d", "Landroidx/collection/q0;", "Landroidx/collection/q0;", "allocatedGraphicsLayers", "value", "Landroidx/compose/ui/graphics/v0;", "c", "()Landroidx/compose/ui/graphics/v0;", "e", "(Landroidx/compose/ui/graphics/v0;)V", "graphicsContext", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,475:1\n57#2,4:476\n57#2,4:481\n1#3:480\n287#4,6:485\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n*L\n209#1:476,4\n228#1:481,4\n234#1:485,6\n*E\n"})
final class f implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private q0<k2.c> allocatedGraphicsLayers;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v0 graphicsContext;

    @Override // androidx.compose.ui.graphics.v0
    public void a(@NotNull k2.c layer) {
        v0 v0Var = this.graphicsContext;
        if (v0Var != null) {
            v0Var.a(layer);
        }
    }

    @Override // androidx.compose.ui.graphics.v0
    @NotNull
    public k2.c b() {
        v0 v0Var = this.graphicsContext;
        if (!(v0Var != null)) {
            w2.a.b("GraphicsContext not provided");
        }
        k2.c cVarB = v0Var.b();
        q0<k2.c> q0Var = this.allocatedGraphicsLayers;
        if (q0Var == null) {
            this.allocatedGraphicsLayers = b1.g(cVarB);
            return cVarB;
        }
        q0Var.n(cVarB);
        return cVarB;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final v0 getGraphicsContext() {
        return this.graphicsContext;
    }

    public final void d() {
        q0<k2.c> q0Var = this.allocatedGraphicsLayers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i6 = q0Var._size;
            for (int i7 = 0; i7 < i6; i7++) {
                a((k2.c) objArr[i7]);
            }
            q0Var.u();
        }
    }

    public final void e(@Nullable v0 v0Var) {
        d();
        this.graphicsContext = v0Var;
    }
}
