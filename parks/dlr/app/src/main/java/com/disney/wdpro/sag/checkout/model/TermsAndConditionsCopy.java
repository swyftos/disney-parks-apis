package com.disney.wdpro.sag.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;", "Landroid/os/Parcelable;", "termsAndConditions", "", "termsOfUse", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTermsAndConditions", "()Ljava/lang/String;", "getTermsOfUse", "getTitle", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TermsAndConditionsCopy implements Parcelable {

    @NotNull
    private final String termsAndConditions;

    @NotNull
    private final String termsOfUse;

    @NotNull
    private final String title;

    @NotNull
    public static final Parcelable.Creator<TermsAndConditionsCopy> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermsAndConditionsCopy> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TermsAndConditionsCopy createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TermsAndConditionsCopy(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TermsAndConditionsCopy[] newArray(int i) {
            return new TermsAndConditionsCopy[i];
        }
    }

    public TermsAndConditionsCopy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "termsAndConditions");
        Intrinsics.checkNotNullParameter(str2, "termsOfUse");
        Intrinsics.checkNotNullParameter(str3, "title");
        this.termsAndConditions = str;
        this.termsOfUse = str2;
        this.title = str3;
    }

    public static /* synthetic */ TermsAndConditionsCopy copy$default(TermsAndConditionsCopy termsAndConditionsCopy, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = termsAndConditionsCopy.termsAndConditions;
        }
        if ((i & 2) != 0) {
            str2 = termsAndConditionsCopy.termsOfUse;
        }
        if ((i & 4) != 0) {
            str3 = termsAndConditionsCopy.title;
        }
        return termsAndConditionsCopy.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTermsOfUse() {
        return this.termsOfUse;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final TermsAndConditionsCopy copy(@NotNull String termsAndConditions, @NotNull String termsOfUse, @NotNull String title) {
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Intrinsics.checkNotNullParameter(termsOfUse, "termsOfUse");
        Intrinsics.checkNotNullParameter(title, "title");
        return new TermsAndConditionsCopy(termsAndConditions, termsOfUse, title);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsCopy)) {
            return false;
        }
        TermsAndConditionsCopy termsAndConditionsCopy = (TermsAndConditionsCopy) other;
        return Intrinsics.areEqual(this.termsAndConditions, termsAndConditionsCopy.termsAndConditions) && Intrinsics.areEqual(this.termsOfUse, termsAndConditionsCopy.termsOfUse) && Intrinsics.areEqual(this.title, termsAndConditionsCopy.title);
    }

    @NotNull
    public final String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    public final String getTermsOfUse() {
        return this.termsOfUse;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.termsAndConditions.hashCode() * 31) + this.termsOfUse.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "TermsAndConditionsCopy(termsAndConditions=" + this.termsAndConditions + ", termsOfUse=" + this.termsOfUse + ", title=" + this.title + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.termsAndConditions);
        dest.writeString(this.termsOfUse);
        dest.writeString(this.title);
    }
}
