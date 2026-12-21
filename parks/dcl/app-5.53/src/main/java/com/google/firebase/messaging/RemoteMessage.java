package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
@Instrumented
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new zzv();

    @SafeParcelable.Field(id = 2)
    Bundle zza;
    private Map<String, String> zzb;
    private Notification zzc;

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.zza = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBundle(parcel, 2, this.zza, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final String getTo() {
        return this.zza.getString("google.to");
    }

    public final Map<String, String> getData() {
        if (this.zzb == null) {
            Bundle bundle = this.zza;
            ArrayMap arrayMap = new ArrayMap();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        arrayMap.put(str, str2);
                    }
                }
            }
            this.zzb = arrayMap;
        }
        return this.zzb;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
    public static class Notification {
        private final String zza;
        private final String zzb;
        private final String[] zzc;
        private final String zzd;
        private final String zze;
        private final String[] zzf;
        private final String zzg;
        private final String zzh;
        private final String zzi;
        private final String zzj;
        private final String zzk;
        private final String zzl;
        private final String zzm;
        private final Uri zzn;
        private final String zzo;
        private final Integer zzp;
        private final Integer zzq;
        private final Integer zzr;
        private final int[] zzs;
        private final Long zzt;
        private final boolean zzu;
        private final boolean zzv;
        private final boolean zzw;
        private final boolean zzx;
        private final boolean zzy;
        private final long[] zzz;

        private Notification(zzt zztVar) {
            this.zza = zztVar.zza("gcm.n.title");
            this.zzb = zztVar.zze("gcm.n.title");
            this.zzc = zza(zztVar, "gcm.n.title");
            this.zzd = zztVar.zza("gcm.n.body");
            this.zze = zztVar.zze("gcm.n.body");
            this.zzf = zza(zztVar, "gcm.n.body");
            this.zzg = zztVar.zza("gcm.n.icon");
            this.zzi = zztVar.zzb();
            this.zzj = zztVar.zza("gcm.n.tag");
            this.zzk = zztVar.zza("gcm.n.color");
            this.zzl = zztVar.zza("gcm.n.click_action");
            this.zzm = zztVar.zza("gcm.n.android_channel_id");
            this.zzn = zztVar.zza();
            this.zzh = zztVar.zza("gcm.n.image");
            this.zzo = zztVar.zza("gcm.n.ticker");
            this.zzp = zztVar.zzc("gcm.n.notification_priority");
            this.zzq = zztVar.zzc("gcm.n.visibility");
            this.zzr = zztVar.zzc("gcm.n.notification_count");
            this.zzu = zztVar.zzb("gcm.n.sticky");
            this.zzv = zztVar.zzb("gcm.n.local_only");
            this.zzw = zztVar.zzb("gcm.n.default_sound");
            this.zzx = zztVar.zzb("gcm.n.default_vibrate_timings");
            this.zzy = zztVar.zzb("gcm.n.default_light_settings");
            this.zzt = zztVar.zzd("gcm.n.event_time");
            this.zzs = zztVar.zzd();
            this.zzz = zztVar.zzc();
        }

        private static String[] zza(zzt zztVar, String str) {
            Object[] objArrZzf = zztVar.zzf(str);
            if (objArrZzf == null) {
                return null;
            }
            String[] strArr = new String[objArrZzf.length];
            for (int i = 0; i < objArrZzf.length; i++) {
                strArr[i] = String.valueOf(objArrZzf[i]);
            }
            return strArr;
        }

        public String getTitle() {
            return this.zza;
        }

        public String getBody() {
            return this.zzd;
        }

        public String getIcon() {
            return this.zzg;
        }

        public Uri getImageUrl() {
            String str = this.zzh;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        public String getSound() {
            return this.zzi;
        }

        public String getTag() {
            return this.zzj;
        }

        public String getClickAction() {
            return this.zzl;
        }

        public String getChannelId() {
            return this.zzm;
        }

        public String getTicker() {
            return this.zzo;
        }

        public boolean getSticky() {
            return this.zzu;
        }

        public Integer getNotificationPriority() {
            return this.zzp;
        }

        public Integer getVisibility() {
            return this.zzq;
        }

        public Integer getNotificationCount() {
            return this.zzr;
        }
    }

    public final String getMessageId() {
        String string = this.zza.getString("google.message_id");
        return string == null ? this.zza.getString("message_id") : string;
    }

    public final Notification getNotification() {
        if (this.zzc == null && zzt.zza(this.zza)) {
            this.zzc = new Notification(new zzt(this.zza));
        }
        return this.zzc;
    }
}
