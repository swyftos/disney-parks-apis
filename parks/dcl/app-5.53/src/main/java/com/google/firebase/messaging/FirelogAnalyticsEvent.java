package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.inmobile.MMEConstants;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@KeepForSdk
final class FirelogAnalyticsEvent {
    private final String zza;
    private final Intent zzb;

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
    static class zzb implements ObjectEncoder<FirelogAnalyticsEvent> {
        zzb() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public final /* synthetic */ void encode(Object obj, Object obj2) throws EncodingException, IOException {
            FirelogAnalyticsEvent firelogAnalyticsEvent = (FirelogAnalyticsEvent) obj;
            ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
            Intent intentZza = firelogAnalyticsEvent.zza();
            objectEncoderContext.add("ttl", zzr.zzf(intentZza));
            objectEncoderContext.add(MMEConstants.CUSTOM_INFO_LOG, firelogAnalyticsEvent.zzb());
            objectEncoderContext.add("instanceId", zzr.zzc());
            objectEncoderContext.add("priority", zzr.zzm(intentZza));
            objectEncoderContext.add("packageName", zzr.zzb());
            objectEncoderContext.add("sdkPlatform", "ANDROID");
            objectEncoderContext.add("messageType", zzr.zzk(intentZza));
            String strZzj = zzr.zzj(intentZza);
            if (strZzj != null) {
                objectEncoderContext.add("messageId", strZzj);
            }
            String strZzl = zzr.zzl(intentZza);
            if (strZzl != null) {
                objectEncoderContext.add("topic", strZzl);
            }
            String strZzg = zzr.zzg(intentZza);
            if (strZzg != null) {
                objectEncoderContext.add("collapseKey", strZzg);
            }
            if (zzr.zzi(intentZza) != null) {
                objectEncoderContext.add("analyticsLabel", zzr.zzi(intentZza));
            }
            if (zzr.zzh(intentZza) != null) {
                objectEncoderContext.add("composerLabel", zzr.zzh(intentZza));
            }
            String strZzd = zzr.zzd();
            if (strZzd != null) {
                objectEncoderContext.add("projectNumber", strZzd);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
    static final class zzc implements ObjectEncoder<zza> {
        zzc() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public final /* synthetic */ void encode(Object obj, Object obj2) throws EncodingException, IOException {
            ((ObjectEncoderContext) obj2).add("messaging_client_event", ((zza) obj).zza());
        }
    }

    FirelogAnalyticsEvent(String str, Intent intent) {
        this.zza = Preconditions.checkNotEmpty(str, "evenType must be non-null");
        this.zzb = (Intent) Preconditions.checkNotNull(intent, "intent must be non-null");
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
    static final class zza {
        private final FirelogAnalyticsEvent zza;

        zza(FirelogAnalyticsEvent firelogAnalyticsEvent) {
            this.zza = (FirelogAnalyticsEvent) Preconditions.checkNotNull(firelogAnalyticsEvent);
        }

        final FirelogAnalyticsEvent zza() {
            return this.zza;
        }
    }

    final Intent zza() {
        return this.zzb;
    }

    final String zzb() {
        return this.zza;
    }
}
