package com.disney.wdpro.dine.mvvm.reservation.detail;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnUiBuilder;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionModel;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryModel;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentModel;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.cta.CancelCTA;
import com.disney.wdpro.dine.mvvm.common.cta.FindOnMapCTA;
import com.disney.wdpro.dine.mvvm.common.cta.ModifyReservationCTA;
import com.disney.wdpro.dine.mvvm.common.cta.PlaceOrModifyCTA;
import com.disney.wdpro.dine.mvvm.common.cta.ViewMenuCTA;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigatorImpl;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.FacetDescriptionRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GuestMessageViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.PartyMemberRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAddOnDetailsViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationFacilityMoreActionsRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestModelWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestTypeRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.ViewMenuModel;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.FinderItemMealPeriodResponse;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineItineraryCacheUtilKt;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.dine.util.GuestOwnerComparator;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.checkin.interactor.CheckInState;
import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInStatus;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.ext.LocationMonitorExtKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.CreditCardExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DiningItemExtKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.FinderItemUtils;
import com.disney.wdpro.dinecheckin.services.checkin.model.GuestBuilderExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ProfileExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.StringExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.TimeExtensionsUtil;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.dining.Pricing;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.SpecialRequest;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.views.CTASection;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.v;
import gp.x;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000î\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 õ\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002õ\u0002Bã\u0001\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\b\b\u0001\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ5\u0010K\u001a\u00020J2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bK\u0010LJ%\u0010N\u001a\u0004\u0018\u00010M2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bN\u0010OJ!\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P2\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bR\u0010SJ#\u0010U\u001a\u0004\u0018\u00010T2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bU\u0010VJ!\u0010W\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P2\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bW\u0010SJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020^2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\b_\u0010`J!\u0010d\u001a\u00020c2\u0006\u0010C\u001a\u00020B2\b\u0010b\u001a\u0004\u0018\u00010aH\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010i\u001a\u00020h2\u0006\u0010C\u001a\u00020B2\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bi\u0010jJ\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020k0P2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020n2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u0011\u0010u\u001a\u0004\u0018\u00010tH\u0002¢\u0006\u0004\bu\u0010vJG\u0010}\u001a\u0004\u0018\u00010|2\u0006\u0010w\u001a\u00020n2\u0006\u0010x\u001a\u00020n2\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010y\u001a\u00020n2\b\b\u0002\u0010z\u001a\u00020n2\b\b\u0002\u0010{\u001a\u00020nH\u0002¢\u0006\u0004\b}\u0010~J\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0085\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0084\u0001J\u0013\u0010\u0087\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0084\u0001J\u0010\u0010w\u001a\u00020nH\u0002¢\u0006\u0005\bw\u0010\u0088\u0001J\u001a\u0010z\u001a\u00020n2\b\u0010b\u001a\u0004\u0018\u00010aH\u0002¢\u0006\u0005\bz\u0010\u0089\u0001J\u001a\u0010{\u001a\u00020n2\b\u0010b\u001a\u0004\u0018\u00010aH\u0002¢\u0006\u0005\b{\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020n2\b\u0010b\u001a\u0004\u0018\u00010aH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0084\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u0084\u0001J\u0013\u0010\u008d\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u0084\u0001J\u0017\u0010\u008f\u0001\u001a\u00030\u008e\u0001*\u00020BH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001d\u0010\u0093\u0001\u001a\u00030\u0082\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J'\u0010\u0099\u0001\u001a\u00030\u0082\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u00012\b\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0013\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u0084\u0001J\u001f\u0010\u009f\u0001\u001a\u00030\u009e\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0012\u0010¡\u0001\u001a\u00020nH\u0002¢\u0006\u0006\b¡\u0001\u0010\u0088\u0001J\u001d\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¥\u0001\u001a\u00030\u0097\u00012\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J0\u0010ª\u0001\u001a\u00030\u0097\u00012\b\u0010§\u0001\u001a\u00030\u0097\u00012\b\u0010¨\u0001\u001a\u00030\u0097\u00012\u0007\u0010©\u0001\u001a\u00020nH\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001a\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010¬\u0001H\u0000¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001a\u0010²\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010¬\u0001H\u0000¢\u0006\u0006\b±\u0001\u0010®\u0001J\u0018\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010¬\u0001¢\u0006\u0006\b´\u0001\u0010®\u0001JS\u0010·\u0001\u001a\u00030\u0082\u00012\u0006\u0010C\u001a\u00020B2\n\u0010µ\u0001\u001a\u0005\u0018\u00010\u0097\u00012\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010G\u001a\u0004\u0018\u00010F2\f\b\u0002\u0010¶\u0001\u001a\u0005\u0018\u00010\u0097\u00012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0006\b·\u0001\u0010¸\u0001J+\u0010º\u0001\u001a\u00030\u0082\u00012\n\u0010¹\u0001\u001a\u0005\u0018\u00010\u0097\u00012\f\b\u0002\u0010¶\u0001\u001a\u0005\u0018\u00010\u0097\u0001¢\u0006\u0006\bº\u0001\u0010»\u0001J/\u0010À\u0001\u001a\u00030\u0082\u00012\u0007\u0010¼\u0001\u001a\u00020f2\u0007\u0010½\u0001\u001a\u00020f2\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0013\u0010Â\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\bÂ\u0001\u0010\u0084\u0001J\u0013\u0010Ã\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\bÃ\u0001\u0010\u0084\u0001J\u001d\u0010Æ\u0001\u001a\u00030\u0082\u00012\b\u0010Å\u0001\u001a\u00030Ä\u0001H\u0007¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J_\u0010Í\u0001\u001a\u00030Ê\u00012\u0006\u0010C\u001a\u00020B2\b\u0010b\u001a\u0004\u0018\u00010a2\t\u0010È\u0001\u001a\u0004\u0018\u00010a2\t\u0010É\u0001\u001a\u0004\u0018\u00010[2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010HH\u0001¢\u0006\u0006\bË\u0001\u0010Ì\u0001J'\u0010Ó\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010P2\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0001¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001d\u0010×\u0001\u001a\u0004\u0018\u00010q2\u0007\u0010Ô\u0001\u001a\u00020nH\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001e\u0010Û\u0001\u001a\u0005\u0018\u00010Ø\u00012\u0007\u0010Ô\u0001\u001a\u00020nH\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J&\u0010à\u0001\u001a\u0005\u0018\u00010Ý\u00012\u0006\u0010C\u001a\u00020B2\u0007\u0010Ü\u0001\u001a\u00020nH\u0000¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J \u0010ä\u0001\u001a\u0005\u0018\u00010á\u00012\t\u0010É\u0001\u001a\u0004\u0018\u00010[H\u0000¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u001f\u0010ç\u0001\u001a\u0005\u0018\u00010á\u00012\b\u0010b\u001a\u0004\u0018\u00010aH\u0000¢\u0006\u0006\bå\u0001\u0010æ\u0001J!\u0010ë\u0001\u001a\u0005\u0018\u00010á\u00012\n\u0010è\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0000¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001f\u0010ï\u0001\u001a\u0005\u0018\u00010ì\u00012\b\u0010b\u001a\u0004\u0018\u00010aH\u0000¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0015\u0010ó\u0001\u001a\u0005\u0018\u00010ð\u0001H\u0000¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001f\u0010ö\u0001\u001a\u00030\u0082\u00012\n\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u0011\u0010ø\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\bø\u0001\u0010\u0084\u0001J\u0013\u0010ù\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\bù\u0001\u0010\u0084\u0001J\u001c\u0010û\u0001\u001a\u00030\u0082\u00012\u0007\u0010ú\u0001\u001a\u00020qH\u0016¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u001d\u0010þ\u0001\u001a\u00030\u0082\u00012\b\u0010ý\u0001\u001a\u00030\u0097\u0001H\u0016¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J\u001d\u0010\u0081\u0002\u001a\u00030\u0082\u00012\b\u0010\u0080\u0002\u001a\u00030\u0097\u0001H\u0016¢\u0006\u0006\b\u0081\u0002\u0010ÿ\u0001J\u0013\u0010\u0082\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0084\u0001J\u0013\u0010\u0083\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0001J\u0011\u0010\u0084\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0084\u0002\u0010\u0084\u0001J\u0011\u0010\u0085\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0002\u0010\u0084\u0001J\u0010\u0010\u0086\u0002\u001a\u00020n¢\u0006\u0006\b\u0086\u0002\u0010\u0088\u0001J\u0011\u0010\u0087\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0087\u0002\u0010\u0084\u0001J\u0013\u0010\u0088\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0088\u0002\u0010\u0084\u0001J\u0013\u0010\u008a\u0002\u001a\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0089\u0002\u0010\u0084\u0001J\u0011\u0010\u008b\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u008b\u0002\u0010\u0084\u0001J\u0013\u0010\u008c\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u008c\u0002\u0010\u0084\u0001J\u001a\u0010\u008e\u0002\u001a\u00030\u0082\u00012\u0007\u0010\u008d\u0002\u001a\u00020n¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J5\u0010\u0096\u0002\u001a\u00030\u0082\u00012\n\u0010\u0091\u0002\u001a\u0005\u0018\u00010\u0090\u00022\n\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0092\u00022\n\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0094\u0002¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J\u0011\u0010\u0098\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0098\u0002\u0010\u0084\u0001J\u001b\u0010\u009b\u0002\u001a\u00030\u0082\u00012\b\u0010\u009a\u0002\u001a\u00030\u0099\u0002¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J\u0011\u0010\u009d\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u009d\u0002\u0010\u0084\u0001J7\u0010¡\u0002\u001a\u00030\u0082\u00012\u0006\u0010C\u001a\u00020B2\b\u0010\u009e\u0002\u001a\u00030\u0097\u00012\b\u0010\u009f\u0002\u001a\u00030\u0097\u00012\b\u0010 \u0002\u001a\u00030\u0097\u0001¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u0011\u0010£\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b£\u0002\u0010\u0084\u0001J\u001b\u0010¥\u0002\u001a\u00030\u0097\u00012\u0006\u0010C\u001a\u00020BH\u0000¢\u0006\u0006\b¤\u0002\u0010¦\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¦\u0002R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010§\u0002R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010¨\u0002R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010©\u0002R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010ª\u0002R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010«\u0002R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010¬\u0002R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u00ad\u0002R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010®\u0002R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010¯\u0002R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010°\u0002R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010±\u0002R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010²\u0002R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010³\u0002R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010´\u0002R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010µ\u0002R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010¶\u0002R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010·\u0002R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010¸\u0002R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010¹\u0002R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010º\u0002R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010»\u0002R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010¼\u0002R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010½\u0002R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010¾\u0002R\u0015\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010¿\u0002R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010À\u0002R&\u0010Â\u0002\u001a\t\u0012\u0004\u0012\u00020B0Á\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÂ\u0002\u0010Ã\u0002\u001a\u0006\bÄ\u0002\u0010Å\u0002R'\u0010Ç\u0002\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010Æ\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\b\u00ad\u0001\u0010É\u0002R*\u0010Ê\u0002\u001a\u00030Ê\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bÊ\u0002\u0010Ë\u0002\u001a\u0006\bÌ\u0002\u0010Í\u0002\"\u0006\bÎ\u0002\u0010Ï\u0002R)\u0010b\u001a\u0004\u0018\u00010a8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bb\u0010Ð\u0002\u001a\u0006\bÑ\u0002\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R\u0017\u0010Õ\u0002\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0002\u0010Ö\u0002R\u0018\u0010Ø\u0002\u001a\u00030×\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0002\u0010Ù\u0002R\u0018\u0010Û\u0002\u001a\u00030Ú\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u001c\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0092\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010Ý\u0002R\u001c\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010Þ\u0002R\u001c\u0010à\u0002\u001a\u0005\u0018\u00010ß\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0002\u0010á\u0002R\u0019\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010â\u0002R\u0019\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010ã\u0002R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010ä\u0002R\u0019\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010å\u0002R\u001f\u0010æ\u0002\u001a\n\u0012\u0005\u0012\u00030³\u00010Á\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010Ã\u0002R&\u0010é\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030è\u00020ç\u00020¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0002\u0010ê\u0002R'\u0010ë\u0002\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010Á\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bë\u0002\u0010Ã\u0002\u001a\u0006\bì\u0002\u0010Å\u0002RK\u0010î\u0002\u001a6\u00121\u0012/\u0012\u000f\u0012\r í\u0002*\u0005\u0018\u00010\u009c\u00010\u009c\u0001 í\u0002*\u0016\u0012\u000f\u0012\r í\u0002*\u0005\u0018\u00010\u009c\u00010\u009c\u0001\u0018\u00010ç\u00020ç\u00020¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010ê\u0002R&\u0010ï\u0002\u001a\t\u0012\u0004\u0012\u00020B0Á\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bï\u0002\u0010Ã\u0002\u001a\u0006\bð\u0002\u0010Å\u0002R&\u0010ò\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ñ\u00020ç\u00020¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010ê\u0002R\u001f\u0010ó\u0002\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010Á\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0002\u0010Ã\u0002RG\u0010ô\u0002\u001a2\u0012-\u0012+\u0012\r\u0012\u000b í\u0002*\u0004\u0018\u00010B0B í\u0002*\u0014\u0012\r\u0012\u000b í\u0002*\u0004\u0018\u00010B0B\u0018\u00010ç\u00020ç\u00020¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0002\u0010ê\u0002¨\u0006ö\u0002"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/support/views/CTASection$c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;", "navigator", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "reservationDetailManager", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;", "reservationDetailResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "addOnSummaryResourceWrapper", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "confirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;", "specialRequestResourceWrapper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "checkInConfiguration", "Lcom/disney/wdpro/dine/util/FacilityFacetHelper;", "facilityFacetHelper", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "dineItineraryCacheManager", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "avatarUtil", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;", "dineReservationOrchestrationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "dineReservationCheckInInteractor", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Lcom/squareup/otto/StickyEventBus;", "eventBus", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "cbCommerceDineDetailManager", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dine/util/FacilityFacetHelper;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;Lcom/disney/wdpro/facilityui/manager/p;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Landroid/content/Context;Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "dineOrderConfirmation", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "buildPaymentDetailModelWrapper", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Lcom/disney/wdpro/payments/models/ProcessedCards;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "buildCreditCardModel", "(Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Lcom/disney/wdpro/payments/models/ProcessedCards;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ReceiptEntryModel;", "buildAdditionalReceiptEntryModel", "(Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;)Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "buildTotalPaymentModel", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;)Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "buildPartyBreakdownReceiptEntryModel", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "buildReservationFacilityMoreActionsRecyclerModel", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "Lcom/disney/wdpro/facility/model/MealPeriod;", "getPlaceholderMealPeriod", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lcom/disney/wdpro/facility/model/MealPeriod;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "buildReservationDate", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "buildFacilityDetails", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lgp/x;)Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "", "partySize", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "buildReservationInfo", "(Lcom/disney/wdpro/service/model/dining/DiningItem;I)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberRecyclerModel;", "buildReservationPartyMemberList", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Ljava/util/List;", "", "isUpdatePartyEnabled", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Z", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "buildExpandableHeader", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "buildCakeBanner", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "isReservationOwner", "isDineModsEnable", "isCheckInOnProgress", "isCancelCtaHidden", "isModifyCtaHidden", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "buildReservationActionsRecyclerModel", "(ZZLcom/disney/wdpro/service/model/dining/DiningItem;ZZZ)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "buildMenuViewModel", "()Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "", "onCancelClick", "()V", "onFindOnMapClick", "onViewMenuClick", "onPlaceOrModifyClick", "()Z", "(Lgp/x;)Z", "isUpdatePartyCtaHidden", "cancelReservation", "displayCancelConfirmationLoader", "displayReservationActionsLoader", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "toCallForAssistanceDineReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "value", "setReservationDetailStateLiveDataValue", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;)V", "", "throwable", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "handleReservationDetailStateLiveDataValueSetUpError", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "updateReservationDetails", "Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", "reservationDetail", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "createGuestOwner", "(Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;)Lcom/disney/wdpro/service/model/itinerary/Guest;", "isModelWrapperNotInitialized", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "buildSpecialRequestModelWrapper", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "buildSpecialRequestsString", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Ljava/lang/String;", "allergies", "otherAllergy", "isOtherInLastIndex", "formatAllergiesString", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Landroidx/lifecycle/m0;", "getReservationDetailStateLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getReservationDetailStateLiveData", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "getCheckInStateLiveData$dine_ui_release", "getCheckInStateLiveData", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "getDineCheckInStatusLiveData", "diningAsset", "completionDeepLink", "startFlow", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Ljava/lang/String;Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "itineraryId", "retrieveDiningReservation", "(Ljava/lang/String;Ljava/lang/String;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "Lcom/disney/wdpro/commons/monitor/m$d;", "event", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "restaurantFinderItem", "mealPeriod", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "buildReservationDetailModelWrapper$dine_ui_release", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lgp/x;Lgp/x;Lcom/disney/wdpro/facility/model/MealPeriod;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Lcom/disney/wdpro/payments/models/ProcessedCards;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "buildReservationDetailModelWrapper", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "addOns", "Lcom/disney/wdpro/commons/adapter/g;", "buildAddOnSummaryModels$dine_ui_release", "(Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;)Ljava/util/List;", "buildAddOnSummaryModels", "hasAddOns", "buildAddOnExpandableHeader$dine_ui_release", "(Z)Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "buildAddOnExpandableHeader", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "buildAddOnDetailsModel$dine_ui_release", "(Z)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "buildAddOnDetailsModel", "updatePartyCtaHidden", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "buildReservationParty$dine_ui_release", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Z)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "buildReservationParty", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "buildPriceRange$dine_ui_release", "(Lcom/disney/wdpro/facility/model/MealPeriod;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "buildPriceRange", "buildCuisineType$dine_ui_release", "(Lgp/x;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "buildCuisineType", "experience", "buildExperienceType$dine_ui_release", "(Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/FacetDescriptionRecyclerModel;", "buildExperienceType", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "buildFacilityDescription$dine_ui_release", "(Lgp/x;)Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "buildFacilityDescription", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "buildGuestMessage$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "buildGuestMessage", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "onModifyReservation", "onUpdatePartyClick", "item", "onExpandableHeaderClicked", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", CBDineDetailConstants.NUMBER, "onCakeBannerCallToOrderClick", "(Ljava/lang/String;)V", "url", "onCakeBannerLearnMoreClick", "onCakeBannerVisible", "onConfirmCancellation", "retryCancellation", "exitFlow", "isBackPressHandled", "hideLoader", "onDenyCancellation", "getCheckInStatus$dine_ui_release", "getCheckInStatus", "refreshCheckInStatus", "onCheckInClick", "permissionGranted", "processLocationPermission", "(Z)V", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "model", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatus", "onUpdateCheckInStatus", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)V", "onHideCheckInStatus", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInUnavailable;", "state", "onCheckInUnavailable", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInUnavailable;)V", "onCheckInRetryExceed", "title", "subTitle", "headerTitle", "toLocationPermissionPrompt", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toReservationCheckIn", "buildAllergiesString$dine_ui_release", "buildAllergiesString", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/SpecialRequestResourceWrapper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dine/util/FacilityFacetHelper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/dine/service/manager/DineReservationOrchestrationManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "Landroidx/lifecycle/r0;", "diningItemLiveData", "Landroidx/lifecycle/r0;", "getDiningItemLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", ReservationDetailViewModel.STATE_LIVE_DATA, "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "getReservationDetailModelWrapper$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "setReservationDetailModelWrapper$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "Lgp/x;", "getFinderItem$dine_ui_release", "()Lgp/x;", "setFinderItem$dine_ui_release", "(Lgp/x;)V", "loaderMargin", "I", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "Lcom/disney/wdpro/dine/util/GuestOwnerComparator;", "guestOwnerComparator", "Lcom/disney/wdpro/dine/util/GuestOwnerComparator;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "Landroid/location/Location;", "currentLocation", "Landroid/location/Location;", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "Ljava/lang/String;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "dineCheckInStatusLiveData", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/dine/service/manager/FinderItemMealPeriodResponse;", "mealPeriodsLiveData", "Landroidx/lifecycle/m0;", "fetchReservationDetailsRequestLiveData", "getFetchReservationDetailsRequestLiveData$dine_ui_release", "kotlin.jvm.PlatformType", "fetchReservationDetailsLiveData", "requestCancelReservationLiveData", "getRequestCancelReservationLiveData$dine_ui_release", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$FetchReservationDetailsCancelEvent;", "cancelReservationLiveData", "retrieveReservationItemRequestLiveData", "retrieveReservationItemLiveData", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailViewModel.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1370:1\n1#2:1371\n1586#3:1372\n1661#3,3:1373\n777#3:1376\n873#3,2:1377\n777#3:1379\n873#3,2:1380\n1068#3:1382\n1915#3:1383\n1068#3:1384\n1915#3,2:1385\n1916#3:1387\n1586#3:1388\n1661#3,3:1389\n777#3:1392\n873#3,2:1393\n1068#3:1395\n296#3,2:1396\n1596#3:1398\n1629#3,4:1399\n1596#3:1403\n1629#3,4:1404\n*S KotlinDebug\n*F\n+ 1 ReservationDetailViewModel.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel\n*L\n599#1:1372\n599#1:1373,3\n614#1:1376\n614#1:1377,2\n687#1:1379\n687#1:1380,2\n687#1:1382\n687#1:1383\n707#1:1384\n707#1:1385,2\n687#1:1387\n765#1:1388\n765#1:1389,3\n1278#1:1392\n1278#1:1393,2\n1278#1:1395\n1279#1:1396,2\n1283#1:1398\n1283#1:1399,4\n1308#1:1403\n1308#1:1404,4\n*E\n"})
public final class ReservationDetailViewModel extends r1 implements CTASection.c, ReservationPartyDA.ActionsListener, ExpandableHeaderDA.ActionsListener, CakeBannerDA.ActionsListener, CakeBannerDA.AnalyticsListener, CancelConfirmationDA.ActionsListener, ReservationDetailCheckInSectionDelegateAdapter.ActionsListener, d0 {
    public static final int ADD_ONS_EXPANDABLE_HEADER_ID = 1;

