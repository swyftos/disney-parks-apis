package com.disney.wdpro.profile_ui.manager;

import android.accounts.AuthenticatorException;
import android.os.Looper;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.profile_ui.utils.ProfileUtils;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserErrorHandler;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileAvatar;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.util.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010#\u001a\n \"*\u0004\u0018\u00010!0!2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00101\u001a\u0002002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b4\u00105J'\u00109\u001a\u0002082\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J%\u0010>\u001a\u00020=2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;06H\u0017¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\bA\u0010BJ\u0017\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020\u001eH\u0016¢\u0006\u0004\bA\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020H2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bI\u0010JJ!\u0010L\u001a\u00020K2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bL\u0010MJ!\u0010O\u001a\u00020N2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u000200H\u0016¢\u0006\u0004\bT\u0010UJQ\u0010^\u001a\u00020]2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010X\u001a\u0004\u0018\u00010V2\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010[\u001a\u0004\u0018\u00010Y2\b\u0010\\\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010c\u001a\u00020b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020k2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bo\u0010pJ\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bq\u0010rJ1\u0010t\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020. \"*\n\u0012\u0004\u0012\u00020.\u0018\u00010-0-0s2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020v2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bw\u0010xJ\u0010\u0010y\u001a\u00020%H\u0096@¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u00020%H\u0096@¢\u0006\u0004\b{\u0010zR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010|R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010}R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010~R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u007fR\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0080\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0081\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0082\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0083\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0084\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0085\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0086\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0087\u0001R\u0018\u0010&\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008b\u0001\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u0089\u0001R\u001a\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "profileManagerAsyncApiCalls", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "paymentApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "cache", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/service/business/PaymentApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/identity/IdentityManager;Lcom/disney/wdpro/midichlorian/InvocationCache;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/service/business/AgeBandManager;Lkotlinx/coroutines/l0;)V", "", "swid", "chargeAccountId", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "kotlin.jvm.PlatformType", "getPaymentAccounts", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/CompactProfile;", "compactProfile", "mergeWithCompactProfile", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/service/model/CompactProfile;)Lcom/disney/wdpro/service/model/Profile;", "fetchAndCacheProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", AnalyticsConstants.AFFILIATIONS, "", "postAffiliationsAnalytic", "(Ljava/util/EnumSet;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "fetchProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "", "jwt", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "fetchCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", "jwtClaims", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "fetchJWT", "(Ljava/lang/String;[Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "getJwt", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "jwtTemplateName", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "fetchUserAccessInfo", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "fetchProfileAndPaymentAccounts", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "loadUserAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "loadPaymentAndAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "fetchUserIds", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "logoutUser", "()V", "Lcom/disney/wdpro/service/model/Address;", "shippingAddress", "billingAddress", "Lcom/disney/wdpro/service/model/Phone;", "mobilePhone", "homePhone", "email", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "updateAccountRequest", "(Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Phone;Lcom/disney/wdpro/service/model/Phone;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "uiAvatar", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateAvatar", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "fetchAllAvatars", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "fetchAllAvatarsTaxonomies", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "fetchAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "fetchManagedGuestAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "getAffiliations", "(Ljava/lang/String;)Ljava/util/EnumSet;", "Lxn0/f;", "getAffiliationsAsync", "(Ljava/lang/String;)Lxn0/f;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getUpdatedAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getProfileAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAggregatedProfileAsync", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lkotlinx/coroutines/l0;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "getAggregatedProfile", "aggregatedProfile", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getIdentityGuest", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "identityGuest", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/ProfileManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,499:1\n1563#2:500\n1634#2,3:501\n*S KotlinDebug\n*F\n+ 1 ProfileManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/ProfileManagerImpl\n*L\n326#1:500\n326#1:501,3\n*E\n"})
public final class ProfileManagerImpl implements ProfileManager {

    @NotNull
    private final AffiliationsCache affiliationsCache;

    @NotNull
    private final AgeBandManager ageBandManager;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final IdentityManager identityManager;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final PaymentApiClient paymentApiClient;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @NotNull
    private final ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls;

    @NotNull
    private final UserApiClient userApiClient;

