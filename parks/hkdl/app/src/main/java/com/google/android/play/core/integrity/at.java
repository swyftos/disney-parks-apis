package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.e0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class at {
    private final e0 a;
    private final e0 b;

    at(e0 e0Var, e0 e0Var2) {
        this.a = e0Var;
        this.b = e0Var2;
    }

    final as a(Activity activity, TaskCompletionSource taskCompletionSource, com.google.android.play.integrity.internal.f fVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        fVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, fVar);
    }
}
