package com.google.android.gms.internal.measurement;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzhr {
    private static final Class<?> zza = zzd();
    private static final zzih<?, ?> zzb = zza(false);
    private static final zzih<?, ?> zzc = zza(true);
    private static final zzih<?, ?> zzd = new zzij();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzfo.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzja zzjaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzja zzjaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zza(i, list);
    }

    public static void zzb(int i, List<zzeg> list, zzja zzjaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzja zzjaVar, zzhp zzhpVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zza(i, list, zzhpVar);
    }

    public static void zzb(int i, List<?> list, zzja zzjaVar, zzhp zzhpVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjaVar.zzb(i, list, zzhpVar);
    }

    static int zza(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgk)) {
            int iZzd = 0;
            while (i < size) {
                iZzd += zzev.zzd(list.get(i).longValue());
                i++;
            }
            return iZzd;
        }
        zzgk zzgkVar = (zzgk) list;
        int iZzd2 = 0;
        while (i < size) {
            iZzd2 += zzev.zzd(zzgkVar.zzb(i));
            i++;
        }
        return iZzd2;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzev.zze(i));
    }

    static int zzb(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgk)) {
            int iZze = 0;
            while (i < size) {
                iZze += zzev.zze(list.get(i).longValue());
                i++;
            }
            return iZze;
        }
        zzgk zzgkVar = (zzgk) list;
        int iZze2 = 0;
        while (i < size) {
            iZze2 += zzev.zze(zzgkVar.zzb(i));
            i++;
        }
        return iZze2;
    }

    static int zzb(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzev.zze(i));
    }

    static int zzc(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgk)) {
            int iZzf = 0;
            while (i < size) {
                iZzf += zzev.zzf(list.get(i).longValue());
                i++;
            }
            return iZzf;
        }
        zzgk zzgkVar = (zzgk) list;
        int iZzf2 = 0;
        while (i < size) {
            iZzf2 += zzev.zzf(zzgkVar.zzb(i));
            i++;
        }
        return iZzf2;
    }

    static int zzc(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzev.zze(i));
    }

    static int zzd(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfp)) {
            int iZzk = 0;
            while (i < size) {
                iZzk += zzev.zzk(list.get(i).intValue());
                i++;
            }
            return iZzk;
        }
        zzfp zzfpVar = (zzfp) list;
        int iZzk2 = 0;
        while (i < size) {
            iZzk2 += zzev.zzk(zzfpVar.zzc(i));
            i++;
        }
        return iZzk2;
    }

    static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzev.zze(i));
    }

    static int zze(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfp)) {
            int iZzf = 0;
            while (i < size) {
                iZzf += zzev.zzf(list.get(i).intValue());
                i++;
            }
            return iZzf;
        }
        zzfp zzfpVar = (zzfp) list;
        int iZzf2 = 0;
        while (i < size) {
            iZzf2 += zzev.zzf(zzfpVar.zzc(i));
            i++;
        }
        return iZzf2;
    }

    static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzev.zze(i));
    }

    static int zzf(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfp)) {
            int iZzg = 0;
            while (i < size) {
                iZzg += zzev.zzg(list.get(i).intValue());
                i++;
            }
            return iZzg;
        }
        zzfp zzfpVar = (zzfp) list;
        int iZzg2 = 0;
        while (i < size) {
            iZzg2 += zzev.zzg(zzfpVar.zzc(i));
            i++;
        }
        return iZzg2;
    }

    static int zzf(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzev.zze(i));
    }

    static int zzg(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfp)) {
            int iZzh = 0;
            while (i < size) {
                iZzh += zzev.zzh(list.get(i).intValue());
                i++;
            }
            return iZzh;
        }
        zzfp zzfpVar = (zzfp) list;
        int iZzh2 = 0;
        while (i < size) {
            iZzh2 += zzev.zzh(zzfpVar.zzc(i));
            i++;
        }
        return iZzh2;
    }

    static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzev.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzev.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzev.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzev.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzev.zze(i) * size;
        if (!(list instanceof zzgh)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzeg) {
                    iZzb = zzev.zzb((zzeg) obj);
                } else {
                    iZzb = zzev.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
            return iZze;
        }
        zzgh zzghVar = (zzgh) list;
        while (i2 < size) {
            Object objZzb = zzghVar.zzb(i2);
            if (objZzb instanceof zzeg) {
                iZzb2 = zzev.zzb((zzeg) objZzb);
            } else {
                iZzb2 = zzev.zzb((String) objZzb);
            }
            iZze += iZzb2;
            i2++;
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzhp zzhpVar) {
        if (obj instanceof zzgf) {
            return zzev.zza(i, (zzgf) obj);
        }
        return zzev.zzb(i, (zzgw) obj, zzhpVar);
    }

    static int zza(int i, List<?> list, zzhp zzhpVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzev.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzgf) {
                iZza = zzev.zza((zzgf) obj);
            } else {
                iZza = zzev.zza((zzgw) obj, zzhpVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzeg> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzev.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzev.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzgw> list, zzhp zzhpVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzev.zzc(i, list.get(i2), zzhpVar);
        }
        return iZzc;
    }

    public static zzih<?, ?> zza() {
        return zzb;
    }

    public static zzih<?, ?> zzb() {
        return zzc;
    }

    public static zzih<?, ?> zzc() {
        return zzd;
    }

    private static zzih<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzih) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            int i = GeneratedMessage.$r8$clinit;
            return GeneratedMessage.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzgt zzgtVar, T t, T t2, long j) {
        zzin.zza(t, j, zzgtVar.zza(zzin.zzf(t, j), zzin.zzf(t2, j)));
    }

    static <T, FT extends zzfg<FT>> void zza(zzfd<FT> zzfdVar, T t, T t2) {
        zzfe<T> zzfeVarZza = zzfdVar.zza(t2);
        if (zzfeVarZza.zza.isEmpty()) {
            return;
        }
        zzfdVar.zzb(t).zza((zzfe) zzfeVarZza);
    }

    static <T, UT, UB> void zza(zzih<UT, UB> zzihVar, T t, T t2) {
        zzihVar.zza(t, zzihVar.zzc(zzihVar.zzb(t), zzihVar.zzb(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzfs zzfsVar, UB ub, zzih<UT, UB> zzihVar) {
        if (zzfsVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzfsVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzihVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
            return ub;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (!zzfsVar.zza(iIntValue2)) {
                ub = (UB) zza(i, iIntValue2, ub, zzihVar);
                it.remove();
            }
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzih<UT, UB> zzihVar) {
        if (ub == null) {
            ub = zzihVar.zza();
        }
        zzihVar.zza(ub, i, i2);
        return ub;
    }
}
