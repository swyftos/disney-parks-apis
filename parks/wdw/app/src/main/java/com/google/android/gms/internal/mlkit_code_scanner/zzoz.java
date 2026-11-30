package com.google.android.gms.internal.mlkit_code_scanner;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes30.dex */
@SafeParcelable.Class(creator = "BarcodeParcelCreator")
public final class zzoz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoz> CREATOR = new zzpa();

    @SafeParcelable.Field(getter = "getFormat", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getDisplayValue", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getRawValue", id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getRawBytes", id = 4)
    private final byte[] zzd;

    @SafeParcelable.Field(getter = "getCornerPoints", id = 5)
    private final Point[] zze;

    @SafeParcelable.Field(getter = "getValueType", id = 6)
    private final int zzf;

    @SafeParcelable.Field(getter = "getEmailParcel", id = 7)
    private final zzos zzg;

    @SafeParcelable.Field(getter = "getPhoneParcel", id = 8)
    private final zzov zzh;

    @SafeParcelable.Field(getter = "getSmsParcel", id = 9)
    private final zzow zzi;

    @SafeParcelable.Field(getter = "getWiFiParcel", id = 10)
    private final zzoy zzj;

    @SafeParcelable.Field(getter = "getUrlBookmarkParcel", id = 11)
    private final zzox zzk;

    @SafeParcelable.Field(getter = "getGeoPointParcel", id = 12)
    private final zzot zzl;

    @SafeParcelable.Field(getter = "getCalendarEventParcel", id = 13)
    private final zzop zzm;

    @SafeParcelable.Field(getter = "getContactInfoParcel", id = 14)
    private final zzoq zzn;

    @SafeParcelable.Field(getter = "getDriverLicenseParcel", id = 15)
    private final zzor zzo;

    @SafeParcelable.Constructor
    public zzoz(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) byte[] bArr, @SafeParcelable.Param(id = 5) Point[] pointArr, @SafeParcelable.Param(id = 6) int i2, @SafeParcelable.Param(id = 7) zzos zzosVar, @SafeParcelable.Param(id = 8) zzov zzovVar, @SafeParcelable.Param(id = 9) zzow zzowVar, @SafeParcelable.Param(id = 10) zzoy zzoyVar, @SafeParcelable.Param(id = 11) zzox zzoxVar, @SafeParcelable.Param(id = 12) zzot zzotVar, @SafeParcelable.Param(id = 13) zzop zzopVar, @SafeParcelable.Param(id = 14) zzoq zzoqVar, @SafeParcelable.Param(id = 15) zzor zzorVar) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = pointArr;
        this.zzf = i2;
        this.zzg = zzosVar;
        this.zzh = zzovVar;
        this.zzi = zzowVar;
        this.zzj = zzoyVar;
        this.zzk = zzoxVar;
        this.zzl = zzotVar;
        this.zzm = zzopVar;
        this.zzn = zzoqVar;
        this.zzo = zzorVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, this.zze, i, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzg, i, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzh, i, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzi, i, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzj, i, false);
        SafeParcelWriter.writeParcelable(parcel, 11, this.zzk, i, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzl, i, false);
        SafeParcelWriter.writeParcelable(parcel, 13, this.zzm, i, false);
        SafeParcelWriter.writeParcelable(parcel, 14, this.zzn, i, false);
        SafeParcelWriter.writeParcelable(parcel, 15, this.zzo, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzf;
    }

    public final zzop zzc() {
        return this.zzm;
    }

    public final zzoq zzd() {
        return this.zzn;
    }

    public final zzor zze() {
        return this.zzo;
    }

    public final zzos zzf() {
        return this.zzg;
    }

    public final zzot zzg() {
        return this.zzl;
    }

    public final zzov zzh() {
        return this.zzh;
    }

    public final zzow zzi() {
        return this.zzi;
    }

    public final zzox zzj() {
        return this.zzk;
    }

    public final zzoy zzk() {
        return this.zzj;
    }

    public final String zzl() {
        return this.zzb;
    }

    public final String zzm() {
        return this.zzc;
    }

    public final byte[] zzn() {
        return this.zzd;
    }
}
