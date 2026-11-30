package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzdf {
    @NotNull
    public static final w0 zza(@NotNull Task task) {
        final x xVarC = z.c((f2) null, 1, (Object) null);
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                x xVar = xVarC;
                Exception exception = task2.getException();
                if (exception != null) {
                    xVar.a(exception);
                } else if (task2.isCanceled()) {
                    f2.a.b(xVar, (CancellationException) null, 1, (Object) null);
                } else {
                    xVar.D(task2.getResult());
                }
            }
        });
        return new zzde(xVarC);
    }
}
