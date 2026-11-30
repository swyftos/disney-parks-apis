package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentDA;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GuestMessageViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAdapter;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAddOnDetailsAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAddOnDetailsViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailVistaLoaderViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationFacilityMoreActionsDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestTypeDA;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import com.disney.wdpro.support.views.CTASection;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020(2\u0006\u0010\u000f\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J+\u00103\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200H\u0007¢\u0006\u0004\b3\u00104J'\u00107\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u0002052\u0006\u0010\u000f\u001a\u000206H\u0007¢\u0006\u0004\b7\u00108J+\u0010;\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:00H\u0007¢\u0006\u0004\b;\u00104J'\u0010>\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020<2\u0006\u0010\u000f\u001a\u00020=H\u0007¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020@2\u0006\u0010\u000f\u001a\u00020AH\u0007¢\u0006\u0004\bB\u0010CJ'\u0010H\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ'\u0010M\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020LH\u0007¢\u0006\u0004\bM\u0010NJ'\u0010R\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010P\u001a\u00020O2\u0006\u0010G\u001a\u00020QH\u0007¢\u0006\u0004\bR\u0010SJ3\u0010X\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U002\u0006\u0010G\u001a\u00020WH\u0007¢\u0006\u0004\bX\u0010YJ3\u0010^\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020[002\u0006\u0010\u000f\u001a\u00020]H\u0007¢\u0006\u0004\b^\u0010_J\u001f\u0010b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010a\u001a\u00020`H\u0007¢\u0006\u0004\bb\u0010cJ'\u0010g\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010e\u001a\u00020d2\u0006\u0010\u000f\u001a\u00020fH\u0007¢\u0006\u0004\bg\u0010hJ\u001f\u0010j\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020iH\u0007¢\u0006\u0004\bj\u0010kJ'\u0010o\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010m\u001a\u00020l2\u0006\u0010\u000f\u001a\u00020nH\u0007¢\u0006\u0004\bo\u0010pJ\u001f\u0010s\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\bs\u0010tJ'\u0010w\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020u2\u0006\u0010\u000f\u001a\u00020vH\u0007¢\u0006\u0004\bw\u0010xJ'\u0010{\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020y2\u0006\u0010\u000f\u001a\u00020zH\u0007¢\u0006\u0004\b{\u0010|J \u0010\u007f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010~\u001a\u00020}H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J$\u0010\u0083\u0001\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/di/ReservationDetailFragmentModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "provideReservationDetailAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoAccessibilityDA;", "accessibilityDelegateAdapter", "provideDineReservationDetailsDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA;", "reservationPartyDA", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyAccessibilityDA;", "accessibilityDelegate", "provideReservationPartyDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA;", "reservationFacilityMoreActionsDA", "provideReservationFacilityMoreActionsDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsAccessibilityDA;", "provideReservationActionsDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA;", "expandableHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderAccessibilityDA;", "expandableHeaderAccessibilityDA", "provideExpandableHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideSimpleTextDA", "()Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionDA;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionAccessibilityDA;", "provideFacetDescriptionDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionDA;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA;", "cakeBannerDA", "provideCakeBannerDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "provideGuestMessageViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationAccessibilityDA;", "provideCancelConfirmationDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailVistaLoaderViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "provideLoaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;", "provideReservationDateDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;", "provideFacilityDetailsDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;", "addOnSummaryHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;", "accessibilityDA", "provideAddOnSummaryHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "addOnSummaryProductHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "provideAddOnSummaryItemHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "addOnSummaryProductDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "provideAddOnSummaryItemDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "addOnSummaryFooterViewBinder", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;", "provideAddOnSummaryFooterViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "viewBinder", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsAccessibilityViewBinder;", "provideAddOnClickableSpanViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "addOnSummaryProductQuantityDA", "provideAddOnSummaryQuantityDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA;", "genericDineReservationDA", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationAccessibilityDA;", "provideGenericDineReservationDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter;", "provideReservationDetailCheckInViewBinder", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA;", "headerWithDescriptionDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionAccessibilityDA;", "provideHeaderWithDescriptionDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryDA;", "receiptEntryDA", "provideReceiptEntryDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentAccessibilityDA;", "provideTotalPaymentDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardAccessibilityDA;", "provideCreditCardDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideHorizontalGrayLineDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA;", "specialRequestTypeDA", "provideSpecialRequestTypeDA", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA;)Lcom/disney/wdpro/commons/adapter/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailFragmentModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "ReservationDetailDelegateAdapterMap";

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/di/ReservationDetailFragmentModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel;", "factory", "Lcom/disney/wdpro/support/views/CTASection$c;", "provideCTAListener", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/support/views/CTASection$c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "provideReservationPartyDAActionsListener", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "provideExpandableHeaderDAActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "provideCakeBannerActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "provideCakeBannerAnalyticsActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "provideCancelConfirmationActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "provideReservationDetailCheckInActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationDetailFragmentModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailFragmentModule.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/di/ReservationDetailFragmentModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,414:1\n13#2,3:415\n16#2:419\n13#2,3:420\n16#2:424\n13#2,3:425\n16#2:429\n13#2,3:430\n16#2:434\n13#2,3:435\n16#2:439\n13#2,3:440\n16#2:444\n13#2,3:445\n16#2:449\n13#3:418\n13#3:423\n13#3:428\n13#3:433\n13#3:438\n13#3:443\n13#3:448\n*S KotlinDebug\n*F\n+ 1 ReservationDetailFragmentModule.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/di/ReservationDetailFragmentModule$Companion\n*L\n80#1:415,3\n80#1:419\n89#1:420,3\n89#1:424\n97#1:425,3\n97#1:429\n105#1:430,3\n105#1:434\n113#1:435,3\n113#1:439\n121#1:440,3\n121#1:444\n129#1:445,3\n129#1:449\n80#1:418\n89#1:423\n97#1:428\n105#1:433\n113#1:438\n121#1:443\n129#1:448\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CTASection.c provideCTAListener(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final CakeBannerDA.ActionsListener provideCakeBannerActions(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final CakeBannerDA.AnalyticsListener provideCakeBannerAnalyticsActions(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final CancelConfirmationDA.ActionsListener provideCancelConfirmationActions(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final ExpandableHeaderDA.ActionsListener provideExpandableHeaderDAActions(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final ReservationDetailCheckInSectionDelegateAdapter.ActionsListener provideReservationDetailCheckInActions(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        @NotNull
        public final ReservationPartyDA.ActionsListener provideReservationPartyDAActionsListener(@NotNull ReservationDetailFragment fragment, @NotNull k<ReservationDetailViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ReservationDetailViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnClickableSpanViewBinder(@NotNull WiredDelegateAdapter<ReservationDetailAddOnDetailsViewBinder, ReservationDetailAddOnDetailsViewBinder.Model> viewBinder, @NotNull ReservationDetailAddOnDetailsAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(viewBinder, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryFooterViewBinder(@NotNull WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model> addOnSummaryFooterViewBinder, @NotNull AddOnSummaryFooterAccessibilityViewBinder accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryFooterViewBinder, "addOnSummaryFooterViewBinder");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryFooterViewBinder, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryHeaderDA(@NotNull AddOnSummaryHeaderDA addOnSummaryHeaderDA, @NotNull AddOnSummaryHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryHeaderDA, "addOnSummaryHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemDA(@NotNull AddOnSummaryProductDA addOnSummaryProductDA, @NotNull AddOnSummaryProductAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDA, "addOnSummaryProductDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemHeaderDA(@NotNull AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, @NotNull AddOnSummaryProductHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductHeaderDA, "addOnSummaryProductHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryQuantityDA(@NotNull AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductQuantityDA, "addOnSummaryProductQuantityDA");
        return addOnSummaryProductQuantityDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCakeBannerDA(@NotNull CakeBannerDA cakeBannerDA) {
        Intrinsics.checkNotNullParameter(cakeBannerDA, "cakeBannerDA");
        return cakeBannerDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCancelConfirmationDA(@NotNull CancelConfirmationDA delegateAdapter, @NotNull CancelConfirmationAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCreditCardDA(@NotNull CreditCardDA delegateAdapter, @NotNull CreditCardAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineReservationDetailsDA(@NotNull ReservationInfoDA delegateAdapter, @NotNull ReservationInfoAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideExpandableHeaderDA(@NotNull ExpandableHeaderDA expandableHeaderDA, @NotNull ExpandableHeaderAccessibilityDA expandableHeaderAccessibilityDA) {
        Intrinsics.checkNotNullParameter(expandableHeaderDA, "expandableHeaderDA");
        Intrinsics.checkNotNullParameter(expandableHeaderAccessibilityDA, "expandableHeaderAccessibilityDA");
        return new a(expandableHeaderDA, expandableHeaderAccessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideFacetDescriptionDA(@NotNull FacetDescriptionDA delegateAdapter, @NotNull FacetDescriptionAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideFacilityDetailsDA(@NotNull FacilityDetailsDA delegateAdapter, @NotNull FacilityDetailsAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGenericDineReservationDA(@NotNull GenericDineReservationDA genericDineReservationDA, @NotNull GenericDineReservationAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(genericDineReservationDA, "genericDineReservationDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(genericDineReservationDA, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGuestMessageViewBinder(@NotNull WiredDelegateAdapter<GuestMessageViewBinder, GuestMessageViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHeaderWithDescriptionDA(@NotNull HeaderWithDescriptionDA headerWithDescriptionDA, @NotNull HeaderWithDescriptionAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionDA, "headerWithDescriptionDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(headerWithDescriptionDA, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHorizontalGrayLineDA(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLoaderDA(@NotNull WiredDelegateAdapter<ReservationDetailVistaLoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReceiptEntryDA(@NotNull ReceiptEntryDA receiptEntryDA) {
        Intrinsics.checkNotNullParameter(receiptEntryDA, "receiptEntryDA");
        return receiptEntryDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationActionsDA(@NotNull ReservationActionsDA delegateAdapter, @NotNull ReservationActionsAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationDateDA(@NotNull ReservationDateDA delegateAdapter, @NotNull ReservationDateAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @NotNull
    public final ReservationDetailAdapter provideReservationDetailAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new ReservationDetailAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationDetailCheckInViewBinder(@NotNull ReservationDetailCheckInSectionDelegateAdapter delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationFacilityMoreActionsDA(@NotNull ReservationFacilityMoreActionsDA reservationFacilityMoreActionsDA) {
        Intrinsics.checkNotNullParameter(reservationFacilityMoreActionsDA, "reservationFacilityMoreActionsDA");
        return reservationFacilityMoreActionsDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationPartyDA(@NotNull ReservationPartyDA reservationPartyDA, @NotNull ReservationPartyAccessibilityDA accessibilityDelegate) {
        Intrinsics.checkNotNullParameter(reservationPartyDA, "reservationPartyDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegate, "accessibilityDelegate");
        return new a(reservationPartyDA, accessibilityDelegate);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSimpleTextDA() {
        return new SimpleTextDelegateAdapter();
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSpecialRequestTypeDA(@NotNull SpecialRequestTypeDA specialRequestTypeDA) {
        Intrinsics.checkNotNullParameter(specialRequestTypeDA, "specialRequestTypeDA");
        return specialRequestTypeDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideTotalPaymentDA(@NotNull TotalPaymentDA delegateAdapter, @NotNull TotalPaymentAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }
}
