package com.google.android.gms.internal.mlkit_vision_barcode;

import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zzkl implements ObjectEncoder {
    static final zzkl zza = new zzkl();

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        builder.withProperty(zzfaVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("errorCode");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        builder2.withProperty(zzfaVar2.zzb()).build();
    }

    private zzkl() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        throw null;
    }
}
