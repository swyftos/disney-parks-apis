package com.disney.wdpro.eservices_ui.commons.data.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\b\u0097\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "", "checkoutSectionStatus", "", "contentElements", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;", "reservationReferences", "", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ReservationReference;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;Ljava/util/List;)V", "getCheckoutSectionStatus", "()Ljava/lang/String;", "setCheckoutSectionStatus", "(Ljava/lang/String;)V", "getContentElements", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;", "setContentElements", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;)V", "getReservationReferences", "()Ljava/util/List;", "hasValidInformation", "", "checkStatus", "reqStatus", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckoutDetails {

    @NotNull
    public static final String ACTIVE = "active";

    @NotNull
    public static final String DISABLED = "disabled";

    @NotNull
    public static final String HIDDEN = "hidden";

    @NotNull
    public static final String POST_CHECKOUT = "post_checkout";

    @Nullable
    private String checkoutSectionStatus;

    @Nullable
    private ContentElements contentElements;

    @Nullable
    private final List<ReservationReference> reservationReferences;

    public CheckoutDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutDetails copy$default(CheckoutDetails checkoutDetails, String str, ContentElements contentElements, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = checkoutDetails.getCheckoutSectionStatus();
        }
        if ((i & 2) != 0) {
            contentElements = checkoutDetails.getContentElements();
        }
        if ((i & 4) != 0) {
            list = checkoutDetails.getReservationReferences();
        }
        return checkoutDetails.copy(str, contentElements, list);
    }

    public boolean checkStatus(@NotNull String reqStatus) {
        Intrinsics.checkNotNullParameter(reqStatus, "reqStatus");
        return StringsKt.equals(reqStatus, getCheckoutSectionStatus(), true);
    }

    @Nullable
    public final String component1() {
        return getCheckoutSectionStatus();
    }

    @Nullable
    public final ContentElements component2() {
        return getContentElements();
    }

    @Nullable
    public final List<ReservationReference> component3() {
        return getReservationReferences();
    }

    @NotNull
    public final CheckoutDetails copy(@Nullable String checkoutSectionStatus, @Nullable ContentElements contentElements, @Nullable List<? extends ReservationReference> reservationReferences) {
        return new CheckoutDetails(checkoutSectionStatus, contentElements, reservationReferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutDetails)) {
            return false;
        }
        CheckoutDetails checkoutDetails = (CheckoutDetails) other;
        return Intrinsics.areEqual(getCheckoutSectionStatus(), checkoutDetails.getCheckoutSectionStatus()) && Intrinsics.areEqual(getContentElements(), checkoutDetails.getContentElements()) && Intrinsics.areEqual(getReservationReferences(), checkoutDetails.getReservationReferences());
    }

    @Nullable
    public String getCheckoutSectionStatus() {
        return this.checkoutSectionStatus;
    }

    @Nullable
    public ContentElements getContentElements() {
        return this.contentElements;
    }

    @Nullable
    public List<ReservationReference> getReservationReferences() {
        return this.reservationReferences;
    }

    public boolean hasValidInformation() {
        String checkoutSectionStatus = getCheckoutSectionStatus();
        return (checkoutSectionStatus == null || checkoutSectionStatus.length() == 0 || getContentElements() == null) ? false : true;
    }

    public int hashCode() {
        return ((((getCheckoutSectionStatus() == null ? 0 : getCheckoutSectionStatus().hashCode()) * 31) + (getContentElements() == null ? 0 : getContentElements().hashCode())) * 31) + (getReservationReferences() != null ? getReservationReferences().hashCode() : 0);
    }

    public void setCheckoutSectionStatus(@Nullable String str) {
        this.checkoutSectionStatus = str;
    }

    public void setContentElements(@Nullable ContentElements contentElements) {
        this.contentElements = contentElements;
    }

    @NotNull
    public String toString() {
        return "CheckoutDetails(checkoutSectionStatus=" + getCheckoutSectionStatus() + ", contentElements=" + getContentElements() + ", reservationReferences=" + getReservationReferences() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckoutDetails(@Nullable String str, @Nullable ContentElements contentElements, @Nullable List<? extends ReservationReference> list) {
        this.checkoutSectionStatus = str;
        this.contentElements = contentElements;
        this.reservationReferences = list;
    }

    public /* synthetic */ CheckoutDetails(String str, ContentElements contentElements, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : contentElements, (i & 4) != 0 ? null : list);
    }
}
