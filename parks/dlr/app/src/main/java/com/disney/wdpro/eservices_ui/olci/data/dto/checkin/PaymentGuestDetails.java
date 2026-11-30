package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentGuestDetails;", "", "firstName", "", "lastName", "age", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getAge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentGuestDetails {
    public static final int $stable = 0;

    @NotNull
    private final String age;

    @NotNull
    private final String firstName;

    @NotNull
    private final String lastName;

    public PaymentGuestDetails(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        Intrinsics.checkNotNullParameter(str3, "age");
        this.firstName = str;
        this.lastName = str2;
        this.age = str3;
    }

    public static /* synthetic */ PaymentGuestDetails copy$default(PaymentGuestDetails paymentGuestDetails, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = paymentGuestDetails.getFirstName();
        }
        if ((i & 2) != 0) {
            str2 = paymentGuestDetails.getLastName();
        }
        if ((i & 4) != 0) {
            str3 = paymentGuestDetails.getAge();
        }
        return paymentGuestDetails.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return getFirstName();
    }

    @NotNull
    public final String component2() {
        return getLastName();
    }

    @NotNull
    public final String component3() {
        return getAge();
    }

    @NotNull
    public final PaymentGuestDetails copy(@NotNull String firstName, @NotNull String lastName, @NotNull String age) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(age, "age");
        return new PaymentGuestDetails(firstName, lastName, age);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentGuestDetails)) {
            return false;
        }
        PaymentGuestDetails paymentGuestDetails = (PaymentGuestDetails) other;
        return Intrinsics.areEqual(getFirstName(), paymentGuestDetails.getFirstName()) && Intrinsics.areEqual(getLastName(), paymentGuestDetails.getLastName()) && Intrinsics.areEqual(getAge(), paymentGuestDetails.getAge());
    }

    @NotNull
    public String getAge() {
        return this.age;
    }

    @NotNull
    public String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        return (((getFirstName().hashCode() * 31) + getLastName().hashCode()) * 31) + getAge().hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentGuestDetails(firstName=" + getFirstName() + ", lastName=" + getLastName() + ", age=" + getAge() + ")";
    }
}
