package cb;

import androidx.compose.ui.graphics.j0;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcb/i;", "Lcb/b;", "Li2/d;", "painter", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "", "contentDescription", "<init>", "(Li2/d;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ZLjava/lang/String;)V", "h", "Li2/d;", "Q2", "()Li2/d;", "Y2", "(Li2/d;)V", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends b {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private i2.d painter;

    public i(i2.d dVar, y1.e eVar, u2.h hVar, float f, j0 j0Var, boolean z, String str) {
        super(eVar, hVar, f, j0Var, z, str, null);
        this.painter = dVar;
    }

    @Override // cb.b
    /* JADX INFO: renamed from: Q2, reason: from getter */
    public i2.d getPainter() {
        return this.painter;
    }

    public void Y2(i2.d dVar) {
        this.painter = dVar;
    }
}
