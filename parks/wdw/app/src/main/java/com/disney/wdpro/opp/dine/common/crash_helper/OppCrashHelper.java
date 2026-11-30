package com.disney.wdpro.opp.dine.common.crash_helper;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.common.OppTimeUtils;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DineResponse;
import com.disney.wdpro.opp.dine.service.manager.ErrorResponseEvent;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.base.c0;
import com.google.common.base.y;
import com.google.common.collect.t1;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x4.e;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0090\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0016\u001a\u00020\u00152 \u0010\u001b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0016\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J5\u0010+\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,J3\u00100\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u00152\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010.H\u0002¢\u0006\u0004\b0\u00101J#\u00100\u001a\u00020*2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010.H\u0002¢\u0006\u0004\b0\u00102J=\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010.2\f\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u0001032\u0006\u00105\u001a\u00020\u00152\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020&H\u0002¢\u0006\u0004\b9\u0010:J)\u0010;\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010.2\b\u00106\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b;\u0010<J'\u0010?\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010.2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010C\u001a\u00020*2\u0006\u00105\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\b\u00106\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bC\u0010DJ+\u0010C\u001a\u00020*2\u0006\u00105\u001a\u00020\u00152\n\u00104\u001a\u0006\u0012\u0002\b\u0003032\b\u00106\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bC\u0010EJ!\u0010C\u001a\u00020*2\u0006\u00105\u001a\u00020\u00152\n\u00104\u001a\u0006\u0012\u0002\b\u000303¢\u0006\u0004\bC\u0010FJ#\u0010G\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bI\u0010HJ#\u0010J\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bJ\u0010HJ-\u0010K\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bK\u0010LJ-\u0010M\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bM\u0010LJ-\u0010N\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bN\u0010LJ-\u0010O\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0007¢\u0006\u0004\bO\u0010LJ'\u0010R\u001a\u00020*2\u0006\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u00152\b\u00106\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bR\u0010SJW\u0010V\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010T\u001a\u0004\u0018\u00010\u001d2 \u0010U\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0018\u00010\u00182\b\u0010)\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bV\u0010WJS\u0010Y\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010>\u001a\u00020=2\b\u0010T\u001a\u0004\u0018\u00010\u001d2 \u0010U\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0018\u00010\u00182\u0006\u0010X\u001a\u00020\u0015¢\u0006\u0004\bY\u0010WJ\u0015\u0010Z\u001a\u00020*2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bZ\u0010[J\u001f\u0010^\u001a\u00020*2\b\u0010\\\u001a\u0004\u0018\u00010\u00152\u0006\u0010]\u001a\u00020=¢\u0006\u0004\b^\u0010_J\u001d\u0010b\u001a\u00020*2\u0006\u0010a\u001a\u00020`2\u0006\u0010]\u001a\u00020=¢\u0006\u0004\bb\u0010cJ-\u0010g\u001a\u00020*2\u0006\u0010d\u001a\u00020\u00152\b\b\u0002\u0010e\u001a\u00020!2\n\b\u0002\u00104\u001a\u0004\u0018\u00010fH\u0007¢\u0006\u0004\bg\u0010hJ\u0015\u0010i\u001a\u00020*2\u0006\u0010(\u001a\u00020\u0015¢\u0006\u0004\bi\u0010jJ\u001d\u0010m\u001a\u00020*2\u0006\u0010k\u001a\u00020`2\u0006\u0010l\u001a\u00020\u0015¢\u0006\u0004\bm\u0010nJ\r\u0010o\u001a\u00020*¢\u0006\u0004\bo\u0010pJ\u0015\u0010q\u001a\u00020*2\u0006\u0010]\u001a\u00020=¢\u0006\u0004\bq\u0010[J\r\u0010r\u001a\u00020*¢\u0006\u0004\br\u0010pJ\u001f\u0010s\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bs\u0010tJ\u001f\u0010u\u001a\u00020*2\b\u0010\\\u001a\u0004\u0018\u00010\u00152\u0006\u0010d\u001a\u00020\u0015¢\u0006\u0004\bu\u0010vJ\u0019\u0010y\u001a\u0004\u0018\u00010\u00152\b\u0010x\u001a\u0004\u0018\u00010w¢\u0006\u0004\by\u0010zJ\u0019\u0010}\u001a\u0004\u0018\u00010\u00152\b\u0010|\u001a\u0004\u0018\u00010{¢\u0006\u0004\b}\u0010~J*\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0015\"\u0004\b\u0000\u0010\u007f2\u0010\u0010\u0081\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001f\u0010\u0087\u0001\u001a\u00020*2\r\u0010\u0086\u0001\u001a\b0\u0084\u0001j\u0003`\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0089\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u008a\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008b\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008c\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u008d\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u008e\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u008f\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperSecretConfig;", "secretConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Landroid/content/Context;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperResourceWrapper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperSecretConfig;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "listCartEntry", OppStringUtils.EMPTY_STRING, "concatenateAllCartProducts", "(Ljava/util/Collection;)Ljava/lang/String;", "Lx4/e;", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CartCardRecyclerModelWrapper;", "pairProductCards", "(Lx4/e;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "model", "getMealPeriodMessageText", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;)Ljava/lang/String;", OppStringUtils.EMPTY_STRING, "guestStatus", "translateGuestStatusToRequiredText", "(I)Ljava/lang/String;", "eventType", OppStringUtils.EMPTY_STRING, "throwable", OppCrashHelper.OPP_FACILITY, OppCrashHelper.OPP_CONVERSATION, OppStringUtils.EMPTY_STRING, "recordOppInitializationGenericErrorEvent", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "eventName", OppStringUtils.EMPTY_STRING, "attributes", "recordOppEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/opp/dine/service/manager/ErrorResponseEvent;", "event", "errorTypeAttr", OppCrashHelper.OPP_APP_SESSION, "createMapWithEvent", "(Lcom/disney/wdpro/opp/dine/service/manager/ErrorResponseEvent;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "addGenericThrowable", "()Ljava/lang/Throwable;", "addSwidAndAppSessionId", "(Ljava/util/Map;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "addPropertiesFromSession", "(Ljava/util/Map;Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "getEntityTypeFromFacilityId", "(Ljava/lang/String;)Ljava/lang/String;", "recordMobileRequestErrorEvent", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/service/manager/ErrorResponseEvent;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/service/manager/ErrorResponseEvent;)V", "recordInitializationDinePlanErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "recordInitializationProfileErrorEvent", "recordInitializationErrorEvent", "recordInitializationFetchArrivalWindowsErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "recordInitializationFreezeArrivalWindowsErrorEvent", "recordInitializationVenueNextErrorEvent", "recordInitializationLoadMenuErrorEvent", "failedParameter", "facilityName", "recordMobilePackagingOptionErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "facilityPickUpTimeRecyclerModel", "pairOfProducts", "recordOrderTotalErrorEvent", "(Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;Lx4/e;Ljava/lang/String;)V", OppCrashHelper.OPP_ERROR_TYPE, "recordPaymentErrorEvent", "recordUpsellErrorEvent", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)V", OppCrashHelper.OPP_ERROR_DESCRIPTION, "session", "recordSubmitOrderErrorEvent", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/OppSession;)V", OppStringUtils.EMPTY_STRING, "isCustomApplicability", "recordApplicabilityErrorEvent", "(ZLcom/disney/wdpro/opp/dine/common/OppSession;)V", "orderId", "errorCode", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "recordOrderDetailsInitializationErrorEvent", "(Ljava/lang/String;ILcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "recordDeepLinkFacilityDetailsErrorEvent", "(Ljava/lang/String;)V", OppCrashHelper.OPP_IM_HERE_TAP, "orderUuid", "recordDeepLinkOrderDetailsErrorEvent", "(ZLjava/lang/String;)V", "recordDeepLinkRestaurantsListErrorEvent", "()V", "recordPaymentAuthorizationErrorEvent", "recordOrderNotFoundFromDeepLinkErrorEvent", "recordDinePlanEligibilityErrorEvent", "(Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/common/OppSession;)V", "recordTransitionToImHereErrorEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lgp/x;", "finderItem", "checkFinderItemId", "(Lgp/x;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "checkOppOrderFacilityId", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Ljava/lang/String;", "T", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DineResponse;", "dineResponse", "getConversationId", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DineResponse;)Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "recordHandledException", "(Ljava/lang/Exception;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Landroid/content/Context;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperResourceWrapper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperSecretConfig;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppCrashHelper {

    @NotNull
    public static final String OPP_APP_SESSION = "appSessionId";

    @NotNull
    public static final String OPP_CART_NAME = "OPPCart";

    @NotNull
    public static final String OPP_CHECK_IN = "CheckinError";

    @NotNull
    public static final String OPP_CHECK_IN_ERROR_DESCRIPTION = "CheckinError - Error while transition to I'm here";

    @NotNull
    public static final String OPP_CONVERSATION = "conversationId";

    @NotNull
    public static final String OPP_CUSTOM_APPLICABILITY_ERROR = "CustomApplicabilityError";

    @NotNull
    public static final String OPP_DEEP_LINK_FACILITY_DETAILS_ERROR = "DeepLinkFacilityDetails";

    @NotNull
    public static final String OPP_DEEP_LINK_FACILITY_DETAILS_ERROR_DESCRIPTION = "DeepLinkFacilityDetails - Unable to fetch finder item";

    @NotNull
    public static final String OPP_DEEP_LINK_NAME = "OPPDeepLink";

    @NotNull
    public static final String OPP_DEEP_LINK_ORDER_DETAILS = "DeepLinkOrderDetails";

    @NotNull
    public static final String OPP_DEEP_LINK_ORDER_DETAILS_ERROR_DESCRIPTION = "DeepLinkOrderDetails - Unable to load order detail screen";

    @NotNull
    public static final String OPP_DEEP_LINK_RESTAURANT_LIST = "DeepLinkRestaurantsList";

    @NotNull
    public static final String OPP_DEEP_LINK_RESTAURANT_LIST_ERROR_DESCRIPTION = "DeepLinkRestaurantsList - Unable to load restaurant list";

    @NotNull
    public static final String OPP_DEFAULT_APPLICABILITY_ERROR = "DefaultApplicabilityError";

    @NotNull
    public static final String OPP_DINE_PLAN_ELIGIBILITY = "DinePlanEligibility";

    @NotNull
    public static final String OPP_DINE_PLAN_ELIGIBILITY_ERROR = "Dine plan eligibility error";

    @NotNull
    public static final String OPP_DP_STATE = "dinePlanState";

    @NotNull
    public static final String OPP_ENTITY_TYPE = "entityType";

    @NotNull
    public static final String OPP_ENVIRONMENT = "environment";

    @NotNull
    public static final String OPP_ERROR_CODE = "ErrorCode";

    @NotNull
    public static final String OPP_ERROR_DESCRIPTION = "errorDescription";

    @NotNull
    public static final String OPP_ERROR_EVENT = "MobileOrderRequestError";

    @NotNull
    public static final String OPP_ERROR_EVENT_NAME = "MobileOrder";

    @NotNull
    public static final String OPP_ERROR_MESSAGE = "ErrorMessage";

    @NotNull
    public static final String OPP_ERROR_TYPE = "errorType";

    @NotNull
    public static final String OPP_EVENT = "Mobile_OrderPayPickUp";

    @NotNull
    public static final String OPP_FACILITY = "facilityId";

    @NotNull
    public static final String OPP_IM_HERE_TAP = "imHereTap";

    @NotNull
    public static final String OPP_INITIALIZATION = "Initialization";

    @NotNull
    public static final String OPP_INITIALIZATION_ARRIVAL = "FetchArrivalWindows";

    @NotNull
    public static final String OPP_INITIALIZATION_FREEZE = "FreezeArrivalWindows";

    @NotNull
    public static final String OPP_INITIALIZATION_MENU = "LoadMenu";

    @NotNull
    public static final String OPP_INITIALIZATION_NAME = "OPPInitialization";

    @NotNull
    public static final String OPP_INITIALIZATION_PROFILE = "Profile";

    @NotNull
    public static final String OPP_INITIALIZATION_VENUE_NEXT = "VenueNextInitialization";

    @NotNull
    public static final String OPP_MEAL_PERIOD = "mealPeriod";

    @NotNull
    public static final String OPP_ORDER_DETAILS_NAME = "OPPOrderDetails";

    @NotNull
    public static final String OPP_ORDER_NOT_FOUND_ERROR = "OrderNotFound";

    @NotNull
    public static final String OPP_ORDER_NOT_FOUND_ERROR_DESCRIPTION = "OrderNotFound - There is no order with the matching uuid";

    @NotNull
    public static final String OPP_ORDER_SUMMARY_NAME = "OPPOrderSummary";

    @NotNull
    public static final String OPP_ORDER_TOTAL_TYPE = "OrderTotal";

    @NotNull
    public static final String OPP_PACKAGING_MESSAGE = "Error when trying to display a packaging option";

    @NotNull
    public static final String OPP_PAYMENT_AUTH_ERROR = "PaymentAuthorization";

    @NotNull
    public static final String OPP_PAYMENT_AUTH_ERROR_DESCRIPTION = "PaymentAuthorization - Unable to authorize guest CC";

    @NotNull
    public static final String OPP_PRODUCTS = "products";

    @NotNull
    public static final String OPP_SUBMIT_ORDER = "SubmitOrder";

    @NotNull
    public static final String OPP_UPSELL = "Upsell";

    @NotNull
    public static final String OPP_UPSELL_ERROR = "Error while fetching cart upsell";

    @NotNull
    public static final String OPP_UUID = "orderUUID";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final OppCrashHelperResourceWrapper resourceWrapper;

    @NotNull
    private final OppCrashHelperSecretConfig secretConfig;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public OppCrashHelper(@NotNull o oVar, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull Context context, @NotNull OppCrashHelperResourceWrapper oppCrashHelperResourceWrapper, @NotNull x xVar, @NotNull OppCrashHelperSecretConfig oppCrashHelperSecretConfig, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oppCrashHelperResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oppCrashHelperSecretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.crashHelper = oVar;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.context = context;
        this.resourceWrapper = oppCrashHelperResourceWrapper;
        this.time = xVar;
        this.secretConfig = oppCrashHelperSecretConfig;
        this.authenticationManager = authenticationManager;
    }

    private final Throwable addGenericThrowable() {
        return new Throwable("No Throwable Found! Adding placeholder Throwable");
    }

    private final void addPropertiesFromSession(Map<String, Object> map, OppSession oppSession) {
        String orderUuid = oppSession.getOrderUuid();
        String str = OppStringUtils.EMPTY_STRING;
        if (orderUuid == null) {
            orderUuid = OppStringUtils.EMPTY_STRING;
        }
        map.put(OPP_UUID, orderUuid);
        DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
        map.put(OPP_DP_STATE, translateGuestStatusToRequiredText(dinePlanStatus != null ? dinePlanStatus.getDinePlanGuestStatus() : 0));
        Facility facility = oppSession.getFacility();
        if (facility != null) {
            String mealPeriodName = OppDineUtils.getMealPeriodName(facility);
            Intrinsics.checkNotNullExpressionValue(mealPeriodName, "getMealPeriodName(...)");
            map.put(OPP_MEAL_PERIOD, mealPeriodName);
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            map.put(OPP_FACILITY, id);
        }
        Collection<CartEntry> cartEntries = oppSession.getCartEntries();
        Intrinsics.checkNotNullExpressionValue(cartEntries, "getCartEntries(...)");
        map.put(OPP_PRODUCTS, concatenateAllCartProducts(cartEntries));
        String orderUuid2 = oppSession.getOrderUuid();
        if (orderUuid2 != null) {
            str = orderUuid2;
        }
        map.put(OPP_CONVERSATION, str);
    }

    private final void addSwidAndAppSessionId(Map<String, Object> map, String str) {
        map.put(SWID, a.a(this.authenticationManager));
        if (str == null) {
            str = OppStringUtils.EMPTY_STRING;
        }
        map.put(OPP_APP_SESSION, str);
    }

    private final String concatenateAllCartProducts(Collection<CartEntry> listCartEntry) {
        if (listCartEntry == null || listCartEntry.isEmpty()) {
            return OppStringUtils.EMPTY_STRING;
        }
        if (listCartEntry.size() != 1) {
            return CollectionsKt.joinToString$default(listCartEntry, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.opp.dine.util.crash_helper.a
                public final Object invoke(Object obj) {
                    return OppCrashHelper.concatenateAllCartProducts$lambda$0((CartEntry) obj);
                }
            }, 30, (Object) null);
        }
        String id = ((CartEntry) CollectionsKt.toList(listCartEntry).get(0)).getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence concatenateAllCartProducts$lambda$0(CartEntry cartEntry) {
        Intrinsics.checkNotNullParameter(cartEntry, "it");
        String id = cartEntry.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence concatenateAllCartProducts$lambda$1(CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(cartCardRecyclerModelWrapper, "model");
        String id = cartCardRecyclerModelWrapper.getTitleRecyclerModel().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence concatenateAllCartProducts$lambda$2(CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(cartCardRecyclerModelWrapper, "model");
        String id = cartCardRecyclerModelWrapper.getTitleRecyclerModel().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    private final Map<String, Object> createMapWithEvent(ErrorResponseEvent<?> event, String errorTypeAttr, String appSessionId) {
        HashMap mapT = t1.t();
        mapT.put(OPP_ERROR_TYPE, errorTypeAttr);
        if (event != null) {
            if (event.getErrorCode() > 0) {
                mapT.put(OPP_ERROR_CODE, Integer.valueOf(event.getErrorCode()));
                if (!y.b(event.getErrorMessage())) {
                    mapT.put(OPP_ERROR_DESCRIPTION, event.getErrorMessage());
                }
            } else if (!y.b(event.getErrorMessage())) {
                mapT.put(OPP_ERROR_DESCRIPTION, event.getErrorMessage());
            }
        }
        Intrinsics.checkNotNull(mapT);
        addSwidAndAppSessionId(mapT, appSessionId);
        Intrinsics.checkNotNullExpressionValue(mapT, "apply(...)");
        return mapT;
    }

    static /* synthetic */ Map createMapWithEvent$default(OppCrashHelper oppCrashHelper, ErrorResponseEvent errorResponseEvent, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return oppCrashHelper.createMapWithEvent(errorResponseEvent, str, str2);
    }

    private final String getEntityTypeFromFacilityId(String facilityId) {
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{"="}, false, 0, 6, (Object) null);
        return (d.a(listSplit$default) || listSplit$default.size() < 2) ? OppStringUtils.EMPTY_STRING : (String) listSplit$default.get(1);
    }

    private final String getMealPeriodMessageText(FacilityPickUpTimeRecyclerModel model) {
        String menuValuePickUpTimeFormat = this.resourceWrapper.getMenuValuePickUpTimeFormat();
        String textNow = this.resourceWrapper.getTextNow();
        SimpleDateFormat shortTimeFormatterBasedOnSystemSettingsDestination = OppTimeUtils.getShortTimeFormatterBasedOnSystemSettingsDestination(this.context, this.time);
        String str = model.getPickUpEndTime() == null ? OppStringUtils.EMPTY_STRING : shortTimeFormatterBasedOnSystemSettingsDestination.format(model.getPickUpEndTime());
        if (model.getPickUpStartTime() != null) {
            textNow = shortTimeFormatterBasedOnSystemSettingsDestination.format(model.getPickUpStartTime());
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.US, menuValuePickUpTimeFormat, Arrays.copyOf(new Object[]{textNow, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static /* synthetic */ void recordInitializationDinePlanErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationDinePlanErrorEvent(th, str);
    }

    public static /* synthetic */ void recordInitializationErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationErrorEvent(th, str);
    }

    public static /* synthetic */ void recordInitializationFetchArrivalWindowsErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationFetchArrivalWindowsErrorEvent(th, str, str2);
    }

    public static /* synthetic */ void recordInitializationFreezeArrivalWindowsErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationFreezeArrivalWindowsErrorEvent(th, str, str2);
    }

    public static /* synthetic */ void recordInitializationLoadMenuErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationLoadMenuErrorEvent(th, str, str2);
    }

    public static /* synthetic */ void recordInitializationProfileErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationProfileErrorEvent(th, str);
    }

    public static /* synthetic */ void recordInitializationVenueNextErrorEvent$default(OppCrashHelper oppCrashHelper, Throwable th, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordInitializationVenueNextErrorEvent(th, str, str2);
    }

    private final void recordOppEvent(String eventType, String eventName, Map<String, Object> attributes) {
        attributes.toString();
        if (this.mobileOrderLiveConfigurations.isMobileOrderCrashHelperCustomEventsEnabled()) {
            attributes.put(OPP_ENVIRONMENT, this.secretConfig.getEnvironment());
            this.crashHelper.recordCustomEvent(eventType, eventName, attributes);
        }
    }

    private final void recordOppInitializationGenericErrorEvent(String eventType, Throwable throwable, String facilityId, String conversationId) {
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, eventType);
        if (throwable == null) {
            throwable = addGenericThrowable();
        }
        map.put(OPP_ERROR_DESCRIPTION, c0.e(throwable));
        map.put(OPP_CONVERSATION, conversationId);
        if (facilityId != null) {
            map.put(OPP_FACILITY, facilityId);
        }
        recordOppEvent(map);
    }

    static /* synthetic */ void recordOppInitializationGenericErrorEvent$default(OppCrashHelper oppCrashHelper, String str, Throwable th, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = OppStringUtils.EMPTY_STRING;
        }
        oppCrashHelper.recordOppInitializationGenericErrorEvent(str, th, str2, str3);
    }

    public static /* synthetic */ void recordOrderDetailsInitializationErrorEvent$default(OppCrashHelper oppCrashHelper, String str, int i, ProfileManager.LoginDataEvent loginDataEvent, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            loginDataEvent = null;
        }
        oppCrashHelper.recordOrderDetailsInitializationErrorEvent(str, i, loginDataEvent);
    }

    private final String translateGuestStatusToRequiredText(int guestStatus) {
        if (guestStatus == 0) {
            return "unknown";
        }
        if (guestStatus == 1) {
            return "noDinePlan";
        }
        if (guestStatus == 2) {
            return "zeroBalance";
        }
        if (guestStatus == 3) {
            return "notAccepted";
        }
        if (guestStatus != 4) {
            return guestStatus != 5 ? "none" : "doubleEntitlement";
        }
        return "accepted";
    }

    @Nullable
    public final String checkFinderItemId(@Nullable gp.x finderItem) {
        if (finderItem != null) {
            return finderItem.getId();
        }
        return null;
    }

    @Nullable
    public final String checkOppOrderFacilityId(@Nullable OppOrder oppOrder) {
        if (oppOrder != null) {
            return oppOrder.getFacilityId();
        }
        return null;
    }

    @Nullable
    public final <T> String getConversationId(@Nullable DineResponse<T> dineResponse) {
        if (dineResponse != null) {
            return dineResponse.getConversationId();
        }
        return null;
    }

    public final void recordApplicabilityErrorEvent(boolean isCustomApplicability, @NotNull OppSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        HashMap map = new HashMap();
        String str = isCustomApplicability ? OppCrashHelperErrorTypeAttr.CART_ERROR_APPLICABILITY_CUSTOM : OppCrashHelperErrorTypeAttr.CART_ERROR_APPLICABILITY_DEFAULT;
        String str2 = isCustomApplicability ? OPP_CUSTOM_APPLICABILITY_ERROR : OPP_DEFAULT_APPLICABILITY_ERROR;
        map.put(OPP_ERROR_TYPE, str);
        map.put(OPP_ERROR_DESCRIPTION, str2);
        addPropertiesFromSession(map, session);
        recordOppEvent(OPP_EVENT, "OPPCart", map);
    }

    public final void recordDeepLinkFacilityDetailsErrorEvent(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, OPP_FACILITY);
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_DEEP_LINK_FACILITY_DETAILS_ERROR);
        map.put(OPP_ERROR_DESCRIPTION, OPP_DEEP_LINK_FACILITY_DETAILS_ERROR_DESCRIPTION);
        map.put(OPP_FACILITY, facilityId);
        map.put(OPP_ENTITY_TYPE, getEntityTypeFromFacilityId(facilityId));
        recordOppEvent(OPP_EVENT, OPP_DEEP_LINK_NAME, map);
    }

    public final void recordDeepLinkOrderDetailsErrorEvent(boolean imHereTap, @NotNull String orderUuid) {
        Intrinsics.checkNotNullParameter(orderUuid, "orderUuid");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_DEEP_LINK_ORDER_DETAILS);
        map.put(OPP_ERROR_DESCRIPTION, OPP_DEEP_LINK_ORDER_DETAILS_ERROR_DESCRIPTION);
        map.put(OPP_UUID, orderUuid);
        map.put(OPP_IM_HERE_TAP, Boolean.valueOf(imHereTap));
        map.put(OPP_CONVERSATION, orderUuid);
        recordOppEvent(OPP_EVENT, OPP_DEEP_LINK_NAME, map);
    }

    public final void recordDeepLinkRestaurantsListErrorEvent() {
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_DEEP_LINK_RESTAURANT_LIST);
        map.put(OPP_ERROR_DESCRIPTION, OPP_DEEP_LINK_RESTAURANT_LIST_ERROR_DESCRIPTION);
        recordOppEvent(OPP_EVENT, OPP_DEEP_LINK_NAME, map);
    }

    public final void recordDinePlanEligibilityErrorEvent(@Nullable Throwable throwable, @NotNull OppSession oppSession) {
        String message;
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        HashMap map = new HashMap();
        if (throwable == null || (message = throwable.getMessage()) == null) {
            message = OPP_DINE_PLAN_ELIGIBILITY_ERROR;
        }
        map.put(OPP_ERROR_DESCRIPTION, message);
        map.put(OPP_ERROR_TYPE, OPP_DINE_PLAN_ELIGIBILITY);
        addPropertiesFromSession(map, oppSession);
        recordOppEvent(OPP_EVENT, "OPPCart", map);
    }

    public final void recordHandledException(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.crashHelper.recordHandledException(exception);
    }

    @JvmOverloads
    public final void recordInitializationDinePlanErrorEvent(@Nullable Throwable th) {
        recordInitializationDinePlanErrorEvent$default(this, th, null, 2, null);
    }

    @JvmOverloads
    public final void recordInitializationErrorEvent(@Nullable Throwable th) {
        recordInitializationErrorEvent$default(this, th, null, 2, null);
    }

    @JvmOverloads
    public final void recordInitializationFetchArrivalWindowsErrorEvent(@Nullable Throwable th, @Nullable String str) {
        recordInitializationFetchArrivalWindowsErrorEvent$default(this, th, str, null, 4, null);
    }

    @JvmOverloads
    public final void recordInitializationFreezeArrivalWindowsErrorEvent(@Nullable Throwable th, @Nullable String str) {
        recordInitializationFreezeArrivalWindowsErrorEvent$default(this, th, str, null, 4, null);
    }

    @JvmOverloads
    public final void recordInitializationLoadMenuErrorEvent(@Nullable Throwable th, @Nullable String str) {
        recordInitializationLoadMenuErrorEvent$default(this, th, str, null, 4, null);
    }

    @JvmOverloads
    public final void recordInitializationProfileErrorEvent(@Nullable Throwable th) {
        recordInitializationProfileErrorEvent$default(this, th, null, 2, null);
    }

    @JvmOverloads
    public final void recordInitializationVenueNextErrorEvent(@Nullable Throwable th, @Nullable String str) {
        recordInitializationVenueNextErrorEvent$default(this, th, str, null, 4, null);
    }

    public final void recordMobilePackagingOptionErrorEvent(@NotNull String failedParameter, @NotNull String facilityName, @Nullable String appSessionId) {
        Intrinsics.checkNotNullParameter(failedParameter, "failedParameter");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OppCrashHelperErrorTypeAttr.PACKAGING_DISPLAY_ERROR);
        map.put(OPP_ERROR_DESCRIPTION, OPP_PACKAGING_MESSAGE);
        map.put(OPP_ERROR_MESSAGE, failedParameter + " for " + facilityName);
        addSwidAndAppSessionId(map, appSessionId);
        recordOppEvent(OPP_ERROR_EVENT, "MobileOrder", map);
    }

    public final void recordMobileRequestErrorEvent(@NotNull String errorTypeAttr, @NotNull Throwable throwable, @Nullable String appSessionId) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        HashMap mapT = t1.t();
        mapT.put(OPP_ERROR_TYPE, errorTypeAttr);
        Object objE = c0.e(throwable);
        if (objE == null) {
            objE = addGenericThrowable();
        }
        mapT.put(OPP_ERROR_DESCRIPTION, objE);
        Intrinsics.checkNotNull(mapT);
        addSwidAndAppSessionId(mapT, appSessionId);
        recordOppEvent(OPP_ERROR_EVENT, "MobileOrder", mapT);
    }

    @JvmOverloads
    public final void recordOrderDetailsInitializationErrorEvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        recordOrderDetailsInitializationErrorEvent$default(this, str, 0, null, 6, null);
    }

    public final void recordOrderNotFoundFromDeepLinkErrorEvent() {
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_ORDER_NOT_FOUND_ERROR);
        map.put(OPP_ERROR_DESCRIPTION, OPP_ORDER_NOT_FOUND_ERROR_DESCRIPTION);
        recordOppEvent(OPP_EVENT, OPP_ORDER_DETAILS_NAME, map);
    }

    public final void recordOrderTotalErrorEvent(@Nullable Throwable throwable, @Nullable OppSession oppSession, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> pairOfProducts, @Nullable String conversationId) {
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_ORDER_TOTAL_TYPE);
        if (throwable == null) {
            throwable = addGenericThrowable();
        }
        map.put(OPP_ERROR_DESCRIPTION, c0.e(throwable));
        if (conversationId != null) {
            map.put(OPP_CONVERSATION, conversationId);
        }
        if (oppSession != null) {
            Cart cart = oppSession.getCart();
            String orderUuid = cart != null ? cart.getOrderUuid() : null;
            String str = OppStringUtils.EMPTY_STRING;
            if (orderUuid == null) {
                orderUuid = OppStringUtils.EMPTY_STRING;
            }
            map.put(OPP_UUID, orderUuid);
            DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
            map.put(OPP_DP_STATE, translateGuestStatusToRequiredText(dinePlanStatus != null ? dinePlanStatus.getDinePlanGuestStatus() : 0));
            Facility facility = oppSession.getFacility();
            String id = facility != null ? facility.getId() : null;
            if (id != null) {
                str = id;
            }
            map.put(OPP_FACILITY, str);
            addSwidAndAppSessionId(map, oppSession.getAppSessionId());
        }
        if (facilityPickUpTimeRecyclerModel != null) {
            map.put(OPP_MEAL_PERIOD, getMealPeriodMessageText(facilityPickUpTimeRecyclerModel));
        }
        if (pairOfProducts != null) {
            map.put(OPP_PRODUCTS, concatenateAllCartProducts(pairOfProducts));
        }
        recordOppEvent(OPP_EVENT, "OPPCart", map);
    }

    public final void recordPaymentAuthorizationErrorEvent(@NotNull OppSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_PAYMENT_AUTH_ERROR);
        map.put(OPP_ERROR_DESCRIPTION, OPP_PAYMENT_AUTH_ERROR_DESCRIPTION);
        addPropertiesFromSession(map, session);
        recordOppEvent(OPP_EVENT, OPP_ORDER_SUMMARY_NAME, map);
    }

    public final void recordPaymentErrorEvent(@Nullable Throwable throwable, @NotNull OppSession oppSession, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> pairOfProducts, @NotNull String errorType) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(errorType, OPP_ERROR_TYPE);
        HashMap map = new HashMap();
        if (throwable == null) {
            throwable = addGenericThrowable();
        }
        map.put(OPP_ERROR_DESCRIPTION, c0.e(throwable));
        map.put(OPP_ERROR_TYPE, errorType);
        map.put(OPP_ENVIRONMENT, this.secretConfig.getEnvironment());
        Cart cart = oppSession.getCart();
        String orderUuid = cart != null ? cart.getOrderUuid() : null;
        String str = OppStringUtils.EMPTY_STRING;
        if (orderUuid == null) {
            orderUuid = OppStringUtils.EMPTY_STRING;
        }
        map.put(OPP_UUID, orderUuid);
        DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
        map.put(OPP_DP_STATE, translateGuestStatusToRequiredText(dinePlanStatus != null ? dinePlanStatus.getDinePlanGuestStatus() : 0));
        Facility facility = oppSession.getFacility();
        String id = facility != null ? facility.getId() : null;
        if (id != null) {
            str = id;
        }
        map.put(OPP_FACILITY, str);
        addSwidAndAppSessionId(map, oppSession.getAppSessionId());
        if (facilityPickUpTimeRecyclerModel != null) {
            map.put(OPP_MEAL_PERIOD, getMealPeriodMessageText(facilityPickUpTimeRecyclerModel));
        }
        if (pairOfProducts != null) {
            map.put(OPP_PRODUCTS, concatenateAllCartProducts(pairOfProducts));
        }
        recordOppEvent(OPP_EVENT, OPP_ORDER_SUMMARY_NAME, map);
    }

    public final void recordSubmitOrderErrorEvent(@Nullable String errorDescription, @NotNull OppSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        HashMap map = new HashMap();
        if (errorDescription == null) {
            errorDescription = OppStringUtils.EMPTY_STRING;
        }
        map.put(OPP_ERROR_DESCRIPTION, errorDescription);
        map.put(OPP_ERROR_TYPE, OPP_SUBMIT_ORDER);
        addPropertiesFromSession(map, session);
        recordOppEvent(OPP_EVENT, OPP_INITIALIZATION_NAME, map);
    }

    public final void recordTransitionToImHereErrorEvent(@Nullable String errorDescription, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_CHECK_IN);
        if (errorDescription == null) {
            errorDescription = OPP_CHECK_IN_ERROR_DESCRIPTION;
        }
        map.put(OPP_ERROR_DESCRIPTION, errorDescription);
        map.put(OPP_UUID, orderId);
        recordOppEvent(OPP_EVENT, OPP_ORDER_DETAILS_NAME, map);
    }

    public final void recordUpsellErrorEvent(@NotNull OppSession oppSession) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_UPSELL);
        map.put(OPP_ERROR_DESCRIPTION, OPP_UPSELL_ERROR);
        addPropertiesFromSession(map, oppSession);
        recordOppEvent(OPP_EVENT, "OPPCart", map);
    }

    @JvmOverloads
    public final void recordInitializationDinePlanErrorEvent(@Nullable Throwable throwable, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent$default(this, OPP_DINE_PLAN_ELIGIBILITY, throwable, conversationId, null, 8, null);
    }

    @JvmOverloads
    public final void recordInitializationErrorEvent(@Nullable Throwable throwable, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent$default(this, OPP_INITIALIZATION, throwable, conversationId, null, 8, null);
    }

    @JvmOverloads
    public final void recordInitializationFetchArrivalWindowsErrorEvent(@Nullable Throwable throwable, @Nullable String facilityId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent(OPP_INITIALIZATION_ARRIVAL, throwable, facilityId, conversationId);
    }

    @JvmOverloads
    public final void recordInitializationFreezeArrivalWindowsErrorEvent(@Nullable Throwable throwable, @Nullable String facilityId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent(OPP_INITIALIZATION_FREEZE, throwable, facilityId, conversationId);
    }

    @JvmOverloads
    public final void recordInitializationLoadMenuErrorEvent(@Nullable Throwable throwable, @Nullable String facilityId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent(OPP_INITIALIZATION_MENU, throwable, facilityId, conversationId);
    }

    @JvmOverloads
    public final void recordInitializationProfileErrorEvent(@Nullable Throwable throwable, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent$default(this, OPP_INITIALIZATION_PROFILE, throwable, conversationId, null, 8, null);
    }

    @JvmOverloads
    public final void recordInitializationVenueNextErrorEvent(@Nullable Throwable throwable, @Nullable String facilityId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, OPP_CONVERSATION);
        recordOppInitializationGenericErrorEvent(OPP_INITIALIZATION_VENUE_NEXT, throwable, facilityId, conversationId);
    }

    @JvmOverloads
    public final void recordOrderDetailsInitializationErrorEvent(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        recordOrderDetailsInitializationErrorEvent$default(this, str, i, null, 4, null);
    }

    @JvmOverloads
    public final void recordOrderDetailsInitializationErrorEvent(@NotNull String orderId, int errorCode, @Nullable ProfileManager.LoginDataEvent event) {
        Object objValueOf;
        Throwable throwable;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        HashMap map = new HashMap();
        map.put(OPP_ERROR_TYPE, OPP_INITIALIZATION);
        if (event == null || (throwable = event.getThrowable()) == null || (objValueOf = throwable.getMessage()) == null) {
            objValueOf = Integer.valueOf(errorCode);
        }
        map.put(OPP_ERROR_DESCRIPTION, objValueOf);
        map.put(OPP_CONVERSATION, orderId);
        recordOppEvent(OPP_EVENT, OPP_ORDER_DETAILS_NAME, map);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    private final String concatenateAllCartProducts(e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> pairProductCards) {
        List list;
        String strJoinToString$default;
        List list2;
        List list3;
        CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper;
        CartItemTitleRecyclerModel titleRecyclerModel;
        List list4;
        CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper2;
        CartItemTitleRecyclerModel titleRecyclerModel2;
        String strJoinToString$default2 = OppStringUtils.EMPTY_STRING;
        if (pairProductCards == null || (list4 = (List) pairProductCards.a) == null || list4.size() != 1) {
            if (d.a(pairProductCards != null ? (List) pairProductCards.a : null)) {
                strJoinToString$default = OppStringUtils.EMPTY_STRING;
            } else if (pairProductCards == null || (list = (List) pairProductCards.a) == null) {
                strJoinToString$default = null;
            } else {
                strJoinToString$default = CollectionsKt.joinToString$default(list, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.opp.dine.util.crash_helper.b
                    public final Object invoke(Object obj) {
                        return OppCrashHelper.concatenateAllCartProducts$lambda$1((CartCardRecyclerModelWrapper) obj);
                    }
                }, 30, (Object) null);
            }
        } else {
            List list5 = (List) pairProductCards.a;
            if (list5 == null || (cartCardRecyclerModelWrapper2 = (CartCardRecyclerModelWrapper) list5.get(0)) == null || (titleRecyclerModel2 = cartCardRecyclerModelWrapper2.getTitleRecyclerModel()) == null) {
                strJoinToString$default = null;
            } else {
                strJoinToString$default = titleRecyclerModel2.getId();
            }
        }
        if (pairProductCards == null || (list3 = (List) pairProductCards.b) == null || list3.size() != 1) {
            if (!d.a(pairProductCards != null ? (List) pairProductCards.b : null)) {
                if (pairProductCards == null || (list2 = (List) pairProductCards.b) == null) {
                    strJoinToString$default2 = null;
                } else {
                    strJoinToString$default2 = CollectionsKt.joinToString$default(list2, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.opp.dine.util.crash_helper.c
                        public final Object invoke(Object obj) {
                            return OppCrashHelper.concatenateAllCartProducts$lambda$2((CartCardRecyclerModelWrapper) obj);
                        }
                    }, 30, (Object) null);
                }
            }
        } else {
            List list6 = (List) pairProductCards.b;
            if (list6 == null || (cartCardRecyclerModelWrapper = (CartCardRecyclerModelWrapper) list6.get(0)) == null || (titleRecyclerModel = cartCardRecyclerModelWrapper.getTitleRecyclerModel()) == null) {
                strJoinToString$default2 = null;
            } else {
                strJoinToString$default2 = titleRecyclerModel.getId();
            }
        }
        return strJoinToString$default + strJoinToString$default2;
    }

    private final void recordOppEvent(Map<String, Object> attributes) {
        if (this.mobileOrderLiveConfigurations.isMobileOrderCrashHelperCustomEventsEnabled()) {
            attributes.put(OPP_ENVIRONMENT, this.secretConfig.getEnvironment());
            this.crashHelper.recordCustomEvent(OPP_EVENT, OPP_INITIALIZATION_NAME, attributes);
        }
    }

    public final void recordMobileRequestErrorEvent(@NotNull String errorTypeAttr, @NotNull ErrorResponseEvent<?> event, @Nullable String appSessionId) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        Intrinsics.checkNotNullParameter(event, "event");
        recordOppEvent(OPP_ERROR_EVENT, "MobileOrder", createMapWithEvent(event, errorTypeAttr, appSessionId));
    }

    public final void recordMobileRequestErrorEvent(@NotNull String errorTypeAttr, @NotNull ErrorResponseEvent<?> event) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        Intrinsics.checkNotNullParameter(event, "event");
        recordOppEvent(OPP_ERROR_EVENT, "MobileOrder", createMapWithEvent$default(this, event, errorTypeAttr, null, 4, null));
    }
}
