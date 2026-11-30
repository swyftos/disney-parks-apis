package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "", ItineraryHybridActivity.TITlE_PARAM, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "email", "phone", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEmail", "getPhone", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContactInformation {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility email;

    @NotNull
    private final TextWithAccessibility phone;

    @NotNull
    private final TextWithAccessibility title;

    public ContactInformation(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, ItineraryHybridActivity.TITlE_PARAM);
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "email");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "phone");
        this.title = textWithAccessibility;
        this.email = textWithAccessibility2;
        this.phone = textWithAccessibility3;
    }

    public static /* synthetic */ ContactInformation copy$default(ContactInformation contactInformation, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = contactInformation.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = contactInformation.email;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = contactInformation.phone;
        }
        return contactInformation.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getPhone() {
        return this.phone;
    }

    @NotNull
    public final ContactInformation copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility email, @NotNull TextWithAccessibility phone) {
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new ContactInformation(title, email, phone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInformation)) {
            return false;
        }
        ContactInformation contactInformation = (ContactInformation) other;
        return Intrinsics.areEqual(this.title, contactInformation.title) && Intrinsics.areEqual(this.email, contactInformation.email) && Intrinsics.areEqual(this.phone, contactInformation.phone);
    }

    @NotNull
    public final TextWithAccessibility getEmail() {
        return this.email;
    }

    @NotNull
    public final TextWithAccessibility getPhone() {
        return this.phone;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.email.hashCode()) * 31) + this.phone.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContactInformation(title=" + this.title + ", email=" + this.email + ", phone=" + this.phone + ")";
    }
}
