package com.google.android.gms.recaptchabase;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes30.dex */
@SafeParcelable.Class(creator = "InitResultCreator")
public final class InitResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<InitResult> CREATOR = new zzg();

    public static final class Builder {
        private final InitResult zza = new InitResult();

        public Builder() {
        }

        public InitResult build() {
            return this.zza;
        }

        public Builder(InitResult initResult) {
        }
    }

    @SafeParcelable.Constructor
    InitResult() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof InitResult);
    }

    public int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        SafeParcelWriter.finishObjectHeader(parcel, SafeParcelWriter.beginObjectHeader(parcel));
    }
}
