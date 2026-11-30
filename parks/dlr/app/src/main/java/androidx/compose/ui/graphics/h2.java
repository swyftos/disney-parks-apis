package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR:\u0010\u0016\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00102\u000e\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "", "<init>", "()V", "Landroid/graphics/Matrix;", "b", "()Landroid/graphics/Matrix;", "Landroidx/compose/ui/graphics/e1;", "matrix", "", "d", "([F)V", "a", "Landroid/graphics/Matrix;", "aMatrix", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "value", "Landroid/graphics/Shader;", "()Landroid/graphics/Shader;", "c", "(Landroid/graphics/Shader;)V", "shader", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidShader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidShader.android.kt\nandroidx/compose/ui/graphics/TransformShader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,235:1\n1#2:236\n*E\n"})
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Matrix aMatrix;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Shader shader;

    private final Matrix b() {
        Matrix matrix = this.aMatrix;
        if (matrix != null) {
            return matrix;
        }
        Matrix matrix2 = new Matrix();
        this.aMatrix = matrix2;
        return matrix2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Shader getShader() {
        return this.shader;
    }

    public final void c(@Nullable Shader shader) {
        Matrix matrix = this.aMatrix;
        if (matrix != null && shader != null) {
            shader.setLocalMatrix(matrix);
        }
        this.shader = shader;
    }

    public final void d(@Nullable float[] matrix) {
        Matrix matrix2;
        if (matrix == null) {
            matrix2 = null;
            this.aMatrix = null;
        } else {
            Matrix matrixB = b();
            k.a(matrixB, matrix);
            matrix2 = matrixB;
        }
        Shader shader = this.shader;
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }
}
