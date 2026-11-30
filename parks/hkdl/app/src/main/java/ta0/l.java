package ta0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.playcore_age_signals.zzd;
import com.google.android.gms.internal.playcore_age_signals.zzj;
import com.google.android.gms.internal.playcore_age_signals.zzo;
import com.google.android.gms.internal.playcore_age_signals.zzr;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class l {
    private static final zzd d = new zzd("AgeSignalsService");
    private final Handler a = new Handler(Looper.getMainLooper());
    private final Context b;
    final zzo c;

    /* JADX WARN: Type inference failed for: r6v0, types: [ta0.i] */
    public l(Context context) {
        this.b = context;
        if (zzr.zza(context)) {
            this.c = new zzo(context, d, "AgeSignalsService", f.a, (i) new Object() { // from class: ta0.i
            }, (zzj) null);
        } else {
            this.c = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore.version.code", 4);
        return bundle;
    }

    private static Task e(int i) {
        d.zza("onError(%d)", new Object[]{Integer.valueOf(i)});
        return Tasks.forException(new a(i));
    }

    private final boolean f() {
        try {
            return ((long) this.b.getPackageManager().getPackageInfo("com.android.vending", 0).versionCode) >= 85222500;
        } catch (PackageManager.NameNotFoundException e) {
            d.zzb(e, "Phonesky not found.", new Object[0]);
            return false;
        }
    }

    public final Task c(d dVar) {
        zzo zzoVar = this.c;
        if (zzoVar == null) {
            return e(-2);
        }
        if (!f()) {
            return e(-6);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzoVar.zzt(new j(this, taskCompletionSource, taskCompletionSource, dVar), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
