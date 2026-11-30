package com.disney.wdpro.mmdp.data.model.guests;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "Landroid/os/Parcelable;", "id", "", "firstName", "lastName", "accountType", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassAccountType;", MmdpAnalyticsConstants.KEY_AFFILIATION, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassAccountType;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getFirstName", "getLastName", "getAccountType", "()Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassAccountType;", "getAffiliations", "()Ljava/util/List;", "name", "getName", "component1", "component2", "component3", "component4", "component5", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpGuest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MmdpGuest> CREATOR = new Creator();

    @NotNull
    private final MmdpDigitalPassInformation.DigitalPassAccountType accountType;

    @NotNull
    private final List<String> affiliations;

    @NotNull
    private final String firstName;

    @NotNull
    private final String id;

    @NotNull
    private final String lastName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MmdpGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MmdpGuest(parcel.readString(), parcel.readString(), parcel.readString(), MmdpDigitalPassInformation.DigitalPassAccountType.valueOf(parcel.readString()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpGuest[] newArray(int i) {
            return new MmdpGuest[i];
        }
    }

    public MmdpGuest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull MmdpDigitalPassInformation.DigitalPassAccountType digitalPassAccountType, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "firstName");
        Intrinsics.checkNotNullParameter(str3, "lastName");
        Intrinsics.checkNotNullParameter(digitalPassAccountType, "accountType");
        Intrinsics.checkNotNullParameter(list, MmdpAnalyticsConstants.KEY_AFFILIATION);
        this.id = str;
        this.firstName = str2;
        this.lastName = str3;
        this.accountType = digitalPassAccountType;
        this.affiliations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpGuest copy$default(MmdpGuest mmdpGuest, String str, String str2, String str3, MmdpDigitalPassInformation.DigitalPassAccountType digitalPassAccountType, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpGuest.id;
        }
        if ((i & 2) != 0) {
            str2 = mmdpGuest.firstName;
        }
        if ((i & 4) != 0) {
            str3 = mmdpGuest.lastName;
        }
        if ((i & 8) != 0) {
            digitalPassAccountType = mmdpGuest.accountType;
        }
        if ((i & 16) != 0) {
            list = mmdpGuest.affiliations;
        }
        List list2 = list;
        String str4 = str3;
        return mmdpGuest.copy(str, str2, str4, digitalPassAccountType, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MmdpDigitalPassInformation.DigitalPassAccountType getAccountType() {
        return this.accountType;
    }

    @NotNull
    public final List<String> component5() {
        return this.affiliations;
    }

    @NotNull
    public final MmdpGuest copy(@NotNull String id, @NotNull String firstName, @NotNull String lastName, @NotNull MmdpDigitalPassInformation.DigitalPassAccountType accountType, @NotNull List<String> affiliations) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(affiliations, MmdpAnalyticsConstants.KEY_AFFILIATION);
        return new MmdpGuest(id, firstName, lastName, accountType, affiliations);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpGuest)) {
            return false;
        }
        MmdpGuest mmdpGuest = (MmdpGuest) other;
        return Intrinsics.areEqual(this.id, mmdpGuest.id) && Intrinsics.areEqual(this.firstName, mmdpGuest.firstName) && Intrinsics.areEqual(this.lastName, mmdpGuest.lastName) && this.accountType == mmdpGuest.accountType && Intrinsics.areEqual(this.affiliations, mmdpGuest.affiliations);
    }

    @NotNull
    public final MmdpDigitalPassInformation.DigitalPassAccountType getAccountType() {
        return this.accountType;
    }

    @NotNull
    public final List<String> getAffiliations() {
        return this.affiliations;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getName() {
        return this.firstName + " " + this.lastName;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.affiliations.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpGuest(id=" + this.id + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", accountType=" + this.accountType + ", affiliations=" + this.affiliations + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.accountType.name());
        dest.writeStringList(this.affiliations);
    }

    public /* synthetic */ MmdpGuest(String str, String str2, String str3, MmdpDigitalPassInformation.DigitalPassAccountType digitalPassAccountType, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, digitalPassAccountType, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
    }
}
