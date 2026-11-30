package com.disney.wdpro.mmdp.data.model.passes;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0004*+,-B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001fHÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006."}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Landroid/os/Parcelable;", "guest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "passId", "", "status", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassStatus;", "provStatus", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalProvisionStatus;", "themeId", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassStatus;Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalProvisionStatus;Ljava/lang/String;)V", "getGuest", "()Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "getPassId", "()Ljava/lang/String;", "getStatus", "()Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassStatus;", "getProvStatus", "()Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalProvisionStatus;", "getThemeId", "isActivePass", "", "component1", "component2", "component3", "component4", "component5", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "DigitalPassStatus", "DigitalPassAccountType", "DigitalProvisionStatus", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDigitalPassInformation implements Parcelable {

    @NotNull
    private final MmdpGuest guest;

    @NotNull
    private final String passId;

    @NotNull
    private final DigitalProvisionStatus provStatus;

    @NotNull
    private final DigitalPassStatus status;

    @Nullable
    private final String themeId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<MmdpDigitalPassInformation> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$Companion;", "", "<init>", "()V", "getDigitalPassComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lkotlin/Comparator;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Comparator<MmdpDigitalPassInformation> getDigitalPassComparator() {
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation$Companion$getDigitalPassComparator$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MmdpDigitalPassInformation) t).getGuest().getFirstName(), ((MmdpDigitalPassInformation) t2).getGuest().getFirstName());
                }
            };
            return new Comparator() { // from class: com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation$Companion$getDigitalPassComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MmdpDigitalPassInformation) t).getGuest().getLastName(), ((MmdpDigitalPassInformation) t2).getGuest().getLastName());
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MmdpDigitalPassInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpDigitalPassInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MmdpDigitalPassInformation(MmdpGuest.CREATOR.createFromParcel(parcel), parcel.readString(), DigitalPassStatus.valueOf(parcel.readString()), DigitalProvisionStatus.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpDigitalPassInformation[] newArray(int i) {
            return new MmdpDigitalPassInformation[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassAccountType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "MANAGED", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum DigitalPassAccountType {
        PRIMARY,
        MANAGED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DigitalPassAccountType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalPassStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "UNLINKED", "SUSPENDED", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum DigitalPassStatus {
        ACTIVE,
        UNLINKED,
        SUSPENDED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DigitalPassStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation$DigitalProvisionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "PROVISIONED", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum DigitalProvisionStatus {
        NEW,
        PROVISIONED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DigitalProvisionStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public MmdpDigitalPassInformation(@NotNull MmdpGuest mmdpGuest, @NotNull String str, @NotNull DigitalPassStatus digitalPassStatus, @NotNull DigitalProvisionStatus digitalProvisionStatus, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(mmdpGuest, "guest");
        Intrinsics.checkNotNullParameter(str, "passId");
        Intrinsics.checkNotNullParameter(digitalPassStatus, "status");
        Intrinsics.checkNotNullParameter(digitalProvisionStatus, "provStatus");
        this.guest = mmdpGuest;
        this.passId = str;
        this.status = digitalPassStatus;
        this.provStatus = digitalProvisionStatus;
        this.themeId = str2;
    }

    public static /* synthetic */ MmdpDigitalPassInformation copy$default(MmdpDigitalPassInformation mmdpDigitalPassInformation, MmdpGuest mmdpGuest, String str, DigitalPassStatus digitalPassStatus, DigitalProvisionStatus digitalProvisionStatus, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpGuest = mmdpDigitalPassInformation.guest;
        }
        if ((i & 2) != 0) {
            str = mmdpDigitalPassInformation.passId;
        }
        if ((i & 4) != 0) {
            digitalPassStatus = mmdpDigitalPassInformation.status;
        }
        if ((i & 8) != 0) {
            digitalProvisionStatus = mmdpDigitalPassInformation.provStatus;
        }
        if ((i & 16) != 0) {
            str2 = mmdpDigitalPassInformation.themeId;
        }
        String str3 = str2;
        DigitalPassStatus digitalPassStatus2 = digitalPassStatus;
        return mmdpDigitalPassInformation.copy(mmdpGuest, str, digitalPassStatus2, digitalProvisionStatus, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpGuest getGuest() {
        return this.guest;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassId() {
        return this.passId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DigitalPassStatus getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DigitalProvisionStatus getProvStatus() {
        return this.provStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    @NotNull
    public final MmdpDigitalPassInformation copy(@NotNull MmdpGuest guest, @NotNull String passId, @NotNull DigitalPassStatus status, @NotNull DigitalProvisionStatus provStatus, @Nullable String themeId) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(passId, "passId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(provStatus, "provStatus");
        return new MmdpDigitalPassInformation(guest, passId, status, provStatus, themeId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDigitalPassInformation)) {
            return false;
        }
        MmdpDigitalPassInformation mmdpDigitalPassInformation = (MmdpDigitalPassInformation) other;
        return Intrinsics.areEqual(this.guest, mmdpDigitalPassInformation.guest) && Intrinsics.areEqual(this.passId, mmdpDigitalPassInformation.passId) && this.status == mmdpDigitalPassInformation.status && this.provStatus == mmdpDigitalPassInformation.provStatus && Intrinsics.areEqual(this.themeId, mmdpDigitalPassInformation.themeId);
    }

    @NotNull
    public final MmdpGuest getGuest() {
        return this.guest;
    }

    @NotNull
    public final String getPassId() {
        return this.passId;
    }

    @NotNull
    public final DigitalProvisionStatus getProvStatus() {
        return this.provStatus;
    }

    @NotNull
    public final DigitalPassStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.guest.hashCode() * 31) + this.passId.hashCode()) * 31) + this.status.hashCode()) * 31) + this.provStatus.hashCode()) * 31;
        String str = this.themeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isActivePass() {
        return this.status == DigitalPassStatus.ACTIVE && this.provStatus == DigitalProvisionStatus.PROVISIONED;
    }

    @NotNull
    public String toString() {
        return "MmdpDigitalPassInformation(guest=" + this.guest + ", passId=" + this.passId + ", status=" + this.status + ", provStatus=" + this.provStatus + ", themeId=" + this.themeId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.guest.writeToParcel(dest, flags);
        dest.writeString(this.passId);
        dest.writeString(this.status.name());
        dest.writeString(this.provStatus.name());
        dest.writeString(this.themeId);
    }
}
