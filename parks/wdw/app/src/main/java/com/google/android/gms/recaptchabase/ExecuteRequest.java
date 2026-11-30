package com.google.android.gms.recaptchabase;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes30.dex */
@SafeParcelable.Class(creator = "ExecuteRequestCreator")
public final class ExecuteRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ExecuteRequest> CREATOR = new zzb();

    @SafeParcelable.Field(getter = "getNonce", id = 1)
    private String zza;

    @SafeParcelable.Field(getter = "getExecuteId", id = 2)
    private String zzb;

    public static final class Builder {
        private final ExecuteRequest zza;

        public Builder() {
            this.zza = new ExecuteRequest(null);
        }

        public ExecuteRequest build() {
            return this.zza;
        }

        public Builder setExecuteId(String str) {
            this.zza.zzb = str;
            return this;
        }

        public Builder setNonce(String str) {
            this.zza.zza = str;
            return this;
        }

        public Builder(ExecuteRequest executeRequest) {
            ExecuteRequest executeRequest2 = new ExecuteRequest(null);
            this.zza = executeRequest2;
            executeRequest2.zza = executeRequest.zza;
            executeRequest2.zzb = executeRequest.zzb;
        }
    }

    private ExecuteRequest() {
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExecuteRequest) {
            ExecuteRequest executeRequest = (ExecuteRequest) obj;
            if (Objects.equal(this.zza, executeRequest.zza) && Objects.equal(this.zzb, executeRequest.zzb)) {
                return true;
            }
        }
        return false;
    }

    public String getExecuteId() {
        return this.zzb;
    }

    public String getNonce() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(this.zza, this.zzb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getNonce(), false);
        SafeParcelWriter.writeString(parcel, 2, getExecuteId(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    /* synthetic */ ExecuteRequest(zza zzaVar) {
    }

    @SafeParcelable.Constructor
    ExecuteRequest(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2) {
        this.zza = str;
        this.zzb = str2;
    }
}
