package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@SafeParcelable.Class(creator = "ContactInfoParcelCreator")
public final class zzoq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoq> CREATOR = new zzpd();

    @SafeParcelable.Field(getter = "getName", id = 1)
    private final zzou zza;

    @SafeParcelable.Field(getter = "getOrganization", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getPhones", id = 4)
    private final zzov[] zzd;

    @SafeParcelable.Field(getter = "getEmails", id = 5)
    private final zzos[] zze;

    @SafeParcelable.Field(getter = "getUrls", id = 6)
    private final String[] zzf;

    @SafeParcelable.Field(getter = "getAddresses", id = 7)
    private final zzon[] zzg;

    @SafeParcelable.Constructor
    public zzoq(@SafeParcelable.Param(id = 1) zzou zzouVar, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) zzov[] zzovVarArr, @SafeParcelable.Param(id = 5) zzos[] zzosVarArr, @SafeParcelable.Param(id = 6) String[] strArr, @SafeParcelable.Param(id = 7) zzon[] zzonVarArr) {
        this.zza = zzouVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzovVarArr;
        this.zze = zzosVarArr;
        this.zzf = strArr;
        this.zzg = zzonVarArr;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_code_scanner.zzov[]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_code_scanner.zzos[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_code_scanner.zzon[]] */
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeTypedArray(parcel, 4, (Parcelable[]) this.zzd, i, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, (Parcelable[]) this.zze, i, false);
        SafeParcelWriter.writeStringArray(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeTypedArray(parcel, 7, (Parcelable[]) this.zzg, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzou zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final zzon[] zzd() {
        return this.zzg;
    }

    public final zzos[] zze() {
        return this.zze;
    }

    public final zzov[] zzf() {
        return this.zzd;
    }

    public final String[] zzg() {
        return this.zzf;
    }
}
