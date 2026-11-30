package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnSelectionState;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroup;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionModel;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryModel;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentModel;
import com.disney.wdpro.dine.mvvm.common.adapter.VisaLabelModel;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModelExtKt;
import com.disney.wdpro.dine.mvvm.common.model.ConfirmSessionExtKt;
import com.disney.wdpro.dine.mvvm.common.model.CreditCardExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.DiningOrderExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.FinderItemUtils;
import com.disney.wdpro.dine.mvvm.common.model.GuestBuilderExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.ProfileExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayMethodChangeDetector;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayMethodChangeListener;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtils;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetListener;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestSelectionModel;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.SubmitDineOrderModel;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.CardPaymentMethodUtils;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineItineraryCacheUtilKt;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.model.DpaySystemError;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.dto.LinkDTO;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.PaymentSession;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.dining.Pricing;
import com.disney.wdpro.service.model.dining.SpecialRequest;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.service.utils.Currency;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.Sequence;
import p000kotlin.sequences.SequencesKt;
import p000kotlin.text.StringsKt;
import ro.q;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0094\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Â\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002Â\u0002BÑ\u0001\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020=H\u0002¢\u0006\u0004\bA\u0010?J)\u0010F\u001a\u00020=*\b\u0012\u0004\u0012\u00020C0B2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010BH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010K\u001a\u00020J2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bP\u0010QJ\u001b\u0010U\u001a\u0004\u0018\u00010T2\b\u0010S\u001a\u0004\u0018\u00010RH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010BH\u0002¢\u0006\u0004\b`\u0010aJ\u0011\u0010c\u001a\u0004\u0018\u00010bH\u0002¢\u0006\u0004\bc\u0010dJ\u001b\u0010h\u001a\u0004\u0018\u00010g2\b\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bk\u0010lJ2\u0010r\u001a\u00020=2!\u0010q\u001a\u001d\u0012\u0013\u0012\u00110O¢\u0006\f\bn\u0012\b\bo\u0012\u0004\b\b(p\u0012\u0004\u0012\u00020=0mH\u0002¢\u0006\u0004\br\u0010sJ\u001d\u0010w\u001a\u00020=2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020u0tH\u0002¢\u0006\u0004\bw\u0010xJ\u0017\u0010|\u001a\u00020{2\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b|\u0010}J\u001e\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0B2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020=H\u0002¢\u0006\u0005\b\u0081\u0001\u0010?J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J5\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020D0B2\u000f\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010B2\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0013\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0018\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010BH\u0002¢\u0006\u0005\b\u008c\u0001\u0010aJ\u001f\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J'\u0010\u0095\u0001\u001a\u00020u2\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010uH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001e\u0010\u0099\u0001\u001a\u00020=2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J'\u0010\u009d\u0001\u001a\u00020=2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0007\u0010\u009c\u0001\u001a\u00020uH\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020=H\u0002¢\u0006\u0005\b\u009f\u0001\u0010?J\u0011\u0010 \u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b \u0001\u0010\u0084\u0001J(\u0010¥\u0001\u001a\u00020=2\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001c\u0010«\u0001\u001a\u00020=2\b\u0010¨\u0001\u001a\u00030§\u0001H\u0010¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020=2\b\u0010¨\u0001\u001a\u00030§\u0001H\u0010¢\u0006\u0006\b¬\u0001\u0010ª\u0001J\u0011\u0010®\u0001\u001a\u00020=H\u0016¢\u0006\u0005\b®\u0001\u0010?J\u000f\u0010¯\u0001\u001a\u00020=¢\u0006\u0005\b¯\u0001\u0010?J\u001c\u0010²\u0001\u001a\u00020=2\b\u0010I\u001a\u0004\u0018\u00010HH\u0000¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010³\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b³\u0001\u0010\u0084\u0001J\u001c\u0010µ\u0001\u001a\u00020=2\b\u0010´\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020=H\u0016¢\u0006\u0005\b·\u0001\u0010?J\u0011\u0010¸\u0001\u001a\u00020=H\u0016¢\u0006\u0005\b¸\u0001\u0010?J=\u0010½\u0001\u001a\u00020=2\t\u0010¹\u0001\u001a\u0004\u0018\u00010u2\t\u0010º\u0001\u001a\u0004\u0018\u00010u2\t\u0010»\u0001\u001a\u0004\u0018\u00010u2\b\u0010¼\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J%\u0010À\u0001\u001a\u00020=2\u0007\u0010¿\u0001\u001a\u00020u2\b\u0010¼\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0011\u0010Â\u0001\u001a\u00020=H\u0016¢\u0006\u0005\bÂ\u0001\u0010?J\u000f\u0010Ã\u0001\u001a\u00020=¢\u0006\u0005\bÃ\u0001\u0010?J\u001c\u0010Å\u0001\u001a\u00020=2\n\b\u0002\u0010Ä\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\bÅ\u0001\u0010¶\u0001J\u001b\u0010Ç\u0001\u001a\u00020=2\u0007\u0010v\u001a\u00030Æ\u0001H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0011\u0010É\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\bÉ\u0001\u0010\u0084\u0001J\u001e\u0010Ë\u0001\u001a\u00020=2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020=H\u0016¢\u0006\u0005\bÍ\u0001\u0010?J\u0011\u0010Î\u0001\u001a\u00020=H\u0016¢\u0006\u0005\bÎ\u0001\u0010?J.\u0010Ò\u0001\u001a\u00020=2\b\u0010Ï\u0001\u001a\u00030\u0082\u00012\u0010\u0010Ñ\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010BH\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J4\u0010Õ\u0001\u001a\u00020=2\b\u0010Ô\u0001\u001a\u00030\u0082\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J(\u0010Ø\u0001\u001a\u00020=2\b\u0010×\u0001\u001a\u00030\u0082\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001b\u0010Û\u0001\u001a\u00020=2\u0007\u0010v\u001a\u00030Ú\u0001H\u0016¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0011\u0010Ý\u0001\u001a\u00020=H\u0016¢\u0006\u0005\bÝ\u0001\u0010?J\"\u0010Þ\u0001\u001a\u00020=2\u000e\u0010Ñ\u0001\u001a\t\u0012\u0005\u0012\u00030Ð\u00010BH\u0016¢\u0006\u0006\bÞ\u0001\u0010ß\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010à\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010á\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010â\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010ã\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010ä\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010å\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010æ\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010ç\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010è\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010é\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010ê\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010ë\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010ì\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010í\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010î\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010ï\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010ð\u0001R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010ñ\u0001R\u0015\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010ò\u0001R\u0015\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010ó\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010ô\u0001R\u0015\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010õ\u0001R\u0015\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010ö\u0001R\u0015\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010÷\u0001R.\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010ø\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bú\u0001\u0010û\u0001\u0012\u0005\bþ\u0001\u0010?\u001a\u0006\bü\u0001\u0010ý\u0001R,\u0010\u0080\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0t0ÿ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R&\u0010\u0084\u0002\u001a\t\u0012\u0004\u0012\u00020u0ø\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010û\u0001\u001a\u0006\b\u0085\u0002\u0010ý\u0001R%\u0010\u0087\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00020t0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0081\u0002R'\u0010\u008a\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00020\u0088\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R'\u0010\u008e\u0002\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010ø\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010û\u0001\u001a\u0006\b\u008f\u0002\u0010ý\u0001R&\u0010\u0090\u0002\u001a\t\u0012\u0004\u0012\u00020O0ø\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010û\u0001\u001a\u0006\b\u0091\u0002\u0010ý\u0001R\u0017\u0010\u0092\u0002\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001a\u0010\u0094\u0002\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001a\u0010\u0096\u0002\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0095\u0002R\u001a\u0010\u0097\u0002\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0095\u0002R\u001a\u0010\u0098\u0002\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0095\u0002R\u001c\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001a\u0010\u009b\u0002\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0095\u0002R1\u0010\u009c\u0002\u001a\u00030\u0082\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b\u009c\u0002\u0010\u0095\u0002\u0012\u0005\b\u009f\u0002\u0010?\u001a\u0006\b\u009d\u0002\u0010\u0084\u0001\"\u0006\b\u009e\u0002\u0010¶\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010 \u0002R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¡\u0002R*\u0010¢\u0002\u001a\u00030\u0082\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010\u0095\u0002\u001a\u0006\b¢\u0002\u0010\u0084\u0001\"\u0006\b£\u0002\u0010¶\u0001R+\u0010¤\u0002\u001a\u0004\u0018\u00010u8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002\"\u0006\b¨\u0002\u0010©\u0002R2\u0010ª\u0002\u001a\u0004\u0018\u00010u8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bª\u0002\u0010¥\u0002\u0012\u0005\b\u00ad\u0002\u0010?\u001a\u0006\b«\u0002\u0010§\u0002\"\u0006\b¬\u0002\u0010©\u0002R!\u0010³\u0002\u001a\u00030®\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b±\u0002\u0010²\u0002R\u0019\u0010´\u0002\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R'\u0010¸\u0002\u001a\u0010\u0012\u0004\u0012\u00020u\u0012\u0005\u0012\u00030·\u00020¶\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R'\u0010»\u0002\u001a\u0010\u0012\u0004\u0012\u00020u\u0012\u0005\u0012\u00030º\u00020¶\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b»\u0002\u0010¹\u0002R\u001a\u0010½\u0002\u001a\u00030¼\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001a\u0010À\u0002\u001a\u00030¿\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0002\u0010Á\u0002¨\u0006Ã\u0002"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler$PaymentWidgetListener;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayMethodChangeListener;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayModuleDelegate;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "bookingConfirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "addOnSummaryResourceWrapper", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "specialRequestStoreHelper", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "itineraryCacheManager", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "confirmSessionProvider", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;", "dineReservationOrchestrationManager", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtils;", "paymentDpayUtils", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "reservationDetailManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/facilityui/manager/i;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtils;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;Landroid/content/Context;)V", "", "loadPreSelectedSpecialRequests", "()V", "updateUIAndProfileInfo", "loadProfile", "", "Lcom/disney/wdpro/service/model/dining/SpecialRequest$SpecialRequestOption;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "models", "updateWithSpecialRequestModels", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestsModel", "", "getSelectedSpecialRequestsCount", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)I", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "confirmModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;", "buildDineConfirmRecyclerModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;", "Lcom/disney/wdpro/service/model/dining/SpecialRequest$SpecialRequestForm;", "form", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "buildSpecialRequestRecyclerModel", "(Lcom/disney/wdpro/service/model/dining/SpecialRequest$SpecialRequestForm;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "buildDineDateModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "buildReservationDetailsModel", "(Lro/x;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "buildAddOnModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "buildConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "buildPaymentDetailModelWrapper", "(Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "buildVisaLabelModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/VisaLabelModel;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "modelWrapper", "updateFunction", "updateModelWrapper", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/commons/t;", "", "event", "onGetAuthToken", "(Lcom/disney/wdpro/commons/t;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "user", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "buildReservationContactModel", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryModel;", "buildPartyBreakdownReceiptEntryModel", "(Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;)Ljava/util/List;", "updateBookActionEnabledLiveData", "", "validatePaymentInfo", "()Z", "specialRequestOptionList", "addPreSelectedSpecialRequests", "mapToSpecialRequestSelection", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "buildPrimaryGuest", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "buildParticipants", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "cardSubType", "getCreditCardName", "(Lcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "recordSubmitOrderSuccessEvent", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "throwable", "methodName", "recordSubmitOrderErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "initPaymentDpayWidget", "isPrepaymentRequired", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetListener;", "paymentDpayWidgetListener", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "paymentDpayWidgetHandler", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetListener;Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;)V", "Landroid/os/Bundle;", "bundle", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "onResume", "onLoginResult", "onSaveSpecialRequests$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)V", "onSaveSpecialRequests", "validateConfirmForm", "checked", "onGuestPoliciesCheckChanged", "(Z)V", "onViewGuestPolicies", "onPaymentViewAttached", "phoneNumber", "internationalPrefix", "countryCode", "isValid", "onPhoneNumberDataChanged", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "email", "onEmailTextChanged", "(Ljava/lang/String;Z)V", "onAddSpecialRequestSelected", "onConfirmRetry", "isRetry", "onConfirmSelected", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$SubmitDineOrderEvent;", "onSubmitDineOrderResponse", "(Lcom/disney/wdpro/dine/service/manager/DineBookingManager$SubmitDineOrderEvent;)V", "isBackPressHandled", "guest", "processPaymentForExpressCheckout", "(Lcom/disney/wdpro/service/model/itinerary/Guest;)V", "clearSelectedPaymentMethod", "clearCVV", "ready", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicCardDetailsList", "onReadyToProcess", "(ZLjava/util/List;)V", "processed", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;)V", "loaded", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "onPaymentMethodChangeToNotReady", "onPaymentMethodChangeToReady", "(Ljava/util/List;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/facilityui/manager/i;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtils;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "Landroid/content/Context;", "Landroidx/lifecycle/r0;", "Ljava/lang/Void;", "accessTokenRequestLiveData", "Landroidx/lifecycle/r0;", "getAccessTokenRequestLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "getAccessTokenRequestLiveData$dine_ui_release$annotations", "Landroidx/lifecycle/m0;", "accessTokenLiveData", "Landroidx/lifecycle/m0;", "getAccessTokenLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "requestCancelReservationLiveData", "getRequestCancelReservationLiveData$dine_ui_release", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$FetchReservationDetailsCancelEvent;", "cancelReservationLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "confirmStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "getConfirmStateLiveData$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "bookActionEnabledLiveData", "getBookActionEnabledLiveData$dine_ui_release", "recyclerModelWrapperLiveData", "getRecyclerModelWrapperLiveData$dine_ui_release", "currentUser", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "validEmail", "Z", "validPhone", "paymentWidgetReady", "guestPoliciesChecked", "isStoredCard", "Ljava/lang/Boolean;", "isBookNowTapped", "onPaymentWidgetViewAttached", "getOnPaymentWidgetViewAttached$dine_ui_release", "setOnPaymentWidgetViewAttached$dine_ui_release", "getOnPaymentWidgetViewAttached$dine_ui_release$annotations", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetListener;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "isModuleDeactivated", "setModuleDeactivated", "paymentSessionToken", "Ljava/lang/String;", "getPaymentSessionToken", "()Ljava/lang/String;", "setPaymentSessionToken", "(Ljava/lang/String;)V", "accessToken", "getAccessToken$dine_ui_release", "setAccessToken$dine_ui_release", "getAccessToken$dine_ui_release$annotations", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderModel$delegate", "Lkotlin/Lazy;", "getLoaderModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderModel", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroup;", "availableAddOns", "Ljava/util/Map;", "Lcom/disney/wdpro/service/utils/Currency;", "productPriceMap", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "addOnSelectionState", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayMethodChangeDetector;", "paymentDpayMethodChangeDetector", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayMethodChangeDetector;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingConfirmViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,872:1\n1234#2,2:873\n1266#2,4:875\n1915#2,2:879\n1834#2,4:881\n1834#2,4:885\n1586#2:889\n1661#2,2:890\n1663#2:893\n777#2:894\n873#2,2:895\n1586#2:897\n1661#2,3:898\n1#3:892\n221#4,2:901\n37#5,2:903\n*S KotlinDebug\n*F\n+ 1 BookingConfirmViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmViewModel\n*L\n304#1:873,2\n304#1:875,4\n305#1:879,2\n315#1:881,4\n316#1:885,4\n453#1:889\n453#1:890,2\n453#1:893\n461#1:894\n461#1:895,2\n546#1:897\n546#1:898,3\n608#1:901,2\n750#1:903,2\n*E\n"})
public final class BookingConfirmViewModel extends BaseViewModel implements ReservationContactDA.InputDataChangeListener, GuestPoliciesDA.ActionsListener, PaymentInfoDA.ActionsListener, SpecialRequestDA.ActionsListener, PaymentDpayWidgetHandler.PaymentWidgetListener, PaymentDpayMethodChangeListener, PaymentDpayModuleDelegate {

    @NotNull
    private static final String GUEST_POLICIES_CHECKED_KEY = "GUEST_POLICIES_CHECKED_KEY";
    private static final int INITIAL_APPLIED_SPECIAL_REQUESTS = 0;

    @Nullable
    private String accessToken;

    @NotNull
    private final m0<t<String>> accessTokenLiveData;

    @NotNull
    private final r0<Void> accessTokenRequestLiveData;
    private AddOnSelectionState addOnSelectionState;

    @NotNull
    private final AddOnSummaryResourceWrapper addOnSummaryResourceWrapper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private Map<String, AvailableAddOnGroup> availableAddOns;

    @NotNull
    private final r0<Boolean> bookActionEnabledLiveData;

    @NotNull
    private final BookingConfirmResourceWrapper bookingConfirmResourceWrapper;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @NotNull
    private final m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> cancelReservationLiveData;

    @NotNull
    private final ConfirmSessionProvider confirmSessionProvider;

    @NotNull
    private final SingleLiveEventMediator<BookingConfirmState> confirmStateLiveData;

    @NotNull
    private final Context context;

    @NotNull
    private final BookingConfirmUserModel currentUser;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineConfiguration dineConfiguration;
    private DineConfirmModel dineConfirmModel;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final DineReservationOrchestrationManager dineReservationOrchestrationManager;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.i facetCategoryConfig;
    private boolean guestPoliciesChecked;
    private boolean isBookNowTapped;
    private boolean isModuleDeactivated;

    @Nullable
    private Boolean isStoredCard;

    @NotNull
    private final DineItineraryCacheManager itineraryCacheManager;

    /* JADX INFO: renamed from: loaderModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loaderModel;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final BookingConfirmNavigator navigator;
    private boolean onPaymentWidgetViewAttached;
    private PaymentDpayMethodChangeDetector paymentDpayMethodChangeDetector;

    @NotNull
    private final PaymentDpayUtils paymentDpayUtils;

    @Nullable
    private PaymentDpayWidgetHandler paymentDpayWidgetHandler;

    @Nullable
    private PaymentDpayWidgetListener paymentDpayWidgetListener;

    @Nullable
    private String paymentSessionToken;
    private boolean paymentWidgetReady;
    private Map<String, ? extends Currency> productPriceMap;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final r0<DineConfirmRecyclerModelWrapper> recyclerModelWrapperLiveData;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<String> requestCancelReservationLiveData;

    @NotNull
    private final ReservationDetailManager reservationDetailManager;

    @NotNull
    private final ConfirmResourceWrapper resourceWrapper;

    @NotNull
    private final SpecialRequestStoreHelper specialRequestStoreHelper;

    @NotNull
    private final x time;
    private boolean validEmail;
    private boolean validPhone;
    private static final String TAG = BookingConfirmViewModel.class.getSimpleName();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentsAnalyticsEvent.values().length];
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentPaymentMethod.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddCardManually.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.ScanCreditCard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BookingConfirmViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull x xVar, @NotNull ProfileManager profileManager, @NotNull ConfirmResourceWrapper confirmResourceWrapper, @NotNull BookingConfirmResourceWrapper bookingConfirmResourceWrapper, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull com.disney.wdpro.facilityui.manager.i iVar, @NotNull DineBookingManager dineBookingManager, @NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull SpecialRequestStoreHelper specialRequestStoreHelper, @NotNull DineItineraryCacheManager dineItineraryCacheManager, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull ConfirmSessionProvider confirmSessionProvider, @NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull DineCrashHelper dineCrashHelper, @NotNull DineReservationOrchestrationManager dineReservationOrchestrationManager, @NotNull PaymentDpayUtils paymentDpayUtils, @NotNull DineConfiguration dineConfiguration, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler, @NotNull ReservationDetailManager reservationDetailManager, @NotNull Context context) {
        super(stickyEventBus, null, 2, null);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(confirmResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(bookingConfirmResourceWrapper, "bookingConfirmResourceWrapper");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapper");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(bookingConfirmNavigator, "navigator");
        Intrinsics.checkNotNullParameter(specialRequestStoreHelper, "specialRequestStoreHelper");
        Intrinsics.checkNotNullParameter(dineItineraryCacheManager, "itineraryCacheManager");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(confirmSessionProvider, "confirmSessionProvider");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(dineReservationOrchestrationManager, "dineReservationOrchestrationManager");
        Intrinsics.checkNotNullParameter(paymentDpayUtils, "paymentDpayUtils");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        Intrinsics.checkNotNullParameter(reservationDetailManager, "reservationDetailManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.time = xVar;
        this.profileManager = profileManager;
        this.resourceWrapper = confirmResourceWrapper;
        this.bookingConfirmResourceWrapper = bookingConfirmResourceWrapper;
        this.addOnSummaryResourceWrapper = addOnSummaryResourceWrapper;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.facetCategoryConfig = iVar;
        this.dineBookingManager = dineBookingManager;
        this.navigator = bookingConfirmNavigator;
        this.specialRequestStoreHelper = specialRequestStoreHelper;
        this.itineraryCacheManager = dineItineraryCacheManager;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.confirmSessionProvider = confirmSessionProvider;
        this.locationMonitor = lVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.dineCrashHelper = dineCrashHelper;
        this.dineReservationOrchestrationManager = dineReservationOrchestrationManager;
        this.paymentDpayUtils = paymentDpayUtils;
        this.dineConfiguration = dineConfiguration;
        this.authenticationManager = fVar;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.reservationDetailManager = reservationDetailManager;
        this.context = context;
        r0<Void> r0Var = new r0<>();
        this.accessTokenRequestLiveData = r0Var;
        m0<t<String>> m0VarC = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.i
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel.accessTokenLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.accessTokenLiveData = m0VarC;
        r0<String> r0Var2 = new r0<>();
        this.requestCancelReservationLiveData = r0Var2;
        m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> m0VarC2 = com.disney.wdpro.commons.livedata.k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.j
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel.cancelReservationLiveData$lambda$0(this.a, (String) obj);
            }
        });
        this.cancelReservationLiveData = m0VarC2;
        SingleLiveEventMediator<BookingConfirmState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.confirmStateLiveData = singleLiveEventMediator;
        this.bookActionEnabledLiveData = new r0<>();
        this.recyclerModelWrapperLiveData = new r0<>();
        this.currentUser = new BookingConfirmUserModel(null, null, null, null, null, null, null, null, 0, DineAdapterConstants.CHECK_IN_ERROR_TYPE, null);
        this.loaderModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.k
            public final Object invoke() {
                return BookingConfirmViewModel.loaderModel_delegate$lambda$0(this.a);
            }
        });
        singleLiveEventMediator.addSource(m0VarC, new BookingConfirmViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.l
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel._init_$lambda$0(this.a, (t) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC2, new BookingConfirmViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.m
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel._init_$lambda$1((t) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, t tVar) {
        Intrinsics.checkNotNull(tVar);
        bookingConfirmViewModel.onGetAuthToken(tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(t tVar) {
        DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEvent;
        if (tVar == null || !tVar.isSuccess() || tVar == null || (fetchReservationDetailsCancelEvent = (DineBookingManager.FetchReservationDetailsCancelEvent) tVar.getPayload()) == null || !fetchReservationDetailsCancelEvent.isSuccess()) {
            Objects.toString(tVar != null ? tVar.getThrowable() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 accessTokenLiveData$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, Void r1) {
        return new com.disney.wdpro.commons.livedata.a(bookingConfirmViewModel.dineBookingManager.getAuthToken());
    }

    private final List<com.disney.wdpro.commons.adapter.g> buildAddOnModels() {
        AddOnSelectionState addOnSelectionState = this.addOnSelectionState;
        if (addOnSelectionState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
            addOnSelectionState = null;
        }
        if (addOnSelectionState.getSelectedAddOnMap().isEmpty()) {
            return null;
        }
        return ConfirmSessionExtKt.toReviewConfirmModels(this.confirmSessionProvider.getConfirmSession(), this.addOnSummaryResourceWrapper);
    }

    private final ConflictItemRecyclerModel buildConflictItemRecyclerModel() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        DineConfirmConflictingReservationModel conflictReservation = dineConfirmModel.getConflictReservation();
        if (conflictReservation != null) {
            return DineConfirmModelExtKt.toConflictItemRecyclerModel(conflictReservation, this.resourceWrapper, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false));
        }
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper buildDineConfirmRecyclerModelWrapper(com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel r18) {
        /*
            r17 = this;
            r0 = r17
            com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper r1 = new com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper
            r2 = r1
            com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel r1 = r0.buildDineDateModel()
            android.content.Context r3 = r0.context
            r4 = r18
            com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel r3 = com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModelExtKt.toFacilityDetailsRecyclerModel(r4, r3)
            ro.x r5 = r4.getFinderItem()
            com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel r5 = r0.buildReservationDetailsModel(r5)
            java.util.List r4 = r0.buildAddOnModels()
            com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmUserModel r6 = r0.currentUser
            com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactRecyclerModel r6 = r0.buildReservationContactModel(r6)
            com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoRecyclerModel r7 = new com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoRecyclerModel
            boolean r8 = r0.isPrepaymentRequired()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r8)
            r14 = 61
            r15 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel r8 = r0.dineConfirmModel
            r9 = 0
            if (r8 != 0) goto L43
            java.lang.String r8 = "dineConfirmModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r8 = r9
        L43:
            com.disney.wdpro.service.model.dining.DiningOrder r8 = r8.getDiningOrder()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            com.disney.wdpro.service.model.dining.DiningOrderItem r8 = r8.getItem()
            if (r8 == 0) goto L5b
            com.disney.wdpro.service.model.dining.SpecialRequest r8 = r8.getSpecialRequestForm()
            if (r8 == 0) goto L5b
            com.disney.wdpro.service.model.dining.SpecialRequest$SpecialRequestForm r8 = r8.getForm()
            goto L5c
        L5b:
            r8 = r9
        L5c:
            com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestRecyclerModel r8 = r0.buildSpecialRequestRecyclerModel(r8)
            r10 = r2
            r2 = r3
            r3 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesRecyclerModel r8 = new com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesRecyclerModel
            boolean r11 = r0.guestPoliciesChecked
            r8.<init>(r11)
            r11 = r9
            com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ConflictItemRecyclerModel r9 = r0.buildConflictItemRecyclerModel()
            java.lang.Boolean r12 = r18.getIsPrepaymentRequired()
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L8c
            com.disney.wdpro.service.model.dining.DiningItemsOrder r11 = r18.getDiningItemsOrder()
            com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper r0 = r0.buildPaymentDetailModelWrapper(r11)
            r16 = r10
            r10 = r0
            r0 = r16
            goto L8e
        L8c:
            r0 = r10
            r10 = r11
        L8e:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmViewModel.buildDineConfirmRecyclerModelWrapper(com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel):com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmRecyclerModelWrapper");
    }

    private final ReservationDateRecyclerModel buildDineDateModel() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        Calendar selectedCalendar = dineConfirmModel.getSelectedCalendar();
        String dateDayFormattedName$default = DineDateTimeResourceWrapper.getDateDayFormattedName$default(this.dateTimeResourceWrapper, selectedCalendar, (String) null, (String) null, 6, (Object) null);
        return new ReservationDateRecyclerModel(dateDayFormattedName$default, TimeExtensionsUtil.formatShortMonthCalendar(this.time, selectedCalendar), this.resourceWrapper.getDineDayNameWithSeparator(dateDayFormattedName$default) + TimeExtensionsUtil.formatShortMonthCalendar(this.time, selectedCalendar));
    }

    private final List<Guest> buildParticipants() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        List<Guest> listCreateFakeGuests = DineUtils.createFakeGuests(dineConfirmModel.getPartySize() - 1);
        Intrinsics.checkNotNullExpressionValue(listCreateFakeGuests, "createFakeGuests(...)");
        return listCreateFakeGuests;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0090  */
    private final List<ReceiptEntryModel> buildPartyBreakdownReceiptEntryModel(DiningItemsOrder diningItemsOrder) {
        String str;
        List lineItems = diningItemsOrder.getPricing().getLineItems();
        Intrinsics.checkNotNullExpressionValue(lineItems, "getLineItems(...)");
        List<DiningItemsOrder.DiningItemsOrderPricing.LineItem> list = lineItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DiningItemsOrder.DiningItemsOrderPricing.LineItem lineItem : list) {
            int quantity = lineItem.getQuantity();
            ConfirmResourceWrapper confirmResourceWrapper = this.resourceWrapper;
            String type = lineItem.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String str2 = quantity + " x " + ConfirmResourceWrapper.getPersonTypeLabel$default(confirmResourceWrapper, type, lineItem.getQuantity(), null, null, null, 28, null) + " ($" + lineItem.getUnitPrice().getTotal() + ")";
            Pricing extendedPrice = lineItem.getExtendedPrice();
            if (extendedPrice != null) {
                str = "$" + extendedPrice.getTotal();
                if (str == null) {
                    str = "$-.--";
                }
            } else {
                str = "$-.--";
            }
            arrayList.add(new ReceiptEntryModel(str2, str, null, lineItem.getQuantity(), 4, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ReceiptEntryModel) obj).getQuantity() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final PaymentDetailModelWrapper buildPaymentDetailModelWrapper(DiningItemsOrder diningItemsOrder) {
        if (diningItemsOrder == null) {
            return null;
        }
        return new PaymentDetailModelWrapper(new HeaderWithDescriptionModel(this.resourceWrapper.getAdvancePaymentHeading(), this.resourceWrapper.getAdvancePaymentDescription(), null, 4, null), buildPartyBreakdownReceiptEntryModel(diningItemsOrder), CollectionsKt.arrayListOf(new ReceiptEntryModel[]{new ReceiptEntryModel(this.resourceWrapper.getSubTotalLabel(), "$" + diningItemsOrder.getPricing().getTotalPrice().getSubtotal(), null, 0, 12, null), new ReceiptEntryModel(this.resourceWrapper.getTaxLabel(), "$" + diningItemsOrder.getPricing().getTotalPrice().getTax(), Integer.valueOf(R.dimen.margin_xsmall), 0, 8, null), new ReceiptEntryModel(this.resourceWrapper.getGratuityLabel(), "$" + diningItemsOrder.getPricing().getTotalPrice().getGratuity(), Integer.valueOf(R.dimen.margin_xsmall), 0, 8, null)}), null, new TotalPaymentModel(this.resourceWrapper.getTotalPaymentHeading(), this.resourceWrapper.getTotalPaymentDescription(), this.resourceWrapper.getTotalPaymentContentDescription(), "$" + diningItemsOrder.getPricing().getTotalPrice().getTotal(), true), buildVisaLabelModel());
    }

    private final Guest buildPrimaryGuest() {
        Guest.Builder builderXid = new Guest.Builder().firstName(this.currentUser.getFirstName()).lastName(this.currentUser.getLastName()).swid(this.currentUser.getSwid()).xid(this.currentUser.getXid());
        Intrinsics.checkNotNullExpressionValue(builderXid, "xid(...)");
        Guest guestBuild = GuestBuilderExtensionsKt.setRoleOwner(GuestBuilderExtensionsKt.setPhone(GuestBuilderExtensionsKt.setEmail(builderXid, this.currentUser.getEmail()), this.currentUser.getPhone())).avatarId(this.currentUser.getAvatarId()).age(this.currentUser.getAge()).build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }

    private final ReservationContactRecyclerModel buildReservationContactModel(BookingConfirmUserModel user) {
        return new ReservationContactRecyclerModel(this.resourceWrapper.getFormattedFullName(user.getFirstName(), user.getLastName()), user.getEmail(), user.getCountryCode(), user.getPhone());
    }

    private final ReservationInfoRecyclerModel buildReservationDetailsModel(ro.x finderItem) {
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        String formattedTimeBasedOnSystemSettings = dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(dineConfirmModel.getSelectedCalendar());
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        String selectedMealType = dineConfirmModel3.getSelectedMealType();
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel4;
        }
        return new ReservationInfoRecyclerModel(formattedTimeBasedOnSystemSettings, selectedMealType, dineConfirmModel2.getPartySize(), null, null, FinderItemUtils.getExperienceType(finderItem, this.facetCategoryConfig), null, null, null, null, null, 2008, null);
    }

    private final SpecialRequestRecyclerModel buildSpecialRequestRecyclerModel(SpecialRequest.SpecialRequestForm form) {
        SpecialRequest.SpecialRequestItem accessibilityRequests;
        SpecialRequest.SpecialRequestItem allergies;
        List options = (form == null || (allergies = form.getAllergies()) == null) ? null : allergies.getOptions();
        boolean z = true;
        boolean z2 = options == null || options.isEmpty();
        List options2 = (form == null || (accessibilityRequests = form.getAccessibilityRequests()) == null) ? null : accessibilityRequests.getOptions();
        if (options2 != null && !options2.isEmpty()) {
            z = false;
        }
        if (z2 && z) {
            return null;
        }
        return new SpecialRequestRecyclerModel(getSelectedSpecialRequestsCount(this.specialRequestStoreHelper.getSavedSpecialRequests()));
    }

    private final VisaLabelModel buildVisaLabelModel() {
        String cardImageFromIssuer$default = CardPaymentMethodUtils.getCardImageFromIssuer$default(IssuerNameEnum.VIS, false, 2, null);
        return this.dineConfiguration.getDestinationCode() == DestinationCode.DLR ? new VisaLabelModel(this.resourceWrapper.getDLRVisaLabel(), cardImageFromIssuer$default) : new VisaLabelModel(this.resourceWrapper.getWDWVisaLabel(), cardImageFromIssuer$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 cancelReservationLiveData$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, String str) {
        return new com.disney.wdpro.commons.livedata.a(bookingConfirmViewModel.reservationDetailManager.cancelReservation(str));
    }

    public static /* synthetic */ void getAccessToken$dine_ui_release$annotations() {
    }

    public static /* synthetic */ void getAccessTokenRequestLiveData$dine_ui_release$annotations() {
    }

    private final String getCreditCardName(ProcessedCards processedCards, String cardSubType) {
        String cardNameFromIssuerName;
        Map approved;
        Sequence sequenceAsSequence;
        Map.Entry entry;
        BaseCardDetails baseCardDetails;
        IssuerNameEnum issuer;
        if (processedCards != null && (approved = processedCards.getApproved()) != null && (sequenceAsSequence = MapsKt.asSequence(approved)) != null && (entry = (Map.Entry) SequencesKt.firstOrNull(sequenceAsSequence)) != null && (baseCardDetails = (BaseCardDetails) entry.getValue()) != null && (issuer = baseCardDetails.getIssuer()) != null) {
            String strName = IssuerNameEnum.VIS != issuer ? issuer.name() : cardSubType;
            if (strName != null) {
                cardSubType = strName;
            }
        }
        Card.CardBuilder cardBuilder = new Card.CardBuilder();
        cardBuilder.setCardType(cardSubType);
        Card card = new Card(cardBuilder);
        CreditCardUtils.CreditCardType fromShortName = CreditCardUtils.CreditCardType.Companion.getFromShortName(cardSubType);
        if (fromShortName == null) {
            String cardType = card.getCardType();
            fromShortName = cardType != null ? CreditCardExtensionsKt.getCreditCardFromShortNameFromService(cardType) : null;
        }
        if (cardSubType != null && (cardNameFromIssuerName = CreditCardExtensionsKt.getCardNameFromIssuerName(cardSubType)) != null) {
            return cardNameFromIssuerName;
        }
        String overriddenNameFromShortNameFromService = fromShortName != null ? CreditCardExtensionsKt.getOverriddenNameFromShortNameFromService(fromShortName) : null;
        return overriddenNameFromShortNameFromService == null ? "" : overriddenNameFromShortNameFromService;
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        if (eventThrowable != null) {
            ErrorMessage message$default = ((eventThrowable instanceof DpaySystemError) || (eventThrowable instanceof DpayDeclineError)) ? BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.PROCESS_CARD_ERROR, null, null, 6, null) : BookingErrorMessageHandler.processError$default(this.bookingErrorMessageHandler, eventThrowable, BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_SUBMIT, null, null, 12, null);
            if (message$default != null) {
                return message$default;
            }
        }
        return BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.INVALID_TX_BOOK_RESPONSE, null, null, 6, null);
    }

    private final LoaderViewBinder.LoaderRecyclerModel getLoaderModel() {
        return (LoaderViewBinder.LoaderRecyclerModel) this.loaderModel.getValue();
    }

    public static /* synthetic */ void getOnPaymentWidgetViewAttached$dine_ui_release$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    private final int getSelectedSpecialRequestsCount(SpecialRequestsModel specialRequestsModel) {
        int i;
        int i2 = 0;
        if (specialRequestsModel == null) {
            return 0;
        }
        List<SpecialRequestSelectionModel> accessibilityRequests = specialRequestsModel.getAccessibilityRequests();
        if (accessibilityRequests != null) {
            List<SpecialRequestSelectionModel> list = accessibilityRequests;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((SpecialRequestSelectionModel) it.next()).isSelected() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            i = 0;
        }
        List<SpecialRequestSelectionModel> dietaryRequests = specialRequestsModel.getDietaryRequests();
        if (dietaryRequests != null) {
            List<SpecialRequestSelectionModel> list2 = dietaryRequests;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((SpecialRequestSelectionModel) it2.next()).isSelected() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i + i2;
    }

    private final void initPaymentDpayWidget() {
        PaymentSession paymentSession;
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper;
        PaymentInfoRecyclerModel paymentInfoRecyclerModel;
        DineConfirmModel dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        DiningOrder diningOrder = dineConfirmModel2.getDiningOrder();
        if ((diningOrder != null ? diningOrder.getPaymentSession() : null) == null) {
            this.confirmStateLiveData.setValue(new BookingConfirmState.GetAuthError(this.bookingConfirmResourceWrapper.getConfirmGenericErrorTitle(), this.bookingConfirmResourceWrapper.getConfirmGenericErrorMessage()));
            DineCrashHelper dineCrashHelper = this.dineCrashHelper;
            DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
            if (dineConfirmModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            } else {
                dineConfirmModel = dineConfirmModel3;
            }
            dineCrashHelper.recordDinePaymentErrorEvent("Payment session cannot be null.", null, false, null, dineConfirmModel);
            return;
        }
        this.confirmStateLiveData.setValue(BookingConfirmState.GetAuthLoaded.INSTANCE);
        if (this.onPaymentWidgetViewAttached) {
            DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
            if (dineConfirmModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel4 = null;
            }
            DiningOrder diningOrder2 = dineConfirmModel4.getDiningOrder();
            if (diningOrder2 != null && (paymentSession = diningOrder2.getPaymentSession()) != null) {
                PaymentSession.SessionToken sessionToken = paymentSession.getSessionToken();
                setPaymentSessionToken(sessionToken != null ? sessionToken.getTokenValue() : null);
                String appClientId = paymentSession.getAppClientId();
                Intrinsics.checkNotNullExpressionValue(appClientId, "getAppClientId(...)");
                String hmacHash = paymentSession.getHmacHash();
                Intrinsics.checkNotNullExpressionValue(hmacHash, "getHmacHash(...)");
                String paymentSessionToken = getPaymentSessionToken();
                if (paymentSessionToken != null && (dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue()) != null && (paymentInfoRecyclerModel = dineConfirmRecyclerModelWrapper.getPaymentInfoRecyclerModel()) != null) {
                    int paymentDpayWidgetLayoutId = paymentInfoRecyclerModel.getPaymentDpayWidgetLayoutId();
                    PaymentDpayWidgetListener paymentDpayWidgetListener = this.paymentDpayWidgetListener;
                    if (paymentDpayWidgetListener != null) {
                        String str = this.accessToken;
                        Intrinsics.checkNotNull(str);
                        paymentDpayWidgetListener.populatePaymentWidgetFragment(paymentSessionToken, appClientId, str, hmacHash, paymentDpayWidgetLayoutId);
                    }
                }
            }
            this.onPaymentWidgetViewAttached = false;
        }
    }

    private final void loadPreSelectedSpecialRequests() {
        SpecialRequest.SpecialRequestItem accessibilityRequests;
        SpecialRequest.SpecialRequestItem allergies;
        SpecialRequest specialRequestForm;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel != null) {
            DineConfirmModel dineConfirmModel2 = null;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            Intrinsics.checkNotNull(diningOrder);
            DiningOrderItem item = diningOrder.getItem();
            SpecialRequest.SpecialRequestForm form = (item == null || (specialRequestForm = item.getSpecialRequestForm()) == null) ? null : specialRequestForm.getForm();
            List listMapToSpecialRequestSelection$default = mapToSpecialRequestSelection$default(this, (form == null || (allergies = form.getAllergies()) == null) ? null : allergies.getOptions(), false, 2, null);
            List<SpecialRequestSelectionModel> listMapToSpecialRequestSelection = mapToSpecialRequestSelection((form == null || (accessibilityRequests = form.getAccessibilityRequests()) == null) ? null : accessibilityRequests.getOptions(), true);
            SpecialRequestStoreHelper specialRequestStoreHelper = this.specialRequestStoreHelper;
            DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
            if (dineConfirmModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel3 = null;
            }
            Calendar selectedCalendar = dineConfirmModel3.getSelectedCalendar();
            DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
            if (dineConfirmModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            } else {
                dineConfirmModel2 = dineConfirmModel4;
            }
            specialRequestStoreHelper.saveSpecialRequests(new SpecialRequestsModel(selectedCalendar, listMapToSpecialRequestSelection$default, listMapToSpecialRequestSelection, dineConfirmModel2.getFinderItem()), false);
        }
    }

    private final void loadProfile() {
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        if (profile == null) {
            this.confirmStateLiveData.setValue(new BookingConfirmState.ProfileLoadError(this.bookingConfirmResourceWrapper.getConfirmGenericErrorTitle(), this.bookingConfirmResourceWrapper.getConfirmGenericErrorMessage()));
        } else {
            ProfileExtensionsKt.updateProfileInfo(this.currentUser, profile, this.authenticationManager.getUserSwid());
            updateModelWrapper(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.h
                public final Object invoke(Object obj) {
                    return BookingConfirmViewModel.loadProfile$lambda$0(this.a, (DineConfirmRecyclerModelWrapper) obj);
                }
            });
            this.confirmStateLiveData.setValue(BookingConfirmState.ProfileLoaded.INSTANCE);
            this.accessTokenRequestLiveData.setValue((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadProfile$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(dineConfirmRecyclerModelWrapper, "it");
        dineConfirmRecyclerModelWrapper.setReservationContactRecyclerModel(bookingConfirmViewModel.buildReservationContactModel(bookingConfirmViewModel.currentUser));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoaderViewBinder.LoaderRecyclerModel loaderModel_delegate$lambda$0(BookingConfirmViewModel bookingConfirmViewModel) {
        return new LoaderViewBinder.LoaderRecyclerModel(bookingConfirmViewModel.resourceWrapper.getLoaderMargin());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    private final List<SpecialRequestSelectionModel> mapToSpecialRequestSelection(List<? extends SpecialRequest.SpecialRequestOption> specialRequestOptionList, boolean addPreSelectedSpecialRequests) {
        SpecialRequestSelectionModel specialRequestSelectionModel;
        String text;
        if (specialRequestOptionList == null) {
            return CollectionsKt.emptyList();
        }
        List<? extends SpecialRequest.SpecialRequestOption> list = specialRequestOptionList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SpecialRequest.SpecialRequestOption specialRequestOption : list) {
            DineConfirmModel dineConfirmModel = this.dineConfirmModel;
            DineConfirmModel dineConfirmModel2 = null;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            String id = dineConfirmModel.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            boolean z = true;
            boolean zContains = StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true);
            if (zContains && addPreSelectedSpecialRequests) {
                String text2 = specialRequestOption.getText();
                if (text2 == null || !StringsKt.contains((CharSequence) text2, (CharSequence) DineConstants.SIGN_LANGUAGE, true)) {
                    text = specialRequestOption.getText();
                    if (text == null && StringsKt.contains((CharSequence) text, (CharSequence) DineConstants.WHEELCHAIR_ACCESSIBILITY, true)) {
                        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
                        if (dineConfirmModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                        } else {
                            dineConfirmModel2 = dineConfirmModel3;
                        }
                        if (!Intrinsics.areEqual(dineConfirmModel2.getIsWheelchairRequested(), Boolean.TRUE)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
                    if (dineConfirmModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                        dineConfirmModel4 = null;
                    }
                    if (!Intrinsics.areEqual(dineConfirmModel4.getIsSignLanguageRequested(), Boolean.TRUE)) {
                        text = specialRequestOption.getText();
                        if (text == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                    }
                }
                boolean z2 = z;
                specialRequestSelectionModel = new SpecialRequestSelectionModel(specialRequestOption.getValue(), specialRequestOption.getText(), z2, z2, zContains);
            } else {
                specialRequestSelectionModel = new SpecialRequestSelectionModel(specialRequestOption.getValue(), specialRequestOption.getText(), specialRequestOption.isSelected(), false, false, 24, null);
            }
            arrayList.add(specialRequestSelectionModel);
        }
        return arrayList;
    }

    static /* synthetic */ List mapToSpecialRequestSelection$default(BookingConfirmViewModel bookingConfirmViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return bookingConfirmViewModel.mapToSpecialRequestSelection(list, z);
    }

    public static /* synthetic */ void onConfirmSelected$default(BookingConfirmViewModel bookingConfirmViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        bookingConfirmViewModel.onConfirmSelected(z);
    }

    private final void onGetAuthToken(t<String> event) {
        if (event.isSuccess()) {
            this.accessToken = event.getPayload();
            initPaymentDpayWidget();
            updateBookActionEnabledLiveData();
        } else {
            this.accessToken = null;
            event.getThrowable();
            this.confirmStateLiveData.setValue(new BookingConfirmState.GetAuthError(this.bookingConfirmResourceWrapper.getConfirmGenericErrorTitle(), this.bookingConfirmResourceWrapper.getConfirmGenericErrorMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSaveSpecialRequests$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, SpecialRequestsModel specialRequestsModel, DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(dineConfirmRecyclerModelWrapper, "it");
        dineConfirmRecyclerModelWrapper.setSpecialRequestRecyclerModel(new SpecialRequestRecyclerModel(bookingConfirmViewModel.getSelectedSpecialRequestsCount(specialRequestsModel)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSessionLoaded$lambda$0(BookingConfirmViewModel bookingConfirmViewModel, DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(dineConfirmRecyclerModelWrapper, "modelWrapper");
        dineConfirmRecyclerModelWrapper.setPaymentInfoRecyclerModel(new PaymentInfoRecyclerModel(Boolean.TRUE, Boolean.valueOf(bookingConfirmViewModel.isPrepaymentRequired()), null, null, null, 0, 60, null));
        if (bookingConfirmViewModel.isPrepaymentRequired()) {
            DineConfirmModel dineConfirmModel = bookingConfirmViewModel.dineConfirmModel;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            dineConfirmRecyclerModelWrapper.setPaymentDetailModelWrapper(bookingConfirmViewModel.buildPaymentDetailModelWrapper(dineConfirmModel.getDiningItemsOrder()));
        }
        return Unit.INSTANCE;
    }

    private final void recordSubmitOrderErrorEvent(Throwable throwable, String methodName) {
        DineCrashHelper dineCrashHelper = this.dineCrashHelper;
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        dineCrashHelper.recordSubmitOrderErrorEvent(throwable, false, methodName, str);
    }

    private final void recordSubmitOrderSuccessEvent(DiningItem diningItem) {
        if (diningItem != null) {
            this.dineCrashHelper.recordSubmitOrderSuccessEvent(diningItem, false);
        }
    }

    private final void updateBookActionEnabledLiveData() {
        this.bookActionEnabledLiveData.setValue(Boolean.valueOf(validateConfirmForm()));
    }

    private final void updateModelWrapper(Function1<? super DineConfirmRecyclerModelWrapper, Unit> updateFunction) {
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue();
        if (dineConfirmRecyclerModelWrapper != null) {
            updateFunction.invoke(dineConfirmRecyclerModelWrapper);
            this.recyclerModelWrapperLiveData.setValue(dineConfirmRecyclerModelWrapper);
        }
    }

    private final void updateUIAndProfileInfo() {
        loadPreSelectedSpecialRequests();
        r0<DineConfirmRecyclerModelWrapper> r0Var = this.recyclerModelWrapperLiveData;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        r0Var.setValue(buildDineConfirmRecyclerModelWrapper(dineConfirmModel));
        if (this.authenticationManager.isUserAuthenticated() && this.authenticationManager.getTrustLevel().isHigh()) {
            loadProfile();
        } else {
            this.navigator.navigateToLogIn();
        }
    }

    private final void updateWithSpecialRequestModels(List<? extends SpecialRequest.SpecialRequestOption> list, List<SpecialRequestSelectionModel> list2) {
        if (list2 == null) {
            return;
        }
        List<SpecialRequestSelectionModel> list3 = list2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (SpecialRequestSelectionModel specialRequestSelectionModel : list3) {
            linkedHashMap.put(specialRequestSelectionModel.getId(), specialRequestSelectionModel);
        }
        for (SpecialRequest.SpecialRequestOption specialRequestOption : list) {
            SpecialRequestSelectionModel specialRequestSelectionModel2 = (SpecialRequestSelectionModel) linkedHashMap.get(specialRequestOption.getValue());
            specialRequestOption.setSelected(specialRequestSelectionModel2 != null ? specialRequestSelectionModel2.isSelected() : false);
        }
    }

    /* JADX INFO: renamed from: validatePaymentInfo, reason: from getter */
    private final boolean getPaymentWidgetReady() {
        return this.paymentWidgetReady;
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate
    public void clearCVV() {
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate
    public void clearSelectedPaymentMethod() {
    }

    @Nullable
    /* JADX INFO: renamed from: getAccessToken$dine_ui_release, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final m0<t<String>> getAccessTokenLiveData$dine_ui_release() {
        return this.accessTokenLiveData;
    }

    @NotNull
    public final r0<Void> getAccessTokenRequestLiveData$dine_ui_release() {
        return this.accessTokenRequestLiveData;
    }

    @NotNull
    public final r0<Boolean> getBookActionEnabledLiveData$dine_ui_release() {
        return this.bookActionEnabledLiveData;
    }

    @NotNull
    public final SingleLiveEventMediator<BookingConfirmState> getConfirmStateLiveData$dine_ui_release() {
        return this.confirmStateLiveData;
    }

    /* JADX INFO: renamed from: getOnPaymentWidgetViewAttached$dine_ui_release, reason: from getter */
    public final boolean getOnPaymentWidgetViewAttached() {
        return this.onPaymentWidgetViewAttached;
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate
    @Nullable
    public String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @NotNull
    public final r0<DineConfirmRecyclerModelWrapper> getRecyclerModelWrapperLiveData$dine_ui_release() {
        return this.recyclerModelWrapperLiveData;
    }

    @NotNull
    public final r0<String> getRequestCancelReservationLiveData$dine_ui_release() {
        return this.requestCancelReservationLiveData;
    }

    public final boolean isBackPressHandled() {
        return (this.confirmStateLiveData.getValue() instanceof BookingConfirmState.SubmitOrderLoading) || (this.confirmStateLiveData.getValue() instanceof BookingConfirmState.RetrySubmitOrderLoading);
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate
    /* JADX INFO: renamed from: isModuleDeactivated, reason: from getter */
    public boolean getIsModuleDeactivated() {
        return this.isModuleDeactivated;
    }

    public final boolean isPrepaymentRequired() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel != null) {
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            Boolean isPrepaymentRequired = dineConfirmModel.getIsPrepaymentRequired();
            if (isPrepaymentRequired != null ? isPrepaymentRequired.booleanValue() : false) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA.ActionsListener
    public void onAddSpecialRequestSelected() {
        SpecialRequest.SpecialRequestItem accessibilityRequests;
        SpecialRequest.SpecialRequestItem allergies;
        SpecialRequest specialRequestForm;
        this.dineAnalyticsHelper.trackActionReviewConfirmSpecialRequestsCTA();
        SpecialRequestsModel savedSpecialRequests = this.specialRequestStoreHelper.getSavedSpecialRequests();
        if (savedSpecialRequests == null) {
            DineConfirmModel dineConfirmModel = this.dineConfirmModel;
            DineConfirmModel dineConfirmModel2 = null;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            Intrinsics.checkNotNull(diningOrder);
            DiningOrderItem item = diningOrder.getItem();
            SpecialRequest.SpecialRequestForm form = (item == null || (specialRequestForm = item.getSpecialRequestForm()) == null) ? null : specialRequestForm.getForm();
            List listMapToSpecialRequestSelection$default = mapToSpecialRequestSelection$default(this, (form == null || (allergies = form.getAllergies()) == null) ? null : allergies.getOptions(), false, 2, null);
            List listMapToSpecialRequestSelection$default2 = mapToSpecialRequestSelection$default(this, (form == null || (accessibilityRequests = form.getAccessibilityRequests()) == null) ? null : accessibilityRequests.getOptions(), false, 2, null);
            DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
            if (dineConfirmModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel3 = null;
            }
            Calendar selectedCalendar = dineConfirmModel3.getSelectedCalendar();
            DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
            if (dineConfirmModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            } else {
                dineConfirmModel2 = dineConfirmModel4;
            }
            savedSpecialRequests = new SpecialRequestsModel(selectedCalendar, listMapToSpecialRequestSelection$default, listMapToSpecialRequestSelection$default2, dineConfirmModel2.getFinderItem());
        }
        this.navigator.navigateToSpecialRequests(savedSpecialRequests);
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler.PaymentWidgetListener
    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable) {
        DineConfirmModel dineConfirmModel;
        Map declined;
        Object value = this.recyclerModelWrapperLiveData.getValue();
        Intrinsics.checkNotNull(value);
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) value;
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel3 = null;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        DiningOrder diningOrder = dineConfirmModel2.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        DiningOrderItem item = diningOrder.getItem();
        FacilityDetailsRecyclerModel facilityDetailsRecyclerModel = dineConfirmRecyclerModelWrapper.getFacilityDetailsRecyclerModel();
        if (!this.paymentDpayUtils.wasCardValidated(processed, processedCards)) {
            this.dineAnalyticsHelper.endTimeTrackingAction();
            ErrorMessage errorMessage = getErrorMessage(throwable);
            String title = errorMessage.getTitle();
            String body = errorMessage.getBody();
            if (throwable != null) {
                throwable.getMessage();
                if ((throwable instanceof DpaySystemError) && (((DpaySystemError) throwable).getCause() instanceof DpayHighTrustError)) {
                    this.navigator.navigateToLogIn();
                } else {
                    this.confirmStateLiveData.setValue(new BookingConfirmState.ProcessCardError(title, body));
                }
            } else {
                this.confirmStateLiveData.setValue(new BookingConfirmState.ProcessCardError(title, body));
            }
            String str = (processedCards == null || (declined = processedCards.getDeclined()) == null || !(declined.isEmpty() ^ true)) ? "Card process error." : "Card declined.";
            DineCrashHelper dineCrashHelper = this.dineCrashHelper;
            DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
            if (dineConfirmModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel4 = null;
            }
            DiningOrder diningOrder2 = dineConfirmModel4.getDiningOrder();
            PaymentSession paymentSession = diningOrder2 != null ? diningOrder2.getPaymentSession() : null;
            DineConfirmModel dineConfirmModel5 = this.dineConfirmModel;
            if (dineConfirmModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            } else {
                dineConfirmModel = dineConfirmModel5;
            }
            dineCrashHelper.recordDinePaymentErrorEvent(str, paymentSession, true, processedCards, dineConfirmModel);
            return;
        }
        DineBookingManager dineBookingManager = this.dineBookingManager;
        Guest guestBuildPrimaryGuest = buildPrimaryGuest();
        List<Guest> listBuildParticipants = buildParticipants();
        DineConfirmModel dineConfirmModel6 = this.dineConfirmModel;
        if (dineConfirmModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel6 = null;
        }
        int partySize = dineConfirmModel6.getPartySize();
        DineConfirmModel dineConfirmModel7 = this.dineConfirmModel;
        if (dineConfirmModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel7 = null;
        }
        String selectedMealType = dineConfirmModel7.getSelectedMealType();
        String swid = this.currentUser.getSwid();
        String type = item.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Date reservationDateTime = item.getReservationDateTime();
        Intrinsics.checkNotNullExpressionValue(reservationDateTime, "getReservationDateTime(...)");
        DineConfirmModel dineConfirmModel8 = this.dineConfirmModel;
        if (dineConfirmModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel8 = null;
        }
        String id = dineConfirmModel8.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String facilityName = facilityDetailsRecyclerModel.getFacilityName();
        String ancestorLandName = facilityDetailsRecyclerModel.getAncestorLandName();
        String ancestorParkName = facilityDetailsRecyclerModel.getAncestorParkName();
        String facilityImageUrl = facilityDetailsRecyclerModel.getFacilityImageUrl();
        AddOnSelectionState addOnSelectionState = this.addOnSelectionState;
        if (addOnSelectionState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
            addOnSelectionState = null;
        }
        List<AddOnProduct> addOnProductList = addOnSelectionState.toAddOnProductList();
        DineConfirmModel dineConfirmModel9 = this.dineConfirmModel;
        if (dineConfirmModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel3 = dineConfirmModel9;
        }
        dineBookingManager.submitDineOrderAPP(new SubmitDineOrderModel(diningOrder, null, guestBuildPrimaryGuest, listBuildParticipants, swid, type, reservationDateTime, id, facilityName, ancestorParkName, ancestorLandName, facilityImageUrl, selectedMealType, partySize, addOnProductList, dineConfirmModel3.getIsPrepaymentRequired(), 2, null), processedCards);
    }

    public final void onConfirmRetry() {
        if (validateConfirmForm()) {
            onConfirmSelected(true);
        }
    }

    public final void onConfirmSelected(boolean isRetry) {
        this.isBookNowTapped = true;
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        AddOnSelectionState addOnSelectionState = this.addOnSelectionState;
        if (addOnSelectionState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
            addOnSelectionState = null;
        }
        boolean z = !addOnSelectionState.getSelectedAddOnMap().isEmpty();
        AddOnSelectionState addOnSelectionState2 = this.addOnSelectionState;
        if (addOnSelectionState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
            addOnSelectionState2 = null;
        }
        dineAnalyticsHelper.trackActionReviewConfirmSubmit(dineConfirmModel, z, AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState2, null, 1, null));
        this.confirmStateLiveData.setValue(isRetry ? new BookingConfirmState.RetrySubmitOrderLoading(getLoaderModel()) : new BookingConfirmState.SubmitOrderLoading(getLoaderModel()));
        this.dineAnalyticsHelper.startTimeTrackingAction(DineAnalyticsHelper.CtaType.BOOK);
        processPaymentForExpressCheckout(buildPrimaryGuest());
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA.InputDataChangeListener
    public void onEmailTextChanged(@NotNull String email, boolean isValid) {
        ReservationContactRecyclerModel reservationContactRecyclerModel;
        Intrinsics.checkNotNullParameter(email, "email");
        this.currentUser.setEmail(isValid ? email : "");
        this.validEmail = isValid;
        updateBookActionEnabledLiveData();
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue();
        if (dineConfirmRecyclerModelWrapper == null || (reservationContactRecyclerModel = dineConfirmRecyclerModelWrapper.getReservationContactRecyclerModel()) == null) {
            return;
        }
        reservationContactRecyclerModel.setEmail(email);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA.ActionsListener
    public void onGuestPoliciesCheckChanged(boolean checked) {
        this.guestPoliciesChecked = checked;
        updateBookActionEnabledLiveData();
    }

    public final void onLoginResult() {
        loadProfile();
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayMethodChangeListener
    public void onPaymentMethodChangeToNotReady() {
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayMethodChangeListener
    public void onPaymentMethodChangeToReady(@NotNull List<BasicCardDetails> basicCardDetailsList) {
        Intrinsics.checkNotNullParameter(basicCardDetailsList, "basicCardDetailsList");
        PaymentDpayMethodChangeDetector paymentDpayMethodChangeDetector = this.paymentDpayMethodChangeDetector;
        if (paymentDpayMethodChangeDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentDpayMethodChangeDetector");
            paymentDpayMethodChangeDetector = null;
        }
        paymentDpayMethodChangeDetector.hasPaymentChanged(basicCardDetailsList);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA.ActionsListener
    public void onPaymentViewAttached() {
        PaymentSession paymentSession;
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper;
        PaymentInfoRecyclerModel paymentInfoRecyclerModel;
        this.onPaymentWidgetViewAttached = true;
        this.confirmStateLiveData.setValue(BookingConfirmState.GetAuthLoaded.INSTANCE);
        if (this.accessToken != null) {
            DineConfirmModel dineConfirmModel = this.dineConfirmModel;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            if (diningOrder == null || (paymentSession = diningOrder.getPaymentSession()) == null) {
                return;
            }
            PaymentSession.SessionToken sessionToken = paymentSession.getSessionToken();
            setPaymentSessionToken(sessionToken != null ? sessionToken.getTokenValue() : null);
            String appClientId = paymentSession.getAppClientId();
            Intrinsics.checkNotNullExpressionValue(appClientId, "getAppClientId(...)");
            String hmacHash = paymentSession.getHmacHash();
            Intrinsics.checkNotNullExpressionValue(hmacHash, "getHmacHash(...)");
            String paymentSessionToken = getPaymentSessionToken();
            if (paymentSessionToken == null || (dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue()) == null || (paymentInfoRecyclerModel = dineConfirmRecyclerModelWrapper.getPaymentInfoRecyclerModel()) == null) {
                return;
            }
            int paymentDpayWidgetLayoutId = paymentInfoRecyclerModel.getPaymentDpayWidgetLayoutId();
            PaymentDpayWidgetListener paymentDpayWidgetListener = this.paymentDpayWidgetListener;
            if (paymentDpayWidgetListener != null) {
                String str = this.accessToken;
                Intrinsics.checkNotNull(str);
                paymentDpayWidgetListener.populatePaymentWidgetFragment(paymentSessionToken, appClientId, str, hmacHash, paymentDpayWidgetLayoutId);
            }
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA.InputDataChangeListener
    public void onPhoneNumberDataChanged(@Nullable String phoneNumber, @Nullable String internationalPrefix, @Nullable String countryCode, boolean isValid) {
        if (internationalPrefix == null) {
            return;
        }
        this.currentUser.setPhone(this.bookingConfirmResourceWrapper.getFormattedPhoneNumber(internationalPrefix, phoneNumber));
        BookingConfirmUserModel bookingConfirmUserModel = this.currentUser;
        if (countryCode == null) {
            countryCode = "";
        }
        bookingConfirmUserModel.setCountryCode(countryCode);
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue();
        if (dineConfirmRecyclerModelWrapper != null) {
            ReservationContactRecyclerModel reservationContactRecyclerModel = dineConfirmRecyclerModelWrapper.getReservationContactRecyclerModel();
            reservationContactRecyclerModel.setPhoneNumber(phoneNumber);
            reservationContactRecyclerModel.setCountryCode(internationalPrefix);
        }
        this.validPhone = isValid;
        updateBookActionEnabledLiveData();
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler.PaymentWidgetListener
    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsList) {
        this.paymentWidgetReady = ready;
        updateBookActionEnabledLiveData();
        if (!ready) {
            onPaymentMethodChangeToNotReady();
        } else {
            if (basicCardDetailsList == null) {
                onPaymentMethodChangeToNotReady();
                return;
            }
            BasicCardDetails basicCardDetails = (BasicCardDetails) CollectionsKt.firstOrNull(basicCardDetailsList);
            this.isStoredCard = basicCardDetails != null ? Boolean.valueOf(basicCardDetails.isStoredCard()) : null;
            onPaymentMethodChangeToReady(basicCardDetailsList);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestore$dine_ui_release(bundle);
        startFlow(this.paymentDpayWidgetListener, this.paymentDpayWidgetHandler);
        this.guestPoliciesChecked = bundle.getBoolean(GUEST_POLICIES_CHECKED_KEY, false);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onResume() {
        DineConfirmModel dineConfirmModel;
        super.onResume();
        if (this.dineConfirmModel != null) {
            if (this.confirmStateLiveData.getValue() == null) {
                this.confirmStateLiveData.setValue(BookingConfirmState.InitialLoading.INSTANCE);
                updateUIAndProfileInfo();
            }
            DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
            if (dineConfirmModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel2 = null;
            }
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            int partySize = dineConfirmModel2.getPartySize();
            Calendar selectedCalendar = dineConfirmModel2.getSelectedCalendar();
            String name = dineConfirmModel2.getFinderItem().getName();
            String id = dineConfirmModel2.getFinderItem().getId();
            q selectedFilter = dineConfirmModel2.getSelectedFilter();
            DiningOrder diningOrder = dineConfirmModel2.getDiningOrder();
            Intrinsics.checkNotNull(diningOrder);
            AddOnSelectionState addOnSelectionState = this.addOnSelectionState;
            if (addOnSelectionState == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
                addOnSelectionState = null;
            }
            boolean z = !addOnSelectionState.getSelectedAddOnMap().isEmpty();
            AddOnSelectionState addOnSelectionState2 = this.addOnSelectionState;
            if (addOnSelectionState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
                addOnSelectionState2 = null;
            }
            List<? extends Triple<String, Integer, ? extends Currency>> analyticsProductList$default = AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState2, null, 1, null);
            DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
            if (dineConfirmModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            } else {
                dineConfirmModel = dineConfirmModel3;
            }
            dineAnalyticsHelper.trackStateReviewConfirm(partySize, selectedCalendar, name, id, selectedFilter, diningOrder, z, analyticsProductList$default, dineConfirmModel);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstance$dine_ui_release(bundle);
        bundle.putBoolean(GUEST_POLICIES_CHECKED_KEY, this.guestPoliciesChecked);
    }

    public final void onSaveSpecialRequests$dine_ui_release(@Nullable final SpecialRequestsModel specialRequestsModel) {
        List<? extends SpecialRequest.SpecialRequestOption> options;
        List<? extends SpecialRequest.SpecialRequestOption> options2;
        SpecialRequest specialRequestForm;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel != null) {
            SpecialRequest.SpecialRequestForm form = null;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            Intrinsics.checkNotNull(diningOrder);
            DiningOrderItem item = diningOrder.getItem();
            if (item != null && (specialRequestForm = item.getSpecialRequestForm()) != null) {
                form = specialRequestForm.getForm();
            }
            if (form != null && specialRequestsModel != null) {
                SpecialRequest.SpecialRequestItem allergies = form.getAllergies();
                if (allergies != null && (options2 = allergies.getOptions()) != null) {
                    updateWithSpecialRequestModels(options2, specialRequestsModel.getDietaryRequests());
                }
                SpecialRequest.SpecialRequestItem accessibilityRequests = form.getAccessibilityRequests();
                if (accessibilityRequests != null && (options = accessibilityRequests.getOptions()) != null) {
                    updateWithSpecialRequestModels(options, specialRequestsModel.getAccessibilityRequests());
                }
            }
        }
        updateModelWrapper(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.g
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel.onSaveSpecialRequests$lambda$0(this.a, specialRequestsModel, (DineConfirmRecyclerModelWrapper) obj);
            }
        });
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler.PaymentWidgetListener
    public void onSessionLoaded(boolean loaded, @Nullable Throwable throwable) {
        DineConfirmModel dineConfirmModel;
        updateModelWrapper(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.f
            public final Object invoke(Object obj) {
                return BookingConfirmViewModel.onSessionLoaded$lambda$0(this.a, (DineConfirmRecyclerModelWrapper) obj);
            }
        });
        if (loaded) {
            return;
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
        if (throwable != null && (throwable instanceof DpayHighTrustError)) {
            this.navigator.navigateToLogIn();
            return;
        }
        String confirmGenericErrorTitle = this.bookingConfirmResourceWrapper.getConfirmGenericErrorTitle();
        String confirmGenericErrorMessage = this.bookingConfirmResourceWrapper.getConfirmGenericErrorMessage();
        if (this.isBookNowTapped) {
            this.isBookNowTapped = false;
            confirmGenericErrorTitle = this.bookingConfirmResourceWrapper.getServicesErrorTitle();
            confirmGenericErrorMessage = this.bookingConfirmResourceWrapper.getServicesErrorMessage();
        }
        this.confirmStateLiveData.setValue(new BookingConfirmState.GetAuthError(confirmGenericErrorTitle, confirmGenericErrorMessage));
        DineCrashHelper dineCrashHelper = this.dineCrashHelper;
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        DiningOrder diningOrder = dineConfirmModel2.getDiningOrder();
        PaymentSession paymentSession = diningOrder != null ? diningOrder.getPaymentSession() : null;
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        } else {
            dineConfirmModel = dineConfirmModel3;
        }
        dineCrashHelper.recordDinePaymentErrorEvent("Payment widget cannot be loaded.", paymentSession, false, null, dineConfirmModel);
    }

    @Subscribe
    public final void onSubmitDineOrderResponse(@NotNull DineBookingManager.SubmitDineOrderEvent event) {
        DineConfirmModel dineConfirmModel;
        String id;
        DineOrderConfirmation.Payment payment;
        DineOrderConfirmation.PaymentCard paymentCard;
        Intrinsics.checkNotNullParameter(event, "event");
        Throwable throwable = event.getThrowable();
        if (event.isSuccess()) {
            DineOrderConfirmation payload = event.getPayload();
            DineOrderConfirmation.OrderItems orderItems = payload.getOrderItems();
            if (orderItems == null || com.disney.wdpro.commons.utils.d.a(orderItems.getEntries())) {
                return;
            }
            List entries = orderItems.getEntries();
            Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
            DineOrderConfirmation.OrderItems.Entry entry = (DineOrderConfirmation.OrderItems.Entry) CollectionsKt.first(entries);
            String confirmationNumber = entry.getConfirmationNumber();
            if (confirmationNumber == null) {
                confirmationNumber = "";
            }
            String str = confirmationNumber;
            SubmitDineOrderModel submitDineOrderModel = event.getSubmitDineOrderModel();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map links = entry.getLinks();
            if (links != null) {
                for (Map.Entry entry2 : links.entrySet()) {
                    Link.Builder builder = new Link.Builder();
                    builder.id((String) ((LinkDTO) entry2.getValue()).getId().h());
                    builder.href(((LinkDTO) entry2.getValue()).getHref());
                    builder.until((Date) ((LinkDTO) entry2.getValue()).getUntil().h());
                    linkedHashMap.put(entry2.getKey(), builder.build());
                }
            }
            DiningOrderAddOns diningOrderAddOns = payload.getDiningOrderAddOns();
            List<Allergy> listCreateAllergies = DineItineraryCacheUtilKt.createAllergies(this.specialRequestStoreHelper.getSavedSpecialRequests());
            List<com.disney.wdpro.service.model.itinerary.SpecialRequest> listCreateSpecialRequests = DineItineraryCacheUtilKt.createSpecialRequests(this.specialRequestStoreHelper.getSavedSpecialRequests());
            boolean zAreEqual = Intrinsics.areEqual(submitDineOrderModel.getIsPrepaymentRequired(), Boolean.TRUE);
            DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
            DineConfirmModel dineConfirmModel3 = null;
            if (dineConfirmModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel2 = null;
            }
            Prepaid prepaidCreatePrepaid = DineItineraryCacheUtilKt.createPrepaid(zAreEqual, dineConfirmModel2.getDiningItemsOrder());
            DineOrderConfirmation.PreOrder preOrder = payload.getPreOrder();
            DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
            if (dineConfirmModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel4 = null;
            }
            ItineraryCacheDiningModel itineraryCacheDiningModel = new ItineraryCacheDiningModel(submitDineOrderModel, str, linkedHashMap, diningOrderAddOns, listCreateAllergies, listCreateSpecialRequests, prepaidCreatePrepaid, preOrder, dineConfirmModel4.getDineEventFacilityId());
            DineConfirmModel dineConfirmModel5 = this.dineConfirmModel;
            if (dineConfirmModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel5 = null;
            }
            ExplorerDiningProduct selectedProduct = dineConfirmModel5.getSelectedProduct();
            DiningItem diningItemCreateDiningItem = DineItineraryCacheUtilKt.createDiningItem(itineraryCacheDiningModel, selectedProduct != null ? selectedProduct.getId() : null);
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            DineConfirmModel dineConfirmModel6 = this.dineConfirmModel;
            if (dineConfirmModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            } else {
                dineConfirmModel = dineConfirmModel6;
            }
            AddOnSelectionState addOnSelectionState = this.addOnSelectionState;
            if (addOnSelectionState == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
                addOnSelectionState = null;
            }
            boolean z = !addOnSelectionState.getSelectedAddOnMap().isEmpty();
            AddOnSelectionState addOnSelectionState2 = this.addOnSelectionState;
            if (addOnSelectionState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addOnSelectionState");
                addOnSelectionState2 = null;
            }
            List<? extends Triple<String, Integer, ? extends Currency>> analyticsProductList$default = AddOnSelectionState.toAnalyticsProductList$default(addOnSelectionState2, null, 1, null);
            Location locationC = this.locationMonitor.c(false);
            ProcessedCards processedCards = event.getProcessedCards();
            Intrinsics.checkNotNullExpressionValue(processedCards, "getProcessedCards(...)");
            List payments = payload.getPayments();
            dineAnalyticsHelper.trackStateSuccessfulReservation(str, dineConfirmModel, z, analyticsProductList$default, locationC, getCreditCardName(processedCards, (payments == null || (payment = (DineOrderConfirmation.Payment) CollectionsKt.firstOrNull(payments)) == null || (paymentCard = payment.getPaymentCard()) == null) ? null : paymentCard.getCardSubType()), this.isStoredCard);
            if (diningItemCreateDiningItem != null) {
                this.itineraryCacheManager.insertItineraryItem(CollectionsKt.listOf(diningItemCreateDiningItem));
                DineConfirmModel dineConfirmModel7 = this.dineConfirmModel;
                if (dineConfirmModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                    dineConfirmModel7 = null;
                }
                DineConfirmConflictingReservationModel conflictReservation = dineConfirmModel7.getConflictReservation();
                if (conflictReservation != null && (id = conflictReservation.getId()) != null) {
                    this.itineraryCacheManager.softDeleteItineraryItem(id);
                    if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineCancellation"), false)) {
                        r0<String> r0Var = this.requestCancelReservationLiveData;
                        if (StringsKt.contains$default((CharSequence) id, (CharSequence) AnalyticsContextData.SEMICOLON_SYMBOL, false, 2, (Object) null)) {
                            id = id.substring(0, StringsKt.indexOf$default((CharSequence) id, AnalyticsContextData.SEMICOLON_SYMBOL, 0, false, 6, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(id, "substring(...)");
                        }
                        r0Var.setValue(id);
                    }
                }
                recordSubmitOrderSuccessEvent(diningItemCreateDiningItem);
                BookingConfirmNavigator bookingConfirmNavigator = this.navigator;
                DineConfirmModel dineConfirmModel8 = this.dineConfirmModel;
                if (dineConfirmModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                    dineConfirmModel8 = null;
                }
                ExplorerDiningProduct selectedProduct2 = dineConfirmModel8.getSelectedProduct();
                String id2 = selectedProduct2 != null ? selectedProduct2.getId() : null;
                DineConfirmModel dineConfirmModel9 = this.dineConfirmModel;
                if (dineConfirmModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                    dineConfirmModel9 = null;
                }
                DiningItemsOrder diningItemsOrder = dineConfirmModel9.getDiningItemsOrder();
                DineConfirmModel dineConfirmModel10 = this.dineConfirmModel;
                if (dineConfirmModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                } else {
                    dineConfirmModel3 = dineConfirmModel10;
                }
                bookingConfirmNavigator.navigateToBookingConfirmation(diningItemCreateDiningItem, id2, diningItemsOrder, payload, dineConfirmModel3.getCompletionDeepLink(), event.getProcessedCards());
            } else {
                recordSubmitOrderErrorEvent(throwable, "onSubmitDineOrderResponse");
                ErrorMessage errorMessage = getErrorMessage(throwable);
                this.confirmStateLiveData.setValue(new BookingConfirmState.SubmitOrderFail(errorMessage.getTitle(), errorMessage.getBody()));
            }
        } else {
            throwable.getMessage();
            recordSubmitOrderErrorEvent(throwable, "onSubmitDineOrderResponse");
            ErrorMessage errorMessage2 = getErrorMessage(throwable);
            this.confirmStateLiveData.setValue(new BookingConfirmState.SubmitOrderFail(errorMessage2.getTitle(), errorMessage2.getBody()));
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler.PaymentWidgetListener
    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1 || i == 2) {
            this.dineAnalyticsHelper.trackActionReviewConfirmAddReplaceCard(true);
            return;
        }
        if (i == 3) {
            this.dineAnalyticsHelper.trackActionReviewConfirmAddReplaceCard(false);
        } else if (i != 4) {
            event.name();
        } else {
            this.dineAnalyticsHelper.trackActionReviewConfirmScanCard();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA.ActionsListener, com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA.ActionsListener
    public void onViewGuestPolicies() {
        this.dineAnalyticsHelper.trackActionReviewConfirmGuestPolicies();
        BookingConfirmNavigator bookingConfirmNavigator = this.navigator;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        bookingConfirmNavigator.navigateToGuestPolicies(new GuestPoliciesModel(DiningOrderExtensionsKt.getGuestPolicyModelList(diningOrder)));
    }

    @Override // com.disney.wdpro.dine.mvvm.dpay.PaymentDpayModuleDelegate
    public void processPaymentForExpressCheckout(@Nullable Guest guest) {
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        if (guest != null) {
            HashMap mapT = q1.t();
            Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
            mapT.put(DineConstants.GUEST_NAME, guest.getFirstName() + " " + guest.getLastName());
            mapT.put(DineConstants.GUEST_AGE, String.valueOf(guest.getAge()));
            arrayListI.add(new FraudParameter(DineConstants.GUEST_DETAIL, mapT));
        }
        FraudParameter[] fraudParameterArr = (FraudParameter[]) arrayListI.toArray(new FraudParameter[0]);
        PaymentDpayWidgetListener paymentDpayWidgetListener = this.paymentDpayWidgetListener;
        if (paymentDpayWidgetListener != null) {
            paymentDpayWidgetListener.onReadyToProcessWidgetFragment(fraudParameterArr);
        }
    }

    public final void setAccessToken$dine_ui_release(@Nullable String str) {
        this.accessToken = str;
    }

    public void setModuleDeactivated(boolean z) {
        this.isModuleDeactivated = z;
    }

    public final void setOnPaymentWidgetViewAttached$dine_ui_release(boolean z) {
        this.onPaymentWidgetViewAttached = z;
    }

    public void setPaymentSessionToken(@Nullable String str) {
        this.paymentSessionToken = str;
    }

    public final void startFlow(@Nullable PaymentDpayWidgetListener paymentDpayWidgetListener, @Nullable PaymentDpayWidgetHandler paymentDpayWidgetHandler) {
        this.paymentDpayWidgetListener = paymentDpayWidgetListener;
        if (paymentDpayWidgetHandler != null) {
            paymentDpayWidgetHandler.setListener(this);
        }
        this.paymentDpayWidgetHandler = paymentDpayWidgetHandler;
        ConfirmSession confirmSession = this.confirmSessionProvider.getConfirmSession();
        this.dineConfirmModel = confirmSession.getDineConfirmModel();
        this.availableAddOns = confirmSession.getAvailableAddOns();
        this.addOnSelectionState = confirmSession.getAddOnSelectionState();
        this.productPriceMap = confirmSession.getProductPriceMap();
        this.paymentDpayMethodChangeDetector = new PaymentDpayMethodChangeDetector();
    }

    public final boolean validateConfirmForm() {
        GuestPoliciesRecyclerModel guestPoliciesRecyclerModel;
        DineConfirmRecyclerModelWrapper dineConfirmRecyclerModelWrapper = (DineConfirmRecyclerModelWrapper) this.recyclerModelWrapperLiveData.getValue();
        return ((dineConfirmRecyclerModelWrapper == null || (guestPoliciesRecyclerModel = dineConfirmRecyclerModelWrapper.getGuestPoliciesRecyclerModel()) == null) ? false : guestPoliciesRecyclerModel.getIsChecked()) && this.validPhone && this.validEmail && getPaymentWidgetReady();
    }
}
