package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ReviewConflictItemDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentDA;
import com.disney.wdpro.dine.mvvm.common.adapter.VisaLabelDA;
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
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoDA;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b*\u0010\u0017J+\u0010.\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+H\u0007¢\u0006\u0004\b.\u0010/J'\u00104\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J'\u00109\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u00107\u001a\u0002062\u0006\u00103\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010<\u001a\u00020;2\u0006\u00103\u001a\u00020=H\u0007¢\u0006\u0004\b>\u0010?J3\u0010D\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0+2\u0006\u00103\u001a\u00020CH\u0007¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bP\u0010QJ'\u0010T\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020R2\u0006\u0010\u000f\u001a\u00020SH\u0007¢\u0006\u0004\bT\u0010UJ\u001f\u0010X\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010W\u001a\u00020VH\u0007¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010[\u001a\u00020ZH\u0007¢\u0006\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/di/BookingConfirmModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "provideDineConfirmAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;", "accessibilityDelegateAdapter", "provideFacilityDetailsDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;", "provideDineDateDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideDineReservationDetailsDA", "()Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA;", "reservationContactDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactAccessibilityDA;", "provideDineReservationContactDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;", "paymentInfoDA", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoAccessibilityDA;", "providePaymentInfoDA", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;", "guestPoliciesDA", "provideGuestPoliciesDA", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA;", "specialRequestDA", "provideSpecialRequestDA", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideConflictItemDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "provideLoaderViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;", "addOnSummaryHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;", "accessibilityDA", "provideAddOnSummaryHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "addOnSummaryProductHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "provideAddOnSummaryItemHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "addOnSummaryProductDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "provideAddOnSummaryItemDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "addOnSummaryFooterViewBinder", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;", "provideAddOnSummaryFooterViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "addOnSummaryProductQuantityDA", "provideAddOnSummaryQuantityDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA;", "headerWithDescriptionDA", "provideHeaderWithDescriptionDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryDA;", "receiptEntryDA", "provideReceiptEntryDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentAccessibilityDA;", "provideTotalPaymentDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelDA;", "visaLabelDA", "provideVisaLabelDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideHorizontalGrayLineDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingConfirmModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "DineConfirmDelegateAdapterMap";

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/di/BookingConfirmModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "provideDineReservationContactDAInputListener", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "providePaymentInfoDAActions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "provideGuestPoliciesDAActions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "provideSpecialRequestDAActions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBookingConfirmModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/di/BookingConfirmModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,221:1\n13#2,3:222\n16#2:226\n13#2,3:227\n16#2:231\n13#2,3:232\n16#2:236\n13#2,3:237\n16#2:241\n13#3:225\n13#3:230\n13#3:235\n13#3:240\n*S KotlinDebug\n*F\n+ 1 BookingConfirmModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/di/BookingConfirmModule$Companion\n*L\n42#1:222,3\n42#1:226\n47#1:227,3\n47#1:231\n52#1:232,3\n52#1:236\n57#1:237,3\n57#1:241\n42#1:225\n47#1:230\n52#1:235\n57#1:240\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ReservationContactDA.InputDataChangeListener provideDineReservationContactDAInputListener(@NotNull BookingConfirmFragment fragment, @NotNull k<BookingConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(BookingConfirmViewModel.class);
        }

        @NotNull
        public final GuestPoliciesDA.ActionsListener provideGuestPoliciesDAActions(@NotNull BookingConfirmFragment fragment, @NotNull k<BookingConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(BookingConfirmViewModel.class);
        }

        @NotNull
        public final PaymentInfoDA.ActionsListener providePaymentInfoDAActions(@NotNull BookingConfirmFragment fragment, @NotNull k<BookingConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(BookingConfirmViewModel.class);
        }

        @NotNull
        public final SpecialRequestDA.ActionsListener provideSpecialRequestDAActions(@NotNull BookingConfirmFragment fragment, @NotNull k<BookingConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(BookingConfirmViewModel.class);
        }

        private Companion() {
        }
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
    public final c<?, ?> provideConflictItemDA() {
        return new ReviewConflictItemDA();
    }

    @NotNull
    public final DineConfirmAdapter provideDineConfirmAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new DineConfirmAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineDateDA(@NotNull ReservationDateDA delegateAdapter, @NotNull ReservationDateAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineReservationContactDA(@NotNull ReservationContactDA reservationContactDA, @NotNull ReservationContactAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(reservationContactDA, "reservationContactDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(reservationContactDA, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineReservationDetailsDA() {
        return new ReservationInfoDA();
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
    public final c<?, ?> provideGuestPoliciesDA(@NotNull GuestPoliciesDA guestPoliciesDA) {
        Intrinsics.checkNotNullParameter(guestPoliciesDA, "guestPoliciesDA");
        return guestPoliciesDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHeaderWithDescriptionDA(@NotNull HeaderWithDescriptionDA headerWithDescriptionDA) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionDA, "headerWithDescriptionDA");
        return headerWithDescriptionDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHorizontalGrayLineDA(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLoaderViewBinder(@NotNull WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providePaymentInfoDA(@NotNull PaymentInfoDA paymentInfoDA, @NotNull PaymentInfoAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(paymentInfoDA, "paymentInfoDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(paymentInfoDA, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReceiptEntryDA(@NotNull ReceiptEntryDA receiptEntryDA) {
        Intrinsics.checkNotNullParameter(receiptEntryDA, "receiptEntryDA");
        return receiptEntryDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSpecialRequestDA(@NotNull SpecialRequestDA specialRequestDA) {
        Intrinsics.checkNotNullParameter(specialRequestDA, "specialRequestDA");
        return specialRequestDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideTotalPaymentDA(@NotNull TotalPaymentDA delegateAdapter, @NotNull TotalPaymentAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideVisaLabelDA(@NotNull VisaLabelDA visaLabelDA) {
        Intrinsics.checkNotNullParameter(visaLabelDA, "visaLabelDA");
        return visaLabelDA;
    }
}
