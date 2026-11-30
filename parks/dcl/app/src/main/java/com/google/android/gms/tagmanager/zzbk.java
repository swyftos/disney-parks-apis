package com.google.android.gms.tagmanager;

import android.util.Base64;
import java.util.Map;
import org.jivesoftware.smackx.hoxt.packet.AbstractHttpOverXmpp;

/* JADX INFO: loaded from: classes5.dex */
final class zzbk extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.ENCODE.toString();
    private static final String zzags = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzagt = com.google.android.gms.internal.gtm.zzb.NO_PADDING.toString();
    private static final String zzagu = com.google.android.gms.internal.gtm.zzb.INPUT_FORMAT.toString();
    private static final String zzagv = com.google.android.gms.internal.gtm.zzb.OUTPUT_FORMAT.toString();

    public zzbk() {
        super(ID, zzags);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        String strZzc;
        String strZzc2;
        byte[] bArrDecode;
        String strEncodeToString;
        com.google.android.gms.internal.gtm.zzl zzlVar = map.get(zzags);
        if (zzlVar == null || zzlVar == zzgj.zzkc()) {
            return zzgj.zzkc();
        }
        String strZzc3 = zzgj.zzc(zzlVar);
        com.google.android.gms.internal.gtm.zzl zzlVar2 = map.get(zzagu);
        if (zzlVar2 == null) {
            strZzc = "text";
        } else {
            strZzc = zzgj.zzc(zzlVar2);
        }
        com.google.android.gms.internal.gtm.zzl zzlVar3 = map.get(zzagv);
        if (zzlVar3 == null) {
            strZzc2 = "base16";
        } else {
            strZzc2 = zzgj.zzc(zzlVar3);
        }
        com.google.android.gms.internal.gtm.zzl zzlVar4 = map.get(zzagt);
        int i = (zzlVar4 == null || !zzgj.zzg(zzlVar4).booleanValue()) ? 2 : 3;
        try {
            if ("text".equals(strZzc)) {
                bArrDecode = strZzc3.getBytes();
            } else if ("base16".equals(strZzc)) {
                bArrDecode = zzo.decode(strZzc3);
            } else if (AbstractHttpOverXmpp.Base64.ELEMENT.equals(strZzc)) {
                bArrDecode = Base64.decode(strZzc3, i);
            } else if ("base64url".equals(strZzc)) {
                bArrDecode = Base64.decode(strZzc3, i | 8);
            } else {
                String strValueOf = String.valueOf(strZzc);
                zzdi.zzav(strValueOf.length() != 0 ? "Encode: unknown input format: ".concat(strValueOf) : new String("Encode: unknown input format: "));
                return zzgj.zzkc();
            }
            if ("base16".equals(strZzc2)) {
                strEncodeToString = zzo.encode(bArrDecode);
            } else if (AbstractHttpOverXmpp.Base64.ELEMENT.equals(strZzc2)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i);
            } else if ("base64url".equals(strZzc2)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i | 8);
            } else {
                String strValueOf2 = String.valueOf(strZzc2);
                zzdi.zzav(strValueOf2.length() != 0 ? "Encode: unknown output format: ".concat(strValueOf2) : new String("Encode: unknown output format: "));
                return zzgj.zzkc();
            }
            return zzgj.zzi(strEncodeToString);
        } catch (IllegalArgumentException unused) {
            zzdi.zzav("Encode: invalid input:");
            return zzgj.zzkc();
        }
    }
}
