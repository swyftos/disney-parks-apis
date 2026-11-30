package com.bumptech.glide.integration.compose;

import k1.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bumptech/glide/integration/compose/g;", "Lrg/e;", "Lk1/o1;", "Lcom/bumptech/glide/integration/compose/f;", "state", "Li2/d;", "painter", "<init>", "(Lk1/o1;Lk1/o1;)V", "", "model", "requestState", "", "a", "(Ljava/lang/Object;Li2/d;Lcom/bumptech/glide/integration/compose/f;)V", "Lk1/o1;", "getState", "()Lk1/o1;", "b", "getPainter", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class g implements rg.e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final o1<f> state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final o1<i2.d> painter;

    public g(o1<f> o1Var, o1<i2.d> o1Var2) {
        Intrinsics.checkNotNullParameter(o1Var, "state");
        Intrinsics.checkNotNullParameter(o1Var2, "painter");
        this.state = o1Var;
        this.painter = o1Var2;
    }

    @Override // rg.e
    public void a(Object model, i2.d painter, f requestState) {
        Intrinsics.checkNotNullParameter(requestState, "requestState");
        this.state.setValue(requestState);
        this.painter.setValue(painter);
    }
}