    @NotNull
    private final UserDataStorage userDataStorage;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$getAggregatedProfileAsync$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.manager.ProfileManagerImpl", f = "ProfileManagerImpl.kt", i = {}, l = {414}, m = "getAggregatedProfileAsync", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileManagerImpl.this.getAggregatedProfileAsync(this);
        }
    }

    @Inject
    public ProfileManagerImpl(@NotNull ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, @NotNull UserApiClient userApiClient, @NotNull PaymentApiClient paymentApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull IdentityManager identityManager, @Nullable InvocationCache invocationCache, @NotNull AffiliationsCache affiliationsCache, @NotNull n nVar, @NotNull UserDataStorage userDataStorage, @NotNull k kVar, @NotNull ProfileEnvironment profileEnvironment, @NotNull AgeBandManager ageBandManager, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(profileManagerAsyncApiCalls, "profileManagerAsyncApiCalls");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.profileManagerAsyncApiCalls = profileManagerAsyncApiCalls;
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
        this.authenticationManager = authenticationManager;
        this.identityManager = identityManager;
        this.affiliationsCache = affiliationsCache;
        this.parkAppConfiguration = nVar;
        this.userDataStorage = userDataStorage;
        this.analyticsHelper = kVar;
        this.profileEnvironment = profileEnvironment;
        this.ageBandManager = ageBandManager;
        this.coroutineDispatcher = l0Var;
    }

    private final CompactProfile fetchAndCacheProfile(String swid) throws InterruptedException {
        Object compactProfile = this.userDataStorage.getCompactProfile(CompactProfile.class);
        CompactProfile compactProfile2 = compactProfile instanceof CompactProfile ? (CompactProfile) compactProfile : null;
        if (compactProfile2 != null) {
            postAffiliationsAnalytic(compactProfile2.getCompactAffiliationSummary());
            return compactProfile2;
        }
        Thread.sleep(1000L);
        Object compactProfile3 = this.userDataStorage.getCompactProfile(CompactProfile.class);
        CompactProfile compactProfile4 = compactProfile3 instanceof CompactProfile ? (CompactProfile) compactProfile3 : null;
        if (compactProfile4 != null) {
            postAffiliationsAnalytic(compactProfile4.getCompactAffiliationSummary());
        } else {
            compactProfile4 = null;
        }
        return compactProfile4 == null ? (CompactProfile) kotlinx.coroutines.i.e(this.coroutineDispatcher, new ProfileManagerImpl$fetchAndCacheProfile$3$1(this, swid, null)) : compactProfile4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAffiliationsAsync$lambda$0(ProfileManagerImpl profileManagerImpl, String str, xn0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "observer");
        try {
            EnumSet<Affiliations.Affiliation.AffiliationType> affiliations = profileManagerImpl.getAffiliations(str);
            if (affiliations != null) {
                dVar.onNext(affiliations);
                dVar.onComplete();
            }
        } catch (RuntimeException e) {
            dVar.onError(e);
        }
    }

    private final PaymentAccountsResult getPaymentAccounts(String swid, String chargeAccountId) throws ExecutionException, InterruptedException {
        return this.profileManagerAsyncApiCalls.getPaymentAccounts(swid, chargeAccountId).get();
    }

    private final Profile mergeWithCompactProfile(Profile profile, CompactProfile compactProfile) {
        return new Profile(profile.getEtag(), profile.getUsername(), profile.getDateOfBirth(), profile.getGender(), profile.getEmail(), profile.getLanguagePreference(), profile.getStatus(), profile.getCountryCode(), profile.getName(), profile.getAddresses(), profile.getPhones(), StringUtils.formatDate2(profile.getRegistrationDate()), compactProfile.getAvatar(), compactProfile.getXid(), this.ageBandManager.validate(profile.getAgeBand()), profile.getSubscriptions(), profile.getLoginType(), profile.getCommunicationPreference(), new HashSet(compactProfile.getCompactAffiliationsSubtypes()), (Boolean) null, 524288, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.b("Affiliations", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Global"), TuplesKt.to(AnalyticsConstants.AFFILIATIONS, CollectionsKt.joinToString$default(affiliations, ",", "[", "]", 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.profile_ui.manager.i
            public final Object invoke(Object obj) {
                return ProfileManagerImpl.postAffiliationsAnalytic$lambda$0((Affiliations.Affiliation.AffiliationType) obj);
            }
        }, 24, (Object) null))}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0(Affiliations.Affiliation.AffiliationType affiliationType) {
        return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.profile_ui.manager.g
            public final Object invoke(Object obj) {
                return ProfileManagerImpl.postAffiliationsAnalytic$lambda$0$0((Affiliations.Affiliation.AffiliationSubtype) obj);
            }
        }, 30, (Object) null) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0$0(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
        Intrinsics.checkNotNullParameter(affiliationSubtype, "it");
        return affiliationSubtype.getValue();
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.FetchAffiliationEvent fetchAffiliations(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.FetchAffiliationEvent fetchAffiliationEvent = new ProfileManager.FetchAffiliationEvent();
        try {
            fetchAffiliationEvent.setResult(this.userApiClient.getAffiliations(swid));
            return fetchAffiliationEvent;
        } catch (IOException e) {
            fetchAffiliationEvent.setException(e);
            return fetchAffiliationEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.FetchAllAvatarsEvent fetchAllAvatars() {
        ProfileManager.FetchAllAvatarsEvent fetchAllAvatarsEvent = new ProfileManager.FetchAllAvatarsEvent();
        try {
            List allAvatars = this.userApiClient.getAllAvatars(this.parkAppConfiguration.i());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allAvatars, 10));
            Iterator it = allAvatars.iterator();
            while (it.hasNext()) {
                Object objApply = AvatarUtils.uiAvatarFromAvatar().apply((Avatar) it.next());
                Intrinsics.checkNotNull(objApply);
                arrayList.add((UiAvatar) objApply);
            }
            fetchAllAvatarsEvent.setResult(arrayList);
            return fetchAllAvatarsEvent;
        } catch (IOException e) {
            fetchAllAvatarsEvent.setException(e);
            return fetchAllAvatarsEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.FetchAllAvatarsTaxonomiesEvent fetchAllAvatarsTaxonomies() {
        ProfileManager.FetchAllAvatarsTaxonomiesEvent fetchAllAvatarsTaxonomiesEvent = new ProfileManager.FetchAllAvatarsTaxonomiesEvent();
        try {
            fetchAllAvatarsTaxonomiesEvent.setResult(this.userApiClient.getAvatarTaxonomies());
            return fetchAllAvatarsTaxonomiesEvent;
        } catch (IOException e) {
            fetchAllAvatarsTaxonomiesEvent.setException(e);
            return fetchAllAvatarsTaxonomiesEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.CompactProfileDataEvent fetchCompactProfile(@NotNull String swid, @Nullable String[] jwt) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.CompactProfileDataEvent compactProfileDataEvent = new ProfileManager.CompactProfileDataEvent();
        try {
            compactProfileDataEvent.setResult(this.userApiClient.getCompactProfile(swid, jwt));
            return compactProfileDataEvent;
        } catch (IOException e) {
            compactProfileDataEvent.setException(e);
            return compactProfileDataEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Deprecated(message = "use fetchCompactProfile instead, with JWT param being the name(s) of tokens.")
    @NotNull
    public ProfileManager.JWTDataEvent fetchJWT(@NotNull String swid, @NotNull UserApiClient.JwtClaim[] jwtClaims) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(jwtClaims, "jwtClaims");
        ProfileManager.JWTDataEvent jWTDataEvent = new ProfileManager.JWTDataEvent();
        try {
            jWTDataEvent.setResult(this.userApiClient.getJWT(swid, jwtClaims));
            return jWTDataEvent;
        } catch (IOException e) {
            jWTDataEvent.setException(e);
            return jWTDataEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.FetchManagedGuestAffiliationEvent fetchManagedGuestAffiliations(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.FetchManagedGuestAffiliationEvent fetchManagedGuestAffiliationEvent = new ProfileManager.FetchManagedGuestAffiliationEvent();
        try {
            fetchManagedGuestAffiliationEvent.setResult(this.userApiClient.getManagedGuestsAffiliations(swid, this.profileEnvironment.getSite()));
            return fetchManagedGuestAffiliationEvent;
        } catch (IOException e) {
            fetchManagedGuestAffiliationEvent.setException(e);
            return fetchManagedGuestAffiliationEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.ProfileDataEvent fetchProfile(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.ProfileDataEvent profileDataEvent = new ProfileManager.ProfileDataEvent();
        try {
            Profile profile = this.userApiClient.getProfile(swid);
            ProfileUtils.initializeHomePhone(profile);
            profileDataEvent.setResult(profile);
            return profileDataEvent;
        } catch (IOException e) {
            profileDataEvent.setException(e);
            return profileDataEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public ProfileManager.ProfileAndPaymentEvent fetchProfileAndPaymentAccounts(@NotNull String swid, @Nullable String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.ProfileAndPaymentEvent profileAndPaymentEvent = new ProfileManager.ProfileAndPaymentEvent();
        try {
            profileAndPaymentEvent.setProfile(this.userApiClient.getProfile(swid));
            profileAndPaymentEvent.setResult(this.paymentApiClient.getPaymentAccounts(swid, chargeAccountId));
            return profileAndPaymentEvent;
        } catch (IOException e) {
            profileAndPaymentEvent.setException(e);
            return profileAndPaymentEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.FetchUserAccessEvent fetchUserAccessInfo() {
        ProfileManager.FetchUserAccessEvent fetchUserAccessEvent = new ProfileManager.FetchUserAccessEvent();
        try {
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                fetchUserAccessEvent.setResult(false);
                return fetchUserAccessEvent;
            }
            fetchUserAccessEvent.setSwid(userSwid);
            fetchUserAccessEvent.setAccessToken(this.authenticationManager.getAuthToken("com.disney.android.guest", fetchUserAccessEvent.getSwid(), false));
            fetchUserAccessEvent.setAccessTokenStatus(this.authenticationManager.getAccessTokenStatus(fetchUserAccessEvent.getAccessToken()));
            fetchUserAccessEvent.setResult(true);
            return fetchUserAccessEvent;
        } catch (AuthenticatorException | IOException unused) {
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.UserIdsDataEvent fetchUserIds(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.UserIdsDataEvent userIdsDataEvent = new ProfileManager.UserIdsDataEvent();
        try {
            userIdsDataEvent.setResult(this.userApiClient.getUserIds(swid));
            return userIdsDataEvent;
        } catch (IOException e) {
            userIdsDataEvent.setException(e);
            return userIdsDataEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliations(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new RuntimeException("ProfileManager.getAffiliations() should not be called on the UI Thread");
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> fromCache = this.affiliationsCache.getFromCache(swid);
        if (fromCache != null) {
            return fromCache;
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSet = (EnumSet) getUpdatedAffiliations(swid).getPayload();
        if (enumSet != null) {
            return enumSet;
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSetNoneOf = EnumSet.noneOf(Affiliations.Affiliation.AffiliationType.class);
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
        return enumSetNoneOf;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public xn0.f<EnumSet<Affiliations.Affiliation.AffiliationType>> getAffiliationsAsync(@NotNull final String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        xn0.f<EnumSet<Affiliations.Affiliation.AffiliationType>> fVarE = xn0.f.c(new xn0.c() { // from class: com.disney.wdpro.profile_ui.manager.h
            public final void a(xn0.d dVar) {
                ProfileManagerImpl.getAffiliationsAsync$lambda$0(this.a, swid, dVar);
            }
        }).e(jo0.a.a());
        Intrinsics.checkNotNullExpressionValue(fVarE, "subscribeOn(...)");
        return fVarE;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Nullable
    public Profile getAggregatedProfile() {
        if (this.identityManager.isLoggedIn()) {
            return (Profile) kotlinx.coroutines.i.f((CoroutineContext) null, new ProfileManagerImpl$aggregatedProfile$1(this, null), 1, (Object) null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Nullable
    public Object getAggregatedProfileAsync(@NotNull Continuation<? super Profile> continuation) {
        AnonymousClass1 anonymousClass1;
        Profile profileMergeWithCompactProfile;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object profileAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileAsync);
            anonymousClass1.label = 1;
            profileAsync = getProfileAsync(anonymousClass1);
            if (profileAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileAsync);
        }
        Profile profile = (Profile) profileAsync;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            throw new RuntimeException("Can't get user swid, to fetch aggregate profile");
        }
        CompactProfile compactProfileFetchAndCacheProfile = fetchAndCacheProfile(userSwid);
        if (compactProfileFetchAndCacheProfile == null || (profileMergeWithCompactProfile = mergeWithCompactProfile(profile, compactProfileFetchAndCacheProfile)) == null) {
            throw new RuntimeException("Can't fetch aggregate profile");
        }
        return profileMergeWithCompactProfile;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Nullable
    public IdentityGuest getIdentityGuest() {
        if (this.identityManager.isLoggedIn()) {
            return (IdentityGuest) kotlinx.coroutines.i.f((CoroutineContext) null, new ProfileManagerImpl$identityGuest$1(this, null), 1, (Object) null);
        }
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Deprecated(message = "use getJwt(String jwtTemplateName) instead")
    @NotNull
    public ProfileManager.JWTEvent getJwt() {
        return getJwt("async-messaging");
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Nullable
    public Profile getProfile() {
        if (this.identityManager.isLoggedIn()) {
            return (Profile) kotlinx.coroutines.i.f((CoroutineContext) null, new ProfileManagerImpl$profile$1(this, null), 1, (Object) null);
        }
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Nullable
    public Object getProfileAsync(@NotNull Continuation<? super Profile> continuation) {
        return IdentityManager.getProfile$default(this.identityManager, false, continuation, 1, null);
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.GetUpdateAffiliationsEvent getUpdatedAffiliations(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.GetUpdateAffiliationsEvent getUpdateAffiliationsEvent = new ProfileManager.GetUpdateAffiliationsEvent();
        this.affiliationsCache.cleanCache(swid);
        try {
            EnumSet<Affiliations.Affiliation.AffiliationType> affiliationsSummaryCompact = this.userApiClient.getAffiliationsSummaryCompact(swid);
            this.affiliationsCache.updateCache(swid, affiliationsSummaryCompact);
            getUpdateAffiliationsEvent.setResult(affiliationsSummaryCompact);
            return getUpdateAffiliationsEvent;
        } catch (IOException e) {
            getUpdateAffiliationsEvent.setException(e);
            return getUpdateAffiliationsEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public ProfileManager.PaymentPlusAffiliationsEvent loadPaymentAndAffiliationsData(@NotNull String swid, @Nullable String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.PaymentPlusAffiliationsEvent paymentPlusAffiliationsEvent = new ProfileManager.PaymentPlusAffiliationsEvent();
        try {
            paymentPlusAffiliationsEvent.setPaymentAccounts(getPaymentAccounts(swid, chargeAccountId));
        } catch (InterruptedException e) {
            paymentPlusAffiliationsEvent.setErrorProfile(e);
        } catch (ExecutionException e2) {
            paymentPlusAffiliationsEvent.setErrorProfile(e2.getCause());
        }
        try {
            paymentPlusAffiliationsEvent.setUserAffiliations(this.profileManagerAsyncApiCalls.getAffiliations(swid, AnalyticsConstants.APP_DLR).get());
        } catch (InterruptedException e3) {
            paymentPlusAffiliationsEvent.setErrorUserAffiliations(e3);
        } catch (ExecutionException e4) {
            paymentPlusAffiliationsEvent.setErrorUserAffiliations(e4.getCause());
        }
        try {
            paymentPlusAffiliationsEvent.setGuestAffiliations(this.profileManagerAsyncApiCalls.getManagedGuestsAffiliations(swid, AnalyticsConstants.APP_DLR).get());
        } catch (InterruptedException e5) {
            paymentPlusAffiliationsEvent.setErrorGuestAffiliations(e5);
        } catch (ExecutionException e6) {
            paymentPlusAffiliationsEvent.setErrorGuestAffiliations(e6.getCause());
        }
        try {
            paymentPlusAffiliationsEvent.setAvatarList(this.profileManagerAsyncApiCalls.getAllAvatars().get());
        } catch (InterruptedException e7) {
            paymentPlusAffiliationsEvent.setErrorAvatarList(e7);
        } catch (ExecutionException e8) {
            paymentPlusAffiliationsEvent.setErrorAvatarList(e8.getCause());
        }
        return paymentPlusAffiliationsEvent;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.AffiliationsEvent loadUserAffiliationsData(@NotNull String swid, @Nullable String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.AffiliationsEvent affiliationsEvent = new ProfileManager.AffiliationsEvent();
        try {
            affiliationsEvent.setUserAffiliations(((UserApiClient) this.userApiClient.noCache()).getAffiliations(swid, this.profileEnvironment.getSite()));
        } catch (IOException e) {
            affiliationsEvent.setErrorUserAffiliations(e);
        }
        try {
            affiliationsEvent.setGuestAffiliations(((UserApiClient) this.userApiClient.noCache()).getManagedGuestsAffiliations(swid, this.profileEnvironment.getSite()));
        } catch (IOException e2) {
            affiliationsEvent.setErrorGuestAffiliations(e2);
        }
        try {
            affiliationsEvent.setAvatarList(this.userApiClient.getAllAvatars(this.parkAppConfiguration.i()));
        } catch (IOException e3) {
            affiliationsEvent.setErrorAvatarList(e3);
        }
        return affiliationsEvent;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public void logoutUser() {
        this.identityManager.logout();
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.UpdateAccountEvent updateAccountRequest(@NotNull Profile profile, @NotNull String swid, @Nullable Address shippingAddress, @Nullable Address billingAddress, @Nullable Phone mobilePhone, @Nullable Phone homePhone, @Nullable String email) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileManager.UpdateAccountEvent updateAccountEvent = new ProfileManager.UpdateAccountEvent();
        try {
            this.userApiClient.updateProfile(swid, new ProfileGuestBody.ProfileGuestBodyBuilder(profile).setAddresses(CollectionsKt.listOfNotNull(new Address[]{shippingAddress, billingAddress})).setPhones(CollectionsKt.listOfNotNull(new Phone[]{mobilePhone, homePhone})).setEmail(email).build());
            updateAccountEvent.setResult(true);
            return updateAccountEvent;
        } catch (UserErrorHandler.UserAlreadyExistException e) {
            updateAccountEvent.setException(e);
            updateAccountEvent.setExistingAccount(true);
            return updateAccountEvent;
        } catch (IOException unused) {
            return updateAccountEvent;
        } catch (UserErrorHandler.IncrementalRegistrationKidException e2) {
            updateAccountEvent.setException(e2);
            return updateAccountEvent;
        } catch (UserErrorHandler.InvalidAddressException e3) {
            if (e3.isBillingAddressError()) {
                updateAccountEvent.setInvalidBillingAddress(true);
            }
            if (e3.isShippingAddressError()) {
                updateAccountEvent.setInvalidShippingAddress(true);
            }
            updateAccountEvent.setException(e3);
            return updateAccountEvent;
        } catch (UserErrorHandler.InvalidValueFilthyException e4) {
            updateAccountEvent.setException(e4);
            updateAccountEvent.setInvalidValueFilthy(true);
            return updateAccountEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.UpdateAvatarEvent updateAvatar(@NotNull String swid, @NotNull UiAvatar uiAvatar) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(uiAvatar, "uiAvatar");
        ProfileManager.UpdateAvatarEvent updateAvatarEvent = new ProfileManager.UpdateAvatarEvent();
        try {
            this.userApiClient.updateAvatar(swid, uiAvatar.getId());
            Object objApply = AvatarUtils.avatarFromUiAvatar().apply(uiAvatar);
            Intrinsics.checkNotNull(objApply);
            Avatar avatar = (Avatar) objApply;
            CompactProfile compactProfile = (CompactProfile) this.userDataStorage.getCompactProfile(CompactProfile.class);
            if (compactProfile != null) {
                this.userDataStorage.deleteCompactProfile();
                this.userDataStorage.storeCompactProfile(new CompactProfile(compactProfile.getXid(), new ProfileAvatar(avatar), compactProfile.getFavorites(), compactProfile.getCompactAffiliationsSubtypes(), compactProfile.getJwtEntries()));
            }
            DisneyUser userData = this.userDataStorage.getUserData();
            if (userData != null) {
                Object data = userData.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.disney.wdpro.service.model.UserMinimumProfile");
                UserMinimumProfile userMinimumProfile = (UserMinimumProfile) data;
                userMinimumProfile.setAvatar(avatar);
                userData.setData(userMinimumProfile);
                this.userDataStorage.storeUserData(userData);
            }
            updateAvatarEvent.setResult(true);
            return updateAvatarEvent;
        } catch (IOException e) {
            updateAvatarEvent.setException(e);
            return updateAvatarEvent;
        } catch (JSONException e2) {
            updateAvatarEvent.setException(e2);
            return updateAvatarEvent;
        }
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    @NotNull
    public ProfileManager.JWTEvent getJwt(@NotNull String jwtTemplateName) {
        Intrinsics.checkNotNullParameter(jwtTemplateName, "jwtTemplateName");
        ProfileManager.JWTEvent jWTEvent = new ProfileManager.JWTEvent();
        jWTEvent.setResult(this.authenticationManager.getJwtToken(jwtTemplateName));
        return jWTEvent;
    }
}
