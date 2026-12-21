package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zznv implements ObjectEncoder {
    static final zznv zza = new zznv();

    static {
        FieldDescriptor.Builder builder = FieldDescriptor.builder("languageOption");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(3);
        builder.withProperty(zzfaVar.zzb()).build();
        FieldDescriptor.Builder builder2 = FieldDescriptor.builder("isUsingLegacyApi");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(4);
        builder2.withProperty(zzfaVar2.zzb()).build();
        FieldDescriptor.Builder builder3 = FieldDescriptor.builder("sdkVersion");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(5);
        builder3.withProperty(zzfaVar3.zzb()).build();
    }

    private zznv() {
    }

    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        throw null;
    }
}
