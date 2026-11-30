package kb0;

import android.os.Bundle;
import com.google.android.gms.internal.playcore_age_signals.zzd;
import com.google.android.gms.internal.playcore_age_signals.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes30.dex */
final class k extends lb0.b.a {
    final zzd a;
    final TaskCompletionSource b;
    final /* synthetic */ l c;

    k(l lVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(lVar);
        this.c = lVar;
        this.a = new zzd("OnCheckAgeSignalsCallback");
        this.b = taskCompletionSource;
    }

    @Override // lb0.b
    public final void i(Bundle bundle) {
        zzo zzoVar = this.c.c;
        TaskCompletionSource taskCompletionSource = this.b;
        zzoVar.zzu(taskCompletionSource);
        int i = bundle.getInt("error.code");
        this.a.zza("onError(%d)", Integer.valueOf(i));
        taskCompletionSource.trySetException(new a(i));
    }

    @Override // lb0.b
    public final void p(Bundle bundle) {
        zzo zzoVar = this.c.c;
        TaskCompletionSource taskCompletionSource = this.b;
        zzoVar.zzu(taskCompletionSource);
        this.a.zzc("onCompleteCheckAgeSignals", new Object[0]);
        taskCompletionSource.trySetResult(e.h(bundle));
    }
}
