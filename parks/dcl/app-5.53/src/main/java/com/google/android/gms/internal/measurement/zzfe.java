package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzfe<T extends zzfg<T>> {
    private static final zzfe zzd = new zzfe(true);
    final zzhq<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzfe() {
        this.zza = zzhq.zza(16);
    }

    private zzfe(boolean z) {
        this(zzhq.zza(0));
        zzb();
    }

    private zzfe(zzhq<T, Object> zzhqVar) {
        this.zza = zzhqVar;
        zzb();
    }

    public static <T extends zzfg<T>> zzfe<T> zza() {
        return zzd;
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfe) {
            return this.zza.equals(((zzfe) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zzc) {
            return new zzgc(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        if (this.zzc) {
            return new zzgc(this.zza.zze().iterator());
        }
        return this.zza.zze().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        return obj instanceof zzgb ? zzgb.zza() : obj;
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                zza(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzgb) {
            this.zzc = true;
        }
        this.zza.put(t, obj);
    }

    private static void zza(zziu zziuVar, Object obj) {
        zzfr.zza(obj);
        boolean z = true;
        switch (zzfh.zza[zziuVar.zza().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzeg) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzfq)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzgw) && !(obj instanceof zzgb)) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzfg<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzjb.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzgw) it.next()).g_()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzgw) {
                    if (!((zzgw) value).g_()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzgb) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzfe<T> zzfeVar) {
        for (int i = 0; i < zzfeVar.zza.zzc(); i++) {
            zzb(zzfeVar.zza.zzb(i));
        }
        Iterator it = zzfeVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzhf) {
            return ((zzhf) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzgw zzgwVarZzv;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzgb) {
            value = zzgb.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzfg) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() == zzjb.MESSAGE) {
            Object objZza2 = zza((zzfg) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzhf) {
                zzgwVarZzv = key.zza((zzhf) objZza2, (zzhf) value);
            } else {
                zzgwVarZzv = key.zza(((zzgw) objZza2).zzbq(), (zzgw) value).zzv();
            }
            this.zza.put(key, zzgwVarZzv);
            return;
        }
        this.zza.put(key, zza(value));
    }

    static void zza(zzev zzevVar, zziu zziuVar, int i, Object obj) throws IOException {
        if (zziuVar == zziu.zzj) {
            zzgw zzgwVar = (zzgw) obj;
            zzfr.zza(zzgwVar);
            zzevVar.zza(i, 3);
            zzgwVar.zza(zzevVar);
            zzevVar.zza(i, 4);
        }
        zzevVar.zza(i, zziuVar.zzb());
        switch (zzfh.zzb[zziuVar.ordinal()]) {
            case 1:
                zzevVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzevVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzevVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzevVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzevVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzevVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzevVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzevVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzgw) obj).zza(zzevVar);
                break;
            case 10:
                zzevVar.zza((zzgw) obj);
                break;
            case 11:
                if (obj instanceof zzeg) {
                    zzevVar.zza((zzeg) obj);
                } else {
                    zzevVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzeg) {
                    zzevVar.zza((zzeg) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzevVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzevVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzevVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzevVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzevVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzevVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzfq) {
                    zzevVar.zza(((zzfq) obj).zza());
                } else {
                    zzevVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzjb.MESSAGE && !key.zzd() && !key.zze()) {
            if (value instanceof zzgb) {
                return zzev.zzb(entry.getKey().zza(), (zzgb) value);
            }
            return zzev.zzb(entry.getKey().zza(), (zzgw) value);
        }
        return zza((zzfg<?>) key, value);
    }

    static int zza(zziu zziuVar, int i, Object obj) {
        int iZze = zzev.zze(i);
        if (zziuVar == zziu.zzj) {
            zzfr.zza((zzgw) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zziuVar, obj);
    }

    private static int zzb(zziu zziuVar, Object obj) {
        switch (zzfh.zzb[zziuVar.ordinal()]) {
            case 1:
                return zzev.zzb(((Double) obj).doubleValue());
            case 2:
                return zzev.zzb(((Float) obj).floatValue());
            case 3:
                return zzev.zzd(((Long) obj).longValue());
            case 4:
                return zzev.zze(((Long) obj).longValue());
            case 5:
                return zzev.zzf(((Integer) obj).intValue());
            case 6:
                return zzev.zzg(((Long) obj).longValue());
            case 7:
                return zzev.zzi(((Integer) obj).intValue());
            case 8:
                return zzev.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzev.zzc((zzgw) obj);
            case 10:
                if (obj instanceof zzgb) {
                    return zzev.zza((zzgb) obj);
                }
                return zzev.zzb((zzgw) obj);
            case 11:
                if (obj instanceof zzeg) {
                    return zzev.zzb((zzeg) obj);
                }
                return zzev.zzb((String) obj);
            case 12:
                if (obj instanceof zzeg) {
                    return zzev.zzb((zzeg) obj);
                }
                return zzev.zzb((byte[]) obj);
            case 13:
                return zzev.zzg(((Integer) obj).intValue());
            case 14:
                return zzev.zzj(((Integer) obj).intValue());
            case 15:
                return zzev.zzh(((Long) obj).longValue());
            case 16:
                return zzev.zzh(((Integer) obj).intValue());
            case 17:
                return zzev.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzfq) {
                    return zzev.zzk(((zzfq) obj).zza());
                }
                return zzev.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzfg<?> zzfgVar, Object obj) {
        zziu zziuVarZzb = zzfgVar.zzb();
        int iZza = zzfgVar.zza();
        if (zzfgVar.zzd()) {
            int iZza2 = 0;
            if (zzfgVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zziuVarZzb, it.next());
                }
                return zzev.zze(iZza) + iZza2 + zzev.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zziuVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zziuVarZzb, iZza, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfe zzfeVar = new zzfe();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzfeVar.zzb((zzfg) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzfeVar.zzb((zzfg) entry.getKey(), entry.getValue());
        }
        zzfeVar.zzc = this.zzc;
        return zzfeVar;
    }
}
