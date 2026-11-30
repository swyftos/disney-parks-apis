package rg;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lrg/c;", "Lrg/b;", "Li2/d;", "maybePainter", "Lcom/bumptech/glide/integration/compose/f;", "state", "<init>", "(Li2/d;Lcom/bumptech/glide/integration/compose/f;)V", "a", "Lcom/bumptech/glide/integration/compose/f;", "getState", "()Lcom/bumptech/glide/integration/compose/f;", "b", "Li2/d;", "()Li2/d;", "painter", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final com.bumptech.glide.integration.compose.f state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final i2.d painter;

    public c(i2.d dVar, com.bumptech.glide.integration.compose.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "state");
        this.state = fVar;
        this.painter = dVar == null ? new i2.c(i0.b.h(), (DefaultConstructorMarker) null) : dVar;
    }

    @Override // rg.b
    /* JADX INFO: renamed from: b, reason: from getter */
    public i2.d getPainter() {
        return this.painter;
    }

    @Override // rg.b
    public com.bumptech.glide.integration.compose.f getState() {
        return this.state;
    }
}
