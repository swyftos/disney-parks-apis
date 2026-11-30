package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzfm<K, V> extends zzeu<K, V> {
    static final zzeu<Object, Object> zza = new zzfm(null, new Object[0], 0);
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    static <K, V> zzfm<K, V> zza(int i, Object[] objArr) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            return (zzfm) zza;
        }
        ?? r0 = 0;
        int i5 = 0;
        if (i == 1) {
            zzec.zza(objArr[0], objArr[1]);
            return new zzfm<>(null, objArr, 1);
        }
        zzdq.zzb(i, objArr.length >> 1);
        int iZza = zzey.zza(i);
        if (i == 1) {
            zzec.zza(objArr[0], objArr[1]);
        } else {
            int i6 = iZza - 1;
            if (iZza <= 128) {
                bArr = new byte[iZza];
                Arrays.fill(bArr, (byte) -1);
                while (i5 < i) {
                    int i7 = i5 * 2;
                    Object obj = objArr[i7];
                    Object obj2 = objArr[i7 ^ 1];
                    zzec.zza(obj, obj2);
                    int iZza2 = zzeo.zza(obj.hashCode());
                    while (true) {
                        i4 = iZza2 & i6;
                        int i8 = bArr[i4] & 255;
                        if (i8 == 255) {
                            break;
                        }
                        if (objArr[i8].equals(obj)) {
                            throw zza(obj, obj2, objArr, i8);
                        }
                        iZza2 = i4 + 1;
                    }
                    bArr[i4] = (byte) i7;
                    i5++;
                }
            } else if (iZza <= 32768) {
                bArr = new short[iZza];
                Arrays.fill(bArr, (short) -1);
                while (i5 < i) {
                    int i9 = i5 * 2;
                    Object obj3 = objArr[i9];
                    Object obj4 = objArr[i9 ^ 1];
                    zzec.zza(obj3, obj4);
                    int iZza3 = zzeo.zza(obj3.hashCode());
                    while (true) {
                        i3 = iZza3 & i6;
                        int i10 = bArr[i3] & 65535;
                        if (i10 == 65535) {
                            break;
                        }
                        if (objArr[i10].equals(obj3)) {
                            throw zza(obj3, obj4, objArr, i10);
                        }
                        iZza3 = i3 + 1;
                    }
                    bArr[i3] = (short) i9;
                    i5++;
                }
            } else {
                bArr = new int[iZza];
                Arrays.fill((int[]) bArr, -1);
                while (i5 < i) {
                    int i11 = i5 * 2;
                    Object obj5 = objArr[i11];
                    Object obj6 = objArr[i11 ^ 1];
                    zzec.zza(obj5, obj6);
                    int iZza4 = zzeo.zza(obj5.hashCode());
                    while (true) {
                        i2 = iZza4 & i6;
                        ?? r8 = bArr[i2];
                        if (r8 == -1) {
                            break;
                        }
                        if (objArr[r8].equals(obj5)) {
                            throw zza(obj5, obj6, objArr, r8);
                        }
                        iZza4 = i2 + 1;
                    }
                    bArr[i2] = i11;
                    i5++;
                }
            }
            r0 = bArr;
        }
        return new zzfm<>(r0, objArr, i);
    }

    private static IllegalArgumentException zza(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        return new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 39 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length()).append("Multiple entries with same key: ").append(strValueOf).append("=").append(strValueOf2).append(" and ").append(strValueOf3).append("=").append(strValueOf4).toString());
    }

    private zzfm(Object obj, Object[] objArr, int i) {
        this.zzb = obj;
        this.zzc = objArr;
        this.zzd = i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzeu, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.zzb;
        Object[] objArr = this.zzc;
        int i = this.zzd;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZza = zzeo.zza(obj.hashCode());
            while (true) {
                int i2 = iZza & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                iZza = i2 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZza2 = zzeo.zza(obj.hashCode());
            while (true) {
                int i4 = iZza2 & length2;
                int i5 = sArr[i4] & 65535;
                if (i5 == 65535) {
                    return null;
                }
                if (objArr[i5].equals(obj)) {
                    return (V) objArr[i5 ^ 1];
                }
                iZza2 = i4 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZza3 = zzeo.zza(obj.hashCode());
            while (true) {
                int i6 = iZza3 & length3;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    return null;
                }
                if (objArr[i7].equals(obj)) {
                    return (V) objArr[i7 ^ 1];
                }
                iZza3 = i6 + 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzeu
    final zzey<Map.Entry<K, V>> zza() {
        return new zzfp(this, this.zzc, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.measurement.zzeu
    final zzey<K> zzb() {
        return new zzfr(this, new zzfq(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.measurement.zzeu
    final zzer<V> zzc() {
        return new zzfq(this.zzc, 1, this.zzd);
    }
}
