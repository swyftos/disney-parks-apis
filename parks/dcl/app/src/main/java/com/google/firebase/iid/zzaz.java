package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
final class zzaz {
    private final SharedPreferences zza;
    private final Context zzb;
    private final Map<String, Long> zzc = new ArrayMap();

    public zzaz(Context context) {
        this.zzb = context;
        this.zza = context.getSharedPreferences("com.google.android.gms.appid", 0);
        File file = new File(ContextCompat.getNoBackupFilesDir(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || zzb()) {
                return;
            }
            LogInstrumentation.i("FirebaseInstanceId", "App restored, clearing state");
            zza();
            FirebaseInstanceId.getInstance().zze();
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e.getMessage());
                LogInstrumentation.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    private final synchronized boolean zzb() {
        return this.zza.getAll().isEmpty();
    }

    private static String zzc(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR);
        sb.append(str3);
        return sb.toString();
    }

    private static String zza(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    public final synchronized void zza() {
        this.zzc.clear();
        this.zza.edit().clear().commit();
    }

    public final synchronized zzay zza(String str, String str2, String str3) {
        return zzay.zza(this.zza.getString(zzc(str, str2, str3), null));
    }

    public final synchronized void zza(String str, String str2, String str3, String str4, String str5) {
        String strZza = zzay.zza(str4, str5, System.currentTimeMillis());
        if (strZza == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.zza.edit();
        editorEdit.putString(zzc(str, str2, str3), strZza);
        editorEdit.commit();
    }

    public final synchronized void zzb(String str, String str2, String str3) {
        String strZzc = zzc(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.zza.edit();
        editorEdit.remove(strZzc);
        editorEdit.commit();
    }

    public final synchronized long zza(String str) {
        Long l = this.zzc.get(str);
        if (l != null) {
            return l.longValue();
        }
        return zzd(str);
    }

    private final long zzd(String str) {
        String string = this.zza.getString(zza(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public final synchronized long zzb(String str) {
        long jCurrentTimeMillis;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.zza.contains(zza(str, "cre"))) {
                SharedPreferences.Editor editorEdit = this.zza.edit();
                editorEdit.putString(zza(str, "cre"), String.valueOf(jCurrentTimeMillis));
                editorEdit.commit();
            } else {
                jCurrentTimeMillis = zzd(str);
            }
            this.zzc.put(str, Long.valueOf(jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
        return jCurrentTimeMillis;
    }

    public final synchronized void zzc(String str) {
        try {
            String strConcat = String.valueOf(str).concat("|T|");
            SharedPreferences.Editor editorEdit = this.zza.edit();
            for (String str2 : this.zza.getAll().keySet()) {
                if (str2.startsWith(strConcat)) {
                    editorEdit.remove(str2);
                }
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }
}
