package ta0;

import android.os.RemoteException;
import com.google.android.gms.internal.playcore_age_signals.zze;
import com.google.android.gms.internal.playcore_age_signals.zzp;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class j extends zze {
    final /* synthetic */ TaskCompletionSource a;
    final /* synthetic */ d b;
    final /* synthetic */ l c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(l lVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, d dVar) {
        super(taskCompletionSource);
        this.a = taskCompletionSource2;
        this.b = dVar;
        Objects.requireNonNull(lVar);
        this.c = lVar;
    }

    public final void zza(Exception exc) {
        if (exc instanceof zzp) {
            super.zza(new a(-5));
        } else {
            super.zza(exc);
        }
    }

    protected final void zzb() {
        try {
            l lVar = this.c;
            ((ua0.a) lVar.c.zze()).r(lVar.b.getPackageName(), l.b(), new k(lVar, this.a));
        } catch (RemoteException e) {
            l.d.zzb(e, "checkAgeSignals(%s)", new Object[]{this.b});
            this.a.trySetException(new a(-100));
        }
    }
}
