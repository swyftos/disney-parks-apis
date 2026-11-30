package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@SafeParcelable.Class(creator = "ContactInfoParcelCreator")
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new zzbi();

    @SafeParcelable.Field(getter = "getName", id = 1)
    private final zzat zza;

    @SafeParcelable.Field(getter = "getOrganization", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getPhones", id = 4)
    private final zzau[] zzd;

    @SafeParcelable.Field(getter = "getEmails", id = 5)
    private final zzar[] zze;

    @SafeParcelable.Field(getter = "getUrls", id = 6)
    private final String[] zzf;

    @SafeParcelable.Field(getter = "getAddresses", id = 7)
    private final zzam[] zzg;

    @SafeParcelable.Constructor
    public zzap(@SafeParcelable.Param(id = 1) zzat zzatVar, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) zzau[] zzauVarArr, @SafeParcelable.Param(id = 5) zzar[] zzarVarArr, @SafeParcelable.Param(id = 6) String[] strArr, @SafeParcelable.Param(id = 7) zzam[] zzamVarArr) {
        this.zza = zzatVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzauVarArr;
        this.zze = zzarVarArr;
        this.zzf = strArr;
        this.zzg = zzamVarArr;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau[]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.os.Parcelable[], com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam[]] */
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractSafeParcelable abstractSafeParcelable = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, abstractSafeParcelable, i, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeTypedArray(parcel, 4, (Parcelable[]) this.zzd, i, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, (Parcelable[]) this.zze, i, false);
        SafeParcelWriter.writeStringArray(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeTypedArray(parcel, 7, (Parcelable[]) this.zzg, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