    @NotNull
    private static final String ALLERGY_KEYWORD = "[allergy]";

    @NotNull
    private static final String CLASS_NAME = "ReservationDetailViewModel";
    public static final int DETAILS_EXPANDABLE_HEADER_ID = 0;

    @NotNull
    private static final String DLR = "Disneyland";

    @NotNull
    private static final String GUEST_NAME_KEYWORD = "[guestName]";

    @NotNull
    private static final String INDEX_KEYWORD = "[index]";
    private static final long LOCATION_UPDATE_INTERVAL = 5000;

    @NotNull
    private static final String MEAL_PERIOD_KEYWORD = "[mealPeriod]";

    @NotNull
    private static final String STATE_LIVE_DATA = "reservationDetailStateLiveData";

    @NotNull
    private static final String TOTAL_KEYWORD = "[total]";

    @NotNull
    private static final String WDW = "Walt Disney World";

    @NotNull
    private final AddOnSummaryResourceWrapper addOnSummaryResourceWrapper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final AvatarUtil avatarUtil;

    @NotNull
    private final m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> cancelReservationLiveData;

    @NotNull
    private final CBCommerceDineDetailManager cbCommerceDineDetailManager;

    @NotNull
    private final DineCheckInConfiguration checkInConfiguration;

    @Nullable
    private CheckInSession checkInSession;

    @Nullable
    private CheckInStatusResponse checkInStatus;

    @Nullable
    private String completionDeepLink;

    @NotNull
    private final ConfirmResourceWrapper confirmResourceWrapper;

    @NotNull
    private final Context context;

    @Nullable
    private Location currentLocation;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final r0<DineCheckInState> dineCheckInStatusLiveData;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final DineItineraryCacheManager dineItineraryCacheManager;

    @Nullable
    private DineOrderConfirmation dineOrderConfirmation;

    @NotNull
    private final DineReservationCheckInInteractor dineReservationCheckInInteractor;

    @NotNull
    private final DineReservationOrchestrationManager dineReservationOrchestrationManager;

    @NotNull
    private final r0<DiningItem> diningItemLiveData;

    @Nullable
    private DiningItemsOrder diningItemsOrder;

    @NotNull
    private final StickyEventBus eventBus;

    @NotNull
    private final FacilityFacetHelper facilityFacetHelper;

    @NotNull
    private final m0<t<DiningReservationDetails>> fetchReservationDetailsLiveData;

    @NotNull
    private final r0<String> fetchReservationDetailsRequestLiveData;

    @Nullable
    private x finderItem;

    @NotNull
    private final GuestOwnerComparator guestOwnerComparator;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;
    private final int loaderMargin;

    @NotNull
    private final LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final m0<t<FinderItemMealPeriodResponse>> mealPeriodsLiveData;

    @NotNull
    private final ReservationDetailActivityNavigator navigator;

    @Nullable
    private ProcessedCards processedCards;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<DiningItem> requestCancelReservationLiveData;

    @NotNull
    private final ReservationDetailManager reservationDetailManager;
    public ReservationDetailModelWrapper reservationDetailModelWrapper;

    @NotNull
    private final ReservationDetailResourceWrapper reservationDetailResourceWrapper;

    @NotNull
    private final SingleLiveEventMediator<ReservationDetailState> reservationDetailStateLiveData;

    @NotNull
    private final m0<t<DiningItem>> retrieveReservationItemLiveData;

    @NotNull
    private final r0<String> retrieveReservationItemRequestLiveData;

    @NotNull
    private final SpecialRequestResourceWrapper specialRequestResourceWrapper;

