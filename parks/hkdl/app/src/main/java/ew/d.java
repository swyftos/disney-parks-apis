package ew;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileServiceProvider;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.manager.HKDLProfileManager;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dash.dash_secure.h;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import h10.l;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0085\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJQ\u0010'\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00172\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00172\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J'\u0010B\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020\u00152\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010?H\u0016¢\u0006\u0004\bB\u0010CJ%\u0010G\u001a\u00020F2\u0006\u0010\u001e\u001a\u00020\u00152\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D0?H\u0017¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020I2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\bM\u0010NJ!\u0010Q\u001a\u00020P2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0017¢\u0006\u0004\bT\u0010UJ\u0017\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020\u0015H\u0016¢\u0006\u0004\bT\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\\\u0010]J\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020_0^2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b`\u0010aJ#\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0^0b2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\bc\u0010dJ\u0010\u0010e\u001a\u00020\u001cH\u0096@¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\u001cH\u0096@¢\u0006\u0004\bg\u0010fJ\u0017\u0010i\u001a\u00020h2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\bi\u0010jJ!\u0010l\u001a\u00020k2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bl\u0010mJ!\u0010o\u001a\u00020n2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bo\u0010pR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010uR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010vR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010w\u001a\u0004\bx\u0010yR\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001¨\u0006\u0086\u0001"}, d2 = {"Lew/d;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "Lpv/c;", "ajoAuthListener", "Lpv/a;", "brazeOAuthListener", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lh10/l;", "screenReporterOAuthListener", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "identityGuest", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;Lpv/c;Lpv/a;Ljava/util/Optional;Lh10/l;Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;)V", "", "stickyId", "", "e", "(Ljava/lang/String;)V", "logoutUser", "()V", "Lcom/disney/wdpro/service/model/Profile;", "profile", "swid", "Lcom/disney/wdpro/service/model/Address;", "shippingAddress", "billingAddress", "Lcom/disney/wdpro/service/model/Phone;", "mobilePhone", "homePhone", SensitiveDataObfuscator.SharedKeys.EMAIL, "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "updateAccountRequest", "(Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/Phone;Lcom/disney/wdpro/service/model/Phone;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAccountEvent;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatar", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "updateAvatar", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UpdateAvatarEvent;", "Lcom/disney/hkdlprofile/manager/HKDLProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginDataEvent", "(Lcom/disney/hkdlprofile/manager/HKDLProfileManager$LoginDataEvent;)V", "Lcom/disney/hkdlprofile/manager/HKDLProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutDataEvent", "(Lcom/disney/hkdlprofile/manager/HKDLProfileManager$LogoutDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "fetchAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "fetchAllAvatars", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "fetchAllAvatarsTaxonomies", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsTaxonomiesEvent;", "", WebLoginActivity.KEY_JWT, "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "fetchCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CompactProfileDataEvent;", "Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", "jwtClaims", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "fetchJWT", "(Ljava/lang/String;[Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTDataEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "fetchManagedGuestAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchManagedGuestAffiliationEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "fetchProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "chargeAccountId", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "fetchProfileAndPaymentAccounts", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileAndPaymentEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "getJwt", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "jwtTemplateName", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$JWTEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "fetchUserAccessInfo", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "fetchUserIds", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserIdsDataEvent;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getAffiliations", "(Ljava/lang/String;)Ljava/util/EnumSet;", "Lqm0/l;", "getAffiliationsAsync", "(Ljava/lang/String;)Lqm0/l;", "getProfileAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAggregatedProfileAsync", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "getUpdatedAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$GetUpdateAffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "loadPaymentAndAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$PaymentPlusAffiliationsEvent;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "loadUserAffiliationsData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "Landroid/content/Context;", "Lcom/squareup/otto/StickyEventBus;", "Lpv/c;", "Lpv/a;", "Ljava/util/Optional;", "Lh10/l;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getIdentityGuest", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "", "idList", "Ljava/util/Set;", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "hkdlProfileServiceProvider", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "getAggregatedProfile", "()Lcom/disney/wdpro/service/model/Profile;", "aggregatedProfile", "getProfile", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements ProfileManager {
    private final pv.c ajoAuthListener;
    private final pv.a brazeOAuthListener;
    private final StickyEventBus bus;
    private final Context context;
    private final Optional<h> dashSecureManager;
    private final HKDLProfileServiceProvider hkdlProfileServiceProvider;
    private Set<String> idList;
    private final IdentityGuest identityGuest;
    private final l screenReporterOAuthListener;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/Profile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.model.HKDLProfileManagerImpl$aggregatedProfile$1", f = "HKDLProfileManagerImpl.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Profile>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    d dVar = d.this;
                    this.label = 1;
                    obj = dVar.getAggregatedProfileAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Profile) obj;
            } catch (IdentityException unused) {
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Profile> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"ew/d$c", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", "", "p0", "", "onSuccess", "(Ljava/lang/String;)V", "onFailure", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class c implements HKDLDAPICallInterface {
        c() {
        }

        @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
        public void onFailure(String p0) {
            LogInstrumentation.w("HKDLProfileManagerImpl", "Logout message: " + p0);
        }

        @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
        public void onSuccess(String p0) {
            LogInstrumentation.i("HKDLProfileManagerImpl", "Logout message: " + p0);
        }
    }

    /* JADX INFO: renamed from: ew.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/Profile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.model.HKDLProfileManagerImpl$profile$1", f = "HKDLProfileManagerImpl.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0071d extends SuspendLambda implements Function2<p0, Continuation<? super Profile>, Object> {
        int label;

        C0071d(Continuation<? super C0071d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0071d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            d dVar = d.this;
            this.label = 1;
            Object profileAsync = dVar.getProfileAsync(this);
            return profileAsync == coroutine_suspended ? coroutine_suspended : profileAsync;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Profile> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(Context context, StickyEventBus stickyEventBus, HKDLProfileConfiguration hKDLProfileConfiguration, pv.c cVar, pv.a aVar, Optional<h> optional, l lVar, IdentityGuest identityGuest) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hkdlProfileConfiguration");
        Intrinsics.checkNotNullParameter(cVar, "ajoAuthListener");
        Intrinsics.checkNotNullParameter(aVar, "brazeOAuthListener");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(lVar, "screenReporterOAuthListener");
        this.context = context;
        this.bus = stickyEventBus;
        this.ajoAuthListener = cVar;
        this.brazeOAuthListener = aVar;
        this.dashSecureManager = optional;
        this.screenReporterOAuthListener = lVar;
        this.identityGuest = identityGuest;
        this.idList = SetsKt.emptySet();
        this.hkdlProfileServiceProvider = hKDLProfileConfiguration.getHkdllProfileServiceProvider();
        stickyEventBus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(d dVar, ProfileManager.LoginDataEvent loginDataEvent) {
        dVar.bus.postSticky(loginDataEvent, dVar.idList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, ProfileManager.LogoutDataEvent logoutDataEvent) {
        dVar.bus.postSticky(logoutDataEvent, dVar.idList);
    }

    public final void e(String stickyId) {
        Intrinsics.checkNotNullParameter(stickyId, "stickyId");
        this.idList = SetsKt.plus(this.idList, stickyId);
    }

    public ProfileManager.FetchAffiliationEvent fetchAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.FetchAllAvatarsEvent fetchAllAvatars() {
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.FetchAllAvatarsTaxonomiesEvent fetchAllAvatarsTaxonomies() {
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.CompactProfileDataEvent fetchCompactProfile(String swid, String[] jwt) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    @Deprecated(message = "use fetchCompactProfile instead, with JWT param being the name(s) of tokens.")
    public ProfileManager.JWTDataEvent fetchJWT(String swid, UserApiClient.JwtClaim[] jwtClaims) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(jwtClaims, "jwtClaims");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.FetchManagedGuestAffiliationEvent fetchManagedGuestAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.ProfileDataEvent fetchProfile(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.ProfileAndPaymentEvent fetchProfileAndPaymentAccounts(String swid, String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.FetchUserAccessEvent fetchUserAccessInfo() {
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.UserIdsDataEvent fetchUserIds(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public qm0.l<EnumSet<Affiliations.Affiliation.AffiliationType>> getAffiliationsAsync(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public Profile getAggregatedProfile() {
        return (Profile) i.f((CoroutineContext) null, new b(null), 1, (Object) null);
    }

    public Object getAggregatedProfileAsync(Continuation<? super Profile> continuation) {
        return getProfileAsync(continuation);
    }

    public IdentityGuest getIdentityGuest() {
        return this.identityGuest;
    }

    @Deprecated(message = "use getJwt(String jwtTemplateName) instead")
    public ProfileManager.JWTEvent getJwt() {
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public Profile getProfile() {
        try {
            return (Profile) i.f((CoroutineContext) null, new C0071d(null), 1, (Object) null);
        } catch (Exception unused) {
            return null;
        }
    }

    public Object getProfileAsync(Continuation<? super Profile> continuation) {
        HKDLAvatar hKDLAvatar = this.hkdlProfileServiceProvider.getHKDLAvatar(this.context);
        HKDLUserProfile hKDLUserProfile = this.hkdlProfileServiceProvider.getHKDLUserProfile(this.context);
        HashMap map = new HashMap();
        map.put(Avatar.AvatarMedia.CHARACTER_EXTRA_SMALL.getKey(), new Media(hKDLAvatar.getCharacterSmall()));
        map.put(Avatar.AvatarMedia.CHARACTER_BANNER_MOBILE.getKey(), new Media(hKDLAvatar.getCharacterBannerMobile()));
        map.put(Avatar.AvatarMedia.AVATAR_POP_CIRCLE.getKey(), new Media(hKDLAvatar.getCharacterCircle()));
        return new Profile((String) null, (String) null, (String) null, (String) null, hKDLUserProfile.getEmail(), (String) null, (String) null, (String) null, new PersonName("", hKDLUserProfile.getFirstname(), "", hKDLUserProfile.getLastname(), ""), (List) null, (List) null, (String) null, new Avatar(hKDLUserProfile.getAvatar(), hKDLUserProfile.getAvatar(), map), (String) null, (AgeBand) null, (List) null, ProfileData.LoginType.EMAIL, (String) null, (HashSet) null, (Boolean) null, 524288, (DefaultConstructorMarker) null);
    }

    public ProfileManager.GetUpdateAffiliationsEvent getUpdatedAffiliations(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.PaymentPlusAffiliationsEvent loadPaymentAndAffiliationsData(String swid, String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.AffiliationsEvent loadUserAffiliationsData(String swid, String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public void logoutUser() {
        this.hkdlProfileServiceProvider.sendSignOut(this.context, new c());
    }

    @Subscribe
    public final void onLoginDataEvent(HKDLProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            this.ajoAuthListener.a();
            this.brazeOAuthListener.onLogin();
            this.screenReporterOAuthListener.onLogin();
            final ProfileManager.LoginDataEvent loginDataEvent2 = new ProfileManager.LoginDataEvent();
            loginDataEvent2.setResult(loginDataEvent.getPayload());
            loginDataEvent2.setAccountLocked(loginDataEvent.isAccountLocked());
            loginDataEvent2.setAccountSecurityLocked(loginDataEvent.isAccountSecurityLocked());
            loginDataEvent2.setGatedAgeBand(loginDataEvent.isGatedAgeBand());
            loginDataEvent2.setWrongCredentials(loginDataEvent.hasWrongCredentials());
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ew.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.c(this.a, loginDataEvent2);
                }
            });
        }
    }

    @Subscribe
    public final void onLogoutDataEvent(HKDLProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        if (logoutDataEvent.isSuccess()) {
            this.ajoAuthListener.b();
            this.brazeOAuthListener.onLogout();
            this.screenReporterOAuthListener.onLogout();
            final ProfileManager.LogoutDataEvent logoutDataEvent2 = new ProfileManager.LogoutDataEvent();
            Void payload = logoutDataEvent.getPayload();
            if (payload != null) {
                logoutDataEvent2.setResult(payload);
            }
            logoutDataEvent2.setResult(logoutDataEvent.isSuccess());
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ew.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.d(this.a, logoutDataEvent2);
                }
            });
        }
    }

    public ProfileManager.UpdateAccountEvent updateAccountRequest(Profile profile, String swid, Address shippingAddress, Address billingAddress, Phone mobilePhone, Phone homePhone, String email) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(swid, "swid");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.UpdateAvatarEvent updateAvatar(String swid, UiAvatar avatar) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }

    public ProfileManager.JWTEvent getJwt(String jwtTemplateName) {
        Intrinsics.checkNotNullParameter(jwtTemplateName, "jwtTemplateName");
        throw new UnsupportedOperationException("This method should not be used in HKDL");
    }
}
