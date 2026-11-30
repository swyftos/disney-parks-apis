package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\u0018\u00002\u00020\u0001Bã\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u000b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u00103R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bC\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010<\u001a\u0004\bR\u0010>R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010S\u001a\u0004\bV\u0010UR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010S\u001a\u0004\bW\u0010UR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010X\u001a\u0004\bY\u0010ZR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010d\u001a\u0004\be\u0010fR$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010l\u001a\u0004\bm\u0010nR\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010o\u001a\u0004\bp\u0010q¨\u0006r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "reservationDateRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "facilityDetailsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "reservationInfoRecyclerModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "addOnModels", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "addOnsExpandableHeaderModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "addOnDetailsModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "guestMessageRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "reservationActionsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "reservationPartyRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "reservationFacilityMoreActionsRecyclerModel", "reservationDetailsExpandableHeaderModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "priceRangeRecyclerModel", "cuisineTypeRecyclerModel", "experienceTypeRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "descriptionRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "cakeBannerRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "confirmCancellationModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "genericDineReservationModel", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "checkInModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "paymentDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "specialRequestModelWrapper", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "getReservationDateRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "getFacilityDetailsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "getReservationInfoRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "setReservationInfoRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;)V", "Ljava/util/List;", "getAddOnModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "getAddOnsExpandableHeaderModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "getAddOnDetailsModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "getGuestMessageRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "getReservationActionsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "setReservationActionsRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "getReservationPartyRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "setReservationPartyRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "getReservationFacilityMoreActionsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "getReservationDetailsExpandableHeaderModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "getPriceRangeRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "getCuisineTypeRecyclerModel", "getExperienceTypeRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "getDescriptionRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "getCakeBannerRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "getLoaderModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "getConfirmCancellationModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "getGenericDineReservationModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "getCheckInModel", "()Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "setCheckInModel", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "getPaymentDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "getSpecialRequestModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailModelWrapper {

    @Nullable
    private final ReservationDetailAddOnDetailsViewBinder.Model addOnDetailsModel;

    @Nullable
    private final List<com.disney.wdpro.commons.adapter.g> addOnModels;

    @Nullable
    private final ExpandableHeaderRecyclerModel addOnsExpandableHeaderModel;

    @Nullable
    private final CakeBannerRecyclerModel cakeBannerRecyclerModel;

    @Nullable
    private ReservationDetailCheckInSectionDelegateAdapter.Model checkInModel;

    @NotNull
    private final CancelConfirmationDA.Model confirmCancellationModel;

    @Nullable
    private final FacetDescriptionRecyclerModel cuisineTypeRecyclerModel;

    @Nullable
    private final SimpleTextRecyclerModel descriptionRecyclerModel;

    @Nullable
    private final FacetDescriptionRecyclerModel experienceTypeRecyclerModel;

    @NotNull
    private final FacilityDetailsRecyclerModel facilityDetailsRecyclerModel;

    @NotNull
    private final GenericDineReservationDA.Model genericDineReservationModel;

    @Nullable
    private final GuestMessageViewBinder.Model guestMessageRecyclerModel;

    @Nullable
    private final LoaderViewBinder.LoaderRecyclerModel loaderModel;

    @Nullable
    private final PaymentDetailModelWrapper paymentDetailModelWrapper;

    @Nullable
    private final FacetDescriptionRecyclerModel priceRangeRecyclerModel;

    @Nullable
    private ReservationActionsRecyclerModel reservationActionsRecyclerModel;

    @NotNull
    private final ReservationDateRecyclerModel reservationDateRecyclerModel;

    @NotNull
    private final ExpandableHeaderRecyclerModel reservationDetailsExpandableHeaderModel;

    @Nullable
    private final ReservationFacilityMoreActionsRecyclerModel reservationFacilityMoreActionsRecyclerModel;

    @NotNull
    private ReservationInfoRecyclerModel reservationInfoRecyclerModel;

    @Nullable
    private ReservationPartyRecyclerModel reservationPartyRecyclerModel;

    @Nullable
    private final SpecialRequestModelWrapper specialRequestModelWrapper;

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationDetailModelWrapper(@NotNull ReservationDateRecyclerModel reservationDateRecyclerModel, @NotNull FacilityDetailsRecyclerModel facilityDetailsRecyclerModel, @NotNull ReservationInfoRecyclerModel reservationInfoRecyclerModel, @Nullable List<? extends com.disney.wdpro.commons.adapter.g> list, @Nullable ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel, @Nullable ReservationDetailAddOnDetailsViewBinder.Model model, @Nullable GuestMessageViewBinder.Model model2, @Nullable ReservationActionsRecyclerModel reservationActionsRecyclerModel, @Nullable ReservationPartyRecyclerModel reservationPartyRecyclerModel, @Nullable ReservationFacilityMoreActionsRecyclerModel reservationFacilityMoreActionsRecyclerModel, @NotNull ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel2, @Nullable FacetDescriptionRecyclerModel facetDescriptionRecyclerModel, @Nullable FacetDescriptionRecyclerModel facetDescriptionRecyclerModel2, @Nullable FacetDescriptionRecyclerModel facetDescriptionRecyclerModel3, @Nullable SimpleTextRecyclerModel simpleTextRecyclerModel, @Nullable CakeBannerRecyclerModel cakeBannerRecyclerModel, @Nullable LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel, @NotNull CancelConfirmationDA.Model model3, @NotNull GenericDineReservationDA.Model model4, @Nullable ReservationDetailCheckInSectionDelegateAdapter.Model model5, @Nullable PaymentDetailModelWrapper paymentDetailModelWrapper, @Nullable SpecialRequestModelWrapper specialRequestModelWrapper) {
        Intrinsics.checkNotNullParameter(reservationDateRecyclerModel, "reservationDateRecyclerModel");
        Intrinsics.checkNotNullParameter(facilityDetailsRecyclerModel, "facilityDetailsRecyclerModel");
        Intrinsics.checkNotNullParameter(reservationInfoRecyclerModel, "reservationInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(expandableHeaderRecyclerModel2, "reservationDetailsExpandableHeaderModel");
        Intrinsics.checkNotNullParameter(model3, "confirmCancellationModel");
        Intrinsics.checkNotNullParameter(model4, "genericDineReservationModel");
        this.reservationDateRecyclerModel = reservationDateRecyclerModel;
        this.facilityDetailsRecyclerModel = facilityDetailsRecyclerModel;
        this.reservationInfoRecyclerModel = reservationInfoRecyclerModel;
        this.addOnModels = list;
        this.addOnsExpandableHeaderModel = expandableHeaderRecyclerModel;
        this.addOnDetailsModel = model;
        this.guestMessageRecyclerModel = model2;
        this.reservationActionsRecyclerModel = reservationActionsRecyclerModel;
        this.reservationPartyRecyclerModel = reservationPartyRecyclerModel;
        this.reservationFacilityMoreActionsRecyclerModel = reservationFacilityMoreActionsRecyclerModel;
        this.reservationDetailsExpandableHeaderModel = expandableHeaderRecyclerModel2;
        this.priceRangeRecyclerModel = facetDescriptionRecyclerModel;
        this.cuisineTypeRecyclerModel = facetDescriptionRecyclerModel2;
        this.experienceTypeRecyclerModel = facetDescriptionRecyclerModel3;
        this.descriptionRecyclerModel = simpleTextRecyclerModel;
        this.cakeBannerRecyclerModel = cakeBannerRecyclerModel;
        this.loaderModel = loaderRecyclerModel;
        this.confirmCancellationModel = model3;
        this.genericDineReservationModel = model4;
        this.checkInModel = model5;
        this.paymentDetailModelWrapper = paymentDetailModelWrapper;
        this.specialRequestModelWrapper = specialRequestModelWrapper;
    }

    @Nullable
    public final ReservationDetailAddOnDetailsViewBinder.Model getAddOnDetailsModel() {
        return this.addOnDetailsModel;
    }

    @Nullable
    public final List<com.disney.wdpro.commons.adapter.g> getAddOnModels() {
        return this.addOnModels;
    }

    @Nullable
    public final ExpandableHeaderRecyclerModel getAddOnsExpandableHeaderModel() {
        return this.addOnsExpandableHeaderModel;
    }

    @Nullable
    public final CakeBannerRecyclerModel getCakeBannerRecyclerModel() {
        return this.cakeBannerRecyclerModel;
    }

    @Nullable
    public final ReservationDetailCheckInSectionDelegateAdapter.Model getCheckInModel() {
        return this.checkInModel;
    }

    @NotNull
    public final CancelConfirmationDA.Model getConfirmCancellationModel() {
        return this.confirmCancellationModel;
    }

    @Nullable
    public final FacetDescriptionRecyclerModel getCuisineTypeRecyclerModel() {
        return this.cuisineTypeRecyclerModel;
    }

    @Nullable
    public final SimpleTextRecyclerModel getDescriptionRecyclerModel() {
        return this.descriptionRecyclerModel;
    }

    @Nullable
    public final FacetDescriptionRecyclerModel getExperienceTypeRecyclerModel() {
        return this.experienceTypeRecyclerModel;
    }

    @NotNull
    public final FacilityDetailsRecyclerModel getFacilityDetailsRecyclerModel() {
        return this.facilityDetailsRecyclerModel;
    }

    @NotNull
    public final GenericDineReservationDA.Model getGenericDineReservationModel() {
        return this.genericDineReservationModel;
    }

    @Nullable
    public final GuestMessageViewBinder.Model getGuestMessageRecyclerModel() {
        return this.guestMessageRecyclerModel;
    }

    @Nullable
    public final LoaderViewBinder.LoaderRecyclerModel getLoaderModel() {
        return this.loaderModel;
    }

    @Nullable
    public final PaymentDetailModelWrapper getPaymentDetailModelWrapper() {
        return this.paymentDetailModelWrapper;
    }

    @Nullable
    public final FacetDescriptionRecyclerModel getPriceRangeRecyclerModel() {
        return this.priceRangeRecyclerModel;
    }

    @Nullable
    public final ReservationActionsRecyclerModel getReservationActionsRecyclerModel() {
        return this.reservationActionsRecyclerModel;
    }

    @NotNull
    public final ReservationDateRecyclerModel getReservationDateRecyclerModel() {
        return this.reservationDateRecyclerModel;
    }

    @NotNull
    public final ExpandableHeaderRecyclerModel getReservationDetailsExpandableHeaderModel() {
        return this.reservationDetailsExpandableHeaderModel;
    }

    @Nullable
    public final ReservationFacilityMoreActionsRecyclerModel getReservationFacilityMoreActionsRecyclerModel() {
        return this.reservationFacilityMoreActionsRecyclerModel;
    }

    @NotNull
    public final ReservationInfoRecyclerModel getReservationInfoRecyclerModel() {
        return this.reservationInfoRecyclerModel;
    }

    @Nullable
    public final ReservationPartyRecyclerModel getReservationPartyRecyclerModel() {
        return this.reservationPartyRecyclerModel;
    }

    @Nullable
    public final SpecialRequestModelWrapper getSpecialRequestModelWrapper() {
        return this.specialRequestModelWrapper;
    }

    public final void setCheckInModel(@Nullable ReservationDetailCheckInSectionDelegateAdapter.Model model) {
        this.checkInModel = model;
    }

    public final void setReservationActionsRecyclerModel(@Nullable ReservationActionsRecyclerModel reservationActionsRecyclerModel) {
        this.reservationActionsRecyclerModel = reservationActionsRecyclerModel;
    }

    public final void setReservationInfoRecyclerModel(@NotNull ReservationInfoRecyclerModel reservationInfoRecyclerModel) {
        Intrinsics.checkNotNullParameter(reservationInfoRecyclerModel, "<set-?>");
        this.reservationInfoRecyclerModel = reservationInfoRecyclerModel;
    }

    public final void setReservationPartyRecyclerModel(@Nullable ReservationPartyRecyclerModel reservationPartyRecyclerModel) {
        this.reservationPartyRecyclerModel = reservationPartyRecyclerModel;
    }

    public /* synthetic */ ReservationDetailModelWrapper(ReservationDateRecyclerModel reservationDateRecyclerModel, FacilityDetailsRecyclerModel facilityDetailsRecyclerModel, ReservationInfoRecyclerModel reservationInfoRecyclerModel, List list, ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel, ReservationDetailAddOnDetailsViewBinder.Model model, GuestMessageViewBinder.Model model2, ReservationActionsRecyclerModel reservationActionsRecyclerModel, ReservationPartyRecyclerModel reservationPartyRecyclerModel, ReservationFacilityMoreActionsRecyclerModel reservationFacilityMoreActionsRecyclerModel, ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel2, FacetDescriptionRecyclerModel facetDescriptionRecyclerModel, FacetDescriptionRecyclerModel facetDescriptionRecyclerModel2, FacetDescriptionRecyclerModel facetDescriptionRecyclerModel3, SimpleTextRecyclerModel simpleTextRecyclerModel, CakeBannerRecyclerModel cakeBannerRecyclerModel, LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel, CancelConfirmationDA.Model model3, GenericDineReservationDA.Model model4, ReservationDetailCheckInSectionDelegateAdapter.Model model5, PaymentDetailModelWrapper paymentDetailModelWrapper, SpecialRequestModelWrapper specialRequestModelWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reservationDateRecyclerModel, facilityDetailsRecyclerModel, reservationInfoRecyclerModel, list, expandableHeaderRecyclerModel, model, model2, reservationActionsRecyclerModel, reservationPartyRecyclerModel, reservationFacilityMoreActionsRecyclerModel, expandableHeaderRecyclerModel2, facetDescriptionRecyclerModel, facetDescriptionRecyclerModel2, facetDescriptionRecyclerModel3, simpleTextRecyclerModel, cakeBannerRecyclerModel, loaderRecyclerModel, model3, model4, (i & 524288) != 0 ? null : model5, (i & 1048576) != 0 ? null : paymentDetailModelWrapper, (i & 2097152) != 0 ? null : specialRequestModelWrapper);
    }
}
