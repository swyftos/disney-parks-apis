package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class zzau {
    private static int zza;
    private static PendingIntent zzb;
    private final Context zzd;
    private final zzao zze;
    private Messenger zzg;
    private zzj zzh;
    private final SimpleArrayMap<String, TaskCompletionSource<Bundle>> zzc = new SimpleArrayMap<>();
    private Messenger zzf = new Messenger((Handler) new zzax(this, Looper.getMainLooper()));

    public zzau(Context context, zzao zzaoVar) {
        this.zzd = context;
        this.zze = zzaoVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new zzj.zza());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzj) {
                        this.zzh = (zzj) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        this.zzg = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        String strValueOf = String.valueOf(action);
                        LogInstrumentation.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra == null) {
                    String stringExtra2 = intent2.getStringExtra("error");
                    if (stringExtra2 == null) {
                        String strValueOf2 = String.valueOf(intent2.getExtras());
                        StringBuilder sb = new StringBuilder(strValueOf2.length() + 49);
                        sb.append("Unexpected response, no error or registration id ");
                        sb.append(strValueOf2);
                        LogInstrumentation.w("FirebaseInstanceId", sb.toString());
                        return;
                    }
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        LogInstrumentation.d("FirebaseInstanceId", stringExtra2.length() != 0 ? "Received InstanceID error ".concat(stringExtra2) : new String("Received InstanceID error "));
                    }
                    if (stringExtra2.startsWith("|")) {
                        String[] strArrSplit = stringExtra2.split("\\|");
                        if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                            LogInstrumentation.w("FirebaseInstanceId", stringExtra2.length() != 0 ? "Unexpected structured response ".concat(stringExtra2) : new String("Unexpected structured response "));
                            return;
                        }
                        String str = strArrSplit[2];
                        String strSubstring = strArrSplit[3];
                        if (strSubstring.startsWith(":")) {
                            strSubstring = strSubstring.substring(1);
                        }
                        zza(str, intent2.putExtra("error", strSubstring).getExtras());
                        return;
                    }
                    synchronized (this.zzc) {
                        for (int i = 0; i < this.zzc.size(); i++) {
                            try {
                                zza((String) this.zzc.keyAt(i), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
                if (!matcher.matches()) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        LogInstrumentation.d("FirebaseInstanceId", stringExtra.length() != 0 ? "Unexpected response string: ".concat(stringExtra) : new String("Unexpected response string: "));
                        return;
                    }
                    return;
                } else {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    Bundle extras = intent2.getExtras();
                    extras.putString("registration_id", strGroup2);
                    zza(strGroup, extras);
                    return;
                }
            }
        }
        LogInstrumentation.w("FirebaseInstanceId", "Dropping invalid message");
    }

    private static synchronized void zza(Context context, Intent intent) {
        try {
            if (zzb == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                zzb = PendingIntent.getBroadcast(context, 0, intent2, 0);
            }
            intent.putExtra("app", zzb);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zza(String str, Bundle bundle) {
        synchronized (this.zzc) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.zzc.remove(str);
                if (taskCompletionSource == null) {
                    String strValueOf = String.valueOf(str);
                    LogInstrumentation.w("FirebaseInstanceId", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
                } else {
                    taskCompletionSource.setResult(bundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final Bundle zza(Bundle bundle) throws IOException {
        if (this.zze.zze() >= 12000000) {
            try {
                return (Bundle) Tasks.await(zzab.zza(this.zzd).zzb(1, bundle));
            } catch (InterruptedException | ExecutionException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String strValueOf = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
                    sb.append("Error making request: ");
                    sb.append(strValueOf);
                    LogInstrumentation.d("FirebaseInstanceId", sb.toString());
                }
                if ((e.getCause() instanceof zzam) && ((zzam) e.getCause()).zza() == 4) {
                    return zzb(bundle);
                }
                return null;
            }
        }
        return zzb(bundle);
    }

    private final Bundle zzb(Bundle bundle) throws IOException {
        Bundle bundleZzc = zzc(bundle);
        if (bundleZzc == null || !bundleZzc.containsKey("google.messenger")) {
            return bundleZzc;
        }
        Bundle bundleZzc2 = zzc(bundle);
        if (bundleZzc2 == null || !bundleZzc2.containsKey("google.messenger")) {
            return bundleZzc2;
        }
        return null;
    }

    private static synchronized String zza() {
        int i;
        i = zza;
        zza = i + 1;
        return Integer.toString(i);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Intent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r9v21, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v22, types: [android.content.Context] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ce -> B:65:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d4 -> B:65:0x00d9). Please report as a decompilation issue!!! */
    private final Bundle zzc(Bundle bundle) throws IOException {
        ?? r2;
        String strZza = zza();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.zzc) {
            this.zzc.put(strZza, taskCompletionSource);
        }
        if (this.zze.zzb() == 0) {
            throw new IOException("MISSING_INSTANCEID_SERVICE");
        }
        ?? intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.zze.zzb() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        zza(this.zzd, (Intent) intent);
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 5);
        sb.append("|ID|");
        sb.append(strZza);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        ?? r3 = 3;
        ?? r4 = 3;
        r3 = 3;
        r3 = 3;
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
            sb2.append("Sending ");
            sb2.append(strValueOf);
            LogInstrumentation.d("FirebaseInstanceId", sb2.toString());
        }
        intent.putExtra("google.messenger", this.zzf);
        if (this.zzg != null || this.zzh != null) {
            r2 = intent;
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.zzg;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.zzh.zza(messageObtain);
                }
            } catch (RemoteException unused) {
                boolean zIsLoggable = Log.isLoggable("FirebaseInstanceId", r3);
                r2 = intent;
                r4 = r3;
                if (zIsLoggable) {
                    LogInstrumentation.d("FirebaseInstanceId", "Messenger failed, fallback to startService");
                    r2 = intent;
                    r4 = "Messenger failed, fallback to startService";
                }
                r2 = intent;
                if (this.zze.zzb() == 2) {
                    this.zzd.sendBroadcast(r2);
                    r3 = r4;
                } else {
                    this.zzd.startService(r2);
                    r3 = r4;
                }
            }
        } else {
            r2 = intent;
            if (this.zze.zzb() == 2) {
                this.zzd.sendBroadcast(r2);
                r3 = r4;
            } else {
                this.zzd.startService(r2);
                r3 = r4;
            }
        }
        try {
            try {
                Task task = taskCompletionSource.getTask();
                taskCompletionSource = TimeUnit.MILLISECONDS;
                intent = 30000;
                Bundle bundle2 = (Bundle) Tasks.await(task, 30000L, taskCompletionSource);
                synchronized (this.zzc) {
                    this.zzc.remove(strZza);
                }
                return bundle2;
            } catch (Throwable th) {
                synchronized (this.zzc) {
                    this.zzc.remove(strZza);
                    throw th;
                }
            }
        } catch (InterruptedException | TimeoutException unused2) {
            LogInstrumentation.w("FirebaseInstanceId", "No response");
            throw new IOException("TIMEOUT");
        } catch (ExecutionException e) {
            throw new IOException(e);
        }
    }
}
