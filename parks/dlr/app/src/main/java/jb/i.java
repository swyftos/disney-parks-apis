package jb;

import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljb/i;", "Ljb/b;", "Ll2/d;", "painter", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "", "contentDescription", "<init>", "(Ll2/d;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;ZLjava/lang/String;)V", "h", "Ll2/d;", "Q2", "()Ll2/d;", "Y2", "(Ll2/d;)V", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class i extends b {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private l2.d painter;

    public i(@NotNull l2.d dVar, @NotNull b2.e eVar, @NotNull x2.h hVar, float f, @Nullable j0 j0Var, boolean z, @Nullable String str) {
        super(eVar, hVar, f, j0Var, z, str, null);
        this.painter = dVar;
    }

    @Override // jb.b
    @NotNull
    /* JADX INFO: renamed from: Q2, reason: from getter */
    public l2.d getPainter() {
        return this.painter;
    }

    public void Y2(@NotNull l2.d dVar) {
        this.painter = dVar;
    }
}
