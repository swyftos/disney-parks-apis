package ia;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.p000work.a0;
import androidx.p000work.b0;
import androidx.p000work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import na.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SuppressLint({"ClassVerificationFailure"})
class d {
    private static final String d = a0.i("SystemJobInfoConverter");
    private final ComponentName a;
    private final androidx.p000work.b b;
    private final boolean c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b0.values().length];
            a = iArr;
            try {
                iArr[b0.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b0.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b0.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b0.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b0.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    d(Context context, androidx.p000work.b bVar, boolean z) {
        this.b = bVar;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.c = z;
    }

    private static JobInfo.TriggerContentUri b(androidx.work.e.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.getUri(), cVar.getIsTriggeredForDescendants() ? 1 : 0);
    }

    static int c(b0 b0Var) {
        int i = a.a[b0Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 4;
        }
        a0.e().a(d, "API version too low. Cannot convert network type value " + b0Var);
        return 1;
    }

    static void d(JobInfo.Builder builder, b0 b0Var) {
        if (Build.VERSION.SDK_INT < 30 || b0Var != b0.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(b0Var));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(u uVar, int i) {
        String traceTag;
        androidx.p000work.e eVar = uVar.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", uVar.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", uVar.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", uVar.n());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.a).setRequiresCharging(eVar.getRequiresCharging()).setRequiresDeviceIdle(eVar.getRequiresDeviceIdle()).setExtras(persistableBundle);
        NetworkRequest networkRequestD = eVar.d();
        if (networkRequestD != null) {
            e.a(extras, networkRequestD);
        } else {
            d(extras, eVar.getRequiredNetworkType());
        }
        if (!eVar.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(uVar.backoffDelayDuration, uVar.backoffPolicy == androidx.p000work.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(uVar.c() - this.b.currentTimeMillis(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!uVar.expedited && this.c) {
            extras.setImportantWhileForeground(true);
        }
        if (eVar.g()) {
            Iterator<androidx.work.e.c> it = eVar.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(eVar.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(eVar.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i2 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(eVar.getRequiresBatteryNotLow());
        extras.setRequiresStorageNotLow(eVar.getRequiresStorageNotLow());
        boolean z = uVar.runAttemptCount > 0;
        boolean z2 = jMax > 0;
        if (i2 >= 31 && uVar.expedited && !z && !z2) {
            extras.setExpedited(true);
        }
        if (i2 >= 35 && (traceTag = uVar.getTraceTag()) != null) {
            extras.setTraceTag(traceTag);
        }
        return extras.build();
    }
}
