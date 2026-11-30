package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/t1;", "Landroidx/compose/ui/graphics/a0;", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "c", "()Landroidx/compose/ui/graphics/h2;", "Lh2/k;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/i1;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/i1;F)V", "Landroidx/compose/ui/graphics/h2;", "internalTransformShader", "d", "J", "createdSize", "Landroidx/compose/ui/graphics/e1;", "value", "e", "[F", "getTransform-3i98HWw", "()[F", "setTransform-Q8lPUPs", "([F)V", "transform", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/ShaderBrush\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,742:1\n1#2:743\n*E\n"})
public abstract class t1 extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h2 internalTransformShader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long createdSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private float[] transform;

    public t1() {
        super(null);
        this.createdSize = h2.k.INSTANCE.a();
    }

    private final h2 c() {
        h2 h2Var = this.internalTransformShader;
        if (h2Var != null) {
            return h2Var;
        }
        h2 h2Var2 = new h2();
        this.internalTransformShader = h2Var2;
        return h2Var2;
    }

    @Override // androidx.compose.ui.graphics.a0
    public final void a(long size, @NotNull i1 p6, float alpha) {
        h2 h2VarC = this.internalTransformShader;
        if (h2VarC == null || !h2.k.h(this.createdSize, size)) {
            if (h2.k.m(size)) {
                this.internalTransformShader = null;
                this.createdSize = h2.k.INSTANCE.a();
                h2VarC = null;
            } else {
                h2VarC = c();
                float[] fArr = this.transform;
                if (fArr != null) {
                    h2VarC.d(fArr);
                }
                h2VarC.c(b(size));
                this.internalTransformShader = h2VarC;
                this.createdSize = size;
            }
        }
        long jF = p6.f();
        i0.Companion companion = i0.INSTANCE;
        if (!i0.s(jF, companion.a())) {
            p6.l(companion.a());
        }
        if (!Intrinsics.areEqual(p6.p(), h2VarC != null ? h2VarC.getShader() : null)) {
            p6.w(h2VarC != null ? h2VarC.getShader() : null);
        }
        if (p6.a() == alpha) {
            return;
        }
        p6.c(alpha);
    }

    @NotNull
    public abstract Shader b(long size);
}
