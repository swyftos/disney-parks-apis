package jb;

import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljb/d;", "Ljb/b;", "Lib/e;", "painter", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "", "contentDescription", "Lib/j;", "constraintSizeResolver", "<init>", "(Lib/e;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;ZLjava/lang/String;Lib/j;)V", "", "v2", "()V", "w2", "x2", "h", "Lib/e;", "Y2", "()Lib/e;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class d extends b {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final n1.e painter;

    public d(@NotNull n1.e eVar, @NotNull b2.e eVar2, @NotNull x2.h hVar, float f, @Nullable j0 j0Var, boolean z, @Nullable String str, @Nullable n1.j jVar) {
        super(eVar2, hVar, f, j0Var, z, str, jVar);
        this.painter = eVar;
    }

    @Override // jb.b
    @NotNull
    /* JADX INFO: renamed from: Y2, reason: from getter */
    public n1.e getPainter() {
        return this.painter;
    }

    public void v2() {
        getPainter().I(l2());
        getPainter().d();
    }

    public void w2() {
        getPainter().f();
    }

    public void x2() {
        getPainter().K(null);
    }
}
