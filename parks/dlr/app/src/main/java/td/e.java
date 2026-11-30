package td;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R+\u0010 \u001a\u00020\u000b8\u0000@\u0000X\u0080\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b!\u0010\u001f\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006#"}, d2 = {"Ltd/e;", "", "Ltd/d;", "settings", "<init>", "(Ltd/d;)V", "Landroid/graphics/Bitmap;", "graphic", "", "d", "(Landroid/graphics/Bitmap;)V", "Lh2/e;", "offset", "", "orientation", "e", "(JI)V", "Ln1/b2;", "Landroidx/compose/ui/graphics/z0;", "a", "Ln1/b2;", "_currentGraphic", "Ln1/v4;", "b", "Ln1/v4;", "()Ln1/v4;", "currentGraphic", "c", "J", "()J", "setLandscapeOffSet-k-4lQ0M$core_phoneRelease", "(J)V", "landscapeOffSet", "setPortraitOffSet-k-4lQ0M$core_phoneRelease", "portraitOffSet", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b2<z0> _currentGraphic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final v4<z0> currentGraphic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long landscapeOffSet;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long portraitOffSet;

    public e(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "settings");
        b2<z0> b2VarI = j4.i(j.c(dVar.getInitialGraphic()), (i4) null, 2, (Object) null);
        this._currentGraphic = b2VarI;
        this.currentGraphic = b2VarI;
        h2.e.a aVar = h2.e.b;
        this.landscapeOffSet = aVar.b();
        this.portraitOffSet = aVar.b();
    }

    @NotNull
    public final v4<z0> a() {
        return this.currentGraphic;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getLandscapeOffSet() {
        return this.landscapeOffSet;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getPortraitOffSet() {
        return this.portraitOffSet;
    }

    public final void d(@NotNull Bitmap graphic) {
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        this._currentGraphic.setValue(j.c(graphic));
    }

    public final void e(long offset, int orientation) {
        if (h2.e.m(offset) < 0.0f || h2.e.n(offset) < 0.0f) {
            return;
        }
        if (orientation == 2) {
            this.landscapeOffSet = offset;
        } else {
            this.portraitOffSet = offset;
        }
    }
}
