package com.google.android.play.core.assetpacks;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class t extends q {
    final /* synthetic */ b0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(b0 b0Var, TaskCompletionSource taskCompletionSource) {
        super(b0Var, taskCompletionSource);
        this.c = b0Var;
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void E(List list) {
        super.E(list);
        this.a.trySetResult(b0.z(this.c, list));
    }
}
