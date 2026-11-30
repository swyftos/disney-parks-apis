package com.disney.commerce.hkdlcommercelib.features.checkout;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutPrerequisite;", C4Constants.LogDomain.DEFAULT, "lastName", C4Constants.LogDomain.DEFAULT, "firstName", "email", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "getLastName", "()Ljava/lang/CharSequence;", "setLastName", "(Ljava/lang/CharSequence;)V", "getFirstName", "setFirstName", "getEmail", "setEmail", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CheckoutPrerequisite {
    public static final int $stable = 8;
    private CharSequence email;
    private CharSequence firstName;
    private CharSequence lastName;

    public CheckoutPrerequisite() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CheckoutPrerequisite copy$default(CheckoutPrerequisite checkoutPrerequisite, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = checkoutPrerequisite.lastName;
        }
        if ((i & 2) != 0) {
            charSequence2 = checkoutPrerequisite.firstName;
        }
        if ((i & 4) != 0) {
            charSequence3 = checkoutPrerequisite.email;
        }
        return checkoutPrerequisite.copy(charSequence, charSequence2, charSequence3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CharSequence getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getEmail() {
        return this.email;
    }

    public final CheckoutPrerequisite copy(CharSequence lastName, CharSequence firstName, CharSequence email) {
        return new CheckoutPrerequisite(lastName, firstName, email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPrerequisite)) {
            return false;
        }
        CheckoutPrerequisite checkoutPrerequisite = (CheckoutPrerequisite) other;
        return Intrinsics.areEqual(this.lastName, checkoutPrerequisite.lastName) && Intrinsics.areEqual(this.firstName, checkoutPrerequisite.firstName) && Intrinsics.areEqual(this.email, checkoutPrerequisite.email);
    }

    public final CharSequence getEmail() {
        return this.email;
    }

    public final CharSequence getFirstName() {
        return this.firstName;
    }

    public final CharSequence getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        CharSequence charSequence = this.lastName;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.firstName;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.email;
        return iHashCode2 + (charSequence3 != null ? charSequence3.hashCode() : 0);
    }

    public final void setEmail(CharSequence charSequence) {
        this.email = charSequence;
    }

    public final void setFirstName(CharSequence charSequence) {
        this.firstName = charSequence;
    }

    public final void setLastName(CharSequence charSequence) {
        this.lastName = charSequence;
    }

    public String toString() {
        return "CheckoutPrerequisite(lastName=" + ((Object) this.lastName) + ", firstName=" + ((Object) this.firstName) + ", email=" + ((Object) this.email) + ")";
    }

    public CheckoutPrerequisite(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.lastName = charSequence;
        this.firstName = charSequence2;
        this.email = charSequence3;
    }

    public /* synthetic */ CheckoutPrerequisite(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : charSequence2, (i & 4) != 0 ? null : charSequence3);
    }
}