    @NotNull
    private final p syncFacilityManager;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Inject
    public ReservationDetailViewModel(@NotNull com.disney.wdpro.commons.x xVar, @NotNull ReservationDetailActivityNavigator reservationDetailActivityNavigator, @NotNull ReservationDetailManager reservationDetailManager, @NotNull ReservationDetailResourceWrapper reservationDetailResourceWrapper, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull ConfirmResourceWrapper confirmResourceWrapper, @NotNull SpecialRequestResourceWrapper specialRequestResourceWrapper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull DineConfiguration dineConfiguration, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull FacilityFacetHelper facilityFacetHelper, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull DineItineraryCacheManager dineItineraryCacheManager, @NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull AvatarUtil avatarUtil, @NotNull DineCrashHelper dineCrashHelper, @NotNull DineReservationOrchestrationManager dineReservationOrchestrationManager, @NotNull AuthenticationManager authenticationManager, @NotNull l lVar, @NotNull DineReservationCheckInInteractor dineReservationCheckInInteractor, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull StickyEventBus stickyEventBus, @NotNull ProfileManager profileManager, @NotNull Context context, @NotNull CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(reservationDetailActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(reservationDetailManager, "reservationDetailManager");
        Intrinsics.checkNotNullParameter(reservationDetailResourceWrapper, "reservationDetailResourceWrapper");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapper");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(confirmResourceWrapper, "confirmResourceWrapper");
        Intrinsics.checkNotNullParameter(specialRequestResourceWrapper, "specialRequestResourceWrapper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "checkInConfiguration");
        Intrinsics.checkNotNullParameter(facilityFacetHelper, "facilityFacetHelper");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineItineraryCacheManager, "dineItineraryCacheManager");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(avatarUtil, "avatarUtil");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(dineReservationOrchestrationManager, "dineReservationOrchestrationManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(dineReservationCheckInInteractor, "dineReservationCheckInInteractor");
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "eventBus");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cBCommerceDineDetailManager, "cbCommerceDineDetailManager");
        this.time = xVar;
        this.navigator = reservationDetailActivityNavigator;
        this.reservationDetailManager = reservationDetailManager;
        this.reservationDetailResourceWrapper = reservationDetailResourceWrapper;
        this.addOnSummaryResourceWrapper = addOnSummaryResourceWrapper;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.confirmResourceWrapper = confirmResourceWrapper;
        this.specialRequestResourceWrapper = specialRequestResourceWrapper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.dineConfiguration = dineConfiguration;
        this.checkInConfiguration = dineCheckInConfiguration;
        this.facilityFacetHelper = facilityFacetHelper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.dineItineraryCacheManager = dineItineraryCacheManager;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.avatarUtil = avatarUtil;
        this.dineCrashHelper = dineCrashHelper;
        this.dineReservationOrchestrationManager = dineReservationOrchestrationManager;
        this.authenticationManager = authenticationManager;
        this.locationMonitor = lVar;
        this.dineReservationCheckInInteractor = dineReservationCheckInInteractor;
        this.syncFacilityManager = pVar;
        this.eventBus = stickyEventBus;
        this.profileManager = profileManager;
        this.context = context;
        this.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
        r0<DiningItem> r0Var = new r0<>();
        this.diningItemLiveData = r0Var;
        SingleLiveEventMediator<ReservationDetailState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.reservationDetailStateLiveData = singleLiveEventMediator;
        int loaderMargin = reservationDetailResourceWrapper.getLoaderMargin();
        this.loaderMargin = loaderMargin;
        this.loaderRecyclerModel = new LoaderViewBinder.LoaderRecyclerModel(loaderMargin);
        this.guestOwnerComparator = new GuestOwnerComparator();
        this.currentLocation = LocationMonitorExtKt.getLastLocation(lVar, dineCheckInConfiguration, true);
        this.dineCheckInStatusLiveData = new r0<>();
        m0<t<FinderItemMealPeriodResponse>> m0VarC = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.d
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel.mealPeriodsLiveData$lambda$0(this.a, (DiningItem) obj);
            }
        });
        this.mealPeriodsLiveData = m0VarC;
        r0<String> r0Var2 = new r0<>();
        this.fetchReservationDetailsRequestLiveData = r0Var2;
        m0<t<DiningReservationDetails>> m0VarC2 = com.disney.wdpro.commons.livedata.k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.e
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel.fetchReservationDetailsLiveData$lambda$0(this.a, (String) obj);
            }
        });
        this.fetchReservationDetailsLiveData = m0VarC2;
        r0<DiningItem> r0Var3 = new r0<>();
        this.requestCancelReservationLiveData = r0Var3;
        m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> m0VarC3 = com.disney.wdpro.commons.livedata.k.c(r0Var3, new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.f
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel.cancelReservationLiveData$lambda$0(this.a, (DiningItem) obj);
            }
        });
        this.cancelReservationLiveData = m0VarC3;
        r0<String> r0Var4 = new r0<>();
        this.retrieveReservationItemRequestLiveData = r0Var4;
        m0<t<DiningItem>> m0VarC4 = com.disney.wdpro.commons.livedata.k.c(r0Var4, new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.g
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel.retrieveReservationItemLiveData$lambda$0(this.a, (String) obj);
            }
        });
        this.retrieveReservationItemLiveData = m0VarC4;
        singleLiveEventMediator.addSource(m0VarC, new ReservationDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.h
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel._init_$lambda$0(this.a, (t) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC2, new ReservationDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.i
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel._init_$lambda$1(this.a, (t) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC3, new ReservationDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.j
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel._init_$lambda$2(this.a, (t) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC4, new ReservationDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.k
            public final Object invoke(Object obj) {
                return ReservationDetailViewModel._init_$lambda$3(this.a, (t) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[Catch: Exception -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:13:0x002a, B:16:0x0031, B:25:0x004f), top: B:55:0x002a }] */
    public static final Unit _init_$lambda$0(ReservationDetailViewModel reservationDetailViewModel, t tVar) {
        ReservationDetailViewModel reservationDetailViewModel2;
        String facilityName;
        Exception exc;
        x xVar;
        DiningItem diningItem = (DiningItem) reservationDetailViewModel.diningItemLiveData.getValue();
        if (tVar == null || !tVar.isSuccess() || diningItem == null) {
            reservationDetailViewModel2 = reservationDetailViewModel;
            Objects.toString(tVar != null ? tVar.getThrowable() : null);
            reservationDetailViewModel2.setReservationDetailStateLiveDataValue(ReservationDetailState.LoadFailure.INSTANCE);
        } else {
            FinderItemMealPeriodResponse finderItemMealPeriodResponse = (FinderItemMealPeriodResponse) tVar.getPayload();
            x finderItem = finderItemMealPeriodResponse != null ? finderItemMealPeriodResponse.getFinderItem() : null;
            try {
                String dineEvent = diningItem.getDineEvent();
                if (dineEvent != null) {
                    try {
                        if (StringsKt.isBlank(dineEvent)) {
                            xVar = finderItem;
                        } else {
                            x xVar2 = (v) reservationDetailViewModel.syncFacilityManager.j(diningItem.getDineEvent()).get();
                            if (xVar2 == null) {
                                xVar2 = null;
                            }
                            xVar = xVar2;
                        }
                        reservationDetailViewModel.finderItem = xVar;
                        reservationDetailViewModel2 = reservationDetailViewModel;
                        try {
                            reservationDetailViewModel2.setReservationDetailModelWrapper$dine_ui_release(reservationDetailViewModel2.buildReservationDetailModelWrapper$dine_ui_release(diningItem, xVar, finderItem, finderItemMealPeriodResponse != null ? finderItemMealPeriodResponse.getMealPeriod() : null, reservationDetailViewModel.diningItemsOrder, reservationDetailViewModel.dineOrderConfirmation, reservationDetailViewModel.processedCards));
                            reservationDetailViewModel2.setReservationDetailStateLiveDataValue(new ReservationDetailState.Initialized(reservationDetailViewModel2.finderItem, reservationDetailViewModel2.getReservationDetailModelWrapper$dine_ui_release()));
                            reservationDetailViewModel2.getCheckInStatus$dine_ui_release();
                        } catch (Exception e) {
                            e = e;
                            exc = e;
                            exc.getLocalizedMessage();
                            reservationDetailViewModel2.setReservationDetailStateLiveDataValue(ReservationDetailState.LoadFailure.INSTANCE);
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        reservationDetailViewModel2 = reservationDetailViewModel;
                        exc.getLocalizedMessage();
                        reservationDetailViewModel2.setReservationDetailStateLiveDataValue(ReservationDetailState.LoadFailure.INSTANCE);
                    }
                } else {
                    xVar = finderItem;
                    reservationDetailViewModel.finderItem = xVar;
                    reservationDetailViewModel2 = reservationDetailViewModel;
                    reservationDetailViewModel2.setReservationDetailModelWrapper$dine_ui_release(reservationDetailViewModel2.buildReservationDetailModelWrapper$dine_ui_release(diningItem, xVar, finderItem, finderItemMealPeriodResponse != null ? finderItemMealPeriodResponse.getMealPeriod() : null, reservationDetailViewModel.diningItemsOrder, reservationDetailViewModel.dineOrderConfirmation, reservationDetailViewModel.processedCards));
                    reservationDetailViewModel2.setReservationDetailStateLiveDataValue(new ReservationDetailState.Initialized(reservationDetailViewModel2.finderItem, reservationDetailViewModel2.getReservationDetailModelWrapper$dine_ui_release()));
                    reservationDetailViewModel2.getCheckInStatus$dine_ui_release();
                }
            } catch (Exception e3) {
                e = e3;
                reservationDetailViewModel2 = reservationDetailViewModel;
            }
        }
        if (diningItem != null && (!reservationDetailViewModel2.appVersionUtils.b(RemoteConfigurationKt.getAsString(reservationDetailViewModel2.remoteConfiguration, "minAppVersionForDineCheckIn"), false) || !reservationDetailViewModel2.time.L(diningItem.getStartDateTime().getTime()))) {
            DineAnalyticsHelper dineAnalyticsHelper = reservationDetailViewModel2.dineAnalyticsHelper;
            x xVar3 = reservationDetailViewModel2.finderItem;
            if (xVar3 == null || (facilityName = xVar3.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackStateDiningReservation(facilityName, diningItem, reservationDetailViewModel2.isReservationOwner());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(ReservationDetailViewModel reservationDetailViewModel, t tVar) {
        String facilityName;
        String lastName;
        String lastName2;
        reservationDetailViewModel.hideLoader();
        if (tVar == null || !tVar.isSuccess()) {
            reservationDetailViewModel.setReservationDetailStateLiveDataValue(ReservationDetailState.LoadReservationDetailsFailure.INSTANCE);
        } else {
            try {
                DiningItem diningItemCopyWithNewLastName = (DiningItem) reservationDetailViewModel.diningItemLiveData.getValue();
                if (diningItemCopyWithNewLastName != null) {
                    DiningReservationDetails diningReservationDetails = (DiningReservationDetails) tVar.getPayload();
                    if (diningReservationDetails.isModificationAvailable()) {
                        reservationDetailViewModel.dineAnalyticsHelper.startTrackingModifyScreenLoadingTime();
                        reservationDetailViewModel.dineAnalyticsHelper.startTrackingReservationDetailsCancelLoadingTime();
                        Guest ownerFromGuests = diningItemCopyWithNewLastName.getOwnerFromGuests();
                        if (ownerFromGuests == null && reservationDetailViewModel.isReservationOwner()) {
                            ownerFromGuests = reservationDetailViewModel.createGuestOwner(diningReservationDetails);
                        }
                        if (ownerFromGuests != null && (lastName = ownerFromGuests.getLastName()) != null && StringsKt.contains$default(lastName, '.', false, 2, (Object) null) && ownerFromGuests != null && (lastName2 = ownerFromGuests.getLastName()) != null && lastName2.length() == 2) {
                            String contactName = diningReservationDetails.getContactName();
                            Intrinsics.checkNotNullExpressionValue(contactName, "getContactName(...)");
                            diningItemCopyWithNewLastName = DiningItemExtKt.copyWithNewLastName(diningItemCopyWithNewLastName, contactName, ownerFromGuests);
                        }
                        DiningItem diningItem = diningItemCopyWithNewLastName;
                        x xVar = reservationDetailViewModel.finderItem;
                        Intrinsics.checkNotNull(xVar);
                        Intrinsics.checkNotNull(diningReservationDetails);
                        ModifySession modifySession = new ModifySession(xVar, diningItem, diningReservationDetails, null, diningItem.getDiningAsset(), reservationDetailViewModel.completionDeepLink);
                        if (reservationDetailViewModel.appVersionUtils.b(RemoteConfigurationKt.getAsString(reservationDetailViewModel.remoteConfiguration, "minAppVersionForDineModsHybrid"), false)) {
                            reservationDetailViewModel.itineraryCacheApiClient.invalidateCache();
                            reservationDetailViewModel.navigator.toModifyHybridFlow(modifySession);
                        } else {
                            reservationDetailViewModel.navigator.toModifyFlow(modifySession);
                        }
                    } else {
                        DineAnalyticsHelper dineAnalyticsHelper = reservationDetailViewModel.dineAnalyticsHelper;
                        x xVar2 = reservationDetailViewModel.finderItem;
                        if (xVar2 == null || (facilityName = xVar2.getName()) == null) {
                            facilityName = diningItemCopyWithNewLastName.getFacilityName();
                        }
                        Intrinsics.checkNotNull(facilityName);
                        dineAnalyticsHelper.trackStateUnableToCancel(facilityName, diningItemCopyWithNewLastName);
                        reservationDetailViewModel.dineCrashHelper.recordModifyReservationDetailsErrorEvent((Throwable) null, "Reservation service returned modificationAvailable as false.", diningItemCopyWithNewLastName, STATE_LIVE_DATA, CLASS_NAME);
                        reservationDetailViewModel.navigator.toCallForAssistance(0, reservationDetailViewModel.toCallForAssistanceDineReservation(diningItemCopyWithNewLastName), false);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (IllegalStateException e) {
                String localizedMessage = e.getLocalizedMessage();
                reservationDetailViewModel.handleReservationDetailStateLiveDataValueSetUpError(e, localizedMessage != null ? localizedMessage : "");
                Unit unit2 = Unit.INSTANCE;
            } catch (NullPointerException e2) {
                String localizedMessage2 = e2.getLocalizedMessage();
                reservationDetailViewModel.handleReservationDetailStateLiveDataValueSetUpError(e2, localizedMessage2 != null ? localizedMessage2 : "");
                Unit unit3 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit _init_$lambda$2(ReservationDetailViewModel reservationDetailViewModel, t tVar) {
        DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEvent;
        String facilityName;
        reservationDetailViewModel.hideLoader();
        str = null;
        String str = null;
        if (tVar == null || !tVar.isSuccess() || (fetchReservationDetailsCancelEvent = (DineBookingManager.FetchReservationDetailsCancelEvent) tVar.getPayload()) == null || !fetchReservationDetailsCancelEvent.isSuccess() || ((DineBookingManager.FetchReservationDetailsCancelEvent) tVar.getPayload()).getReservationDetails() == null) {
            DiningItem diningItem = (DiningItem) reservationDetailViewModel.diningItemLiveData.getValue();
            if (diningItem != null) {
                reservationDetailViewModel.dineCrashHelper.recordDineCancelReservationErrorEvent(tVar != null ? tVar.getThrowable() : null, (String) null, diningItem, STATE_LIVE_DATA, CLASS_NAME);
            }
            reservationDetailViewModel.setReservationDetailStateLiveDataValue(ReservationDetailState.CancelFailure.INSTANCE);
        } else if (((DineBookingManager.FetchReservationDetailsCancelEvent) tVar.getPayload()).isCancelable()) {
            reservationDetailViewModel.dineAnalyticsHelper.trackReservationDetailCancelActionLoadingTime();
            DiningItem diningItem2 = (DiningItem) reservationDetailViewModel.diningItemLiveData.getValue();
            if (diningItem2 != null) {
                reservationDetailViewModel.dineItineraryCacheManager.softDeleteItineraryItem(diningItem2.getId());
                reservationDetailViewModel.itineraryCacheApiClient.invalidateCache();
            }
            String str2 = reservationDetailViewModel.completionDeepLink;
            if (str2 != null) {
                if (!StringsKt.isBlank(str2) && StringExtensionsKt.isDeepLinkValid(str2)) {
                    str = str2;
                }
                if (str != null) {
                    reservationDetailViewModel.navigator.toCompletionDeepLink(str);
                }
            }
            reservationDetailViewModel.navigator.exitFlow();
        } else {
            DiningItem diningItem3 = (DiningItem) reservationDetailViewModel.diningItemLiveData.getValue();
            if (diningItem3 != null) {
                reservationDetailViewModel.dineCrashHelper.recordDineCancelReservationErrorEvent((Throwable) null, "Reservation service returned cancellationAvailable as false.", diningItem3, STATE_LIVE_DATA, CLASS_NAME);
                DineAnalyticsHelper dineAnalyticsHelper = reservationDetailViewModel.dineAnalyticsHelper;
                x xVar = reservationDetailViewModel.finderItem;
                if (xVar == null || (facilityName = xVar.getName()) == null) {
                    facilityName = diningItem3.getFacilityName();
                }
                Intrinsics.checkNotNull(facilityName);
                dineAnalyticsHelper.trackStateCancelError(facilityName, diningItem3);
                ReservationDetailActivityNavigator.toCallForAssistance$default(reservationDetailViewModel.navigator, 1, reservationDetailViewModel.toCallForAssistanceDineReservation(diningItem3), false, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(ReservationDetailViewModel reservationDetailViewModel, t tVar) {
        if (tVar == null || !tVar.isSuccess()) {
            reservationDetailViewModel.dineCrashHelper.recordFetchReservationErrorEvent(tVar != null ? tVar.getThrowable() : null, STATE_LIVE_DATA, CLASS_NAME);
            reservationDetailViewModel.reservationDetailStateLiveData.setValue(ReservationDetailState.LoadFailure.INSTANCE);
            if (tVar != null) {
                tVar.getThrowable();
            }
        } else {
            DiningItem diningItem = (DiningItem) tVar.getPayload();
            if (diningItem != null) {
                startFlow$default(reservationDetailViewModel, diningItem, diningItem.getDiningAsset(), null, null, reservationDetailViewModel.completionDeepLink, null, 32, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final List<ReceiptEntryModel> buildAdditionalReceiptEntryModel(DiningItemsOrder diningItemsOrder) {
        if (diningItemsOrder == null) {
            return null;
        }
        return CollectionsKt.arrayListOf(new ReceiptEntryModel[]{new ReceiptEntryModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.SUBTOTAL), APCommerceConstants.DOLLAR_SIGN + diningItemsOrder.getPricing().getTotalPrice().getSubtotal(), null, 0, 12, null), new ReceiptEntryModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TAX), APCommerceConstants.DOLLAR_SIGN + diningItemsOrder.getPricing().getTotalPrice().getTax(), Integer.valueOf(R.dimen.margin_xsmall), 0, 8, null), new ReceiptEntryModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.GRATUITY), APCommerceConstants.DOLLAR_SIGN + diningItemsOrder.getPricing().getTotalPrice().getGratuity(), Integer.valueOf(R.dimen.margin_xsmall), 0, 8, null)});
    }

    private final CakeBannerRecyclerModel buildCakeBanner() {
        if (!Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableDineCakeBanner"), Boolean.TRUE)) {
            return null;
        }
        return new CakeBannerRecyclerModel(this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.IMAGE_ACCESSIBILITY), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.LEARN_MORE_ACCESSIBILITY), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.LEARN_MORE_URL), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.LEARN_MORE_LABEL), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.SUBTITLE), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.CALL_TO_ORDER_LABEL), this.cbCommerceDineDetailManager.getCakeBannerString(CBDineDetailConstants.CALL_TO_ORDER_NUMBER));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    private final CreditCardRecyclerModel buildCreditCardModel(DineOrderConfirmation dineOrderConfirmation, ProcessedCards processedCards) {
        List payments;
        DineOrderConfirmation.Payment payment;
        String cardSubType;
        Map approved;
        Sequence sequenceAsSequence;
        Map.Entry entry;
        BaseCardDetails baseCardDetails;
        IssuerNameEnum issuer;
        if (dineOrderConfirmation == null || (payments = dineOrderConfirmation.getPayments()) == null || (payment = (DineOrderConfirmation.Payment) CollectionsKt.firstOrNull(payments)) == null) {
            return null;
        }
        DineOrderConfirmation.PaymentCard paymentCard = payment.getPaymentCard();
        if (processedCards == null || (approved = processedCards.getApproved()) == null || (sequenceAsSequence = MapsKt.asSequence(approved)) == null || (entry = (Map.Entry) SequencesKt.firstOrNull(sequenceAsSequence)) == null || (baseCardDetails = (BaseCardDetails) entry.getValue()) == null || (issuer = baseCardDetails.getIssuer()) == null) {
            cardSubType = paymentCard.getCardSubType();
        } else {
            cardSubType = IssuerNameEnum.VIS != issuer ? issuer.name() : paymentCard.getCardSubType();
            if (cardSubType == null) {
                cardSubType = paymentCard.getCardSubType();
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
        Intrinsics.checkNotNull(cardSubType);
        String cardNameFromIssuerName = CreditCardExtensionsKt.getCardNameFromIssuerName(cardSubType);
        if (cardNameFromIssuerName == null) {
            String overriddenNameFromShortNameFromService = fromShortName != null ? CreditCardExtensionsKt.getOverriddenNameFromShortNameFromService(fromShortName) : null;
            cardNameFromIssuerName = overriddenNameFromShortNameFromService == null ? "" : overriddenNameFromShortNameFromService;
        }
        String cardNumber = paymentCard.getCardNumber();
        Intrinsics.checkNotNullExpressionValue(cardNumber, "getCardNumber(...)");
        String amount = payment.getAmount();
        Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
        return new CreditCardRecyclerModel(cardNameFromIssuerName, cardNumber, amount);
    }

    private final ExpandableHeaderRecyclerModel buildExpandableHeader() {
        return new ExpandableHeaderRecyclerModel(0, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.DINING_RESERVATION_DETAILS), false, false, 12, null);
    }

    private final FacilityDetailsRecyclerModel buildFacilityDetails(DiningItem diningItem, x finderItem) {
        String location;
        String land;
        String facilityAvatarUrl;
        String str;
        String str2;
        String finderIcon;
        String facilityName = diningItem.getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        if ((finderItem == null || (location = FinderItemUtils.getAncestorParkOrEmpty(finderItem)) == null) && (location = diningItem.getLocation()) == null) {
            location = "";
        }
        if ((finderItem == null || (land = FinderItemUtils.getAncestorLandOrEmpty(finderItem)) == null) && (land = diningItem.getLand()) == null) {
            land = "";
        }
        if ((finderItem == null || (facilityAvatarUrl = finderItem.getSmallImageUrl()) == null) && (facilityAvatarUrl = diningItem.getFacilityAvatarUrl()) == null) {
            facilityAvatarUrl = "";
        }
        if (finderItem == null || (finderIcon = finderItem.getFinderIcon(this.context)) == null) {
            String str3 = facilityAvatarUrl;
            str = "";
            str2 = str3;
        } else {
            str2 = facilityAvatarUrl;
            str = finderIcon;
        }
        return new FacilityDetailsRecyclerModel(facilityName, location, land, str2, str);
    }

    private final ViewMenuModel buildMenuViewModel() {
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem == null) {
            return null;
        }
        String facilityId = diningItem.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        String facilityName = diningItem.getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        return new ViewMenuModel(facilityId, facilityName);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00a4  */
    private final List<ReceiptEntryModel> buildPartyBreakdownReceiptEntryModel(DiningItemsOrder diningItemsOrder) {
        String str;
        if (diningItemsOrder == null) {
            return null;
        }
        List lineItems = diningItemsOrder.getPricing().getLineItems();
        Intrinsics.checkNotNullExpressionValue(lineItems, "getLineItems(...)");
        List<DiningItemsOrder.DiningItemsOrderPricing.LineItem> list = lineItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DiningItemsOrder.DiningItemsOrderPricing.LineItem lineItem : list) {
            String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADULT_AGE_10_PLUS);
            String dineDetailString2 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CHILD_AGE_3_TO_9);
            String dineDetailString3 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.INFANT_AGE_2_TO_0);
            int quantity = lineItem.getQuantity();
            ConfirmResourceWrapper confirmResourceWrapper = this.confirmResourceWrapper;
            String type = lineItem.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String str2 = quantity + " x " + confirmResourceWrapper.getPersonTypeLabel(type, lineItem.getQuantity(), dineDetailString, dineDetailString2, dineDetailString3) + " ($" + lineItem.getUnitPrice().getTotal() + ")";
            Pricing extendedPrice = lineItem.getExtendedPrice();
            if (extendedPrice != null) {
                str = APCommerceConstants.DOLLAR_SIGN + extendedPrice.getTotal();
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

    private final PaymentDetailModelWrapper buildPaymentDetailModelWrapper(DiningItem diningItem, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, ProcessedCards processedCards) {
        return new PaymentDetailModelWrapper(new HeaderWithDescriptionModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.RESERVATION_ADVANCE_PAYMENT), "", this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.RESERVATION_ADVANCE_PAYMENT)), buildPartyBreakdownReceiptEntryModel(diningItemsOrder), buildAdditionalReceiptEntryModel(diningItemsOrder), buildCreditCardModel(dineOrderConfirmation, processedCards), buildTotalPaymentModel(diningItem, diningItemsOrder), null, 32, null);
    }

    private final ReservationActionsRecyclerModel buildReservationActionsRecyclerModel(boolean isReservationOwner, boolean isDineModsEnable, DiningItem diningItem, boolean isCheckInOnProgress, boolean isCancelCtaHidden, boolean isModifyCtaHidden) {
        boolean zIsTableServiceRestaurant = DiningItemExtKt.isTableServiceRestaurant(diningItem);
        ReservationDetailManager reservationDetailManager = this.reservationDetailManager;
        String dineEvent = diningItem.getDineEvent();
        String facilityId = (dineEvent == null || StringsKt.isBlank(dineEvent)) ? diningItem.getFacilityId() : diningItem.getDineEvent();
        Intrinsics.checkNotNull(facilityId);
        return new ReservationActionsRecyclerModel(isReservationOwner, isDineModsEnable, zIsTableServiceRestaurant, reservationDetailManager.isFacilityPrepaid(facilityId), false, isCheckInOnProgress, isCancelCtaHidden, isModifyCtaHidden, this.dineOrderConfirmation != null, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.MODIFY), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.FIND_ON_MAP), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CANCEL), 16, null);
    }

    static /* synthetic */ ReservationActionsRecyclerModel buildReservationActionsRecyclerModel$default(ReservationDetailViewModel reservationDetailViewModel, boolean z, boolean z2, DiningItem diningItem, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        if ((i & 32) != 0) {
            z5 = false;
        }
        return reservationDetailViewModel.buildReservationActionsRecyclerModel(z, z2, diningItem, z3, z4, z5);
    }

    private final ReservationDateRecyclerModel buildReservationDate(DiningItem diningItem) {
        Date startDateTime = diningItem.getStartDateTime();
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TODAY);
        String dineDetailString2 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TOMORROW);
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
        Intrinsics.checkNotNull(startDateTime);
        String dateDayFormattedName = dineDateTimeResourceWrapper.getDateDayFormattedName(startDateTime, dineDetailString, dineDetailString2);
        return new ReservationDateRecyclerModel(dateDayFormattedName, TimeExtensionsUtil.formatShortMonthDate(this.time, startDateTime), this.reservationDetailResourceWrapper.getDineDayNameWithSeparator(dateDayFormattedName) + TimeExtensionsUtil.formatShortMonthDate(this.time, startDateTime));
    }

    public static /* synthetic */ ReservationDetailModelWrapper buildReservationDetailModelWrapper$dine_ui_release$default(ReservationDetailViewModel reservationDetailViewModel, DiningItem diningItem, x xVar, x xVar2, MealPeriod mealPeriod, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, ProcessedCards processedCards, int i, Object obj) {
        if ((i & 16) != 0) {
            diningItemsOrder = null;
        }
        if ((i & 32) != 0) {
            dineOrderConfirmation = null;
        }
        if ((i & 64) != 0) {
            processedCards = null;
        }
        return reservationDetailViewModel.buildReservationDetailModelWrapper$dine_ui_release(diningItem, xVar, xVar2, mealPeriod, diningItemsOrder, dineOrderConfirmation, processedCards);
    }

    private final ReservationFacilityMoreActionsRecyclerModel buildReservationFacilityMoreActionsRecyclerModel(DiningItem diningItem) {
        if (DiningItemExtKt.isTableServiceRestaurant(diningItem)) {
            return new ReservationFacilityMoreActionsRecyclerModel(diningItem.isPreOrderEligible(), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.VIEW_MENU), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PLACE_OR_MODIFY_ORDER));
        }
        return null;
    }

    private final ReservationInfoRecyclerModel buildReservationInfo(DiningItem diningItem, int partySize) {
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        String formattedTimeBasedOnSystemSettings = dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(startDateTime);
        String mealPeriod = diningItem.getMealPeriod();
        String confirmationNumber = diningItem.getConfirmationNumber();
        String accessibilityConfirmationNumber = this.reservationDetailResourceWrapper.getAccessibilityConfirmationNumber(diningItem.getConfirmationNumber(), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CONFIRMATION_NUMBER_ACCESSIBILITY));
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CONFIRMATION_NUMBER);
        String dineDetailString2 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.RESERVATION_AT);
        String dineDetailString3 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.RESERVATION_FOR);
        String mealPeriod2 = diningItem.getMealPeriod();
        Intrinsics.checkNotNullExpressionValue(mealPeriod2, "getMealPeriod(...)");
        return new ReservationInfoRecyclerModel(formattedTimeBasedOnSystemSettings, mealPeriod, partySize, confirmationNumber, accessibilityConfirmationNumber, null, dineDetailString, dineDetailString2, StringsKt.replace$default(dineDetailString3, MEAL_PERIOD_KEYWORD, mealPeriod2, false, 4, (Object) null), partySize == 1 ? StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.GUEST_ONE_TOTAL), TOTAL_KEYWORD, String.valueOf(partySize), false, 4, (Object) null) : StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.GUEST_MULTIPLE_TOTAL), TOTAL_KEYWORD, String.valueOf(partySize), false, 4, (Object) null), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.EXPERIENCE_TYPE), 32, null);
    }

    private final List<PartyMemberRecyclerModel> buildReservationPartyMemberList(DiningItem diningItem) {
        List guests;
        List guests2 = diningItem.getGuests();
        if (guests2 == null || (guests = CollectionsKt.toMutableList(guests2)) == null) {
            guests = diningItem.getGuests();
            if (guests == null) {
                guests = new ArrayList();
            }
        } else {
            CollectionsKt.sortWith(guests, this.guestOwnerComparator);
        }
        List list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String imageAvatar = null;
            if (!it.hasNext()) {
                break;
            }
            Guest guest = (Guest) it.next();
            String formattedFullName = this.reservationDetailResourceWrapper.getFormattedFullName(guest.getFirstName(), guest.getLastName());
            Avatar avatarRetrieveAvatar = this.avatarUtil.retrieveAvatar(guest.getAvatarId());
            if (avatarRetrieveAvatar != null) {
                imageAvatar = avatarRetrieveAvatar.getImageAvatar();
            }
            arrayList.add(new PartyMemberRecyclerModel(formattedFullName, imageAvatar));
        }
        List<PartyMemberRecyclerModel> mutableList = CollectionsKt.toMutableList(arrayList);
        int numberOfGuests = diningItem.getPartyMix().getNumberOfGuests() - mutableList.size();
        int i = 1;
        if (1 <= numberOfGuests) {
            while (true) {
                mutableList.add(new PartyMemberRecyclerModel(StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.GUEST_INDEX), INDEX_KEYWORD, String.valueOf(i), false, 4, (Object) null), null, 2, null));
                if (i == numberOfGuests) {
                    break;
                }
                i++;
            }
        }
        return mutableList;
    }

    private final SpecialRequestModelWrapper buildSpecialRequestModelWrapper(DiningItem diningItem) {
        com.disney.wdpro.aligator.d dVar;
        HeaderWithDescriptionModel headerWithDescriptionModel = new HeaderWithDescriptionModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.SPECIAL_REQUESTS_TITLE), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.SPECIAL_REQUESTS_DESCRIPTION), null, 4, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SpecialRequestTypeRecyclerModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.DIETARY), null, null, null, buildAllergiesString$dine_ui_release(diningItem), null, null, null, null, null, Integer.valueOf(this.specialRequestResourceWrapper.getDietaryImageDrawableResource()), null, null, null, null, null, null, null, null, 523246, null));
        arrayList.add(new SpecialRequestTypeRecyclerModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.MOBILE_ACCESSIBILITY), null, null, null, buildSpecialRequestsString(diningItem), null, null, null, null, null, Integer.valueOf(this.specialRequestResourceWrapper.getAccessibilityImageDrawableResource()), null, null, null, null, null, null, null, null, 523246, null));
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.SPECIAL_REQUESTS_FOOTER);
        if (this.dineOrderConfirmation == null || (dVar = com.disney.wdpro.aligator.d.STACK) == null) {
            dVar = com.disney.wdpro.aligator.d.FOUNDATION;
        }
        return new SpecialRequestModelWrapper(headerWithDescriptionModel, arrayList, new SimpleTextRecyclerModel(dineDetailString, null, null, false, dVar, Integer.valueOf(R.dimen.zero_dimen), null, null, null, null, 974, null));
    }

    private final String buildSpecialRequestsString(DiningItem diningItem) {
        Unit unit;
        List specialRequests = diningItem.getSpecialRequests();
        ArrayList arrayList = null;
        String str = "";
        if (specialRequests != null) {
            List list = specialRequests;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String name = ((SpecialRequest) obj).getName();
                if (name != null) {
                    List specialRequests2 = diningItem.getSpecialRequests();
                    Integer numValueOf = specialRequests2 != null ? Integer.valueOf(specialRequests2.size()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (i != numValueOf.intValue() - 1) {
                        name = name + ", ";
                    }
                    str = ((Object) str) + name;
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                arrayList2.add(unit);
                i = i2;
            }
            arrayList = arrayList2;
        }
        return (arrayList == null || arrayList.isEmpty()) ? this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NONE) : str;
    }

    private final TotalPaymentModel buildTotalPaymentModel(DiningItem diningItem, DiningItemsOrder diningItemsOrder) {
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TOTAL_PAYMENT_DUE);
        String dineDetailString2 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PRICES_IN_USD);
        String dineDetailString3 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PRICES_IN_USD_ACCESSIBILITY);
        Prepaid prepaid = diningItem.getPrepaid();
        if (prepaid != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(prepaid.getTotal())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return new TotalPaymentModel(dineDetailString, dineDetailString2, dineDetailString3, APCommerceConstants.DOLLAR_SIGN + str, false, 16, null);
        }
        if (diningItemsOrder == null) {
            return null;
        }
        return new TotalPaymentModel(dineDetailString, dineDetailString2, dineDetailString3, APCommerceConstants.DOLLAR_SIGN + diningItemsOrder.getPricing().getTotalPrice().getTotal(), false, 16, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (com.disney.wdpro.dinecheckin.services.checkin.model.TimeExtensionsUtil.isLessThanADay(r0, r1) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void cancelReservation() {
        Link link;
        String facilityName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionCancelOption(facilityName, diningItem);
        }
        if (diningItem == null) {
            hideLoader();
            return;
        }
        Map linkModels = diningItem.getLinkModels();
        Date until = (linkModels == null || (link = (Link) linkModels.get(CBDineDetailConstants.CANCEL)) == null) ? null : link.getUntil();
        if (until == null || !this.time.i().getTime().after(until)) {
            if (until == null) {
                com.disney.wdpro.commons.x xVar2 = this.time;
                Date startDateTime = diningItem.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            }
            this.requestCancelReservationLiveData.setValue(diningItem);
            return;
        }
        hideLoader();
        this.dineCrashHelper.recordDineCancelReservationErrorEvent((Throwable) null, "Please call to cancel. It’s too close to the time of your reservation to cancel online or in the app.", diningItem, STATE_LIVE_DATA, CLASS_NAME);
        ReservationDetailActivityNavigator.toCallForAssistance$default(this.navigator, 1, toCallForAssistanceDineReservation(diningItem), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 cancelReservationLiveData$lambda$0(ReservationDetailViewModel reservationDetailViewModel, DiningItem diningItem) {
        return new com.disney.wdpro.commons.livedata.a(reservationDetailViewModel.reservationDetailManager.cancelReservation(diningItem));
    }

    private final Guest createGuestOwner(DiningReservationDetails reservationDetail) {
        String phoneNumber;
        List phones;
        GuestDTO.PhoneDTO phoneDTO;
        com.disney.wdpro.service.model.Avatar avatar;
        Guest primaryGuest;
        List phones2;
        GuestDTO.PhoneDTO phoneDTO2;
        PersonName name;
        com.google.common.base.p lastName;
        PersonName name2;
        com.google.common.base.p firstName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        String id = null;
        Guest ownerFromGuests = diningItem != null ? diningItem.getOwnerFromGuests() : null;
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        Guest.Builder builderLastName = new Guest.Builder().firstName((profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.g("")).lastName((profile == null || (name = profile.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.g(""));
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        Guest.Builder builderSwid = builderLastName.swid(userSwid);
        String xid = profile != null ? profile.getXid() : null;
        Guest.Builder builderXid = builderSwid.xid(xid != null ? xid : "");
        Intrinsics.checkNotNullExpressionValue(builderXid, "xid(...)");
        Guest.Builder email = GuestBuilderExtensionsKt.setEmail(builderXid, profile != null ? profile.getEmail() : null);
        if (reservationDetail == null || (primaryGuest = reservationDetail.getPrimaryGuest()) == null || (phones2 = primaryGuest.getPhones()) == null || (phoneDTO2 = (GuestDTO.PhoneDTO) CollectionsKt.firstOrNull(phones2)) == null || (phoneNumber = phoneDTO2.getPhoneNumber()) == null) {
            phoneNumber = (ownerFromGuests == null || (phones = ownerFromGuests.getPhones()) == null || (phoneDTO = (GuestDTO.PhoneDTO) CollectionsKt.firstOrNull(phones)) == null) ? null : phoneDTO.getPhoneNumber();
        }
        Guest.Builder roleOwner = GuestBuilderExtensionsKt.setRoleOwner(GuestBuilderExtensionsKt.setPhone(email, phoneNumber));
        if (profile != null && (avatar = profile.getAvatar()) != null) {
            id = avatar.getId();
        }
        Guest guestBuild = roleOwner.avatarId(id).build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }

    private final void displayCancelConfirmationLoader() {
        if (isModelWrapperNotInitialized()) {
            return;
        }
        setReservationDetailStateLiveDataValue(new ReservationDetailState.DisplayCancelConfirmationLoader(getReservationDetailModelWrapper$dine_ui_release()));
        setReservationDetailStateLiveDataValue(ReservationDetailState.DisableAdapterViews.INSTANCE);
    }

    private final void displayReservationActionsLoader() {
        if (isModelWrapperNotInitialized()) {
            return;
        }
        setReservationDetailStateLiveDataValue(new ReservationDetailState.DisplayReservationActionsLoader(getReservationDetailModelWrapper$dine_ui_release()));
        setReservationDetailStateLiveDataValue(ReservationDetailState.DisableAdapterViews.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchReservationDetailsLiveData$lambda$0(ReservationDetailViewModel reservationDetailViewModel, String str) {
        return new com.disney.wdpro.commons.livedata.a(reservationDetailViewModel.reservationDetailManager.getReservationDetails(str));
    }

    private final String formatAllergiesString(String allergies, String otherAllergy, boolean isOtherInLastIndex) {
        if (allergies != this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NONE)) {
            if (allergies.length() > 0) {
                if (otherAllergy.length() > 0 && !isOtherInLastIndex) {
                    String strG = com.google.common.base.l.k(", ").g(allergies, otherAllergy, new Object[0]);
                    Intrinsics.checkNotNullExpressionValue(strG, "join(...)");
                    return strG;
                }
                return allergies + otherAllergy;
            }
            if (allergies.length() == 0 && otherAllergy.length() > 0) {
                return otherAllergy;
            }
        }
        return allergies;
    }

    private final MealPeriod getPlaceholderMealPeriod(DiningItem diningItem) {
        MealPeriod.Builder builderFacilityId = new MealPeriod.Builder().facilityId(diningItem.getFacilityId());
        Date startDateTime = diningItem.getStartDateTime();
        MealPeriod.Builder builderStartTime = builderFacilityId.startTime(startDateTime != null ? startDateTime.toString() : null);
        Date endDateTime = diningItem.getEndDateTime();
        MealPeriod mealPeriodBuild = builderStartTime.endTime(endDateTime != null ? endDateTime.toString() : null).build();
        Intrinsics.checkNotNullExpressionValue(mealPeriodBuild, "build(...)");
        return mealPeriodBuild;
    }

    private final void handleReservationDetailStateLiveDataValueSetUpError(Throwable throwable, String message) {
        this.reservationDetailStateLiveData.setValue(ReservationDetailState.LoadReservationDetailsFailure.INSTANCE);
    }

    private final boolean isCancelCtaHidden(x finderItem) {
        return this.facilityFacetHelper.isDineCancelCtaHidden(finderItem);
    }

    private final boolean isModelWrapperNotInitialized() {
        return this.reservationDetailModelWrapper == null;
    }

    private final boolean isModifyCtaHidden(x finderItem) {
        return this.facilityFacetHelper.isDineModifyCtaHidden(finderItem);
    }

    private final boolean isReservationOwner() {
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        Guest ownerFromGuests = diningItem != null ? diningItem.getOwnerFromGuests() : null;
        DiningItem diningItem2 = (DiningItem) this.diningItemLiveData.getValue();
        String ownerId = diningItem2 != null ? diningItem2.getOwnerId() : null;
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        String xid = profile != null ? profile.getXid() : null;
        String userSwid = this.authenticationManager.getUserSwid();
        if (Intrinsics.areEqual(ownerFromGuests != null ? ownerFromGuests.getSwid() : null, userSwid)) {
            return true;
        }
        return Intrinsics.areEqual(ownerFromGuests != null ? ownerFromGuests.getXid() : null, xid) || Intrinsics.areEqual(ownerId, userSwid) || Intrinsics.areEqual(ownerId, xid);
    }

    private final boolean isUpdatePartyCtaHidden(x finderItem) {
        return this.facilityFacetHelper.isDineUpdatePartyCtaHidden(finderItem);
    }

    private final boolean isUpdatePartyEnabled(DiningItem diningItem) {
        return this.dineConfiguration.getIsFriendsEnabled() && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineMods"), false) && diningItem.getPartyMix().getNumberOfGuests() > 1 && isReservationOwner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 mealPeriodsLiveData$lambda$0(ReservationDetailViewModel reservationDetailViewModel, DiningItem diningItem) {
        if (diningItem == null || diningItem.getFacilityId() == null || diningItem.getDiningAsset() == null) {
            return new com.disney.wdpro.commons.livedata.a(com.google.common.util.concurrent.i.c());
        }
        ReservationDetailManager reservationDetailManager = reservationDetailViewModel.reservationDetailManager;
        String facilityName = diningItem.getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        String facilityId = diningItem.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        String diningAsset = diningItem.getDiningAsset();
        Intrinsics.checkNotNullExpressionValue(diningAsset, "getDiningAsset(...)");
        Calendar calendarI = reservationDetailViewModel.time.i();
        calendarI.setTime(diningItem.getStartDateTime());
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return new com.disney.wdpro.commons.livedata.a(reservationDetailManager.getFinderItemAndMealPeriod(facilityName, facilityId, diningAsset, calendarI));
    }

    private final void onCancelClick() {
        String facilityName;
        if (isModelWrapperNotInitialized()) {
            return;
        }
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationViewCancel(facilityName, diningItem);
        }
        ReservationActionsRecyclerModel reservationActionsRecyclerModel = getReservationDetailModelWrapper$dine_ui_release().getReservationActionsRecyclerModel();
        if (reservationActionsRecyclerModel != null) {
            reservationActionsRecyclerModel.setFocusOnAccessibility$dine_ui_release(true);
        }
        this.reservationDetailStateLiveData.setValue(new ReservationDetailState.ShowCancelConfirmation(getReservationDetailModelWrapper$dine_ui_release()));
    }

    private final void onFindOnMapClick() {
        x xVar = this.finderItem;
        if (xVar != null) {
            DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
            if (diningItem != null) {
                DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
                String name = xVar.getName();
                if (name == null) {
                    name = diningItem.getFacilityName();
                }
                dineAnalyticsHelper.trackActionRestaurantDetailsFindOnMap(name, diningItem);
                DineAnalyticsHelper dineAnalyticsHelper2 = this.dineAnalyticsHelper;
                String dineEvent = diningItem.getDineEvent();
                String facilityId = (dineEvent == null || StringsKt.isBlank(dineEvent)) ? diningItem.getFacilityId() : diningItem.getDineEvent();
                Intrinsics.checkNotNull(facilityId);
                dineAnalyticsHelper2.trackStateMapView(facilityId);
            }
            String name2 = xVar.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            setReservationDetailStateLiveDataValue(new ReservationDetailState.ChangeFragmentTitle(name2));
            this.navigator.toFindOnMap(xVar);
        }
    }

    private final void onPlaceOrModifyClick() {
        String facilityName;
        setReservationDetailStateLiveDataValue(ReservationDetailState.ShowPlaceOrModifyBanner.INSTANCE);
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationPreOrderEligibleModifyOrder(facilityName, diningItem);
        }
    }

    private final void onViewMenuClick() {
        String facilityName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationDetailsViewMenu(facilityName, diningItem);
        }
        ViewMenuModel viewMenuModelBuildMenuViewModel = buildMenuViewModel();
        if (viewMenuModelBuildMenuViewModel != null) {
            setReservationDetailStateLiveDataValue(ReservationDetailState.ShowMenuHeader.INSTANCE);
            this.navigator.toViewMenu(viewMenuModelBuildMenuViewModel);
        }
    }

    public static /* synthetic */ void retrieveDiningReservation$default(ReservationDetailViewModel reservationDetailViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        reservationDetailViewModel.retrieveDiningReservation(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 retrieveReservationItemLiveData$lambda$0(ReservationDetailViewModel reservationDetailViewModel, String str) {
        return new com.disney.wdpro.commons.livedata.a(reservationDetailViewModel.dineReservationOrchestrationManager.retrieveReservationDiningItem(str));
    }

    private final void setReservationDetailStateLiveDataValue(ReservationDetailState value) {
        try {
            this.reservationDetailStateLiveData.setValue(value);
        } catch (IllegalStateException e) {
            String localizedMessage = e.getLocalizedMessage();
            handleReservationDetailStateLiveDataValueSetUpError(e, localizedMessage != null ? localizedMessage : "");
        } catch (NullPointerException e2) {
            String localizedMessage2 = e2.getLocalizedMessage();
            handleReservationDetailStateLiveDataValueSetUpError(e2, localizedMessage2 != null ? localizedMessage2 : "");
        }
    }

    public static /* synthetic */ void startFlow$default(ReservationDetailViewModel reservationDetailViewModel, DiningItem diningItem, String str, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, ProcessedCards processedCards, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            processedCards = null;
        }
        reservationDetailViewModel.startFlow(diningItem, str, diningItemsOrder, dineOrderConfirmation, str2, processedCards);
    }

    private final CallForAssistanceDineReservation toCallForAssistanceDineReservation(DiningItem diningItem) {
        String dineEvent;
        String facilityId = (diningItem.getDineEvent() == null || ((dineEvent = diningItem.getDineEvent()) != null && StringsKt.isBlank(dineEvent))) ? diningItem.getFacilityId() : diningItem.getDineEvent();
        Intrinsics.checkNotNull(facilityId);
        String facilityName = diningItem.getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        int numberOfGuests = diningItem.getPartyMix().getNumberOfGuests();
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        String confirmationNumber = diningItem.getConfirmationNumber();
        Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
        return new CallForAssistanceDineReservation(facilityId, facilityName, numberOfGuests, startDateTime, confirmationNumber);
    }

    private final void updateReservationDetails() {
        DiningItem diningItem;
        ReservationDetails reservationDetails;
        if (isModelWrapperNotInitialized() || (diningItem = (DiningItem) this.diningItemLiveData.getValue()) == null) {
            return;
        }
        getReservationDetailModelWrapper$dine_ui_release().setReservationActionsRecyclerModel(buildReservationActionsRecyclerModel(isReservationOwner(), false, diningItem, true, isCancelCtaHidden(this.finderItem), isModifyCtaHidden(this.finderItem)));
        ReservationDetailModelWrapper reservationDetailModelWrapper$dine_ui_release = getReservationDetailModelWrapper$dine_ui_release();
        CheckInStatusResponse checkInStatusResponse = this.checkInStatus;
        reservationDetailModelWrapper$dine_ui_release.setReservationInfoRecyclerModel(buildReservationInfo(diningItem, (checkInStatusResponse == null || (reservationDetails = checkInStatusResponse.getReservationDetails()) == null) ? diningItem.getPartyMix().getNumberOfGuests() : reservationDetails.getPartySize()));
        getReservationDetailModelWrapper$dine_ui_release().setReservationPartyRecyclerModel(null);
        this.reservationDetailStateLiveData.postValue(new ReservationDetailState.Initialized(this.finderItem, getReservationDetailModelWrapper$dine_ui_release()));
    }

    @Nullable
    public final ReservationDetailAddOnDetailsViewBinder.Model buildAddOnDetailsModel$dine_ui_release(boolean hasAddOns) {
        if (hasAddOns && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            return new ReservationDetailAddOnDetailsViewBinder.Model(true);
        }
        return null;
    }

    @Nullable
    public final ExpandableHeaderRecyclerModel buildAddOnExpandableHeader$dine_ui_release(boolean hasAddOns) {
        if (hasAddOns && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            return new ExpandableHeaderRecyclerModel(1, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ON_DETAILS), false, false, 12, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0119  */
    /* JADX WARN: Code duplicated, block: B:26:0x0146 A[LOOP:2: B:24:0x0140->B:26:0x0146, LOOP_END] */
    @Nullable
    public final List<com.disney.wdpro.commons.adapter.g> buildAddOnSummaryModels$dine_ui_release(@Nullable DiningItemAddOns addOns) {
        String str;
        boolean z;
        String str2;
        if (addOns != null && !addOns.getGroups().isEmpty()) {
            boolean z2 = false;
            if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
                AddOnUiBuilder addOnUiBuilder = new AddOnUiBuilder();
                AddOnUiBuilder.addHeader$default(addOnUiBuilder, StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CONFIRMED_ADD_ONS), TOTAL_KEYWORD, String.valueOf(addOns.getTotals().getQuantity()), false, 4, (Object) null), null, 2, null);
                List groups = addOns.getGroups();
                Intrinsics.checkNotNullExpressionValue(groups, "getGroups(...)");
                ArrayList arrayList = new ArrayList();
                Iterator it = groups.iterator();
                while (true) {
                    str = "getItems(...)";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    List items = ((DiningItemAddOns.Group) next).getItems();
                    Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                    if (!items.isEmpty()) {
                        arrayList.add(next);
                    }
                }
                for (DiningItemAddOns.Group group : CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel$buildAddOnSummaryModels$lambda$0$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((DiningItemAddOns.Group) t).getName(), ((DiningItemAddOns.Group) t2).getName());
                    }
                })) {
                    if (group.getItems().size() == 1) {
                        String name = group.getName();
                        List items2 = group.getItems();
                        Intrinsics.checkNotNullExpressionValue(items2, str);
                        if (Intrinsics.areEqual(name, ((DiningItemAddOns.Product) CollectionsKt.first(items2)).getDescription())) {
                            List items3 = group.getItems();
                            Intrinsics.checkNotNullExpressionValue(items3, str);
                            DiningItemAddOns.Product product = (DiningItemAddOns.Product) CollectionsKt.first(items3);
                            String description = product.getDescription();
                            Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                            Currency totalCurrencyFor = product.getUnitPrice().getTotalCurrencyFor(product.getQuantity());
                            int quantity = product.getQuantity();
                            Currency unitPrice = product.getUnitPrice();
                            Intrinsics.checkNotNullExpressionValue(unitPrice, "getUnitPrice(...)");
                            z = true;
                            AddOnUiBuilder.addSingleOptionProductHeader$default(addOnUiBuilder, description, totalCurrencyFor, null, quantity, unitPrice, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_QUANTITY), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_QUANTITY_ACCESSIBILITY), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_PRICE_EACH_ACCESSIBILITY), 4, null);
                            str2 = str;
                        } else {
                            z = true;
                            str2 = str;
                            String name2 = group.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            AddOnUiBuilder.addProductHeader$default(addOnUiBuilder, name2, null, 2, null);
                            List items4 = group.getItems();
                            Intrinsics.checkNotNullExpressionValue(items4, str2);
                            for (DiningItemAddOns.Product product2 : CollectionsKt.sortedWith(items4, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel$buildAddOnSummaryModels$lambda$0$2$$inlined$sortedBy$1
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(((DiningItemAddOns.Product) t).getDescription(), ((DiningItemAddOns.Product) t2).getDescription());
                                }
                            })) {
                                String description2 = product2.getDescription();
                                Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
                                Currency totalCurrencyFor2 = product2.getUnitPrice().getTotalCurrencyFor(product2.getQuantity());
                                int quantity2 = product2.getQuantity();
                                Currency unitPrice2 = product2.getUnitPrice();
                                Intrinsics.checkNotNullExpressionValue(unitPrice2, "getUnitPrice(...)");
                                addOnUiBuilder.addProductOption(description2, totalCurrencyFor2, quantity2, unitPrice2, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_QUANTITY));
                            }
                        }
                    } else {
                        z = true;
                        str2 = str;
                        String name3 = group.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        AddOnUiBuilder.addProductHeader$default(addOnUiBuilder, name3, null, 2, null);
                        List items5 = group.getItems();
                        Intrinsics.checkNotNullExpressionValue(items5, str2);
                        while (r4.hasNext()) {
                            String description3 = product2.getDescription();
                            Intrinsics.checkNotNullExpressionValue(description3, "getDescription(...)");
                            Currency totalCurrencyFor3 = product2.getUnitPrice().getTotalCurrencyFor(product2.getQuantity());
                            int quantity3 = product2.getQuantity();
                            Currency unitPrice3 = product2.getUnitPrice();
                            Intrinsics.checkNotNullExpressionValue(unitPrice3, "getUnitPrice(...)");
                            addOnUiBuilder.addProductOption(description3, totalCurrencyFor3, quantity3, unitPrice3, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_QUANTITY));
                        }
                    }
                    str = str2;
                    z2 = z;
                }
                Currency amount = addOns.getTotals().getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                addOnUiBuilder.addFooter(amount, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.ADD_ONS_FOOTER));
                if (z2) {
                    return addOnUiBuilder.build();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    @NotNull
    public final String buildAllergiesString$dine_ui_release(@NotNull DiningItem diningItem) {
        List mutableList;
        Allergy allergy;
        String str;
        Unit unit;
        Object next;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.OTHER_ALLERGIES);
        List allergies = diningItem.getAllergies();
        List list = null;
        if (allergies != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allergies) {
                if (!Intrinsics.areEqual(((Allergy) obj).getCode(), dineDetailString)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel$buildAllergiesString$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Allergy) t).getCode(), ((Allergy) t2).getCode());
                }
            });
            if (listSortedWith != null) {
                mutableList = CollectionsKt.toMutableList(listSortedWith);
            } else {
                mutableList = null;
            }
        } else {
            mutableList = null;
        }
        List allergies2 = diningItem.getAllergies();
        if (allergies2 != null) {
            Iterator it = allergies2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Allergy) next).getCode(), dineDetailString));
            allergy = (Allergy) next;
        } else {
            allergy = null;
        }
        if (allergy != null && mutableList != null) {
            mutableList.add(allergy);
        }
        String dineDetailString2 = "";
        boolean z = false;
        if (mutableList != null) {
            List list2 = mutableList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            String str2 = "";
            str = str2;
            int i = 0;
            boolean z2 = false;
            for (Object obj2 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String code = ((Allergy) obj2).getCode();
                if (code != null) {
                    String strReplace$default = (Intrinsics.areEqual(code, dineDetailString) || this.dineOrderConfirmation == null || this.processedCards == null) ? code : StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NO_ALLERGY), ALLERGY_KEYWORD, code, false, 4, (Object) null);
                    z2 = i == mutableList.size() - 1 && Intrinsics.areEqual(strReplace$default, dineDetailString);
                    if (i != mutableList.size() - 1 && strReplace$default != dineDetailString) {
                        strReplace$default = strReplace$default + ", ";
                    } else if (Intrinsics.areEqual(strReplace$default, dineDetailString)) {
                        str = strReplace$default;
                        strReplace$default = "";
                    }
                    str2 = ((Object) str2) + strReplace$default;
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                arrayList2.add(unit);
                i = i2;
            }
            list = mutableList;
            dineDetailString2 = str2;
            z = z2;
        } else {
            str = "";
        }
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            dineDetailString2 = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NONE);
        }
        return formatAllergiesString(dineDetailString2, str, z);
    }

    @Nullable
    public final FacetDescriptionRecyclerModel buildCuisineType$dine_ui_release(@Nullable x finderItem) {
        String cuisineTypesString = this.facilityFacetHelper.getCuisineTypesString(finderItem);
        if (cuisineTypesString == null || cuisineTypesString.length() == 0) {
            return null;
        }
        return new FacetDescriptionRecyclerModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TYPE_OF_CUISINE), cuisineTypesString, null, null, false, 28, null);
    }

    @Nullable
    public final FacetDescriptionRecyclerModel buildExperienceType$dine_ui_release(@Nullable String experience) {
        if (experience == null || experience.length() == 0) {
            return null;
        }
        return new FacetDescriptionRecyclerModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.EXPERIENCE_TYPE), experience, null, null, false, 28, null);
    }

    @Nullable
    public final SimpleTextRecyclerModel buildFacilityDescription$dine_ui_release(@Nullable x finderItem) {
        String description;
        com.disney.wdpro.aligator.d dVar;
        if (finderItem == null || (description = finderItem.getDescription()) == null || description.length() == 0) {
            return null;
        }
        String description2 = finderItem.getDescription();
        Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
        if (this.dineOrderConfirmation == null || (dVar = com.disney.wdpro.aligator.d.STACK) == null) {
            dVar = com.disney.wdpro.aligator.d.FOUNDATION;
        }
        return new SimpleTextRecyclerModel(description2, null, null, false, dVar, null, null, null, null, null, 1006, null);
    }

    @Nullable
    public final GuestMessageViewBinder.Model buildGuestMessage$dine_ui_release() {
        String str;
        Guest ownerFromGuests;
        if (isReservationOwner()) {
            return null;
        }
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        String str2 = "";
        if (diningItem == null || (ownerFromGuests = diningItem.getOwnerFromGuests()) == null) {
            str = "";
        } else {
            String firstName = ownerFromGuests.getFirstName();
            if (firstName == null) {
                firstName = "";
            }
            String lastName = ownerFromGuests.getLastName();
            str = lastName != null ? lastName : "";
            str2 = firstName;
        }
        return new GuestMessageViewBinder.Model(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.TRYING_TO_MAKE_CHANGES), StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.OWNER_CAN_CANCEL), GUEST_NAME_KEYWORD, this.reservationDetailResourceWrapper.getFormattedFullName(str2, str), false, 4, (Object) null));
    }

    @Nullable
    public final FacetDescriptionRecyclerModel buildPriceRange$dine_ui_release(@Nullable MealPeriod mealPeriod) {
        String price;
        if (mealPeriod == null || (price = mealPeriod.getPrice()) == null || price.length() == 0) {
            return null;
        }
        String dineDetailString = this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NO_INFO_FOUND);
        return new FacetDescriptionRecyclerModel(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PRICE_RANGE), FinderItemUtils.getPriceRangeSymbolOrDefault(mealPeriod, dineDetailString), FinderItemUtils.getPriceRangeDescriptionOrDefault(mealPeriod, dineDetailString), this.reservationDetailResourceWrapper.getAccessibilityPrice(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PRICE_RANGE), FinderItemUtils.getPriceRangeSymbolOrDefault(mealPeriod, dineDetailString), FinderItemUtils.getPriceRangeDescriptionOrDefault(mealPeriod, dineDetailString)), true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @NotNull
    public final ReservationDetailModelWrapper buildReservationDetailModelWrapper$dine_ui_release(@NotNull DiningItem diningItem, @Nullable x finderItem, @Nullable x restaurantFinderItem, @Nullable MealPeriod mealPeriod, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable ProcessedCards processedCards) {
        boolean z;
        DiningItemAddOns addOns;
        List groups;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        if (diningItem.getAddOns() != null && (addOns = diningItem.getAddOns()) != null && (groups = addOns.getGroups()) != null) {
            z = groups.isEmpty() ^ true;
        }
        ReservationDateRecyclerModel reservationDateRecyclerModelBuildReservationDate = buildReservationDate(diningItem);
        FacilityDetailsRecyclerModel facilityDetailsRecyclerModelBuildFacilityDetails = buildFacilityDetails(diningItem, finderItem);
        ReservationInfoRecyclerModel reservationInfoRecyclerModelBuildReservationInfo = buildReservationInfo(diningItem, diningItem.getPartyMix().getNumberOfGuests());
        List<com.disney.wdpro.commons.adapter.g> listBuildAddOnSummaryModels$dine_ui_release = buildAddOnSummaryModels$dine_ui_release(diningItem.getAddOns());
        ExpandableHeaderRecyclerModel expandableHeaderRecyclerModelBuildAddOnExpandableHeader$dine_ui_release = buildAddOnExpandableHeader$dine_ui_release(z);
        ReservationDetailAddOnDetailsViewBinder.Model modelBuildAddOnDetailsModel$dine_ui_release = buildAddOnDetailsModel$dine_ui_release(z);
        GuestMessageViewBinder.Model modelBuildGuestMessage$dine_ui_release = buildGuestMessage$dine_ui_release();
        ReservationActionsRecyclerModel reservationActionsRecyclerModelBuildReservationActionsRecyclerModel$default = buildReservationActionsRecyclerModel$default(this, isReservationOwner(), this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineMods"), false), diningItem, false, isCancelCtaHidden(finderItem), isModifyCtaHidden(finderItem), 8, null);
        ReservationPartyRecyclerModel reservationPartyRecyclerModelBuildReservationParty$dine_ui_release = buildReservationParty$dine_ui_release(diningItem, isUpdatePartyCtaHidden(finderItem));
        ReservationFacilityMoreActionsRecyclerModel reservationFacilityMoreActionsRecyclerModelBuildReservationFacilityMoreActionsRecyclerModel = buildReservationFacilityMoreActionsRecyclerModel(diningItem);
        ExpandableHeaderRecyclerModel expandableHeaderRecyclerModelBuildExpandableHeader = buildExpandableHeader();
        FacetDescriptionRecyclerModel facetDescriptionRecyclerModelBuildPriceRange$dine_ui_release = buildPriceRange$dine_ui_release(mealPeriod);
        FacetDescriptionRecyclerModel facetDescriptionRecyclerModelBuildCuisineType$dine_ui_release = buildCuisineType$dine_ui_release(restaurantFinderItem);
        FacetDescriptionRecyclerModel facetDescriptionRecyclerModelBuildExperienceType$dine_ui_release = buildExperienceType$dine_ui_release(mealPeriod != null ? mealPeriod.getExperience() : null);
        SimpleTextRecyclerModel simpleTextRecyclerModelBuildFacilityDescription$dine_ui_release = buildFacilityDescription$dine_ui_release(finderItem);
        CakeBannerRecyclerModel cakeBannerRecyclerModelBuildCakeBanner = buildCakeBanner();
        LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel = this.loaderRecyclerModel;
        CancelConfirmationDA.Model model = new CancelConfirmationDA.Model(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.CANCEL_CONFIRMATION), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.YES_CANCEL), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.NO_CANCEL));
        SpecialRequestModelWrapper specialRequestModelWrapperBuildSpecialRequestModelWrapper = buildSpecialRequestModelWrapper(diningItem);
        PaymentDetailModelWrapper paymentDetailModelWrapperBuildPaymentDetailModelWrapper = diningItem.isCreditCardGuaranteed() ? null : buildPaymentDetailModelWrapper(diningItem, diningItemsOrder, dineOrderConfirmation, processedCards);
        DestinationCode destinationCode = this.dineConfiguration.getDestinationCode();
        Intrinsics.checkNotNull(destinationCode);
        String facilityName = diningItem.getFacilityName();
        Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
        return new ReservationDetailModelWrapper(reservationDateRecyclerModelBuildReservationDate, facilityDetailsRecyclerModelBuildFacilityDetails, reservationInfoRecyclerModelBuildReservationInfo, listBuildAddOnSummaryModels$dine_ui_release, expandableHeaderRecyclerModelBuildAddOnExpandableHeader$dine_ui_release, modelBuildAddOnDetailsModel$dine_ui_release, modelBuildGuestMessage$dine_ui_release, reservationActionsRecyclerModelBuildReservationActionsRecyclerModel$default, reservationPartyRecyclerModelBuildReservationParty$dine_ui_release, reservationFacilityMoreActionsRecyclerModelBuildReservationFacilityMoreActionsRecyclerModel, expandableHeaderRecyclerModelBuildExpandableHeader, facetDescriptionRecyclerModelBuildPriceRange$dine_ui_release, facetDescriptionRecyclerModelBuildCuisineType$dine_ui_release, facetDescriptionRecyclerModelBuildExperienceType$dine_ui_release, simpleTextRecyclerModelBuildFacilityDescription$dine_ui_release, cakeBannerRecyclerModelBuildCakeBanner, loaderRecyclerModel, model, new GenericDineReservationDA.Model(destinationCode, facilityName, this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.UNSUPPORTED_RESERVATION)), null, paymentDetailModelWrapperBuildPaymentDetailModelWrapper, specialRequestModelWrapperBuildSpecialRequestModelWrapper, 524288, null);
    }

    @Nullable
    public final ReservationPartyRecyclerModel buildReservationParty$dine_ui_release(@NotNull DiningItem diningItem, boolean updatePartyCtaHidden) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        if (!this.dineConfiguration.getIsFriendsEnabled()) {
            return null;
        }
        List<PartyMemberRecyclerModel> listBuildReservationPartyMemberList = buildReservationPartyMemberList(diningItem);
        return new ReservationPartyRecyclerModel(listBuildReservationPartyMemberList, !updatePartyCtaHidden && isUpdatePartyEnabled(diningItem), StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PARTY), TOTAL_KEYWORD, String.valueOf(listBuildReservationPartyMemberList.size()), false, 4, (Object) null), StringsKt.replace$default(this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.PARTY), TOTAL_KEYWORD, String.valueOf(listBuildReservationPartyMemberList.size()), false, 4, (Object) null), this.cbCommerceDineDetailManager.getDineDetailString(CBDineDetailConstants.UPDATE_PARTY));
    }

    public final void exitFlow() {
        this.navigator.exitFlow();
    }

    @NotNull
    public final m0<CheckInState> getCheckInStateLiveData$dine_ui_release() {
        return this.dineReservationCheckInInteractor.getCheckInStateLiveData();
    }

    public final void getCheckInStatus$dine_ui_release() {
        this.reservationDetailStateLiveData.postValue(ReservationDetailState.ShowFullScreenLoader.INSTANCE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ReservationDetailViewModel$getCheckInStatus$1(this, null), 3, (Object) null);
    }

    @NotNull
    public final m0<DineCheckInState> getDineCheckInStatusLiveData() {
        return this.dineCheckInStatusLiveData;
    }

    @NotNull
    public final r0<DiningItem> getDiningItemLiveData$dine_ui_release() {
        return this.diningItemLiveData;
    }

    @NotNull
    public final r0<String> getFetchReservationDetailsRequestLiveData$dine_ui_release() {
        return this.fetchReservationDetailsRequestLiveData;
    }

    @Nullable
    /* JADX INFO: renamed from: getFinderItem$dine_ui_release, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    @NotNull
    public final r0<DiningItem> getRequestCancelReservationLiveData$dine_ui_release() {
        return this.requestCancelReservationLiveData;
    }

    @NotNull
    public final ReservationDetailModelWrapper getReservationDetailModelWrapper$dine_ui_release() {
        ReservationDetailModelWrapper reservationDetailModelWrapper = this.reservationDetailModelWrapper;
        if (reservationDetailModelWrapper != null) {
            return reservationDetailModelWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationDetailModelWrapper");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getReservationDetailStateLiveData$dine_ui_release, reason: collision with other method in class */
    public final SingleLiveEventMediator<ReservationDetailState> m441getReservationDetailStateLiveData$dine_ui_release() {
        return this.reservationDetailStateLiveData;
    }

    public final void hideLoader() {
        if (isModelWrapperNotInitialized()) {
            return;
        }
        setReservationDetailStateLiveDataValue(new ReservationDetailState.SwapLoaderWithReservationActions(getReservationDetailModelWrapper$dine_ui_release()));
        setReservationDetailStateLiveDataValue(ReservationDetailState.EnableAdapterViews.INSTANCE);
    }

    public final boolean isBackPressHandled() {
        String str = this.completionDeepLink;
        if (str == null) {
            return false;
        }
        if (StringsKt.isBlank(str) || !StringExtensionsKt.isDeepLinkValid(str)) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        this.navigator.toCompletionDeepLink(str);
        return true;
    }

    public final void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 500 && resultCode == -1) {
            Serializable serializableExtra = data != null ? data.getSerializableExtra(UpdatePartyNavigatorImpl.UPDATE_PARTY_RESULT_INTENT_EXTRA) : null;
            DiningItem diningItem = serializableExtra instanceof DiningItem ? (DiningItem) serializableExtra : null;
            if (diningItem != null) {
                this.diningItemLiveData.setValue(DineItineraryCacheUtilKt.appendDiningAssetInDinningItem(diningItem, data != null ? data.getStringExtra(UpdatePartyNavigatorImpl.UPDATE_DINING_ASSET_INTENT_EXTRA) : null));
            }
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA.ActionsListener
    public void onCakeBannerCallToOrderClick(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, CBDineDetailConstants.NUMBER);
        this.dineAnalyticsHelper.trackActionCakeCallToOrder();
        this.navigator.toCakeCallToOrder(number);
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA.ActionsListener
    public void onCakeBannerLearnMoreClick(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.dineAnalyticsHelper.trackActionCakeLearnMore();
        this.navigator.toCakeLearnMore(url);
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA.AnalyticsListener
    public void onCakeBannerVisible() {
        this.dineAnalyticsHelper.trackActionOrderCakeBannerVisible();
    }

    public void onCallToActionClicked(@Nullable com.disney.wdpro.support.views.j callToAction) {
        if (callToAction instanceof CancelCTA) {
            onCancelClick();
            return;
        }
        if (callToAction instanceof FindOnMapCTA) {
            onFindOnMapClick();
            return;
        }
        if (callToAction instanceof ModifyReservationCTA) {
            onModifyReservation();
        } else if (callToAction instanceof ViewMenuCTA) {
            onViewMenuClick();
        } else if (callToAction instanceof PlaceOrModifyCTA) {
            onPlaceOrModifyClick();
        }
    }

    public void onCheckInClick() {
        this.reservationDetailStateLiveData.setValue(ReservationDetailState.CheckLocationPermission.INSTANCE);
    }

    public final void onCheckInRetryExceed() {
        if (isModelWrapperNotInitialized()) {
            return;
        }
        this.reservationDetailStateLiveData.postValue(new ReservationDetailState.Initialized(this.finderItem, getReservationDetailModelWrapper$dine_ui_release()));
    }

    public final void onCheckInUnavailable(@NotNull CheckInState.CheckInUnavailable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (isModelWrapperNotInitialized()) {
            return;
        }
        getReservationDetailModelWrapper$dine_ui_release().setCheckInModel(state.getCheckInModel());
        this.dineCheckInStatusLiveData.postValue(new DineCheckInState.CheckInUnavailable(getReservationDetailModelWrapper$dine_ui_release()));
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA.ActionsListener
    public void onConfirmCancellation() {
        displayCancelConfirmationLoader();
        cancelReservation();
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA.ActionsListener
    public void onDenyCancellation() {
        String facilityName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationCancelTerminate(facilityName, diningItem);
        }
        setReservationDetailStateLiveDataValue(new ReservationDetailState.HideCancelConfirmation(getReservationDetailModelWrapper$dine_ui_release()));
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderDA.ActionsListener
    public void onExpandableHeaderClicked(@NotNull ExpandableHeaderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.setExpanded(!item.getIsExpanded());
        if (!item.getIsExpanded()) {
            item.setFocusOnAccessibility(true);
        }
        int id = item.getId();
        if (id == 0) {
            setReservationDetailStateLiveDataValue(item.getIsExpanded() ? new ReservationDetailState.ExpandedDetails(getReservationDetailModelWrapper$dine_ui_release()) : new ReservationDetailState.CollapsedDetails(item));
        } else {
            if (id != 1) {
                return;
            }
            setReservationDetailStateLiveDataValue(item.getIsExpanded() ? new ReservationDetailState.ExpandAddOnDetails(getReservationDetailModelWrapper$dine_ui_release()) : new ReservationDetailState.CollapseAddOnDetails(getReservationDetailModelWrapper$dine_ui_release()));
        }
    }

    public final void onHideCheckInStatus() {
        if (isModelWrapperNotInitialized()) {
            return;
        }
        getReservationDetailModelWrapper$dine_ui_release().setCheckInModel(null);
        this.dineCheckInStatusLiveData.setValue(DineCheckInState.HideCheckInStatus.INSTANCE);
    }

    @Subscribe
    public final void onLocationUpdate(@NotNull m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentLocation = event.a();
    }

    public final void onModifyReservation() {
        String facilityName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationModify(facilityName, diningItem);
        }
        displayReservationActionsLoader();
        r0<String> r0Var = this.fetchReservationDetailsRequestLiveData;
        DiningItem diningItem2 = (DiningItem) this.diningItemLiveData.getValue();
        r0Var.setValue(diningItem2 != null ? diningItem2.getConfirmationNumber() : null);
    }

    @t0(u.a.ON_PAUSE)
    public final void onPause() {
        this.eventBus.unregister(this);
        this.locationMonitor.e(CLASS_NAME);
    }

    @t0(u.a.ON_RESUME)
    public final void onResume() {
        this.eventBus.register(this);
        this.locationMonitor.d(5000L, 2.0f, CLASS_NAME, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    public final void onUpdateCheckInStatus(@Nullable ReservationDetailCheckInSectionDelegateAdapter.Model model, @Nullable CheckInSession checkInSession, @Nullable CheckInStatusResponse checkInStatus) {
        this.checkInSession = checkInSession;
        this.checkInStatus = checkInStatus;
        if (isModelWrapperNotInitialized()) {
            return;
        }
        getReservationDetailModelWrapper$dine_ui_release().setCheckInModel(model);
        if ((model != null ? model.getCheckInStatus() : null) instanceof CheckInStatus.CheckedIn) {
            updateReservationDetails();
        } else {
            if ((model != null ? model.getCheckInStatus() : null) instanceof CheckInStatus.TableReady) {
                updateReservationDetails();
            }
        }
        this.dineCheckInStatusLiveData.postValue(new DineCheckInState.UpdateCheckInStatus(getReservationDetailModelWrapper$dine_ui_release()));
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA.ActionsListener
    public void onUpdatePartyClick() {
        String facilityName;
        DiningItem diningItem = (DiningItem) this.diningItemLiveData.getValue();
        if (diningItem != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            x xVar = this.finderItem;
            if (xVar == null || (facilityName = xVar.getName()) == null) {
                facilityName = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(facilityName);
            dineAnalyticsHelper.trackActionReservationViewDiningParty(facilityName, diningItem);
            this.navigator.toUpdatePartyFlow(diningItem);
        }
    }

    public final void processLocationPermission(boolean permissionGranted) {
        x xVar = this.finderItem;
        if (xVar != null) {
            this.dineReservationCheckInInteractor.processLocationPermission(permissionGranted, (DiningItem) this.diningItemLiveData.getValue(), xVar, this.currentLocation);
        }
    }

    public final void refreshCheckInStatus() {
        if (getCheckInStateLiveData$dine_ui_release().getValue() != null) {
            new MutablePropertyReference0Impl(this) { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel.refreshCheckInStatus.1
                public Object get() {
                    return ((ReservationDetailViewModel) ((CallableReference) this).receiver).getFinderItem();
                }

                public void set(Object obj) {
                    ((ReservationDetailViewModel) ((CallableReference) this).receiver).setFinderItem$dine_ui_release((x) obj);
                }
            };
            getCheckInStatus$dine_ui_release();
        }
    }

    public final void retrieveDiningReservation(@Nullable String itineraryId, @Nullable String completionDeepLink) {
        this.completionDeepLink = completionDeepLink;
        this.reservationDetailStateLiveData.postValue(ReservationDetailState.ShowFullScreenLoader.INSTANCE);
        this.retrieveReservationItemRequestLiveData.setValue(itineraryId);
    }

    public final void retryCancellation() {
        displayReservationActionsLoader();
        cancelReservation();
    }

    public final void setFinderItem$dine_ui_release(@Nullable x xVar) {
        this.finderItem = xVar;
    }

    public final void setReservationDetailModelWrapper$dine_ui_release(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
        Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "<set-?>");
        this.reservationDetailModelWrapper = reservationDetailModelWrapper;
    }

    public final void startFlow(@NotNull DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink, @Nullable ProcessedCards processedCards) {
        DiningItem diningItemAppendDiningAssetInDinningItem;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        if (diningAsset != null && (diningItemAppendDiningAssetInDinningItem = DineItineraryCacheUtilKt.appendDiningAssetInDinningItem(diningItem, diningAsset)) != null) {
            diningItem = diningItemAppendDiningAssetInDinningItem;
        }
        this.diningItemLiveData.setValue(diningItem);
        this.diningItemsOrder = diningItemsOrder;
        this.dineOrderConfirmation = dineOrderConfirmation;
        this.completionDeepLink = completionDeepLink;
        this.processedCards = processedCards;
    }

    public final void toLocationPermissionPrompt(@NotNull DiningItem diningItem, @NotNull String title, @NotNull String subTitle, @NotNull String headerTitle) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        this.navigator.toLocationPermissionPrompt(diningItem, title, subTitle, headerTitle);
    }

    public final void toReservationCheckIn() {
        CheckInSession checkInSession = this.checkInSession;
        if (checkInSession != null) {
            this.navigator.toReservationCheckIn(checkInSession);
        }
    }

    @NotNull
    public final m0<ReservationDetailState> getReservationDetailStateLiveData$dine_ui_release() {
        return this.reservationDetailStateLiveData;
    }
}
