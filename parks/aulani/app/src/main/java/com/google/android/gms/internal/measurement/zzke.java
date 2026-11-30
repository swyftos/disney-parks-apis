package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzke {
    private static final Class<?> zza = zzd();
    private static final zzku<?, ?> zzb = zza(false);
    private static final zzku<?, ?> zzc = zza(true);
    private static final zzku<?, ?> zzd = new zzkw();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzib.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzln zzlnVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzln zzlnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zza(i, list);
    }

    public static void zzb(int i, List<zzgt> list, zzln zzlnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzln zzlnVar, zzkc zzkcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zza(i, list, zzkcVar);
    }

    public static void zzb(int i, List<?> list, zzln zzlnVar, zzkc zzkcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlnVar.zzb(i, list, zzkcVar);
    }

    static int zza(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzix)) {
            int iZzd = 0;
            while (i < size) {
                iZzd += zzhi.zzd(list.get(i).longValue());
                i++;
            }
            return iZzd;
        }
        zzix zzixVar = (zzix) list;
        int iZzd2 = 0;
        while (i < size) {
            iZzd2 += zzhi.zzd(zzixVar.zzb(i));
            i++;
        }
        return iZzd2;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzhi.zze(i));
    }

    static int zzb(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzix)) {
            int iZze = 0;
            while (i < size) {
                iZze += zzhi.zze(list.get(i).longValue());
                i++;
            }
            return iZze;
        }
        zzix zzixVar = (zzix) list;
        int iZze2 = 0;
        while (i < size) {
            iZze2 += zzhi.zze(zzixVar.zzb(i));
            i++;
        }
        return iZze2;
    }

    static int zzb(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzhi.zze(i));
    }

    static int zzc(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzix)) {
            int iZzf = 0;
            while (i < size) {
                iZzf += zzhi.zzf(list.get(i).longValue());
                i++;
            }
            return iZzf;
        }
        zzix zzixVar = (zzix) list;
        int iZzf2 = 0;
        while (i < size) {
            iZzf2 += zzhi.zzf(zzixVar.zzb(i));
            i++;
        }
        return iZzf2;
    }

    static int zzc(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzhi.zze(i));
    }

    static int zzd(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzic)) {
            int iZzk = 0;
            while (i < size) {
                iZzk += zzhi.zzk(list.get(i).intValue());
                i++;
            }
            return iZzk;
        }
        zzic zzicVar = (zzic) list;
        int iZzk2 = 0;
        while (i < size) {
            iZzk2 += zzhi.zzk(zzicVar.zzc(i));
            i++;
        }
        return iZzk2;
    }

    static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzhi.zze(i));
    }

    static int zze(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzic)) {
            int iZzf = 0;
            while (i < size) {
                iZzf += zzhi.zzf(list.get(i).intValue());
                i++;
            }
            return iZzf;
        }
        zzic zzicVar = (zzic) list;
        int iZzf2 = 0;
        while (i < size) {
            iZzf2 += zzhi.zzf(zzicVar.zzc(i));
            i++;
        }
        return iZzf2;
    }

    static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzhi.zze(i));
    }

    static int zzf(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzic)) {
            int iZzg = 0;
            while (i < size) {
                iZzg += zzhi.zzg(list.get(i).intValue());
                i++;
            }
            return iZzg;
        }
        zzic zzicVar = (zzic) list;
        int iZzg2 = 0;
        while (i < size) {
            iZzg2 += zzhi.zzg(zzicVar.zzc(i));
            i++;
        }
        return iZzg2;
    }

    static int zzf(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzhi.zze(i));
    }

    static int zzg(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzic)) {
            int iZzh = 0;
            while (i < size) {
                iZzh += zzhi.zzh(list.get(i).intValue());
                i++;
            }
            return iZzh;
        }
        zzic zzicVar = (zzic) list;
        int iZzh2 = 0;
        while (i < size) {
            iZzh2 += zzhi.zzh(zzicVar.zzc(i));
            i++;
        }
        return iZzh2;
    }

    static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzhi.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhi.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhi.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhi.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzhi.zze(i) * size;
        if (!(list instanceof zziu)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzgt) {
                    iZzb = zzhi.zzb((zzgt) obj);
                } else {
                    iZzb = zzhi.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
            return iZze;
        }
        zziu zziuVar = (zziu) list;
        while (i2 < size) {
            Object objZzb = zziuVar.zzb(i2);
            if (objZzb instanceof zzgt) {
                iZzb2 = zzhi.zzb((zzgt) objZzb);
            } else {
                iZzb2 = zzhi.zzb((String) objZzb);
            }
            iZze += iZzb2;
            i2++;
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzkc zzkcVar) {
        if (obj instanceof zzis) {
            return zzhi.zza(i, (zzis) obj);
        }
        return zzhi.zzb(i, (zzjj) obj, zzkcVar);
    }

    static int zza(int i, List<?> list, zzkc zzkcVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzhi.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzis) {
                iZza = zzhi.zza((zzis) obj);
            } else {
                iZza = zzhi.zza((zzjj) obj, zzkcVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzgt> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzhi.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzhi.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzjj> list, zzkc zzkcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzhi.zzc(i, list.get(i2), zzkcVar);
        }
        return iZzc;
    }

    public static zzku<?, ?> zza() {
        return zzb;
    }

    public static zzku<?, ?> zzb() {
        return zzc;
    }

    public static zzku<?, ?> zzc() {
        return zzd;
    }

    private static zzku<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzku) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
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

    static <T> void zza(zzjg zzjgVar, T t, T t2, long j) {
        zzla.zza(t, j, zzjgVar.zza(zzla.zzf(t, j), zzla.zzf(t2, j)));
    }

    static <T, FT extends zzht<FT>> void zza(zzhq<FT> zzhqVar, T t, T t2) {
        zzhr<T> zzhrVarZza = zzhqVar.zza(t2);
        if (zzhrVarZza.zza.isEmpty()) {
            return;
        }
        zzhqVar.zzb(t).zza((zzhr) zzhrVarZza);
    }

    static <T, UT, UB> void zza(zzku<UT, UB> zzkuVar, T t, T t2) {
        zzkuVar.zza(t, zzkuVar.zzc(zzkuVar.zzb(t), zzkuVar.zzb(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzif zzifVar, UB ub, zzku<UT, UB> zzkuVar) {
        if (zzifVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (zzifVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzkuVar);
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
            if (!zzifVar.zza(iIntValue2)) {
                ub = (UB) zza(i, iIntValue2, ub, zzkuVar);
                it.remove();
            }
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzku<UT, UB> zzkuVar) {
        if (ub == null) {
            ub = zzkuVar.zza();
        }
        zzkuVar.zza(ub, i, i2);
        return ub;
    }
}
