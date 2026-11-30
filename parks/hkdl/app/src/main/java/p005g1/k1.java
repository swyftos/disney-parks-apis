package p005g1;

import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lg1/k1;", "", "Landroidx/compose/ui/graphics/k1;", "checkPath", "Landroidx/compose/ui/graphics/n1;", "pathMeasure", "pathToDraw", "<init>", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/n1;Landroidx/compose/ui/graphics/k1;)V", "a", "Landroidx/compose/ui/graphics/k1;", "()Landroidx/compose/ui/graphics/k1;", "b", "Landroidx/compose/ui/graphics/n1;", "()Landroidx/compose/ui/graphics/n1;", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.graphics.k1 checkPath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n1 pathMeasure;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.graphics.k1 pathToDraw;

    public k1() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.compose.ui.graphics.k1 getCheckPath() {
        return this.checkPath;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final n1 getPathMeasure() {
        return this.pathMeasure;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final androidx.compose.ui.graphics.k1 getPathToDraw() {
        return this.pathToDraw;
    }

    public k1(androidx.compose.ui.graphics.k1 k1Var, n1 n1Var, androidx.compose.ui.graphics.k1 k1Var2) {
        this.checkPath = k1Var;
        this.pathMeasure = n1Var;
        this.pathToDraw = k1Var2;
    }

    public /* synthetic */ k1(androidx.compose.ui.graphics.k1 k1Var, n1 n1Var, androidx.compose.ui.graphics.k1 k1Var2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? s.a() : k1Var, (i6 & 2) != 0 ? r.a() : n1Var, (i6 & 4) != 0 ? s.a() : k1Var2);
    }
}
