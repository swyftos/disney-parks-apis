package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgj;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class zzgi<MessageType extends zzgj<MessageType, BuilderType>, BuilderType extends zzgi<MessageType, BuilderType>> implements zzjm {
    protected abstract BuilderType zza(MessageType messagetype);

    public abstract BuilderType zza(zzhf zzhfVar, zzho zzhoVar) throws IOException;

    @Override // 
    /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    public BuilderType zza(byte[] bArr, int i, int i2) throws zzij {
        try {
            zzhf zzhfVarZza = zzhf.zza(bArr, 0, i2, false);
            zza(zzhfVarZza, zzho.zza());
            zzhfVarZza.zza(0);
            return this;
        } catch (zzij e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    public BuilderType zza(byte[] bArr, int i, int i2, zzho zzhoVar) throws zzij {
        try {
            zzhf zzhfVarZza = zzhf.zza(bArr, 0, i2, false);
            zza(zzhfVarZza, zzhoVar);
            zzhfVarZza.zza(0);
            return this;
        } catch (zzij e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    private final String zza(String str) {
        String name = getClass().getName();
        return new StringBuilder(String.valueOf(name).length() + 60 + String.valueOf(str).length()).append("Reading ").append(name).append(" from a ").append(str).append(" threw an IOException (should never happen).").toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzjm
    public final /* synthetic */ zzjm zza(zzjj zzjjVar) {
        if (!h_().getClass().isInstance(zzjjVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        return zza((zzgj) zzjjVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjm
    public final /* synthetic */ zzjm zza(byte[] bArr, zzho zzhoVar) throws zzij {
        return zza(bArr, 0, bArr.length, zzhoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjm
    public final /* synthetic */ zzjm zza(byte[] bArr) throws zzij {
        return zza(bArr, 0, bArr.length);
    }
}
