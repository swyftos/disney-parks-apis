package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzdf {
    public static final w0 zza(Task task) {
        final x xVarB = z.b((f2) null, 1, (Object) null);
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            public final void onComplete(Task task2) {
                x xVar = xVarB;
                Exception exception = task2.getException();
                if (exception != null) {
                    xVar.a(exception);
                } else if (task2.isCanceled()) {
                    f2.a.b(xVar, (CancellationException) null, 1, (Object) null);
                } else {
                    xVar.s(task2.getResult());
                }
            }
        });
        return new zzde(xVarB);
    }
}
