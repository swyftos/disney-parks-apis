package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.vision.barcode.Barcode;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kb0.b;
import kb0.c;
import kb0.d;
import kb0.e;
import kb0.f;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzak implements e {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final c zzb;
    private static final c zzc;
    private static final d zzd;
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final d zzh;
    private final zzao zzi = new zzao(this);

    static {
        c.b bVarA = c.a("key");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarA.b(zzaeVar.zzb()).a();
        c.b bVarA2 = c.a("value");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarA2.b(zzaeVar2.zzb()).a();
        zzd = new d() { // from class: com.google.android.gms.internal.mlkit_vision_common.zzaj
            public final void encode(Object obj, Object obj2) throws IOException {
                zzak.zzg((Map.Entry) obj, (e) obj2);
            }
        };
    }

    zzak(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.zze = outputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = dVar;
    }

    static /* synthetic */ void zzg(Map.Entry entry, e eVar) throws IOException {
        eVar.add(zzb, entry.getKey());
        eVar.add(zzc, entry.getValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    private static int zzh(c cVar) throws b {
        zzai zzaiVar = (zzai) cVar.c(zzai.class);
        if (zzaiVar != null) {
            return zzaiVar.zza();
        }
        throw new b("Field has no @Protobuf config");
    }

    private final long zzi(d dVar, Object obj) throws IOException {
        zzaf zzafVar = new zzaf();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzafVar;
            try {
                dVar.encode(obj, this);
                this.zze = outputStream;
                long jZza = zzafVar.zza();
                zzafVar.close();
                return jZza;
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzafVar.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    private static zzai zzj(c cVar) throws b {
        zzai zzaiVar = (zzai) cVar.c(zzai.class);
        if (zzaiVar != null) {
            return zzaiVar;
        }
        throw new b("Field has no @Protobuf config");
    }

    private final zzak zzk(d dVar, c cVar, Object obj, boolean z) throws IOException {
        long jZzi = zzi(dVar, obj);
        if (z && jZzi == 0) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 2);
        zzo(jZzi);
        dVar.encode(obj, this);
        return this;
    }

    private final zzak zzl(f fVar, c cVar, Object obj, boolean z) throws IOException {
        this.zzi.zza(cVar, z);
        fVar.encode(obj, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.zze.write((i & 127) | Barcode.ITF);
            i >>>= 7;
        }
        this.zze.write(i & 127);
    }

    private final void zzo(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.zze.write((((int) j) & 127) | Barcode.ITF);
            j >>>= 7;
        }
        this.zze.write(((int) j) & 127);
    }

    public final e add(c cVar, double d) throws IOException {
        zza(cVar, d, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e inline(Object obj) throws IOException, b {
        zzf(obj);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e nested(c cVar) throws IOException, b {
        throw new b("nested() is not implemented for protobuf encoding.");
    }

    final e zza(c cVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 1);
        this.zze.write(zzm(8).putDouble(d).array());
        return this;
    }

    final e zzb(c cVar, float f, boolean z) throws IOException {
        if (z && f == BitmapDescriptorFactory.HUE_RED) {
            return this;
        }
        zzn((zzh(cVar) << 3) | 5);
        this.zze.write(zzm(4).putFloat(f).array());
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    final e zzc(c cVar, Object obj, boolean z) throws IOException, b {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    zzn((zzh(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(zza);
                    zzn(bytes.length);
                    this.zze.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    zzc(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    zzk(zzd, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    zza(cVar, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    zzb(cVar, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    zze(cVar, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    zzd(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    d dVar = (d) this.zzf.get(obj.getClass());
                    if (dVar != null) {
                        zzk(dVar, cVar, obj, z);
                        return this;
                    }
                    f fVar = (f) this.zzg.get(obj.getClass());
                    if (fVar != null) {
                        zzl(fVar, cVar, obj, z);
                        return this;
                    }
                    if (obj instanceof zzag) {
                        zzd(cVar, ((zzag) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        zzd(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    zzk(this.zzh, cVar, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    zzn((zzh(cVar) << 3) | 2);
                    zzn(bArr.length);
                    this.zze.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    final zzak zzd(c cVar, int i, boolean z) throws IOException, b {
        if (!z || i != 0) {
            zzai zzaiVarZzj = zzj(cVar);
            zzah zzahVar = zzah.DEFAULT;
            int iOrdinal = zzaiVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzaiVarZzj.zza() << 3);
                zzn(i);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzaiVarZzj.zza() << 3);
                zzn((i + i) ^ (i >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzaiVarZzj.zza() << 3) | 5);
                this.zze.write(zzm(4).putInt(i).array());
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    final zzak zze(c cVar, long j, boolean z) throws IOException, b {
        if (!z || j != 0) {
            zzai zzaiVarZzj = zzj(cVar);
            zzah zzahVar = zzah.DEFAULT;
            int iOrdinal = zzaiVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzaiVarZzj.zza() << 3);
                zzo(j);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzaiVarZzj.zza() << 3);
                zzo((j >> 63) ^ (j + j));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzaiVarZzj.zza() << 3) | 1);
                this.zze.write(zzm(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    final zzak zzf(Object obj) throws IOException, b {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.zzf.get(obj.getClass());
        if (dVar == null) {
            throw new b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.encode(obj, this);
        return this;
    }

    public final e add(c cVar, float f) throws IOException {
        zzb(cVar, f, true);
        return this;
    }

    public final e nested(String str) throws IOException {
        return nested(c.d(str));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final /* synthetic */ e add(c cVar, int i) throws IOException, b {
        zzd(cVar, i, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final /* synthetic */ e add(c cVar, long j) throws IOException, b {
        zze(cVar, j, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e add(c cVar, Object obj) throws IOException, b {
        zzc(cVar, obj, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final /* synthetic */ e add(c cVar, boolean z) throws IOException, b {
        zzd(cVar, z ? 1 : 0, true);
        return this;
    }

    public final e add(String str, double d) throws IOException {
        zza(c.d(str), d, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e add(String str, int i) throws IOException, b {
        zzd(c.d(str), i, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e add(String str, long j) throws IOException, b {
        zze(c.d(str), j, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e add(String str, Object obj) throws IOException, b {
        zzc(c.d(str), obj, true);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kb0.b */
    public final e add(String str, boolean z) throws IOException, b {
        zzd(c.d(str), z ? 1 : 0, true);
        return this;
    }
}
