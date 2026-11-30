package com.disney.wdpro.ma.orion.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsOutput;", "Landroid/os/Parcelable;", OrionPaymentAnalyticsConstants.LOCATION_KEY, MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "component1", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTermsAndConditionsOutput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionTermsAndConditionsOutput> CREATOR = new Creator();

    @NotNull
    private final String location;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionTermsAndConditionsOutput> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTermsAndConditionsOutput createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionTermsAndConditionsOutput(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTermsAndConditionsOutput[] newArray(int i) {
            return new OrionTermsAndConditionsOutput[i];
        }
    }

    public OrionTermsAndConditionsOutput(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, OrionPaymentAnalyticsConstants.LOCATION_KEY);
        this.location = str;
    }

    public static /* synthetic */ OrionTermsAndConditionsOutput copy$default(OrionTermsAndConditionsOutput orionTermsAndConditionsOutput, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionTermsAndConditionsOutput.location;
        }
        return orionTermsAndConditionsOutput.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final OrionTermsAndConditionsOutput copy(@NotNull String location) {
        Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
        return new OrionTermsAndConditionsOutput(location);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionTermsAndConditionsOutput) && Intrinsics.areEqual(this.location, ((OrionTermsAndConditionsOutput) other).location);
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public int hashCode() {
        return this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTermsAndConditionsOutput(location=" + this.location + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.location);
    }
}
