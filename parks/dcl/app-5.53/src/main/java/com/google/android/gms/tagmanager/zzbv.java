package com.google.android.gms.tagmanager;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzbv extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.HASH.toString();
    private static final String zzags = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzagx = com.google.android.gms.internal.gtm.zzb.ALGORITHM.toString();
    private static final String zzagu = com.google.android.gms.internal.gtm.zzb.INPUT_FORMAT.toString();

    public zzbv() {
        super(ID, zzags);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        String strZzc;
        byte[] bArrDecode;
        com.google.android.gms.internal.gtm.zzl zzlVar = map.get(zzags);
        if (zzlVar == null || zzlVar == zzgj.zzkc()) {
            return zzgj.zzkc();
        }
        String strZzc2 = zzgj.zzc(zzlVar);
        com.google.android.gms.internal.gtm.zzl zzlVar2 = map.get(zzagx);
        String strZzc3 = zzlVar2 == null ? "MD5" : zzgj.zzc(zzlVar2);
        com.google.android.gms.internal.gtm.zzl zzlVar3 = map.get(zzagu);
        if (zzlVar3 == null) {
            strZzc = "text";
        } else {
            strZzc = zzgj.zzc(zzlVar3);
        }
        if ("text".equals(strZzc)) {
            bArrDecode = strZzc2.getBytes();
        } else if ("base16".equals(strZzc)) {
            bArrDecode = zzo.decode(strZzc2);
        } else {
            String strValueOf = String.valueOf(strZzc);
            zzdi.zzav(strValueOf.length() != 0 ? "Hash: unknown input format: ".concat(strValueOf) : new String("Hash: unknown input format: "));
            return zzgj.zzkc();
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(strZzc3);
            messageDigest.update(bArrDecode);
            return zzgj.zzi(zzo.encode(messageDigest.digest()));
        } catch (NoSuchAlgorithmException unused) {
            String strValueOf2 = String.valueOf(strZzc3);
            zzdi.zzav(strValueOf2.length() != 0 ? "Hash: unknown algorithm: ".concat(strValueOf2) : new String("Hash: unknown algorithm: "));
            return zzgj.zzkc();
        }
    }
}
