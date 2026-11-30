package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.CTAProviderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.cta.CancelCTA;
import com.disney.wdpro.dine.mvvm.common.cta.FindOnMapCTA;
import com.disney.wdpro.dine.mvvm.common.cta.ModifyReservationCTA;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderRecyclerModel;", "", "isReservationOwner", "isModificationAllowed", "isTableServiceOrRestaurant", "isFacilityPrepaid", "focusOnAccessibility", "isCheckInOnProgress", "isCancelCtaHidden", "isModifyCtaHidden", "isFromConfirmation", "", "modifyLabel", "findOnMapLabel", "cancelLabel", "<init>", "(ZZZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "()Ljava/util/List;", "Z", "getFocusOnAccessibility$dine_ui_release", "()Z", "setFocusOnAccessibility$dine_ui_release", "(Z)V", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationActionsRecyclerModel implements CTAProviderRecyclerModel {

    @NotNull
    private final String cancelLabel;

    @NotNull
    private final String findOnMapLabel;
    private boolean focusOnAccessibility;
    private final boolean isCancelCtaHidden;
    private final boolean isCheckInOnProgress;
    private final boolean isFacilityPrepaid;
    private final boolean isFromConfirmation;
    private final boolean isModificationAllowed;
    private final boolean isModifyCtaHidden;
    private final boolean isReservationOwner;
    private final boolean isTableServiceOrRestaurant;

    @NotNull
    private final String modifyLabel;

    public ReservationActionsRecyclerModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "modifyLabel");
        Intrinsics.checkNotNullParameter(str2, "findOnMapLabel");
        Intrinsics.checkNotNullParameter(str3, "cancelLabel");
        this.isReservationOwner = z;
        this.isModificationAllowed = z2;
        this.isTableServiceOrRestaurant = z3;
        this.isFacilityPrepaid = z4;
        this.focusOnAccessibility = z5;
        this.isCheckInOnProgress = z6;
        this.isCancelCtaHidden = z7;
        this.isModifyCtaHidden = z8;
        this.isFromConfirmation = z9;
        this.modifyLabel = str;
        this.findOnMapLabel = str2;
        this.cancelLabel = str3;
    }

    @NotNull
    public final List<j> getCTAs() {
        ArrayList arrayList = new ArrayList();
        if (this.isReservationOwner && !this.isCheckInOnProgress && !this.isCancelCtaHidden && !this.isFromConfirmation) {
            arrayList.add(new CancelCTA(this.cancelLabel));
        }
        arrayList.add(new FindOnMapCTA(this.findOnMapLabel));
        if (this.isModificationAllowed && this.isReservationOwner && this.isTableServiceOrRestaurant && !this.isFacilityPrepaid && !this.isCheckInOnProgress && !this.isModifyCtaHidden && !this.isFromConfirmation) {
            arrayList.add(new ModifyReservationCTA(this.modifyLabel));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: getFocusOnAccessibility$dine_ui_release, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.CTAProviderRecyclerModel
    public int getViewType() {
        return 500;
    }

    public final void setFocusOnAccessibility$dine_ui_release(boolean z) {
        this.focusOnAccessibility = z;
    }

    public /* synthetic */ ReservationActionsRecyclerModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? true : z3, z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? false : z7, (i & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0 ? false : z8, (i & 256) != 0 ? false : z9, str, str2, str3);
    }
}
