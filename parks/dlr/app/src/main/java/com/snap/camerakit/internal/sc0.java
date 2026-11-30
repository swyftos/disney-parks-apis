package com.snap.camerakit.internal;

import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sc0 implements mo2 {
    public final /* synthetic */ ix0 a;

    public sc0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ViewStub viewStub = (ViewStub) obj;
        vc0.j(viewStub, "it");
        Consumer consumer = (Consumer) this.a.b.get();
        if (consumer != null) {
            consumer.accept(viewStub);
        }
    }
}
