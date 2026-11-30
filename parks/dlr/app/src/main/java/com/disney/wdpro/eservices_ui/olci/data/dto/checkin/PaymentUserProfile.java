package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfile;", "", "name", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfileName;", "address", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfileAddress;", "emailAddress", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfileName;Ljava/util/List;Ljava/lang/String;)V", "getName", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfileName;", "getAddress", "()Ljava/util/List;", "getEmailAddress", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentUserProfile {
    public static final int $stable = 8;

    @NotNull
    private final List<PaymentUserProfileAddress> address;

    @NotNull
    private final String emailAddress;

    @NotNull
    private final PaymentUserProfileName name;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentUserProfile(@NotNull PaymentUserProfileName paymentUserProfileName, @NotNull List<? extends PaymentUserProfileAddress> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(paymentUserProfileName, "name");
        Intrinsics.checkNotNullParameter(list, "address");
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.name = paymentUserProfileName;
        this.address = list;
        this.emailAddress = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentUserProfile copy$default(PaymentUserProfile paymentUserProfile, PaymentUserProfileName paymentUserProfileName, List list, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            paymentUserProfileName = paymentUserProfile.getName();
        }
        if ((i & 2) != 0) {
            list = paymentUserProfile.getAddress();
        }
        if ((i & 4) != 0) {
            str = paymentUserProfile.getEmailAddress();
        }
        return paymentUserProfile.copy(paymentUserProfileName, list, str);
    }

    @NotNull
    public final PaymentUserProfileName component1() {
        return getName();
    }

    @NotNull
    public final List<PaymentUserProfileAddress> component2() {
        return getAddress();
    }

    @NotNull
    public final String component3() {
        return getEmailAddress();
    }

    @NotNull
    public final PaymentUserProfile copy(@NotNull PaymentUserProfileName name, @NotNull List<? extends PaymentUserProfileAddress> address, @NotNull String emailAddress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
        return new PaymentUserProfile(name, address, emailAddress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentUserProfile)) {
            return false;
        }
        PaymentUserProfile paymentUserProfile = (PaymentUserProfile) other;
        return Intrinsics.areEqual(getName(), paymentUserProfile.getName()) && Intrinsics.areEqual(getAddress(), paymentUserProfile.getAddress()) && Intrinsics.areEqual(getEmailAddress(), paymentUserProfile.getEmailAddress());
    }

    @NotNull
    public List<PaymentUserProfileAddress> getAddress() {
        return this.address;
    }

    @NotNull
    public String getEmailAddress() {
        return this.emailAddress;
    }

    @NotNull
    public PaymentUserProfileName getName() {
        return this.name;
    }

    public int hashCode() {
        return (((getName().hashCode() * 31) + getAddress().hashCode()) * 31) + getEmailAddress().hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentUserProfile(name=" + getName() + ", address=" + getAddress() + ", emailAddress=" + getEmailAddress() + ")";
    }
}
