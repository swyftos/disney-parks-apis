package com.disney.wdpro.dine.mvvm.modify.confirm;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.binder.ReservationContactElementViewBinder;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModelExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.cms.CardContentResponse;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.util.CardPaymentMethodUtils;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineItineraryCacheUtilKt;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.services.checkin.model.DiningOrderExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.FinderItemUtils;
import com.disney.wdpro.dinecheckin.services.checkin.model.GuestBuilderExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ProfileExtensionsKt;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PaymentSession;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.utils.Currency;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B¡\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b@\u0010AJ\u001b\u0010E\u001a\u00020D2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bE\u0010FJ\u0015\u0010K\u001a\b\u0012\u0004\u0012\u00020H0GH\u0000¢\u0006\u0004\bI\u0010JJ\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00020L0GH\u0000¢\u0006\u0004\bM\u0010JJ\u001d\u0010T\u001a\u0002042\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0001¢\u0006\u0004\bR\u0010SJ\u0019\u0010Y\u001a\u0002042\b\u0010V\u001a\u0004\u0018\u00010UH\u0001¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u0002042\u0006\u0010;\u001a\u00020:¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u000204H\u0016¢\u0006\u0004\b\\\u00106J\u000f\u0010]\u001a\u000204H\u0016¢\u0006\u0004\b]\u00106J\u0017\u0010`\u001a\u0002042\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u000204¢\u0006\u0004\bb\u00106J\r\u0010c\u001a\u000204¢\u0006\u0004\bc\u00106J\r\u0010d\u001a\u00020^¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010hR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010iR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010jR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010kR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010lR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010mR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010nR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010oR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010pR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010qR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010rR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010sR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010tR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010uR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010vR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010wR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010xR\u001b\u0010~\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R-\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u0012\u0005\b\u0085\u0001\u00106\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001RR\u0010\u0087\u0001\u001a/\u0012+\u0012)\u0012\r\u0012\u000b \u0086\u0001*\u0004\u0018\u00010P0P \u0086\u0001*\u0013\u0012\r\u0012\u000b \u0086\u0001*\u0004\u0018\u00010P0P\u0018\u00010O0O0G8\u0000X\u0081\u0004¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u0012\u0005\b\u008a\u0001\u00106\u001a\u0005\b\u0089\u0001\u0010JR%\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020B0\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0082\u0001\u001a\u0006\b\u008c\u0001\u0010\u0084\u0001R$\u0010\u008e\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008d\u00010O0G8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R%\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u008f\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\bI\u0010\u0092\u0001R\u001d\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020L0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0082\u0001R%\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020^0\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0082\u0001\u001a\u0006\b\u0095\u0001\u0010\u0084\u0001R\u0017\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b;\u0010\u0096\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "confirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;", "modifyConfirmResourceWrapperImpl", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "addOnSummaryResourceWrapperImpl", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "dineItineraryCacheManager", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "modifySessionProvider", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "dineCMSManager", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "reservationDetailManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/facilityui/manager/k;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Landroid/content/Context;)V", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "createGuestOwner", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "", "fetchCardContentData", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "buildConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "buildDateRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "buildReservationInfoRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "", "cardImageUrl", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "buildPaymentInfo", "(Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "getModifyConfirmStateLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getModifyConfirmStateLiveData", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmRecyclerModelWrapper;", "getRecyclerModelWrapperLiveData$dine_ui_release", "getRecyclerModelWrapperLiveData", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$UpdateDiningOrderAndBookEvent;", "responseEvent", "onUpdateReservation$dine_ui_release", "(Lcom/disney/wdpro/commons/t;)V", "onUpdateReservation", "Lcom/disney/wdpro/dine/service/manager/cms/CardContentResponse;", "cardContentResponse", "onFetchCardContent$dine_ui_release", "(Lcom/disney/wdpro/dine/service/manager/cms/CardContentResponse;)V", "onFetchCardContent", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "onViewGuestPolicies", "onPaymentViewAttached", "", "checked", "onGuestPoliciesCheckChanged", "(Z)V", "onConfirmModify", "onRetryModify", "isBackPressHandled", "()Z", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession$delegate", "Lkotlin/Lazy;", "getModifySession", "()Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "Landroidx/lifecycle/r0;", "Ljava/lang/Void;", "updateReservationLiveDataRequest", "Landroidx/lifecycle/r0;", "getUpdateReservationLiveDataRequest$dine_ui_release", "()Landroidx/lifecycle/r0;", "getUpdateReservationLiveDataRequest$dine_ui_release$annotations", "kotlin.jvm.PlatformType", "updateReservationLiveData", "Landroidx/lifecycle/m0;", "getUpdateReservationLiveData$dine_ui_release", "getUpdateReservationLiveData$dine_ui_release$annotations", "requestCancelReservationLiveData", "getRequestCancelReservationLiveData$dine_ui_release", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$FetchReservationDetailsCancelEvent;", "cancelReservationLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "modifyConfirmStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "recyclerModelWrapperLiveData", "confirmButtonEnabledLiveData", "getConfirmButtonEnabledLiveData$dine_ui_release", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "updatedDiningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyConfirmViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyConfirmViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,351:1\n1#2:352\n777#3:353\n873#3,2:354\n*S KotlinDebug\n*F\n+ 1 ModifyConfirmViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel\n*L\n106#1:353\n106#1:354,2\n*E\n"})
public final class ModifyConfirmViewModel extends r1 implements PaymentInfoDA.ActionsListener, GuestPoliciesDA.ActionsListener {

    @NotNull
    private final AddOnSummaryResourceWrapper addOnSummaryResourceWrapperImpl;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @NotNull
    private final m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> cancelReservationLiveData;

    @NotNull
    private final r0<Boolean> confirmButtonEnabledLiveData;

    @NotNull
    private final ConfirmResourceWrapper confirmResourceWrapper;

    @NotNull
    private final Context context;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineCMSManager dineCMSManager;
    private DineConfirmModel dineConfirmModel;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final DineItineraryCacheManager dineItineraryCacheManager;

    @NotNull
    private final k facetCategoryConfig;

    @NotNull
    private final ModifyConfirmResourceWrapper modifyConfirmResourceWrapperImpl;

    @NotNull
    private final SingleLiveEventMediator<ModifyConfirmState> modifyConfirmStateLiveData;

    /* JADX INFO: renamed from: modifySession$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifySession;

    @NotNull
    private final ModifySession.ModifySessionProvider modifySessionProvider;

    @NotNull
    private final ModifyConfirmNavigator navigator;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final r0<ModifyConfirmRecyclerModelWrapper> recyclerModelWrapperLiveData;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<String> requestCancelReservationLiveData;

    @NotNull
    private final ReservationDetailManager reservationDetailManager;

    @NotNull
    private final m0<t<DineBookingManager.UpdateDiningOrderAndBookEvent>> updateReservationLiveData;

    @NotNull
    private final r0<Void> updateReservationLiveDataRequest;
    private DiningItem updatedDiningItem;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel$fetchCardContentData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel$fetchCardContentData$1", f = "ModifyConfirmViewModel.kt", i = {0}, l = {231}, m = "invokeSuspend", n = {"response"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel$fetchCardContentData$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel$fetchCardContentData$1$1", f = "ModifyConfirmViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00201 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<CardContentResponse> $response;
            int label;
            final /* synthetic */ ModifyConfirmViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00201(ModifyConfirmViewModel modifyConfirmViewModel, Ref.ObjectRef<CardContentResponse> objectRef, Continuation<? super C00201> continuation) {
                super(2, continuation);
                this.this$0 = modifyConfirmViewModel;
                this.$response = objectRef;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00201(this.this$0, this.$response, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.onFetchCardContent$dine_ui_release((CardContentResponse) this.$response.element);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModifyConfirmViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            PaymentSession paymentSession;
            PaymentSession.SessionToken sessionToken;
            PaymentSession paymentSession2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    DineCMSManager dineCMSManager = ModifyConfirmViewModel.this.dineCMSManager;
                    DineConfirmModel dineConfirmModel = ModifyConfirmViewModel.this.dineConfirmModel;
                    if (dineConfirmModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                        dineConfirmModel = null;
                    }
                    DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
                    String appClientId = (diningOrder == null || (paymentSession2 = diningOrder.getPaymentSession()) == null) ? null : paymentSession2.getAppClientId();
                    DineConfirmModel dineConfirmModel2 = ModifyConfirmViewModel.this.dineConfirmModel;
                    if (dineConfirmModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                        dineConfirmModel2 = null;
                    }
                    DiningOrder diningOrder2 = dineConfirmModel2.getDiningOrder();
                    objectRef.element = dineCMSManager.fetchCardContent(appClientId, (diningOrder2 == null || (paymentSession = diningOrder2.getPaymentSession()) == null || (sessionToken = paymentSession.getSessionToken()) == null) ? null : sessionToken.getTokenValue());
                } catch (Exception e) {
                    e.getMessage();
                }
                p2 p2VarC = g1.c();
                C00201 c00201 = new C00201(ModifyConfirmViewModel.this, objectRef, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                this.label = 1;
                if (i.g(p2VarC, c00201, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ModifyConfirmViewModel(@NotNull ConfirmResourceWrapper confirmResourceWrapper, @NotNull ModifyConfirmResourceWrapper modifyConfirmResourceWrapper, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull k kVar, @NotNull DineBookingManager dineBookingManager, @NotNull DineItineraryCacheManager dineItineraryCacheManager, @NotNull ModifyConfirmNavigator modifyConfirmNavigator, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull ModifySession.ModifySessionProvider modifySessionProvider, @NotNull DineCrashHelper dineCrashHelper, @NotNull AuthenticationManager authenticationManager, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler, @NotNull DineCMSManager dineCMSManager, @NotNull ReservationDetailManager reservationDetailManager, @NotNull ProfileManager profileManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(confirmResourceWrapper, "confirmResourceWrapper");
        Intrinsics.checkNotNullParameter(modifyConfirmResourceWrapper, "modifyConfirmResourceWrapperImpl");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapperImpl");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(kVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(dineItineraryCacheManager, "dineItineraryCacheManager");
        Intrinsics.checkNotNullParameter(modifyConfirmNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(modifySessionProvider, "modifySessionProvider");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        Intrinsics.checkNotNullParameter(dineCMSManager, "dineCMSManager");
        Intrinsics.checkNotNullParameter(reservationDetailManager, "reservationDetailManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.confirmResourceWrapper = confirmResourceWrapper;
        this.modifyConfirmResourceWrapperImpl = modifyConfirmResourceWrapper;
        this.addOnSummaryResourceWrapperImpl = addOnSummaryResourceWrapper;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.facetCategoryConfig = kVar;
        this.dineBookingManager = dineBookingManager;
        this.dineItineraryCacheManager = dineItineraryCacheManager;
        this.navigator = modifyConfirmNavigator;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.modifySessionProvider = modifySessionProvider;
        this.dineCrashHelper = dineCrashHelper;
        this.authenticationManager = authenticationManager;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.dineCMSManager = dineCMSManager;
        this.reservationDetailManager = reservationDetailManager;
        this.profileManager = profileManager;
        this.context = context;
        this.modifySession = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.d
            public final Object invoke() {
                return ModifyConfirmViewModel.modifySession_delegate$lambda$0(this.a);
            }
        });
        r0<Void> r0Var = new r0<>();
        this.updateReservationLiveDataRequest = r0Var;
        m0<t<DineBookingManager.UpdateDiningOrderAndBookEvent>> m0VarC = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.e
            public final Object invoke(Object obj) {
                return ModifyConfirmViewModel.updateReservationLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.updateReservationLiveData = m0VarC;
        r0<String> r0Var2 = new r0<>();
        this.requestCancelReservationLiveData = r0Var2;
        m0<t<DineBookingManager.FetchReservationDetailsCancelEvent>> m0VarC2 = com.disney.wdpro.commons.livedata.k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.f
            public final Object invoke(Object obj) {
                return ModifyConfirmViewModel.cancelReservationLiveData$lambda$0(this.a, (String) obj);
            }
        });
        this.cancelReservationLiveData = m0VarC2;
        SingleLiveEventMediator<ModifyConfirmState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.modifyConfirmStateLiveData = singleLiveEventMediator;
        this.recyclerModelWrapperLiveData = new r0<>();
        this.confirmButtonEnabledLiveData = new r0<>();
        singleLiveEventMediator.addSource(m0VarC, new ModifyConfirmViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.g
            public final Object invoke(Object obj) {
                return ModifyConfirmViewModel._init_$lambda$0(this.a, (t) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC2, new ModifyConfirmViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.h
            public final Object invoke(Object obj) {
                return ModifyConfirmViewModel._init_$lambda$1((t) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ModifyConfirmViewModel modifyConfirmViewModel, t tVar) {
        Intrinsics.checkNotNull(tVar);
        modifyConfirmViewModel.onUpdateReservation$dine_ui_release(tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(t tVar) {
        DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEvent;
        if (tVar == null || !tVar.isSuccess() || (fetchReservationDetailsCancelEvent = (DineBookingManager.FetchReservationDetailsCancelEvent) tVar.getPayload()) == null || !fetchReservationDetailsCancelEvent.isSuccess()) {
            Objects.toString(tVar != null ? tVar.getThrowable() : null);
        }
        return Unit.INSTANCE;
    }

    private final ConflictItemRecyclerModel buildConflictItemRecyclerModel() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        DineConfirmConflictingReservationModel conflictReservation = dineConfirmModel.getConflictReservation();
        if (conflictReservation != null) {
            return DineConfirmModelExtKt.toConflictItemRecyclerModel(conflictReservation, this.confirmResourceWrapper, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false));
        }
        return null;
    }

    private final ReservationDateRecyclerModel buildDateRecyclerModel(DineConfirmModel dineConfirmModel) {
        Calendar selectedCalendar = dineConfirmModel.getSelectedCalendar();
        return new ReservationDateRecyclerModel(DineDateTimeResourceWrapper.getDateDayFormattedName$default(this.dateTimeResourceWrapper, selectedCalendar, (String) null, (String) null, 6, (Object) null), this.dateTimeResourceWrapper.getShortMonthCalendar(selectedCalendar), null, 4, null);
    }

    private final PaymentInfoRecyclerModel buildPaymentInfo(String cardImageUrl) {
        Boolean bool = Boolean.TRUE;
        String formattedCreditCardNumber = this.modifyConfirmResourceWrapperImpl.getFormattedCreditCardNumber(getModifySession().getDiningReservationDetails().getCardNumber());
        if (formattedCreditCardNumber == null) {
            formattedCreditCardNumber = this.confirmResourceWrapper.getDummyCreditCardNumber();
        }
        return new PaymentInfoRecyclerModel(null, null, bool, formattedCreditCardNumber, cardImageUrl, 0, 35, null);
    }

    static /* synthetic */ PaymentInfoRecyclerModel buildPaymentInfo$default(ModifyConfirmViewModel modifyConfirmViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return modifyConfirmViewModel.buildPaymentInfo(str);
    }

    private final ReservationInfoRecyclerModel buildReservationInfoRecyclerModel(DineConfirmModel dineConfirmModel) {
        DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        Date reservationDateTime = diningOrder.getItem().getReservationDateTime();
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
        Intrinsics.checkNotNull(reservationDateTime);
        return new ReservationInfoRecyclerModel(dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(reservationDateTime), dineConfirmModel.getSelectedMealType(), dineConfirmModel.getPartySize(), null, null, FinderItemUtils.getExperienceType(dineConfirmModel.getFinderItem(), this.facetCategoryConfig), null, null, null, null, null, 2008, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 cancelReservationLiveData$lambda$0(ModifyConfirmViewModel modifyConfirmViewModel, String str) {
        return new com.disney.wdpro.commons.livedata.a(modifyConfirmViewModel.reservationDetailManager.cancelReservation(str));
    }

    private final Guest createGuestOwner() {
        String phoneNumber;
        List phones;
        GuestDTO.PhoneDTO phoneDTO;
        Avatar avatar;
        List phones2;
        GuestDTO.PhoneDTO phoneDTO2;
        PersonName name;
        p lastName;
        PersonName name2;
        p firstName;
        Guest primaryGuest = getModifySession().getDiningReservationDetails().getPrimaryGuest();
        Guest ownerFromGuests = getModifySession().getDiningItem().getOwnerFromGuests();
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        String id = null;
        Guest.Builder builderSwid = new Guest.Builder().firstName((profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.g("")).lastName((profile == null || (name = profile.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.g("")).swid(this.authenticationManager.getUserSwid());
        String xid = profile != null ? profile.getXid() : null;
        Guest.Builder builderXid = builderSwid.xid(xid != null ? xid : "");
        Intrinsics.checkNotNullExpressionValue(builderXid, "xid(...)");
        Guest.Builder email = GuestBuilderExtensionsKt.setEmail(builderXid, profile != null ? profile.getEmail() : null);
        if (primaryGuest == null || (phones2 = primaryGuest.getPhones()) == null || (phoneDTO2 = (GuestDTO.PhoneDTO) CollectionsKt.firstOrNull(phones2)) == null || (phoneNumber = phoneDTO2.getPhoneNumber()) == null) {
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

    private final void fetchCardContentData() {
        i.d(s1.a(this), g1.b(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        ErrorMessage errorMessageProcessError$default;
        return (eventThrowable == null || (errorMessageProcessError$default = BookingErrorMessageHandler.processError$default(this.bookingErrorMessageHandler, eventThrowable, BookingErrorMessageHandler.BookingFlow.MODS_SUBMIT, null, null, 12, null)) == null) ? BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.INVALID_TX_BOOK_RESPONSE, null, null, 6, null) : errorMessageProcessError$default;
    }

    private final ModifySession getModifySession() {
        return (ModifySession) this.modifySession.getValue();
    }

    public static /* synthetic */ void getUpdateReservationLiveData$dine_ui_release$annotations() {
    }

    public static /* synthetic */ void getUpdateReservationLiveDataRequest$dine_ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModifySession modifySession_delegate$lambda$0(ModifyConfirmViewModel modifyConfirmViewModel) {
        return modifyConfirmViewModel.modifySessionProvider.getModifySession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 updateReservationLiveData$lambda$0(ModifyConfirmViewModel modifyConfirmViewModel, Void r13) {
        Collection collectionEmptyList;
        Guest guestCreateGuestOwner = modifyConfirmViewModel.createGuestOwner();
        int numberOfGuests = modifyConfirmViewModel.getModifySession().getDiningReservationDetails().getPartyMix().getNumberOfGuests();
        DineConfirmModel dineConfirmModel = modifyConfirmViewModel.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        int partySize = dineConfirmModel.getPartySize();
        List guests = modifyConfirmViewModel.getModifySession().getDiningItem().getGuests();
        if (guests != null) {
            collectionEmptyList = new ArrayList();
            for (Object obj : guests) {
                Guest guest = (Guest) obj;
                if (!StringsKt.equals$default(guest != null ? guest.getXid() : null, guestCreateGuestOwner.getXid(), false, 2, (Object) null) && guest != null && !guest.isOwner()) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        List<Guest> mutableList = CollectionsKt.toMutableList(collectionEmptyList);
        if (partySize >= numberOfGuests && mutableList.size() < partySize - 1) {
            List listCreateFakeGuests = DineUtils.createFakeGuests((partySize - mutableList.size()) - 1);
            Intrinsics.checkNotNullExpressionValue(listCreateFakeGuests, "createFakeGuests(...)");
            mutableList.addAll(listCreateFakeGuests);
        } else if (partySize < numberOfGuests && mutableList.size() > partySize - 1) {
            DineUtils.removeExtraGuests(mutableList, numberOfGuests - partySize);
        }
        DineBookingManager dineBookingManager = modifyConfirmViewModel.dineBookingManager;
        DineConfirmModel dineConfirmModel3 = modifyConfirmViewModel.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel3;
        }
        return new com.disney.wdpro.commons.livedata.a(dineBookingManager.updateDiningOrderAndBookAsync(guestCreateGuestOwner, mutableList, dineConfirmModel2.getDiningOrder()));
    }

    @NotNull
    public final r0<Boolean> getConfirmButtonEnabledLiveData$dine_ui_release() {
        return this.confirmButtonEnabledLiveData;
    }

    @NotNull
    /* JADX INFO: renamed from: getModifyConfirmStateLiveData$dine_ui_release, reason: collision with other method in class */
    public final SingleLiveEventMediator<ModifyConfirmState> m366getModifyConfirmStateLiveData$dine_ui_release() {
        return this.modifyConfirmStateLiveData;
    }

    @NotNull
    public final m0<ModifyConfirmRecyclerModelWrapper> getRecyclerModelWrapperLiveData$dine_ui_release() {
        return this.recyclerModelWrapperLiveData;
    }

    @NotNull
    public final r0<String> getRequestCancelReservationLiveData$dine_ui_release() {
        return this.requestCancelReservationLiveData;
    }

    @NotNull
    public final m0<t<DineBookingManager.UpdateDiningOrderAndBookEvent>> getUpdateReservationLiveData$dine_ui_release() {
        return this.updateReservationLiveData;
    }

    @NotNull
    public final r0<Void> getUpdateReservationLiveDataRequest$dine_ui_release() {
        return this.updateReservationLiveDataRequest;
    }

    public final boolean isBackPressHandled() {
        if (Intrinsics.areEqual(this.modifyConfirmStateLiveData.getValue(), ModifyConfirmState.DisplayConfirmLoader.INSTANCE)) {
            return true;
        }
        this.navigator.navigateBackToBeginning();
        return true;
    }

    public final void onConfirmModify() {
        List<Triple<String, Integer, Currency>> listEmptyList;
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        String id = dineConfirmModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        String name = dineConfirmModel2.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel == null || (listEmptyList = addOnsModel.toAnalyticsProductList(true)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        int partySize = dineConfirmModel3.getPartySize();
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel4 = null;
        }
        dineAnalyticsHelper.trackActionModifyConfirmPurchase(id, name, listEmptyList, partySize, dineConfirmModel4.getSelectedCalendar(), 1);
        this.modifyConfirmStateLiveData.setValue(ModifyConfirmState.DisplayConfirmLoader.INSTANCE);
        this.updateReservationLiveDataRequest.setValue((Object) null);
    }

    public final void onFetchCardContent$dine_ui_release(@Nullable CardContentResponse cardContentResponse) {
        List<com.disney.wdpro.commons.adapter.g> listEmptyList;
        String email;
        String phoneNumber;
        GuestDTO.PhoneDTO phoneDTO;
        List phones;
        GuestDTO.PhoneDTO phoneDTO2;
        List emails;
        GuestDTO.EmailDTO emailDTO;
        this.modifyConfirmStateLiveData.setValue(ModifyConfirmState.HideInitialLoader.INSTANCE);
        PaymentInfoRecyclerModel paymentInfoRecyclerModelBuildPaymentInfo = cardContentResponse != null ? buildPaymentInfo(CardPaymentMethodUtils.getCardImageFromCardType(cardContentResponse.getIssuers(), getModifySession().getDiningReservationDetails().getCardType())) : buildPaymentInfo$default(this, null, 1, null);
        Guest ownerFromGuests = getModifySession().getDiningItem().getOwnerFromGuests();
        if (ownerFromGuests == null) {
            ownerFromGuests = createGuestOwner();
        }
        Guest primaryGuest = getModifySession().getDiningReservationDetails().getPrimaryGuest();
        r0<ModifyConfirmRecyclerModelWrapper> r0Var = this.recyclerModelWrapperLiveData;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        ReservationDateRecyclerModel reservationDateRecyclerModelBuildDateRecyclerModel = buildDateRecyclerModel(dineConfirmModel);
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        FacilityDetailsRecyclerModel facilityDetailsRecyclerModel = DineConfirmModelExtKt.toFacilityDetailsRecyclerModel(dineConfirmModel2, this.context);
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        ReservationInfoRecyclerModel reservationInfoRecyclerModelBuildReservationInfoRecyclerModel = buildReservationInfoRecyclerModel(dineConfirmModel3);
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
            listEmptyList = addOnsModel != null ? addOnsModel.toModifyConfirmUiModels(this.addOnSummaryResourceWrapperImpl) : null;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String primaryContactText = this.modifyConfirmResourceWrapperImpl.getPrimaryContactText();
        ConfirmResourceWrapper confirmResourceWrapper = this.confirmResourceWrapper;
        String firstName = ownerFromGuests.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String lastName = ownerFromGuests.getLastName();
        ReservationContactElementViewBinder.Model model = new ReservationContactElementViewBinder.Model(primaryContactText, confirmResourceWrapper.getFormattedFullName(firstName, lastName == null ? "" : lastName));
        List<com.disney.wdpro.commons.adapter.g> list = listEmptyList;
        String emailText = this.modifyConfirmResourceWrapperImpl.getEmailText();
        if (primaryGuest == null || (emails = primaryGuest.getEmails()) == null || (emailDTO = (GuestDTO.EmailDTO) CollectionsKt.firstOrNull(emails)) == null || (email = emailDTO.getEmailAddress()) == null) {
            Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
            email = profile != null ? profile.getEmail() : null;
        }
        ReservationContactElementViewBinder.Model model2 = new ReservationContactElementViewBinder.Model(emailText, email);
        String phoneNumberText = this.modifyConfirmResourceWrapperImpl.getPhoneNumberText();
        ModifyConfirmResourceWrapper modifyConfirmResourceWrapper = this.modifyConfirmResourceWrapperImpl;
        if (primaryGuest == null || (phones = primaryGuest.getPhones()) == null || (phoneDTO2 = (GuestDTO.PhoneDTO) CollectionsKt.firstOrNull(phones)) == null || (phoneNumber = phoneDTO2.getPhoneNumber()) == null) {
            List phones2 = ownerFromGuests.getPhones();
            phoneNumber = (phones2 == null || (phoneDTO = (GuestDTO.PhoneDTO) CollectionsKt.firstOrNull(phones2)) == null) ? null : phoneDTO.getPhoneNumber();
            if (phoneNumber == null) {
                phoneNumber = "";
            }
        }
        String formattedPhoneNumber = modifyConfirmResourceWrapper.getFormattedPhoneNumber(phoneNumber);
        if (formattedPhoneNumber == null) {
            formattedPhoneNumber = "";
        }
        ReservationContactElementViewBinder.Model model3 = new ReservationContactElementViewBinder.Model(phoneNumberText, formattedPhoneNumber);
        ConflictItemRecyclerModel conflictItemRecyclerModelBuildConflictItemRecyclerModel = buildConflictItemRecyclerModel();
        Boolean bool = (Boolean) this.confirmButtonEnabledLiveData.getValue();
        r0Var.setValue(new ModifyConfirmRecyclerModelWrapper(reservationDateRecyclerModelBuildDateRecyclerModel, facilityDetailsRecyclerModel, reservationInfoRecyclerModelBuildReservationInfoRecyclerModel, list, model, model2, model3, paymentInfoRecyclerModelBuildPaymentInfo, conflictItemRecyclerModelBuildConflictItemRecyclerModel, new GuestPoliciesRecyclerModel(bool != null ? bool.booleanValue() : false)));
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA.ActionsListener
    public void onGuestPoliciesCheckChanged(boolean checked) {
        this.confirmButtonEnabledLiveData.setValue(Boolean.valueOf(checked));
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA.ActionsListener
    public void onPaymentViewAttached() {
    }

    public final void onRetryModify() {
        onConfirmModify();
    }

    public final void onUpdateReservation$dine_ui_release(@NotNull t<DineBookingManager.UpdateDiningOrderAndBookEvent> responseEvent) {
        DiningItem diningItem;
        String id;
        Intrinsics.checkNotNullParameter(responseEvent, "responseEvent");
        DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent = (DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload();
        DineConfirmModel dineConfirmModel = null;
        if (updateDiningOrderAndBookEvent == null || !updateDiningOrderAndBookEvent.isSuccess()) {
            DineCrashHelper dineCrashHelper = this.dineCrashHelper;
            DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent2 = (DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload();
            dineCrashHelper.recordModifyReservationDetailsErrorEvent(updateDiningOrderAndBookEvent2 != null ? updateDiningOrderAndBookEvent2.getThrowable() : null, (String) null, this.modifySessionProvider.getModifySession().getDiningItem(), "modifyConfirmStateLiveData", "ModifyConfirmViewModel");
            DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent3 = (DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload();
            ErrorMessage errorMessage = getErrorMessage(updateDiningOrderAndBookEvent3 != null ? updateDiningOrderAndBookEvent3.getThrowable() : null);
            this.modifyConfirmStateLiveData.setValue(ModifyConfirmState.HideConfirmLoader.INSTANCE);
            this.modifyConfirmStateLiveData.setValue(new ModifyConfirmState.Error(errorMessage.getTitle(), errorMessage.getBody(), false));
            return;
        }
        List listMutableListOf = CollectionsKt.mutableListOf(new Guest[]{((DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload()).getGuestOwner()});
        List<Guest> participants = ((DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload()).getParticipants();
        if (participants != null) {
            listMutableListOf.addAll(participants);
        }
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        this.updatedDiningItem = DineItineraryCacheUtilKt.createUpdatedDiningItem(dineConfirmModel2, this.modifySessionProvider.getModifySession(), listMutableListOf, getModifySession().getAddOnsModel());
        ItineraryItem diningItem2 = this.modifySessionProvider.getModifySession().getDiningItem();
        DineItineraryCacheManager dineItineraryCacheManager = this.dineItineraryCacheManager;
        ItineraryItem itineraryItem = this.updatedDiningItem;
        if (itineraryItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedDiningItem");
            itineraryItem = null;
        }
        dineItineraryCacheManager.updateItineraryItem(diningItem2, itineraryItem);
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        DineConfirmConflictingReservationModel conflictReservation = dineConfirmModel3.getConflictReservation();
        if (conflictReservation != null && (id = conflictReservation.getId()) != null) {
            this.dineItineraryCacheManager.softDeleteItineraryItem(id);
            if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineCancellation"), false)) {
                r0<String> r0Var = this.requestCancelReservationLiveData;
                if (StringsKt.contains$default(id, ";", false, 2, (Object) null)) {
                    id = id.substring(0, StringsKt.indexOf$default(id, ";", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(id, "substring(...)");
                }
                r0Var.setValue(id);
            }
        }
        this.modifyConfirmStateLiveData.setValue(ModifyConfirmState.HideConfirmLoader.INSTANCE);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DiningItem diningItem3 = this.updatedDiningItem;
        if (diningItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedDiningItem");
            diningItem3 = null;
        }
        ModifySession modifySession = getModifySession();
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel4 = null;
        }
        dineAnalyticsHelper.trackStateModifyDineConfirmation(diningItem2, diningItem3, modifySession, dineConfirmModel4);
        DineCrashHelper dineCrashHelper2 = this.dineCrashHelper;
        DiningItem diningItem4 = this.updatedDiningItem;
        if (diningItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedDiningItem");
            diningItem4 = null;
        }
        dineCrashHelper2.recordSubmitOrderSuccessEvent(diningItem4, true);
        ModifyConfirmNavigator modifyConfirmNavigator = this.navigator;
        DiningItem diningItem5 = this.updatedDiningItem;
        if (diningItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedDiningItem");
            diningItem = null;
        } else {
            diningItem = diningItem5;
        }
        DiningItem diningItem6 = this.updatedDiningItem;
        if (diningItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updatedDiningItem");
            diningItem6 = null;
        }
        String diningAsset = diningItem6.getDiningAsset();
        DineConfirmModel dineConfirmModel5 = this.dineConfirmModel;
        if (dineConfirmModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel5 = null;
        }
        DiningItemsOrder diningItemsOrder = dineConfirmModel5.getDiningItemsOrder();
        DineBookingManager.UpdateDiningOrderAndBookEvent updateDiningOrderAndBookEvent4 = (DineBookingManager.UpdateDiningOrderAndBookEvent) responseEvent.getPayload();
        DineOrderConfirmation payload = updateDiningOrderAndBookEvent4 != null ? updateDiningOrderAndBookEvent4.getPayload() : null;
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.service.business.dining.DineOrderConfirmation");
        DineConfirmModel dineConfirmModel6 = this.dineConfirmModel;
        if (dineConfirmModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel = dineConfirmModel6;
        }
        modifyConfirmNavigator.toConfirmationScreen(diningItem, diningAsset, diningItemsOrder, payload, dineConfirmModel.getCompletionDeepLink());
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA.ActionsListener
    public void onViewGuestPolicies() {
        this.dineAnalyticsHelper.trackActionReviewConfirmGuestPolicies();
        ModifyConfirmNavigator modifyConfirmNavigator = this.navigator;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        modifyConfirmNavigator.toGuestPolicies(new GuestPoliciesModel(DiningOrderExtensionsKt.getGuestPolicyModelList(diningOrder)));
    }

    public final void startFlow(@NotNull DineConfirmModel dineConfirmModel) {
        List<Triple<String, Integer, Currency>> listEmptyList;
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        this.modifyConfirmStateLiveData.setValue(ModifyConfirmState.InitialLoader.INSTANCE);
        this.dineConfirmModel = dineConfirmModel;
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel != null) {
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            addOnsModel.setDiningOrderItem(diningOrder != null ? diningOrder.getItem() : null);
        }
        Boolean bool = (Boolean) this.confirmButtonEnabledLiveData.getValue();
        if (bool != null) {
            this.confirmButtonEnabledLiveData.setValue(bool);
        }
        fetchCardContentData();
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DiningItem diningItem = getModifySession().getDiningItem();
        ModifyFlowAddOnsModel addOnsModel2 = getModifySession().getAddOnsModel();
        if (addOnsModel2 == null || (listEmptyList = addOnsModel2.toAnalyticsProductList(true)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        dineAnalyticsHelper.trackStateReviewConfirmModifyReservation(diningItem, dineConfirmModel, listEmptyList);
    }

    @NotNull
    public final m0<ModifyConfirmState> getModifyConfirmStateLiveData$dine_ui_release() {
        return this.modifyConfirmStateLiveData;
    }
}
