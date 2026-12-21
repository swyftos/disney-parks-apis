package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzut implements Cloneable {
    private Object value;
    private zzur<?, ?> zzbhi;
    private List<zzuy> zzbhj = new ArrayList();

    zzut() {
    }

    final void zza(zzuy zzuyVar) throws IOException {
        Object objZzag;
        Object obj;
        List<zzuy> list = this.zzbhj;
        if (list != null) {
            list.add(zzuyVar);
            return;
        }
        Object obj2 = this.value;
        if (obj2 instanceof zzuw) {
            byte[] bArr = zzuyVar.zzawe;
            zzun zzunVarZzj = zzun.zzj(bArr, 0, bArr.length);
            int iZzoa = zzunVarZzj.zzoa();
            if (iZzoa != bArr.length - zzuo.zzbc(iZzoa)) {
                throw zzuv.zzsa();
            }
            objZzag = ((zzuw) this.value).zza(zzunVarZzj);
        } else {
            if (obj2 instanceof zzuw[]) {
                zzuw[] zzuwVarArr = (zzuw[]) this.zzbhi.zzag(Collections.singletonList(zzuyVar));
                zzuw[] zzuwVarArr2 = (zzuw[]) this.value;
                obj = (zzuw[]) Arrays.copyOf(zzuwVarArr2, zzuwVarArr2.length + zzuwVarArr.length);
                System.arraycopy(zzuwVarArr, 0, obj, zzuwVarArr2.length, zzuwVarArr.length);
            } else if (obj2 instanceof zzsk) {
                objZzag = ((zzsk) this.value).zzpg().zza((zzsk) this.zzbhi.zzag(Collections.singletonList(zzuyVar))).zzpm();
            } else if (obj2 instanceof zzsk[]) {
                zzsk[] zzskVarArr = (zzsk[]) this.zzbhi.zzag(Collections.singletonList(zzuyVar));
                zzsk[] zzskVarArr2 = (zzsk[]) this.value;
                obj = (zzsk[]) Arrays.copyOf(zzskVarArr2, zzskVarArr2.length + zzskVarArr.length);
                System.arraycopy(zzskVarArr, 0, obj, zzskVarArr2.length, zzskVarArr.length);
            } else {
                objZzag = this.zzbhi.zzag(Collections.singletonList(zzuyVar));
            }
            objZzag = obj;
        }
        this.zzbhi = this.zzbhi;
        this.value = objZzag;
        this.zzbhj = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final <T> T zzb(zzur<?, T> zzurVar) {
        if (this.value != null) {
            if (!this.zzbhi.equals(zzurVar)) {
                throw new IllegalStateException("Tried to getExtension with a different Extension.");
            }
        } else {
            this.zzbhi = zzurVar;
            this.value = zzurVar.zzag(this.zzbhj);
            this.zzbhj = null;
        }
        return (T) this.value;
    }

    final int zzy() {
        Object obj = this.value;
        int iZzbj = 0;
        if (obj != null) {
            zzur<?, ?> zzurVar = this.zzbhi;
            if (zzurVar.zzbhd) {
                int length = Array.getLength(obj);
                int iZzaj = 0;
                while (iZzbj < length) {
                    Object obj2 = Array.get(obj, iZzbj);
                    if (obj2 != null) {
                        iZzaj += zzurVar.zzaj(obj2);
                    }
                    iZzbj++;
                }
                return iZzaj;
            }
            return zzurVar.zzaj(obj);
        }
        for (zzuy zzuyVar : this.zzbhj) {
            iZzbj += zzuo.zzbj(zzuyVar.tag) + zzuyVar.zzawe.length;
        }
        return iZzbj;
    }

    final void zza(zzuo zzuoVar) throws IOException {
        Object obj = this.value;
        if (obj != null) {
            zzur<?, ?> zzurVar = this.zzbhi;
            if (zzurVar.zzbhd) {
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    Object obj2 = Array.get(obj, i);
                    if (obj2 != null) {
                        zzurVar.zza(obj2, zzuoVar);
                    }
                }
                return;
            }
            zzurVar.zza(obj, zzuoVar);
            return;
        }
        for (zzuy zzuyVar : this.zzbhj) {
            zzuoVar.zzcb(zzuyVar.tag);
            zzuoVar.zzm(zzuyVar.zzawe);
        }
    }

    public final boolean equals(Object obj) {
        List<zzuy> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzut)) {
            return false;
        }
        zzut zzutVar = (zzut) obj;
        if (this.value != null && zzutVar.value != null) {
            zzur<?, ?> zzurVar = this.zzbhi;
            if (zzurVar != zzutVar.zzbhi) {
                return false;
            }
            if (!zzurVar.zzbhc.isArray()) {
                return this.value.equals(zzutVar.value);
            }
            Object obj2 = this.value;
            if (obj2 instanceof byte[]) {
                return Arrays.equals((byte[]) obj2, (byte[]) zzutVar.value);
            }
            if (obj2 instanceof int[]) {
                return Arrays.equals((int[]) obj2, (int[]) zzutVar.value);
            }
            if (obj2 instanceof long[]) {
                return Arrays.equals((long[]) obj2, (long[]) zzutVar.value);
            }
            if (obj2 instanceof float[]) {
                return Arrays.equals((float[]) obj2, (float[]) zzutVar.value);
            }
            if (obj2 instanceof double[]) {
                return Arrays.equals((double[]) obj2, (double[]) zzutVar.value);
            }
            if (obj2 instanceof boolean[]) {
                return Arrays.equals((boolean[]) obj2, (boolean[]) zzutVar.value);
            }
            return Arrays.deepEquals((Object[]) obj2, (Object[]) zzutVar.value);
        }
        List<zzuy> list2 = this.zzbhj;
        if (list2 != null && (list = zzutVar.zzbhj) != null) {
            return list2.equals(list);
        }
        try {
            return Arrays.equals(toByteArray(), zzutVar.toByteArray());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private final byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzy()];
        zza(zzuo.zzl(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzrz, reason: merged with bridge method [inline-methods] */
    public final zzut clone() {
        zzut zzutVar = new zzut();
        try {
            zzutVar.zzbhi = this.zzbhi;
            List<zzuy> list = this.zzbhj;
            if (list == null) {
                zzutVar.zzbhj = null;
            } else {
                zzutVar.zzbhj.addAll(list);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzuw) {
                    zzutVar.value = (zzuw) ((zzuw) obj).clone();
                    return zzutVar;
                }
                if (obj instanceof byte[]) {
                    zzutVar.value = ((byte[]) obj).clone();
                    return zzutVar;
                }
                int i = 0;
                if (obj instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) obj;
                    byte[][] bArr2 = new byte[bArr.length][];
                    zzutVar.value = bArr2;
                    while (i < bArr.length) {
                        bArr2[i] = (byte[]) bArr[i].clone();
                        i++;
                    }
                } else {
                    if (obj instanceof boolean[]) {
                        zzutVar.value = ((boolean[]) obj).clone();
                        return zzutVar;
                    }
                    if (obj instanceof int[]) {
                        zzutVar.value = ((int[]) obj).clone();
                        return zzutVar;
                    }
                    if (obj instanceof long[]) {
                        zzutVar.value = ((long[]) obj).clone();
                        return zzutVar;
                    }
                    if (obj instanceof float[]) {
                        zzutVar.value = ((float[]) obj).clone();
                        return zzutVar;
                    }
                    if (obj instanceof double[]) {
                        zzutVar.value = ((double[]) obj).clone();
                        return zzutVar;
                    }
                    if (obj instanceof zzuw[]) {
                        zzuw[] zzuwVarArr = (zzuw[]) obj;
                        zzuw[] zzuwVarArr2 = new zzuw[zzuwVarArr.length];
                        zzutVar.value = zzuwVarArr2;
                        while (i < zzuwVarArr.length) {
                            zzuwVarArr2[i] = (zzuw) zzuwVarArr[i].clone();
                            i++;
                        }
                    }
                }
            }
            return zzutVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
