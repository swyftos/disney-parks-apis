package rrdmyaixwdidvtq;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.fido.Fido;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.Fido2ApiClient;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.EC2Algorithm;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.RSAAlgorithm;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import com.google.android.gms.tasks.Task;
import com.inmobile.InMobileException;
import com.inmobile.InvalidParameterException;
import com.inmobile.auth.InMobileFIDO;
import com.inmobile.auth.InMobileFidoClientException;
import com.inmobile.auth.api.AFAServerApi;
import com.inmobile.auth.api.AuthenticatorSiteConfig;
import com.inmobile.auth.webauthn.AuthenticatorAssertionResponse;
import com.inmobile.auth.webauthn.AuthenticatorAttestationResponse;
import com.inmobile.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.inmobile.auth.webauthn.PublicKeyCredentialDescriptor;
import com.inmobile.auth.webauthn.PublicKeyCredentialParameters;
import com.inmobile.auth.webauthn.PublicKeyCredentialUserEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001OBS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010(J\u0013\u0010+\u001a\u00020*H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J-\u00103\u001a\u00020&2\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020-2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00106R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00107R\"\u0010;\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u00010909088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010BR\"\u0010C\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u00010909088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/activity/result/ActivityResultRegistry;", "activityResultRegistry", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "Lkotlinx/coroutines/Deferred;", "Lcom/inmobile/auth/api/AFAServerApi;", "afaRemoteApi", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "siteConfig", "Lcom/inmobile/auth/FidoSessionStorage;", "fidoContext", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;Landroidx/lifecycle/LifecycleOwner;Landroidx/activity/result/ActivityResultRegistry;Lcom/inmobile/auth/InMobileFIDO$Callback;Lkotlinx/coroutines/Deferred;Lkotlinx/coroutines/Deferred;Lcom/inmobile/auth/FidoSessionStorage;)V", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "creationOptions", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "authenticationMode", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "copyToGoogleCredentialCreationOptions", "(Lcom/inmobile/auth/api/AuthenticatorSiteConfig;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "requestOptions", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialRequestOptions;", "copyToGoogleCredentialRequestOptions", "(Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialRequestOptions;", "Landroidx/activity/result/ActivityResult;", "activityResult", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "extractFidoClientResponse", "(Landroidx/activity/result/ActivityResult;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "", "handleFidoClientAuthenticationResponse", "(Landroidx/activity/result/ActivityResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFidoClientRegistrationResponse", "", "lookupAfaToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userHandle", "passkeyStartAuthentication", "([B)V", "username", "displayName", "passkeyStartRegistration", "([BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)V", "validateUserHandle", "([B)[B", "Lkotlinx/coroutines/Deferred;", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/IntentSenderRequest;", "kotlin.jvm.PlatformType", "authenticationIntentLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/inmobile/auth/CallbackHandler;", "callbackHandler", "Lcom/inmobile/auth/CallbackHandler;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "createCredentialIntentLauncher", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/auth/FidoSessionStorage;", "Lcom/google/android/gms/fido/fido2/Fido2ApiClient;", "gmsFidoClient", "Lcom/google/android/gms/fido/fido2/Fido2ApiClient;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleScope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nLifecycleAwareFidoAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,465:1\n766#2:466\n857#2:467\n858#2:472\n1549#2:473\n1620#2,3:474\n1549#2:477\n1620#2,2:478\n1603#2,9:480\n1855#2:489\n1856#2:491\n1612#2:492\n1622#2:493\n12744#3,2:468\n12744#3,2:470\n1#4:490\n*S KotlinDebug\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent\n*L\n397#1:466\n397#1:467\n397#1:472\n402#1:473\n402#1:474,3\n450#1:477\n450#1:478,2\n454#1:480,9\n454#1:489\n454#1:491\n454#1:492\n450#1:493\n400#1:468,2\n401#1:470,2\n454#1:490\n*E\n"})
public final class C0151 {

    /* JADX INFO: renamed from: Њ040A040A040AЊ040AЊ, reason: contains not printable characters */
    public static int f535040A040A040A040A = 1;

    /* JADX INFO: renamed from: Њ040A040AЊЊ040AЊ, reason: contains not printable characters */
    public static int f536040A040A040A = 0;

    /* JADX INFO: renamed from: Њ040AЊ040AЊ040AЊ, reason: contains not printable characters */
    public static int f537040A040A040A = 2;

    /* JADX INFO: renamed from: ЊЊ040AЊЊ040AЊ, reason: contains not printable characters */
    public static int f538040A040A = 97;

    /* JADX INFO: renamed from: Ю042E042E042EЮЮ042E, reason: contains not printable characters */
    public static final C0160 f539042E042E042E042E = new C0160(null);

    /* JADX INFO: renamed from: Ю042E042EЮЮ042E042E, reason: contains not printable characters */
    private static final C0456.C0457 f540042E042E042E042E = C0456.f1863043E043E;

    /* JADX INFO: renamed from: Ю042E042E042E042EЮ042E, reason: contains not printable characters */
    private final Fido2ApiClient f541042E042E042E042E042E;

    /* JADX INFO: renamed from: Ю042E042EЮ042EЮ042E, reason: contains not printable characters */
    private final Deferred<AuthenticatorSiteConfig> f542042E042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮ042E042EЮ042E, reason: contains not printable characters */
    private final Lifecycle f543042E042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮЮ042EЮ042E, reason: contains not printable characters */
    private final C0089 f544042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮЮЮ042E042E, reason: contains not printable characters */
    private final ActivityResultLauncher<IntentSenderRequest> f545042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042E042E042EЮ042E, reason: contains not printable characters */
    private final CoroutineScope f546042E042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042EЮ042EЮ042E, reason: contains not printable characters */
    private final Deferred<AFAServerApi> f547042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042EЮЮ042E042E, reason: contains not printable characters */
    private final C0136 f548042E042E042E;

    /* JADX INFO: renamed from: ЮЮЮ042E042EЮ042E, reason: contains not printable characters */
    private final C0144 f549042E042E042E;

    /* JADX INFO: renamed from: ЮЮЮЮ042EЮ042E, reason: contains not printable characters */
    private final Context f550042E042E;

    /* JADX INFO: renamed from: ЮЮЮЮЮ042E042E, reason: contains not printable characters */
    private final ActivityResultLauncher<IntentSenderRequest> f551042E042E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίίίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0152 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З04170417З0417ЗЗ, reason: contains not printable characters */
        public final /* synthetic */ AuthenticatorResponse f552041704170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0152(AuthenticatorResponse authenticatorResponse) {
            super(0);
            this.f552041704170417 = authenticatorResponse;
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍЍЍЍ, reason: contains not printable characters */
        public static int m2393040D040D() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040DЍЍЍ, reason: contains not printable characters */
        public static int m2394040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍЍЍЍ, reason: contains not printable characters */
        public static int m2395040D() {
            return 22;
        }

        /* JADX INFO: renamed from: ЍЍЍ040DЍЍЍ, reason: contains not printable characters */
        public static int m2396040D() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            if (((m2395040D() + m2393040D040D()) * m2395040D()) % m2396040D() != m2394040D040D()) {
                int iM2395040D = m2395040D();
                int iM2393040D040D = (iM2395040D * (m2393040D040D() + iM2395040D)) % m2396040D();
            }
            return m2397046F046F046F046F();
        }

        /* JADX INFO: renamed from: ѯ046F046F046F046Fѯѯ, reason: contains not printable characters */
        public final String m2397046F046F046F046F() {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(this.f552041704170417.getClass());
            int iM2395040D = ((m2395040D() + m2393040D040D()) * m2395040D()) % m2396040D();
            m2394040D040D();
            return "Unexpected FIDO2 response type: " + orCreateKotlinClass.getQualifiedName();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίίαίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$passkeyStartAuthentication$1", f = "LifecycleAwareFidoAgent.kt", i = {3}, l = {173, 174, 174, 177, 178}, m = "invokeSuspend", n = {"androidAuthOptions"}, s = {"L$1"})
    @SourceDebugExtension({"SMAP\nLifecycleAwareFidoAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent$passkeyStartAuthentication$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,465:1\n1#2:466\n*E\n"})
    public static final class C0153 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: З04170417041704170417З, reason: contains not printable characters */
        public int f55304170417041704170417;

        /* JADX INFO: renamed from: З0417З041704170417З, reason: contains not printable characters */
        public Object f5540417041704170417;

        /* JADX INFO: renamed from: З0417ЗЗЗЗ0417, reason: contains not printable characters */
        public final /* synthetic */ byte[] f55504170417;

        /* JADX INFO: renamed from: ЗЗ0417041704170417З, reason: contains not printable characters */
        public Object f5560417041704170417;

        /* JADX INFO: renamed from: ЗЗ0417ЗЗЗ0417, reason: contains not printable characters */
        public final /* synthetic */ C0151 f55704170417;

        /* JADX INFO: renamed from: ЗЗЗЗЗЗ0417, reason: contains not printable characters */
        private /* synthetic */ Object f5580417;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίίαίί$ααααίίί, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0154 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: З04170417ЗЗЗ0417, reason: contains not printable characters */
            public final /* synthetic */ String f559041704170417;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0154(String str) {
                super(0);
                this.f559041704170417 = str;
            }

            /* JADX INFO: renamed from: Ѝ040D040D040DЍЍ040D, reason: contains not printable characters */
            public static int m2403040D040D040D040D() {
                return 0;
            }

            /* JADX INFO: renamed from: Ѝ040DЍЍ040DЍ040D, reason: contains not printable characters */
            public static int m2404040D040D040D() {
                return 2;
            }

            /* JADX INFO: renamed from: ЍЍ040D040DЍЍ040D, reason: contains not printable characters */
            public static int m2405040D040D040D() {
                return 28;
            }

            /* JADX INFO: renamed from: ЍЍЍЍ040DЍ040D, reason: contains not printable characters */
            public static int m2406040D040D() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM2405040D040D040D = m2405040D040D040D();
                int iM2406040D040D = (iM2405040D040D040D * (m2406040D040D() + iM2405040D040D040D)) % m2404040D040D040D();
                return m2407046F046F046F();
            }

            /* JADX INFO: renamed from: ѯ046Fѯ046Fѯ046Fѯ, reason: contains not printable characters */
            public final String m2407046F046F046F() {
                int iM2405040D040D040D = ((m2405040D040D040D() + m2406040D040D()) * m2405040D040D040D()) % m2404040D040D040D();
                m2403040D040D040D040D();
                int iM2405040D040D040D2 = ((m2405040D040D040D() + m2406040D040D()) * m2405040D040D040D()) % m2404040D040D040D();
                m2403040D040D040D040D();
                return this.f559041704170417;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0153(byte[] bArr, C0151 c0151, Continuation<? super C0153> continuation) {
            super(2, continuation);
            this.f55504170417 = bArr;
            this.f55704170417 = c0151;
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍЍЍ040D, reason: contains not printable characters */
        public static int m2398040D040D040D() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040DЍЍ040D, reason: contains not printable characters */
        public static int m2399040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍЍЍ040D, reason: contains not printable characters */
        public static int m2400040D040D() {
            return 10;
        }

        /* JADX INFO: renamed from: ЍЍЍ040DЍЍ040D, reason: contains not printable characters */
        public static int m2401040D040D() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0153 c0153 = new C0153(this.f55504170417, this.f55704170417, continuation);
            int iM2400040D040D = ((m2400040D040D() + m2398040D040D040D()) * m2400040D040D()) % m2401040D040D();
            m2399040D040D040D();
            int iM2400040D040D2 = ((m2400040D040D() + m2398040D040D040D()) * m2400040D040D()) % m2401040D040D();
            m2399040D040D040D();
            c0153.f5580417 = obj;
            return c0153;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2400040D040D = m2400040D040D();
            int iM2398040D040D040D = (iM2400040D040D * (m2398040D040D040D() + iM2400040D040D)) % m2401040D040D();
            int iM2400040D040D2 = m2400040D040D();
            int iM2398040D040D040D2 = (iM2400040D040D2 * (m2398040D040D040D() + iM2400040D040D2)) % m2401040D040D();
            return m2402046F046F046F((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00db  */
        /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:49:0x010a  */
        /* JADX WARN: Code duplicated, block: B:50:0x010b  */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0124, code lost:
        
            if (r12 == r0) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            byte[] bArr;
            C0151 c0151;
            AFAServerApi aFAServerApi;
            byte[] bArr2;
            C0151 c0152;
            byte[] bArr3;
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptionsM2371046F046F046F046F;
            C0144 c0144M2390046F;
            C0151 c0153;
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f55304170417041704170417;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    byte[] bArr4 = this.f55504170417;
                    C0151 c0154 = this.f55704170417;
                    Result.Companion companion = Result.Companion;
                    if (bArr4 != null) {
                        c0154.m2373046F046F046F046F(bArr4);
                    }
                    Deferred deferredM2385046F046F046F = C0151.m2385046F046F046F(c0154);
                    this.f5580417 = bArr4;
                    this.f5540417041704170417 = c0154;
                    this.f55304170417041704170417 = 1;
                    Object objAwait = deferredM2385046F046F046F.await(this);
                    if (objAwait != coroutine_suspended) {
                        bArr = bArr4;
                        obj = objAwait;
                        c0151 = c0154;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    C0151 c0155 = (C0151) this.f5540417041704170417;
                    byte[] bArr5 = (byte[]) this.f5580417;
                    ResultKt.throwOnFailure(obj);
                    c0151 = c0155;
                    bArr = bArr5;
                } else {
                    if (i == 2) {
                        aFAServerApi = (AFAServerApi) this.f5560417041704170417;
                        c0151 = (C0151) this.f5540417041704170417;
                        bArr2 = (byte[]) this.f5580417;
                        ResultKt.throwOnFailure(obj);
                        this.f5580417 = bArr2;
                        this.f5540417041704170417 = c0151;
                        this.f5560417041704170417 = null;
                        this.f55304170417041704170417 = 3;
                        obj = aFAServerApi.authenticationStart((String) obj, bArr2, this);
                        if (obj == coroutine_suspended) {
                            c0152 = c0151;
                            bArr3 = bArr2;
                            com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions2 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                            int iM2400040D040D = ((m2400040D040D() + m2398040D040D040D()) * m2400040D040D()) % m2401040D040D();
                            m2399040D040D040D();
                            publicKeyCredentialRequestOptionsM2371046F046F046F046F = C0151.m2371046F046F046F046F(c0152, publicKeyCredentialRequestOptions2);
                            c0144M2390046F = C0151.m2390046F(c0152);
                            this.f5580417 = c0152;
                            this.f5540417041704170417 = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                            this.f55304170417041704170417 = 4;
                            if (c0144M2390046F.m2337040804080408(bArr3, this) != coroutine_suspended) {
                                c0153 = c0152;
                                publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                                Task signPendingIntent = C0151.m2378046F046F(c0153).getSignPendingIntent(publicKeyCredentialRequestOptions);
                                Intrinsics.checkNotNullExpressionValue(signPendingIntent, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                                this.f5580417 = null;
                                this.f5540417041704170417 = null;
                                this.f55304170417041704170417 = 5;
                                obj = TasksKt.await(signPendingIntent, this);
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        c0152 = (C0151) this.f5540417041704170417;
                        bArr3 = (byte[]) this.f5580417;
                        ResultKt.throwOnFailure(obj);
                        int iM2400040D040D2 = m2400040D040D();
                        int iM2398040D040D040D = (iM2400040D040D2 * (m2398040D040D040D() + iM2400040D040D2)) % m2401040D040D();
                        com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions3 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                        int iM2400040D040D3 = ((m2400040D040D() + m2398040D040D040D()) * m2400040D040D()) % m2401040D040D();
                        m2399040D040D040D();
                        publicKeyCredentialRequestOptionsM2371046F046F046F046F = C0151.m2371046F046F046F046F(c0152, publicKeyCredentialRequestOptions3);
                        c0144M2390046F = C0151.m2390046F(c0152);
                        this.f5580417 = c0152;
                        this.f5540417041704170417 = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                        this.f55304170417041704170417 = 4;
                        if (c0144M2390046F.m2337040804080408(bArr3, this) != coroutine_suspended) {
                            c0153 = c0152;
                            publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                            Task signPendingIntent2 = C0151.m2378046F046F(c0153).getSignPendingIntent(publicKeyCredentialRequestOptions);
                            Intrinsics.checkNotNullExpressionValue(signPendingIntent2, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                            this.f5580417 = null;
                            this.f5540417041704170417 = null;
                            this.f55304170417041704170417 = 5;
                            obj = TasksKt.await(signPendingIntent2, this);
                        }
                        return coroutine_suspended;
                    }
                    if (i == 4) {
                        Object obj3 = this.f5540417041704170417;
                        int iM2400040D040D4 = m2400040D040D();
                        int iM2398040D040D040D2 = (iM2400040D040D4 * (m2398040D040D040D() + iM2400040D040D4)) % m2401040D040D();
                        publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj3;
                        c0153 = (C0151) this.f5580417;
                        ResultKt.throwOnFailure(obj);
                        Task signPendingIntent3 = C0151.m2378046F046F(c0153).getSignPendingIntent(publicKeyCredentialRequestOptions);
                        Intrinsics.checkNotNullExpressionValue(signPendingIntent3, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                        this.f5580417 = null;
                        this.f5540417041704170417 = null;
                        this.f55304170417041704170417 = 5;
                        obj = TasksKt.await(signPendingIntent3, this);
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                obj2 = Result.constructor-impl((PendingIntent) obj);
                C0151 c0156 = this.f55704170417;
                InMobileFidoClientException inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                if (inMobileFidoClientException != null) {
                    String message = inMobileFidoClientException.getMessage();
                    if (message == null) {
                        message = "Unspecified error";
                    }
                    String str = "Error while attempting to start authentication negotiation with the server: " + message;
                    C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0154(str));
                    C0136 c0136M2379046F046F046F046F = C0151.m2379046F046F046F046F(c0156);
                    InMobileFidoClientException inMobileFidoClientException2 = inMobileFidoClientException instanceof InMobileFidoClientException ? inMobileFidoClientException : null;
                    if (inMobileFidoClientException2 == null) {
                        inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                    }
                    c0136M2379046F046F046F046F.m22970408040804080408(inMobileFidoClientException2);
                }
                C0151 c0157 = this.f55704170417;
                if (Result.isSuccess-impl(obj2)) {
                    PendingIntent pendingIntent = (PendingIntent) obj2;
                    Intrinsics.checkNotNullExpressionValue(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
                    C0151.m2375046F046F046F046F(c0157).launch(new IntentSenderRequest.Builder(pendingIntent).build());
                }
                return Unit.INSTANCE;
                AFAServerApi aFAServerApi2 = (AFAServerApi) obj;
                int iM2400040D040D5 = m2400040D040D();
                int iM2398040D040D040D3 = (iM2400040D040D5 * (m2398040D040D040D() + iM2400040D040D5)) % m2401040D040D();
                this.f5580417 = bArr;
                this.f5540417041704170417 = c0151;
                this.f5560417041704170417 = aFAServerApi2;
                this.f55304170417041704170417 = 2;
                Object objM2381046F046F046F = C0151.m2381046F046F046F(c0151, this);
                if (objM2381046F046F046F != coroutine_suspended) {
                    byte[] bArr6 = bArr;
                    aFAServerApi = aFAServerApi2;
                    obj = objM2381046F046F046F;
                    bArr2 = bArr6;
                    this.f5580417 = bArr2;
                    this.f5540417041704170417 = c0151;
                    this.f5560417041704170417 = null;
                    this.f55304170417041704170417 = 3;
                    obj = aFAServerApi.authenticationStart((String) obj, bArr2, this);
                    if (obj == coroutine_suspended) {
                        c0152 = c0151;
                        bArr3 = bArr2;
                        com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions4 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                        int iM2400040D040D6 = ((m2400040D040D() + m2398040D040D040D()) * m2400040D040D()) % m2401040D040D();
                        m2399040D040D040D();
                        publicKeyCredentialRequestOptionsM2371046F046F046F046F = C0151.m2371046F046F046F046F(c0152, publicKeyCredentialRequestOptions4);
                        c0144M2390046F = C0151.m2390046F(c0152);
                        this.f5580417 = c0152;
                        this.f5540417041704170417 = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                        this.f55304170417041704170417 = 4;
                        if (c0144M2390046F.m2337040804080408(bArr3, this) != coroutine_suspended) {
                            c0153 = c0152;
                            publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsM2371046F046F046F046F;
                            Task signPendingIntent4 = C0151.m2378046F046F(c0153).getSignPendingIntent(publicKeyCredentialRequestOptions);
                            Intrinsics.checkNotNullExpressionValue(signPendingIntent4, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                            this.f5580417 = null;
                            this.f5540417041704170417 = null;
                            this.f55304170417041704170417 = 5;
                            obj = TasksKt.await(signPendingIntent4, this);
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: ѯѯ046F046Fѯ046Fѯ, reason: contains not printable characters */
        public final Object m2402046F046F046F(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            int iM2400040D040D = m2400040D040D();
            int iM2398040D040D040D = (iM2400040D040D * (m2398040D040D040D() + iM2400040D040D)) % m2401040D040D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίίααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$authenticationIntentLauncher$1$1", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0155 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042E042EЮ042E042E, reason: contains not printable characters */
        public final /* synthetic */ ActivityResult f560042E042E042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮ042EЮ042E042E, reason: contains not printable characters */
        public int f561042E042E042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0155(ActivityResult activityResult, Continuation<? super C0155> continuation) {
            super(2, continuation);
            this.f560042E042E042E042E042E = activityResult;
        }

        /* JADX INFO: renamed from: Њ040A040AЊЊЊ040A, reason: contains not printable characters */
        public static int m2408040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊЊЊЊ040A, reason: contains not printable characters */
        public static int m2409040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040AЊЊЊ040A, reason: contains not printable characters */
        public static int m2410040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊЊЊЊ040A, reason: contains not printable characters */
        public static int m2411040A() {
            return 16;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0155 c0155 = C0151.this.new C0155(this.f560042E042E042E042E042E, continuation);
            int iM2411040A = ((m2411040A() + m2410040A040A()) * m2411040A()) % m2408040A040A040A();
            m2409040A040A();
            return c0155;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2411040A = m2411040A();
            if ((iM2411040A * (m2410040A040A() + iM2411040A)) % m2408040A040A040A() != 0) {
                int iM2411040A2 = m2411040A();
                int iM2410040A040A = (iM2411040A2 * (m2410040A040A() + iM2411040A2)) % m2408040A040A040A();
            }
            return m2412046F((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f561042E042E042E042E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0151 c0151 = C0151.this;
                ActivityResult activityResult = this.f560042E042E042E042E042E;
                Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
                this.f561042E042E042E042E = 1;
                Object objM2387046F046F = C0151.m2387046F046F(c0151, activityResult, this);
                if (((m2411040A() + m2410040A040A()) * m2411040A()) % m2408040A040A040A() != m2409040A040A()) {
                    int iM2411040A = ((m2411040A() + m2410040A040A()) * m2411040A()) % m2408040A040A040A();
                    m2409040A040A();
                }
                if (objM2387046F046F == coroutine_suspended) {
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

        /* JADX INFO: renamed from: ѯѯѯѯ046Fѯѯ, reason: contains not printable characters */
        public final Object m2412046F(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM2411040A = ((m2411040A() + m2410040A040A()) * m2411040A()) % m2408040A040A040A();
            m2409040A040A();
            C0155 c0155Create = create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            int iM2411040A2 = ((m2411040A() + m2410040A040A()) * m2411040A()) % m2408040A040A040A();
            m2409040A040A();
            return c0155Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίαίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0156 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З041704170417ЗЗЗ, reason: contains not printable characters */
        public static final C0156 f563041704170417 = new C0156();

        static {
            int iM2416040A040A = m2416040A040A();
            int iM2415040A040A040A = iM2416040A040A * (m2415040A040A040A() + iM2416040A040A);
            int iM2416040A040A2 = m2416040A040A();
            int iM2415040A040A040A2 = (iM2416040A040A2 * (m2415040A040A040A() + iM2416040A040A2)) % m2413040A040A040A040A();
            int iM2413040A040A040A040A = iM2415040A040A040A % m2413040A040A040A040A();
        }

        public C0156() {
            super(0);
        }

        /* JADX INFO: renamed from: Њ040A040AЊЊ040A040A, reason: contains not printable characters */
        public static int m2413040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊЊЊ040A040A, reason: contains not printable characters */
        public static int m2414040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040AЊЊ040A040A, reason: contains not printable characters */
        public static int m2415040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊЊЊ040A040A, reason: contains not printable characters */
        public static int m2416040A040A() {
            return 99;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM2416040A040A = m2416040A040A();
            int iM2415040A040A040A = (iM2416040A040A * (m2415040A040A040A() + iM2416040A040A)) % m2413040A040A040A040A();
            int iM2416040A040A2 = ((m2416040A040A() + m2415040A040A040A()) * m2416040A040A()) % m2413040A040A040A040A();
            m2414040A040A040A();
            return m2417046F046F046F();
        }

        /* JADX INFO: renamed from: ѯ046F046Fѯ046Fѯѯ, reason: contains not printable characters */
        public final String m2417046F046F046F() {
            int iM2416040A040A = m2416040A040A();
            int iM2415040A040A040A = m2415040A040A040A();
            int iM2416040A040A2 = ((m2416040A040A() + m2415040A040A040A()) * m2416040A040A()) % m2413040A040A040A040A();
            m2414040A040A040A();
            int iM2416040A040A3 = ((iM2416040A040A + iM2415040A040A040A) * m2416040A040A()) % m2413040A040A040A040A();
            m2414040A040A040A();
            return "Validating credential...";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίίααίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0157 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З041704170417З0417З, reason: contains not printable characters */
        public final /* synthetic */ String f5640417041704170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0157(String str) {
            super(0);
            this.f5640417041704170417 = str;
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍЍ040DЍ, reason: contains not printable characters */
        public static int m2418040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040DЍ040DЍ, reason: contains not printable characters */
        public static int m2419040D040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍЍ040DЍ, reason: contains not printable characters */
        public static int m2420040D040D() {
            return 88;
        }

        /* JADX INFO: renamed from: ЍЍЍ040DЍ040DЍ, reason: contains not printable characters */
        public static int m2421040D040D() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            String strM2422046F046F = m2422046F046F();
            int iM2420040D040D = m2420040D040D();
            int iM2421040D040D = m2421040D040D();
            int iM2420040D040D2 = m2420040D040D();
            int iM2421040D040D2 = (iM2420040D040D2 * (m2421040D040D() + iM2420040D040D2)) % m2419040D040D040D();
            int iM2420040D040D3 = ((iM2420040D040D + iM2421040D040D) * m2420040D040D()) % m2419040D040D040D();
            m2418040D040D040D();
            return strM2422046F046F;
        }

        /* JADX INFO: renamed from: ѯѯ046Fѯѯ046Fѯ, reason: contains not printable characters */
        public final String m2422046F046F() {
            return this.f5640417041704170417;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίαίίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0158 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З0417ЗЗ0417ЗЗ, reason: contains not printable characters */
        public final /* synthetic */ String f56504170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0158(String str) {
            super(0);
            this.f56504170417 = str;
        }

        /* JADX INFO: renamed from: Њ040A040AЊ040A040A040A, reason: contains not printable characters */
        public static int m2423040A040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040A040A040A, reason: contains not printable characters */
        public static int m2424040A040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040AЊ040A040A040A, reason: contains not printable characters */
        public static int m2425040A040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊЊ040A040A040A, reason: contains not printable characters */
        public static int m2426040A040A040A() {
            return 7;
        }

        /* JADX INFO: renamed from: ѯ046Fѯ046F046Fѯѯ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final String invoke() {
            String str = this.f56504170417;
            if (((m2426040A040A040A() + m2425040A040A040A040A()) * m2426040A040A040A()) % m2423040A040A040A040A040A() != m2424040A040A040A040A()) {
                int iM2426040A040A040A = ((m2426040A040A040A() + m2425040A040A040A040A()) * m2426040A040A040A()) % m2423040A040A040A040A040A();
                m2424040A040A040A040A();
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίαίαίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0159 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З0417ЗЗ04170417З, reason: contains not printable characters */
        public final /* synthetic */ AuthenticatorResponse f566041704170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0159(AuthenticatorResponse authenticatorResponse) {
            super(0);
            this.f566041704170417 = authenticatorResponse;
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍ040D040DЍ, reason: contains not printable characters */
        public static int m2428040D040D040D040D() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040D040D040DЍ, reason: contains not printable characters */
        public static int m2429040D040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍ040D040DЍ, reason: contains not printable characters */
        public static int m2430040D040D040D() {
            return 37;
        }

        /* JADX INFO: renamed from: ЍЍЍ040D040D040DЍ, reason: contains not printable characters */
        public static int m2431040D040D040D() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            String strM2432046F046F = m2432046F046F();
            int iM2430040D040D040D = m2430040D040D040D();
            if ((iM2430040D040D040D * (m2428040D040D040D040D() + iM2430040D040D040D)) % m2431040D040D040D() != 0) {
                int iM2430040D040D040D2 = m2430040D040D040D();
                int iM2428040D040D040D040D = (iM2430040D040D040D2 * (m2428040D040D040D040D() + iM2430040D040D040D2)) % m2431040D040D040D();
            }
            return strM2432046F046F;
        }

        /* JADX INFO: renamed from: ѯѯѯ046Fѯ046Fѯ, reason: contains not printable characters */
        public final String m2432046F046F() {
            int iM2430040D040D040D = m2430040D040D040D();
            int iM2428040D040D040D040D = m2428040D040D040D040D() + iM2430040D040D040D;
            int iM2430040D040D040D2 = ((m2430040D040D040D() + m2428040D040D040D040D()) * m2430040D040D040D()) % m2431040D040D040D();
            m2429040D040D040D040D();
            int iM2431040D040D040D = (iM2430040D040D040D * iM2428040D040D040D040D) % m2431040D040D040D();
            return "Unexpected FIDO2 response type: " + Reflection.getOrCreateKotlinClass(this.f566041704170417.getClass()).getQualifiedName();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίαίααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/auth/LifecycleAwareFidoAgent$Companion;", "", "()V", "logger", "Lcom/inmobile/sse/logging/Bio$Companion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0160 {
        private C0160() {
        }

        public /* synthetic */ C0160(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίααίίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$passkeyStartRegistration$1", f = "LifecycleAwareFidoAgent.kt", i = {0, 1, 2, 3, 4}, l = {140, 141, 141, 145, 147, 151}, m = "invokeSuspend", n = {"userEntity", "userEntity", "userEntity", "creationOptions", "creationOptions"}, s = {"L$2", "L$2", "L$2", "L$2", "L$2"})
    public static final class C0161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: З041704170417ЗЗ0417, reason: contains not printable characters */
        public int f5670417041704170417;

        /* JADX INFO: renamed from: З04170417З0417З0417, reason: contains not printable characters */
        public final /* synthetic */ String f5680417041704170417;

        /* JADX INFO: renamed from: З0417З04170417З0417, reason: contains not printable characters */
        public final /* synthetic */ InMobileFIDO.AuthenticationMode f5690417041704170417;

        /* JADX INFO: renamed from: З0417З0417ЗЗ0417, reason: contains not printable characters */
        public Object f570041704170417;

        /* JADX INFO: renamed from: ЗЗ04170417ЗЗ0417, reason: contains not printable characters */
        public Object f572041704170417;

        /* JADX INFO: renamed from: ЗЗ0417З0417З0417, reason: contains not printable characters */
        public final /* synthetic */ byte[] f573041704170417;

        /* JADX INFO: renamed from: ЗЗЗ04170417З0417, reason: contains not printable characters */
        public final /* synthetic */ String f574041704170417;

        /* JADX INFO: renamed from: ЗЗЗ0417ЗЗ0417, reason: contains not printable characters */
        public Object f57504170417;

        /* JADX INFO: renamed from: ЗЗЗЗ0417З0417, reason: contains not printable characters */
        private /* synthetic */ Object f57604170417;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίααίίί$αίίαίίί, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0162 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: З0417041704170417З0417, reason: contains not printable characters */
            public static final C0162 f57704170417041704170417 = new C0162();

            static {
                int iM2440040D040D040D = m2440040D040D040D();
                if ((iM2440040D040D040D * (m2441040D040D040D() + iM2440040D040D040D)) % m2439040D040D040D040D() != 0) {
                    int iM2440040D040D040D2 = m2440040D040D040D();
                    int iM2441040D040D040D = (iM2440040D040D040D2 * (m2441040D040D040D() + iM2440040D040D040D2)) % m2439040D040D040D040D();
                }
            }

            public C0162() {
                super(0);
            }

            /* JADX INFO: renamed from: Ѝ040D040DЍЍ040D040D, reason: contains not printable characters */
            public static int m2438040D040D040D040D() {
                return 0;
            }

            /* JADX INFO: renamed from: Ѝ040DЍ040DЍ040D040D, reason: contains not printable characters */
            public static int m2439040D040D040D040D() {
                return 2;
            }

            /* JADX INFO: renamed from: ЍЍ040DЍЍ040D040D, reason: contains not printable characters */
            public static int m2440040D040D040D() {
                return 62;
            }

            /* JADX INFO: renamed from: ЍЍЍ040DЍ040D040D, reason: contains not printable characters */
            public static int m2441040D040D040D() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM2440040D040D040D = ((m2440040D040D040D() + m2441040D040D040D()) * m2440040D040D040D()) % m2439040D040D040D040D();
                m2438040D040D040D040D();
                String strM2442046F046F = m2442046F046F();
                int iM2440040D040D040D2 = ((m2440040D040D040D() + m2441040D040D040D()) * m2440040D040D040D()) % m2439040D040D040D040D();
                m2438040D040D040D040D();
                return strM2442046F046F;
            }

            /* JADX INFO: renamed from: ѯѯѯѯ046F046Fѯ, reason: contains not printable characters */
            public final String m2442046F046F() {
                if (((m2440040D040D040D() + m2441040D040D040D()) * m2440040D040D040D()) % m2439040D040D040D040D() == m2438040D040D040D040D()) {
                    return "Prompting for credential creation...";
                }
                int iM2440040D040D040D = m2440040D040D040D();
                int iM2441040D040D040D = (iM2440040D040D040D * (m2441040D040D040D() + iM2440040D040D040D)) % m2439040D040D040D040D();
                return "Prompting for credential creation...";
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίααίίί$ααίαίίί, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0163 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: ЗЗ041704170417З0417, reason: contains not printable characters */
            public final /* synthetic */ String f5780417041704170417;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0163(String str) {
                super(0);
                this.f5780417041704170417 = str;
            }

            /* JADX INFO: renamed from: Ѝ040D040D040D040DЍ040D, reason: contains not printable characters */
            public static int m2443040D040D040D040D040D() {
                return 1;
            }

            /* JADX INFO: renamed from: Ѝ040DЍЍЍ040D040D, reason: contains not printable characters */
            public static int m2444040D040D040D() {
                return 0;
            }

            /* JADX INFO: renamed from: ЍЍ040D040D040DЍ040D, reason: contains not printable characters */
            public static int m2445040D040D040D040D() {
                return 84;
            }

            /* JADX INFO: renamed from: ЍЍЍЍЍ040D040D, reason: contains not printable characters */
            public static int m2446040D040D() {
                return 2;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM2445040D040D040D040D = ((m2445040D040D040D040D() + m2443040D040D040D040D040D()) * m2445040D040D040D040D()) % m2446040D040D();
                m2444040D040D040D();
                int iM2445040D040D040D040D2 = ((m2445040D040D040D040D() + m2443040D040D040D040D040D()) * m2445040D040D040D040D()) % m2446040D040D();
                m2444040D040D040D();
                return m2447046F046F046F046F();
            }

            /* JADX INFO: renamed from: ѯ046F046F046Fѯ046Fѯ, reason: contains not printable characters */
            public final String m2447046F046F046F046F() {
                String str = this.f5780417041704170417;
                int iM2445040D040D040D040D = m2445040D040D040D040D();
                int iM2443040D040D040D040D040D = (iM2445040D040D040D040D * (m2443040D040D040D040D040D() + iM2445040D040D040D040D)) % m2446040D040D();
                return str;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0161(byte[] bArr, String str, String str2, InMobileFIDO.AuthenticationMode authenticationMode, Continuation<? super C0161> continuation) {
            super(2, continuation);
            this.f573041704170417 = bArr;
            this.f5680417041704170417 = str;
            this.f574041704170417 = str2;
            this.f5690417041704170417 = authenticationMode;
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍ040DЍ040D, reason: contains not printable characters */
        public static int m2433040D040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040D040DЍ040D, reason: contains not printable characters */
        public static int m2434040D040D040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍ040DЍ040D, reason: contains not printable characters */
        public static int m2435040D040D040D() {
            return 20;
        }

        /* JADX INFO: renamed from: ЍЍЍ040D040DЍ040D, reason: contains not printable characters */
        public static int m2436040D040D040D() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM2435040D040D040D = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
            m2433040D040D040D040D();
            C0161 c0161 = C0151.this.new C0161(this.f573041704170417, this.f5680417041704170417, this.f574041704170417, this.f5690417041704170417, continuation);
            int iM2435040D040D040D2 = m2435040D040D040D();
            int iM2436040D040D040D = (iM2435040D040D040D2 * (m2436040D040D040D() + iM2435040D040D040D2)) % m2434040D040D040D040D();
            c0161.f57604170417 = obj;
            return c0161;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2435040D040D040D = m2435040D040D040D();
            int iM2436040D040D040D = (iM2435040D040D040D * (m2436040D040D040D() + iM2435040D040D040D)) % m2434040D040D040D040D();
            Object objM2437046F046F046F = m2437046F046F046F((CoroutineScope) obj, (Continuation) obj2);
            int iM2435040D040D040D2 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
            m2433040D040D040D040D();
            return objM2437046F046F046F;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0102  */
        /* JADX WARN: Code duplicated, block: B:33:0x0103  */
        /* JADX WARN: Code duplicated, block: B:36:0x011c  */
        /* JADX WARN: Code duplicated, block: B:37:0x011d  */
        /* JADX WARN: Code duplicated, block: B:40:0x0135  */
        /* JADX WARN: Code duplicated, block: B:41:0x0136  */
        /* JADX WARN: Code duplicated, block: B:45:0x014f  */
        /* JADX WARN: Code duplicated, block: B:48:0x0174  */
        /* JADX WARN: Code duplicated, block: B:55:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:60:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:61:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:63:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:67:0x01e7  */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            C0151 c0151;
            InMobileFidoClientException inMobileFidoClientException;
            C0151 c0152;
            String message;
            String str;
            InMobileFidoClientException inMobileFidoClientException2;
            C0151 c0153;
            InMobileFIDO.AuthenticationMode authenticationMode;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity;
            AFAServerApi aFAServerApi;
            Object objM2381046F046F046F;
            AFAServerApi aFAServerApi2;
            C0151 c0154;
            InMobileFIDO.AuthenticationMode authenticationMode2;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3;
            InMobileFIDO.AuthenticationMode authenticationMode3;
            C0151 c0155;
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions;
            C0144 c0144M2390046F;
            C0151 c0156;
            InMobileFIDO.AuthenticationMode authenticationMode4;
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions2;
            C0151 c0157;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.f5670417041704170417) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        c0153 = C0151.this;
                        byte[] bArr = this.f573041704170417;
                        String str2 = this.f5680417041704170417;
                        String str3 = this.f574041704170417;
                        InMobileFIDO.AuthenticationMode authenticationMode5 = this.f5690417041704170417;
                        int iM2435040D040D040D = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                        m2433040D040D040D040D();
                        Result.Companion companion = Result.Companion;
                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4 = new PublicKeyCredentialUserEntity(str2, c0153.m2373046F046F046F046F(bArr), str3);
                        Deferred deferredM2385046F046F046F = C0151.m2385046F046F046F(c0153);
                        this.f57604170417 = c0153;
                        this.f57504170417 = authenticationMode5;
                        this.f570041704170417 = publicKeyCredentialUserEntity4;
                        this.f5670417041704170417 = 1;
                        obj = deferredM2385046F046F046F.await(this);
                        if (obj != coroutine_suspended) {
                            authenticationMode = authenticationMode5;
                            publicKeyCredentialUserEntity = publicKeyCredentialUserEntity4;
                            aFAServerApi = (AFAServerApi) obj;
                            this.f57604170417 = c0153;
                            this.f57504170417 = authenticationMode;
                            this.f570041704170417 = publicKeyCredentialUserEntity;
                            this.f572041704170417 = aFAServerApi;
                            this.f5670417041704170417 = 2;
                            objM2381046F046F046F = C0151.m2381046F046F046F(c0153, this);
                            if (objM2381046F046F046F == coroutine_suspended) {
                                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = publicKeyCredentialUserEntity;
                                aFAServerApi2 = aFAServerApi;
                                obj = objM2381046F046F046F;
                                c0154 = c0153;
                                authenticationMode2 = authenticationMode;
                                publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity5;
                                this.f57604170417 = c0154;
                                this.f57504170417 = authenticationMode2;
                                this.f570041704170417 = publicKeyCredentialUserEntity2;
                                this.f572041704170417 = null;
                                this.f5670417041704170417 = 3;
                                obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                                if (obj != coroutine_suspended) {
                                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                    authenticationMode3 = authenticationMode2;
                                    c0155 = c0154;
                                    publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                                    c0144M2390046F = C0151.m2390046F(c0155);
                                    this.f57604170417 = c0155;
                                    this.f57504170417 = authenticationMode3;
                                    this.f570041704170417 = publicKeyCredentialCreationOptions;
                                    this.f5670417041704170417 = 4;
                                    if (c0144M2390046F.m2338040804080408(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                        c0156 = c0155;
                                        authenticationMode4 = authenticationMode3;
                                        publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                        Deferred deferredM2374046F046F046F = C0151.m2374046F046F046F(c0156);
                                        this.f57604170417 = c0156;
                                        this.f57504170417 = authenticationMode4;
                                        this.f570041704170417 = publicKeyCredentialCreationOptions2;
                                        this.f572041704170417 = c0156;
                                        this.f5670417041704170417 = 5;
                                        obj = deferredM2374046F046F046F.await(this);
                                        if (obj != coroutine_suspended) {
                                            c0157 = c0156;
                                            Task registerPendingIntent = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                            Intrinsics.checkNotNullExpressionValue(registerPendingIntent, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                            this.f57604170417 = null;
                                            this.f57504170417 = null;
                                            this.f570041704170417 = null;
                                            this.f572041704170417 = null;
                                            this.f5670417041704170417 = 6;
                                            obj = TasksKt.await(registerPendingIntent, this);
                                            if (obj == coroutine_suspended) {
                                                int iM2435040D040D040D2 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                                                m2433040D040D040D040D();
                                                return coroutine_suspended;
                                            }
                                            obj2 = Result.constructor-impl((PendingIntent) obj);
                                            c0151 = C0151.this;
                                            inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                                            if (inMobileFidoClientException != null) {
                                                message = inMobileFidoClientException.getMessage();
                                                if (message == null) {
                                                    message = "Unspecified error";
                                                }
                                                str = "Error while attempting to start registration negotiation with the backend: " + message;
                                                C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                                                C0136 c0136M2379046F046F046F046F = C0151.m2379046F046F046F046F(c0151);
                                                if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                                    inMobileFidoClientException2 = inMobileFidoClientException;
                                                } else {
                                                    inMobileFidoClientException2 = null;
                                                }
                                                if (inMobileFidoClientException2 == null) {
                                                    inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                                }
                                                c0136M2379046F046F046F046F.m229604080408040804080408(inMobileFidoClientException2);
                                            }
                                            c0152 = C0151.this;
                                            if (Result.isSuccess-impl(obj2)) {
                                                PendingIntent pendingIntent = (PendingIntent) obj2;
                                                C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                                                Intrinsics.checkNotNullExpressionValue(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
                                                c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent).build());
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) this.f570041704170417;
                        authenticationMode = (InMobileFIDO.AuthenticationMode) this.f57504170417;
                        c0153 = (C0151) this.f57604170417;
                        ResultKt.throwOnFailure(obj);
                        aFAServerApi = (AFAServerApi) obj;
                        this.f57604170417 = c0153;
                        this.f57504170417 = authenticationMode;
                        this.f570041704170417 = publicKeyCredentialUserEntity;
                        this.f572041704170417 = aFAServerApi;
                        this.f5670417041704170417 = 2;
                        objM2381046F046F046F = C0151.m2381046F046F046F(c0153, this);
                        if (objM2381046F046F046F == coroutine_suspended) {
                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = publicKeyCredentialUserEntity;
                            aFAServerApi2 = aFAServerApi;
                            obj = objM2381046F046F046F;
                            c0154 = c0153;
                            authenticationMode2 = authenticationMode;
                            publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity6;
                            this.f57604170417 = c0154;
                            this.f57504170417 = authenticationMode2;
                            this.f570041704170417 = publicKeyCredentialUserEntity2;
                            this.f572041704170417 = null;
                            this.f5670417041704170417 = 3;
                            obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                            if (obj != coroutine_suspended) {
                                publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                authenticationMode3 = authenticationMode2;
                                c0155 = c0154;
                                publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                                c0144M2390046F = C0151.m2390046F(c0155);
                                this.f57604170417 = c0155;
                                this.f57504170417 = authenticationMode3;
                                this.f570041704170417 = publicKeyCredentialCreationOptions;
                                this.f5670417041704170417 = 4;
                                if (c0144M2390046F.m2338040804080408(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                    c0156 = c0155;
                                    authenticationMode4 = authenticationMode3;
                                    publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                    Deferred deferredM2374046F046F046F2 = C0151.m2374046F046F046F(c0156);
                                    this.f57604170417 = c0156;
                                    this.f57504170417 = authenticationMode4;
                                    this.f570041704170417 = publicKeyCredentialCreationOptions2;
                                    this.f572041704170417 = c0156;
                                    this.f5670417041704170417 = 5;
                                    obj = deferredM2374046F046F046F2.await(this);
                                    if (obj != coroutine_suspended) {
                                        c0157 = c0156;
                                        Task registerPendingIntent2 = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                        Intrinsics.checkNotNullExpressionValue(registerPendingIntent2, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                        this.f57604170417 = null;
                                        this.f57504170417 = null;
                                        this.f570041704170417 = null;
                                        this.f572041704170417 = null;
                                        this.f5670417041704170417 = 6;
                                        obj = TasksKt.await(registerPendingIntent2, this);
                                        if (obj == coroutine_suspended) {
                                            int iM2435040D040D040D3 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                                            m2433040D040D040D040D();
                                            return coroutine_suspended;
                                        }
                                        obj2 = Result.constructor-impl((PendingIntent) obj);
                                        c0151 = C0151.this;
                                        inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                                        if (inMobileFidoClientException != null) {
                                            message = inMobileFidoClientException.getMessage();
                                            if (message == null) {
                                                message = "Unspecified error";
                                            }
                                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                                            C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                                            C0136 c0136M2379046F046F046F046F2 = C0151.m2379046F046F046F046F(c0151);
                                            if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                                inMobileFidoClientException2 = inMobileFidoClientException;
                                            } else {
                                                inMobileFidoClientException2 = null;
                                            }
                                            if (inMobileFidoClientException2 == null) {
                                                inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                            }
                                            c0136M2379046F046F046F046F2.m229604080408040804080408(inMobileFidoClientException2);
                                        }
                                        c0152 = C0151.this;
                                        if (Result.isSuccess-impl(obj2)) {
                                            PendingIntent pendingIntent2 = (PendingIntent) obj2;
                                            C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                                            Intrinsics.checkNotNullExpressionValue(pendingIntent2, BaseGmsClient.KEY_PENDING_INTENT);
                                            c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent2).build());
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        aFAServerApi2 = (AFAServerApi) this.f572041704170417;
                        publicKeyCredentialUserEntity2 = (PublicKeyCredentialUserEntity) this.f570041704170417;
                        authenticationMode2 = (InMobileFIDO.AuthenticationMode) this.f57504170417;
                        c0154 = (C0151) this.f57604170417;
                        ResultKt.throwOnFailure(obj);
                        this.f57604170417 = c0154;
                        this.f57504170417 = authenticationMode2;
                        this.f570041704170417 = publicKeyCredentialUserEntity2;
                        this.f572041704170417 = null;
                        this.f5670417041704170417 = 3;
                        obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                        if (obj != coroutine_suspended) {
                            publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                            authenticationMode3 = authenticationMode2;
                            c0155 = c0154;
                            publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                            c0144M2390046F = C0151.m2390046F(c0155);
                            this.f57604170417 = c0155;
                            this.f57504170417 = authenticationMode3;
                            this.f570041704170417 = publicKeyCredentialCreationOptions;
                            this.f5670417041704170417 = 4;
                            if (c0144M2390046F.m2338040804080408(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                c0156 = c0155;
                                authenticationMode4 = authenticationMode3;
                                publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                Deferred deferredM2374046F046F046F3 = C0151.m2374046F046F046F(c0156);
                                this.f57604170417 = c0156;
                                this.f57504170417 = authenticationMode4;
                                this.f570041704170417 = publicKeyCredentialCreationOptions2;
                                this.f572041704170417 = c0156;
                                this.f5670417041704170417 = 5;
                                obj = deferredM2374046F046F046F3.await(this);
                                if (obj != coroutine_suspended) {
                                    c0157 = c0156;
                                    Task registerPendingIntent3 = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                    Intrinsics.checkNotNullExpressionValue(registerPendingIntent3, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                    this.f57604170417 = null;
                                    this.f57504170417 = null;
                                    this.f570041704170417 = null;
                                    this.f572041704170417 = null;
                                    this.f5670417041704170417 = 6;
                                    obj = TasksKt.await(registerPendingIntent3, this);
                                    if (obj == coroutine_suspended) {
                                        int iM2435040D040D040D4 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                                        m2433040D040D040D040D();
                                        return coroutine_suspended;
                                    }
                                    obj2 = Result.constructor-impl((PendingIntent) obj);
                                    c0151 = C0151.this;
                                    inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                                    if (inMobileFidoClientException != null) {
                                        message = inMobileFidoClientException.getMessage();
                                        if (message == null) {
                                            message = "Unspecified error";
                                        }
                                        str = "Error while attempting to start registration negotiation with the backend: " + message;
                                        C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                                        C0136 c0136M2379046F046F046F046F3 = C0151.m2379046F046F046F046F(c0151);
                                        if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                            inMobileFidoClientException2 = inMobileFidoClientException;
                                        } else {
                                            inMobileFidoClientException2 = null;
                                        }
                                        if (inMobileFidoClientException2 == null) {
                                            inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                        }
                                        c0136M2379046F046F046F046F3.m229604080408040804080408(inMobileFidoClientException2);
                                    }
                                    c0152 = C0151.this;
                                    if (Result.isSuccess-impl(obj2)) {
                                        PendingIntent pendingIntent3 = (PendingIntent) obj2;
                                        C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                                        Intrinsics.checkNotNullExpressionValue(pendingIntent3, BaseGmsClient.KEY_PENDING_INTENT);
                                        c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent3).build());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        publicKeyCredentialUserEntity3 = (PublicKeyCredentialUserEntity) this.f570041704170417;
                        authenticationMode3 = (InMobileFIDO.AuthenticationMode) this.f57504170417;
                        c0155 = (C0151) this.f57604170417;
                        ResultKt.throwOnFailure(obj);
                        publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                        c0144M2390046F = C0151.m2390046F(c0155);
                        this.f57604170417 = c0155;
                        this.f57504170417 = authenticationMode3;
                        this.f570041704170417 = publicKeyCredentialCreationOptions;
                        this.f5670417041704170417 = 4;
                        if (c0144M2390046F.m2338040804080408(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                            c0156 = c0155;
                            authenticationMode4 = authenticationMode3;
                            publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                            Deferred deferredM2374046F046F046F4 = C0151.m2374046F046F046F(c0156);
                            this.f57604170417 = c0156;
                            this.f57504170417 = authenticationMode4;
                            this.f570041704170417 = publicKeyCredentialCreationOptions2;
                            this.f572041704170417 = c0156;
                            this.f5670417041704170417 = 5;
                            obj = deferredM2374046F046F046F4.await(this);
                            if (obj != coroutine_suspended) {
                                c0157 = c0156;
                                Task registerPendingIntent4 = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                Intrinsics.checkNotNullExpressionValue(registerPendingIntent4, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                this.f57604170417 = null;
                                this.f57504170417 = null;
                                this.f570041704170417 = null;
                                this.f572041704170417 = null;
                                this.f5670417041704170417 = 6;
                                obj = TasksKt.await(registerPendingIntent4, this);
                                if (obj == coroutine_suspended) {
                                    int iM2435040D040D040D5 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                                    m2433040D040D040D040D();
                                    return coroutine_suspended;
                                }
                                obj2 = Result.constructor-impl((PendingIntent) obj);
                                c0151 = C0151.this;
                                inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                                if (inMobileFidoClientException != null) {
                                    message = inMobileFidoClientException.getMessage();
                                    if (message == null) {
                                        message = "Unspecified error";
                                    }
                                    str = "Error while attempting to start registration negotiation with the backend: " + message;
                                    C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                                    C0136 c0136M2379046F046F046F046F4 = C0151.m2379046F046F046F046F(c0151);
                                    if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                        inMobileFidoClientException2 = inMobileFidoClientException;
                                    } else {
                                        inMobileFidoClientException2 = null;
                                    }
                                    if (inMobileFidoClientException2 == null) {
                                        inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                    }
                                    c0136M2379046F046F046F046F4.m229604080408040804080408(inMobileFidoClientException2);
                                }
                                c0152 = C0151.this;
                                if (Result.isSuccess-impl(obj2)) {
                                    PendingIntent pendingIntent4 = (PendingIntent) obj2;
                                    C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                                    Intrinsics.checkNotNullExpressionValue(pendingIntent4, BaseGmsClient.KEY_PENDING_INTENT);
                                    c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent4).build());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 4:
                        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions3 = (PublicKeyCredentialCreationOptions) this.f570041704170417;
                        InMobileFIDO.AuthenticationMode authenticationMode6 = (InMobileFIDO.AuthenticationMode) this.f57504170417;
                        C0151 c0158 = (C0151) this.f57604170417;
                        ResultKt.throwOnFailure(obj);
                        int iM2435040D040D040D6 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                        m2433040D040D040D040D();
                        publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions3;
                        c0156 = c0158;
                        authenticationMode4 = authenticationMode6;
                        Deferred deferredM2374046F046F046F5 = C0151.m2374046F046F046F(c0156);
                        this.f57604170417 = c0156;
                        this.f57504170417 = authenticationMode4;
                        this.f570041704170417 = publicKeyCredentialCreationOptions2;
                        this.f572041704170417 = c0156;
                        this.f5670417041704170417 = 5;
                        obj = deferredM2374046F046F046F5.await(this);
                        if (obj != coroutine_suspended) {
                            c0157 = c0156;
                            Task registerPendingIntent5 = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                            Intrinsics.checkNotNullExpressionValue(registerPendingIntent5, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                            this.f57604170417 = null;
                            this.f57504170417 = null;
                            this.f570041704170417 = null;
                            this.f572041704170417 = null;
                            this.f5670417041704170417 = 6;
                            obj = TasksKt.await(registerPendingIntent5, this);
                            if (obj == coroutine_suspended) {
                                int iM2435040D040D040D7 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                                m2433040D040D040D040D();
                                return coroutine_suspended;
                            }
                            obj2 = Result.constructor-impl((PendingIntent) obj);
                            c0151 = C0151.this;
                            inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                            if (inMobileFidoClientException != null) {
                                message = inMobileFidoClientException.getMessage();
                                if (message == null) {
                                    message = "Unspecified error";
                                }
                                str = "Error while attempting to start registration negotiation with the backend: " + message;
                                C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                                C0136 c0136M2379046F046F046F046F5 = C0151.m2379046F046F046F046F(c0151);
                                if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                    inMobileFidoClientException2 = inMobileFidoClientException;
                                } else {
                                    inMobileFidoClientException2 = null;
                                }
                                if (inMobileFidoClientException2 == null) {
                                    inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                }
                                c0136M2379046F046F046F046F5.m229604080408040804080408(inMobileFidoClientException2);
                            }
                            c0152 = C0151.this;
                            if (Result.isSuccess-impl(obj2)) {
                                PendingIntent pendingIntent5 = (PendingIntent) obj2;
                                C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                                Intrinsics.checkNotNullExpressionValue(pendingIntent5, BaseGmsClient.KEY_PENDING_INTENT);
                                c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent5).build());
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 5:
                        c0156 = (C0151) this.f572041704170417;
                        publicKeyCredentialCreationOptions2 = (PublicKeyCredentialCreationOptions) this.f570041704170417;
                        authenticationMode4 = (InMobileFIDO.AuthenticationMode) this.f57504170417;
                        c0157 = (C0151) this.f57604170417;
                        int iM2435040D040D040D8 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                        m2433040D040D040D040D();
                        ResultKt.throwOnFailure(obj);
                        Task registerPendingIntent6 = C0151.m2378046F046F(c0157).getRegisterPendingIntent(c0156.m2377046F046F046F((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                        Intrinsics.checkNotNullExpressionValue(registerPendingIntent6, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                        this.f57604170417 = null;
                        this.f57504170417 = null;
                        this.f570041704170417 = null;
                        this.f572041704170417 = null;
                        this.f5670417041704170417 = 6;
                        obj = TasksKt.await(registerPendingIntent6, this);
                        if (obj == coroutine_suspended) {
                            int iM2435040D040D040D9 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
                            m2433040D040D040D040D();
                            return coroutine_suspended;
                        }
                        obj2 = Result.constructor-impl((PendingIntent) obj);
                        c0151 = C0151.this;
                        inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                        if (inMobileFidoClientException != null) {
                            message = inMobileFidoClientException.getMessage();
                            if (message == null) {
                                message = "Unspecified error";
                            }
                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                            C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                            C0136 c0136M2379046F046F046F046F6 = C0151.m2379046F046F046F046F(c0151);
                            if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                inMobileFidoClientException2 = inMobileFidoClientException;
                            } else {
                                inMobileFidoClientException2 = null;
                            }
                            if (inMobileFidoClientException2 == null) {
                                inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                            }
                            c0136M2379046F046F046F046F6.m229604080408040804080408(inMobileFidoClientException2);
                        }
                        c0152 = C0151.this;
                        if (Result.isSuccess-impl(obj2)) {
                            PendingIntent pendingIntent6 = (PendingIntent) obj2;
                            C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                            Intrinsics.checkNotNullExpressionValue(pendingIntent6, BaseGmsClient.KEY_PENDING_INTENT);
                            c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent6).build());
                        }
                        return Unit.INSTANCE;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        obj2 = Result.constructor-impl((PendingIntent) obj);
                        c0151 = C0151.this;
                        inMobileFidoClientException = Result.exceptionOrNull-impl(obj2);
                        if (inMobileFidoClientException != null) {
                            message = inMobileFidoClientException.getMessage();
                            if (message == null) {
                                message = "Unspecified error";
                            }
                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                            C0491.m4011047F047F047F(C0151.m2384046F046F(), inMobileFidoClientException, new C0163(str));
                            C0136 c0136M2379046F046F046F046F7 = C0151.m2379046F046F046F046F(c0151);
                            if (inMobileFidoClientException instanceof InMobileFidoClientException) {
                                inMobileFidoClientException2 = inMobileFidoClientException;
                            } else {
                                inMobileFidoClientException2 = null;
                            }
                            if (inMobileFidoClientException2 == null) {
                                inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                            }
                            c0136M2379046F046F046F046F7.m229604080408040804080408(inMobileFidoClientException2);
                        }
                        c0152 = C0151.this;
                        if (Result.isSuccess-impl(obj2)) {
                            PendingIntent pendingIntent7 = (PendingIntent) obj2;
                            C0491.m4012047F047F047F(C0151.m2384046F046F(), null, C0162.f57704170417041704170417, 1, null);
                            Intrinsics.checkNotNullExpressionValue(pendingIntent7, BaseGmsClient.KEY_PENDING_INTENT);
                            c0152.f551042E042E.launch(new IntentSenderRequest.Builder(pendingIntent7).build());
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: ѯ046Fѯѯ046F046Fѯ, reason: contains not printable characters */
        public final Object m2437046F046F046F(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM2435040D040D040D = m2435040D040D040D();
            int iM2436040D040D040D = (iM2435040D040D040D * (m2436040D040D040D() + iM2435040D040D040D)) % m2434040D040D040D040D();
            C0161 c0161Create = create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            int iM2435040D040D040D2 = ((m2435040D040D040D() + m2436040D040D040D()) * m2435040D040D040D()) % m2434040D040D040D040D();
            m2433040D040D040D040D();
            return c0161Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίααίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0164 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: Ю042E042EЮ042E042E042E, reason: contains not printable characters */
        public static final C0164 f579042E042E042E042E042E = new C0164();

        static {
            int iM2451040A040A = m2451040A040A();
            int iM2450040A040A040A = (iM2451040A040A * (m2450040A040A040A() + iM2451040A040A)) % m2448040A040A040A040A();
            int iM2451040A040A2 = ((m2451040A040A() + m2450040A040A040A()) * m2451040A040A()) % m2448040A040A040A040A();
            m2449040A040A040A();
        }

        public C0164() {
            super(0);
        }

        /* JADX INFO: renamed from: Њ040A040AЊ040AЊ040A, reason: contains not printable characters */
        public static int m2448040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040AЊ040A, reason: contains not printable characters */
        public static int m2449040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040AЊ040AЊ040A, reason: contains not printable characters */
        public static int m2450040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊЊ040AЊ040A, reason: contains not printable characters */
        public static int m2451040A040A() {
            return 59;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM2451040A040A = (m2451040A040A() + m2450040A040A040A()) * m2451040A040A();
            int iM2451040A040A2 = m2451040A040A();
            int iM2450040A040A040A = (iM2451040A040A2 * (m2450040A040A040A() + iM2451040A040A2)) % m2448040A040A040A040A();
            int iM2448040A040A040A040A = iM2451040A040A % m2448040A040A040A040A();
            m2449040A040A040A();
            return m2452046F046F();
        }

        /* JADX INFO: renamed from: ѯѯ046Fѯ046Fѯѯ, reason: contains not printable characters */
        public final String m2452046F046F() {
            int iM2451040A040A = m2451040A040A();
            int iM2450040A040A040A = (iM2451040A040A * (m2450040A040A040A() + iM2451040A040A)) % m2448040A040A040A040A();
            int iM2451040A040A2 = ((m2451040A040A() + m2450040A040A040A()) * m2451040A040A()) % m2448040A040A040A040A();
            m2449040A040A040A();
            return "No response from FIDO client";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αίαααίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0165 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: З0417З0417З0417З, reason: contains not printable characters */
        public static final C0165 f580041704170417 = new C0165();

        public C0165() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѝ040D040DЍ040DЍЍ, reason: contains not printable characters */
        public static int m2453040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍ040D040DЍЍ, reason: contains not printable characters */
        public static int m2454040D040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040DЍ040DЍЍ, reason: contains not printable characters */
        public static int m2455040D040D() {
            return 56;
        }

        /* JADX INFO: renamed from: ЍЍЍ040D040DЍЍ, reason: contains not printable characters */
        public static int m2456040D040D() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            String strM2457046F = m2457046F();
            int iM2455040D040D = ((m2455040D040D() + m2456040D040D()) * m2455040D040D()) % m2454040D040D040D();
            m2453040D040D040D();
            int iM2455040D040D2 = m2455040D040D();
            int iM2456040D040D = (iM2455040D040D2 * (m2456040D040D() + iM2455040D040D2)) % m2454040D040D040D();
            return strM2457046F;
        }

        /* JADX INFO: renamed from: ѯѯѯѯѯ046Fѯ, reason: contains not printable characters */
        public final String m2457046F() {
            int iM2455040D040D = ((m2455040D040D() + m2456040D040D()) * m2455040D040D()) % m2454040D040D040D();
            m2453040D040D040D();
            int iM2455040D040D2 = ((m2455040D040D() + m2456040D040D()) * m2455040D040D()) % m2454040D040D040D();
            m2453040D040D040D();
            return "Registering new credential";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααίίίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0166 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: ЗЗ0417З0417ЗЗ, reason: contains not printable characters */
        public final /* synthetic */ String f58104170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0166(String str) {
            super(0);
            this.f58104170417 = str;
        }

        /* JADX INFO: renamed from: Њ040AЊ040A040A040A040A, reason: contains not printable characters */
        public static int m2458040A040A040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040A040A040A040A040A, reason: contains not printable characters */
        public static int m2459040A040A040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊ040A040A040A040A, reason: contains not printable characters */
        public static int m2460040A040A040A040A() {
            return 95;
        }

        /* JADX INFO: renamed from: Ѝ040DЍЍЍЍЍ, reason: contains not printable characters */
        public static int m2461040D() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            String strM2462046F046F046F = m2462046F046F046F();
            int iM2460040A040A040A040A = ((m2460040A040A040A040A() + m2459040A040A040A040A040A()) * m2460040A040A040A040A()) % m2461040D();
            m2458040A040A040A040A040A();
            return strM2462046F046F046F;
        }

        /* JADX INFO: renamed from: ѯѯ046F046F046Fѯѯ, reason: contains not printable characters */
        public final String m2462046F046F046F() {
            if (((m2460040A040A040A040A() + m2459040A040A040A040A040A()) * m2460040A040A040A040A()) % m2461040D() != m2458040A040A040A040A040A()) {
                int iM2460040A040A040A040A = m2460040A040A040A040A();
                int iM2459040A040A040A040A040A = (iM2460040A040A040A040A * (m2459040A040A040A040A040A() + iM2460040A040A040A040A)) % m2461040D();
            }
            return this.f58104170417;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααίίαίί, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {361}, m = "lookupAfaToken", n = {}, s = {})
    public static final class C0167 extends ContinuationImpl {

        /* JADX INFO: renamed from: ЗЗ0417З04170417З, reason: contains not printable characters */
        public /* synthetic */ Object f583041704170417;

        /* JADX INFO: renamed from: ЗЗЗ041704170417З, reason: contains not printable characters */
        public int f584041704170417;

        public C0167(Continuation<? super C0167> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѝ040D040D040D040D040DЍ, reason: contains not printable characters */
        public static int m2463040D040D040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍЍЍЍ040D, reason: contains not printable characters */
        public static int m2464040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040D040D040D040DЍ, reason: contains not printable characters */
        public static int m2465040D040D040D040D() {
            return 25;
        }

        /* JADX INFO: renamed from: ЍЍЍЍЍЍ040D, reason: contains not printable characters */
        public static int m2466040D() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            int iM2465040D040D040D040D = ((m2465040D040D040D040D() + m2466040D()) * m2465040D040D040D040D()) % m2464040D040D();
            m2463040D040D040D040D040D();
            this.f583041704170417 = obj;
            int iM2465040D040D040D040D2 = ((m2465040D040D040D040D() + m2466040D()) * m2465040D040D040D040D()) % m2464040D040D();
            m2463040D040D040D040D040D();
            this.f584041704170417 |= Integer.MIN_VALUE;
            return C0151.m2381046F046F046F(C0151.this, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααίίααί, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class C0168 {

        /* JADX INFO: renamed from: Њ040A040AЊ040A040AЊ, reason: contains not printable characters */
        public static int f585040A040A040A040A = 1;

        /* JADX INFO: renamed from: ЊЊ040A040A040A040AЊ, reason: contains not printable characters */
        public static int f586040A040A040A040A = 0;

        /* JADX INFO: renamed from: ЊЊ040AЊ040A040AЊ, reason: contains not printable characters */
        public static int f587040A040A040A = 58;

        /* JADX INFO: renamed from: ЊЊЊ040A040A040AЊ, reason: contains not printable characters */
        public static int f588040A040A040A = 2;

        /* JADX INFO: renamed from: ЮЮЮ042EЮ042E042E, reason: contains not printable characters */
        public static final /* synthetic */ int[] f589042E042E042E;

        static {
            int[] iArr = new int[InMobileFIDO.AuthenticationMode.values().length];
            try {
                int iOrdinal = InMobileFIDO.AuthenticationMode.CLOUD.ordinal();
                int i = f587040A040A040A;
                if ((i * (f585040A040A040A040A + i)) % f588040A040A040A != 0) {
                    f587040A040A040A = m2468040A040A040A040A();
                    f585040A040A040A040A = 30;
                }
                iArr[iOrdinal] = 1;
                int i2 = f587040A040A040A;
                if (((f585040A040A040A040A + i2) * i2) % m2467040A040A040A040A040A() != f586040A040A040A040A) {
                    f587040A040A040A = 87;
                    f586040A040A040A040A = m2468040A040A040A040A();
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InMobileFIDO.AuthenticationMode.EXTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InMobileFIDO.AuthenticationMode.SINGLE_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f589042E042E042E = iArr;
        }

        /* JADX INFO: renamed from: Њ040A040A040A040A040AЊ, reason: contains not printable characters */
        public static int m2467040A040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊ040A040A040AЊ, reason: contains not printable characters */
        public static int m2468040A040A040A040A() {
            return 94;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααίαίαί, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3}, l = {297, 309, 310, 309}, m = "handleFidoClientAuthenticationResponse", n = {"this", "credential", "authenticatorResponse", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "this", "credential", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "authenticatorAssertionResponse", "userHandle", "this", "credential", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "authenticatorAssertionResponse", "userHandle", "this", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$0", "L$1"})
    public static final class C0169 extends ContinuationImpl {

        /* JADX INFO: renamed from: З04170417ЗЗЗЗ, reason: contains not printable characters */
        public Object f59004170417;

        /* JADX INFO: renamed from: З0417ЗЗЗЗЗ, reason: contains not printable characters */
        public Object f5920417;

        /* JADX INFO: renamed from: ЗЗ04170417ЗЗЗ, reason: contains not printable characters */
        public int f59304170417;

        /* JADX INFO: renamed from: ЗЗ0417ЗЗЗЗ, reason: contains not printable characters */
        public Object f5940417;

        /* JADX INFO: renamed from: ЗЗЗ0417ЗЗЗ, reason: contains not printable characters */
        public /* synthetic */ Object f5950417;

        /* JADX INFO: renamed from: Ю042EЮ042E042E042E042E, reason: contains not printable characters */
        public Object f596042E042E042E042E042E;

        /* JADX INFO: renamed from: ЮЮ042E042E042E042E042E, reason: contains not printable characters */
        public Object f597042E042E042E042E042E;

        /* JADX INFO: renamed from: ЮЮЮ042E042E042E042E, reason: contains not printable characters */
        public Object f598042E042E042E042E;

        public C0169(Continuation<? super C0169> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Њ040A040A040A040AЊ040A, reason: contains not printable characters */
        public static int m2469040A040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: Њ040AЊ040A040AЊ040A, reason: contains not printable characters */
        public static int m2470040A040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: ЊЊ040A040A040AЊ040A, reason: contains not printable characters */
        public static int m2471040A040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊЊ040A040AЊ040A, reason: contains not printable characters */
        public static int m2472040A040A040A() {
            return 82;
        }

        public final Object invokeSuspend(Object obj) {
            int iM2472040A040A040A = m2472040A040A040A();
            int iM2471040A040A040A040A = (iM2472040A040A040A * (m2471040A040A040A040A() + iM2472040A040A040A)) % m2469040A040A040A040A040A();
            this.f5950417 = obj;
            this.f59304170417 |= Integer.MIN_VALUE;
            C0151 c0151 = C0151.this;
            int iM2472040A040A040A2 = ((m2472040A040A040A() + m2471040A040A040A040A()) * m2472040A040A040A()) % m2469040A040A040A040A040A();
            m2470040A040A040A040A();
            return C0151.m2387046F046F(c0151, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααίααίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0170 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: ЗЗ04170417З0417З, reason: contains not printable characters */
        public static final C0170 f599041704170417 = new C0170();

        static {
            if (((m2475040D040D040D() + m2476040D()) * m2475040D040D040D()) % m2474040D040D() != m2473040D040D040D040D()) {
                int iM2475040D040D040D = ((m2475040D040D040D() + m2476040D()) * m2475040D040D040D()) % m2474040D040D();
                m2473040D040D040D040D();
            }
        }

        public C0170() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѝ040D040D040D040DЍЍ, reason: contains not printable characters */
        public static int m2473040D040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍЍЍ040DЍ, reason: contains not printable characters */
        public static int m2474040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040D040D040DЍЍ, reason: contains not printable characters */
        public static int m2475040D040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍЍЍЍ040DЍ, reason: contains not printable characters */
        public static int m2476040D() {
            return 1;
        }

        /* JADX INFO: renamed from: ѯ046Fѯѯѯ046Fѯ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final String invoke() {
            if (((m2475040D040D040D() + m2476040D()) * m2475040D040D040D()) % m2474040D040D() == m2473040D040D040D040D()) {
                return "Credential created and registered";
            }
            int iM2475040D040D040D = m2475040D040D040D();
            int iM2476040D = (iM2475040D040D040D * (m2476040D() + iM2475040D040D040D)) % m2474040D040D();
            return "Credential created and registered";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αααίίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0171 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: ЗЗЗЗ0417ЗЗ, reason: contains not printable characters */
        public static final C0171 f6000417 = new C0171();

        static {
            if (((m2481040A040A040A() + m2479040A040A040A040A()) * m2481040A040A040A()) % m2480040A040A040A040A() != m2478040A040A040A040A040A()) {
                int iM2481040A040A040A = m2481040A040A040A();
                int iM2479040A040A040A040A = (iM2481040A040A040A * (m2479040A040A040A040A() + iM2481040A040A040A)) % m2480040A040A040A040A();
            }
        }

        public C0171() {
            super(0);
        }

        /* JADX INFO: renamed from: Њ040A040A040AЊ040A040A, reason: contains not printable characters */
        public static int m2478040A040A040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: Њ040AЊ040AЊ040A040A, reason: contains not printable characters */
        public static int m2479040A040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊ040A040AЊ040A040A, reason: contains not printable characters */
        public static int m2480040A040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: ЊЊЊ040AЊ040A040A, reason: contains not printable characters */
        public static int m2481040A040A040A() {
            return 79;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM2481040A040A040A = m2481040A040A040A();
            int iM2479040A040A040A040A = (iM2481040A040A040A * (m2479040A040A040A040A() + iM2481040A040A040A)) % m2480040A040A040A040A();
            return m2482046F046F();
        }

        /* JADX INFO: renamed from: ѯѯѯ046F046Fѯѯ, reason: contains not printable characters */
        public final String m2482046F046F() {
            int iM2481040A040A040A = m2481040A040A040A();
            int iM2479040A040A040A040A = (iM2481040A040A040A * (m2479040A040A040A040A() + iM2481040A040A040A)) % m2480040A040A040A040A();
            int iM2481040A040A040A2 = ((m2481040A040A040A() + m2479040A040A040A040A()) * m2481040A040A040A()) % m2480040A040A040A040A();
            m2478040A040A040A040A040A();
            return "Authentication successful";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αααίαίί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0172 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: ЗЗЗЗ04170417З, reason: contains not printable characters */
        public final /* synthetic */ String f60104170417;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0172(String str) {
            super(0);
            this.f60104170417 = str;
        }

        /* JADX INFO: renamed from: Ѝ040D040D040DЍ040DЍ, reason: contains not printable characters */
        public static int m2483040D040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍЍ040D040DЍ, reason: contains not printable characters */
        public static int m2484040D040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040D040DЍ040DЍ, reason: contains not printable characters */
        public static int m2485040D040D040D() {
            return 61;
        }

        /* JADX INFO: renamed from: ЍЍЍЍ040D040DЍ, reason: contains not printable characters */
        public static int m2486040D040D() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM2485040D040D040D = m2485040D040D040D();
            int iM2486040D040D = (iM2485040D040D040D * (m2486040D040D() + iM2485040D040D040D)) % m2484040D040D040D();
            String strM2487046F046F046F = m2487046F046F046F();
            int iM2485040D040D040D2 = m2485040D040D040D();
            int iM2486040D040D2 = (iM2485040D040D040D2 * (m2486040D040D() + iM2485040D040D040D2)) % m2484040D040D040D();
            return strM2487046F046F046F;
        }

        /* JADX INFO: renamed from: ѯ046F046Fѯѯ046Fѯ, reason: contains not printable characters */
        public final String m2487046F046F046F() {
            if (((m2485040D040D040D() + m2486040D040D()) * m2485040D040D040D()) % m2484040D040D040D() != m2483040D040D040D040D()) {
                int iM2485040D040D040D = m2485040D040D040D();
                int iM2486040D040D = (iM2485040D040D040D * (m2486040D040D() + iM2485040D040D040D)) % m2484040D040D040D();
            }
            return this.f60104170417;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$ααααίαί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$createCredentialIntentLauncher$1$1", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0173 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ЮЮ042EЮ042E042E042E, reason: contains not printable characters */
        public final /* synthetic */ ActivityResult f603042E042E042E042E;

        /* JADX INFO: renamed from: ЮЮЮЮ042E042E042E, reason: contains not printable characters */
        public int f604042E042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0173(ActivityResult activityResult, Continuation<? super C0173> continuation) {
            super(2, continuation);
            this.f603042E042E042E042E = activityResult;
        }

        /* JADX INFO: renamed from: Њ040A040A040AЊЊ040A, reason: contains not printable characters */
        public static int m2488040A040A040A040A() {
            return 0;
        }

        /* JADX INFO: renamed from: Њ040AЊ040AЊЊ040A, reason: contains not printable characters */
        public static int m2489040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЊЊ040A040AЊЊ040A, reason: contains not printable characters */
        public static int m2490040A040A040A() {
            return 2;
        }

        /* JADX INFO: renamed from: ЊЊЊ040AЊЊ040A, reason: contains not printable characters */
        public static int m2491040A040A() {
            return 20;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            if (((m2491040A040A() + m2489040A040A040A()) * m2491040A040A()) % m2490040A040A040A() != m2488040A040A040A040A()) {
                int iM2491040A040A = ((m2491040A040A() + m2489040A040A040A()) * m2491040A040A()) % m2490040A040A040A();
                m2488040A040A040A040A();
            }
            return C0151.this.new C0173(this.f603042E042E042E042E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2491040A040A = m2491040A040A();
            int iM2489040A040A040A = (iM2491040A040A * (m2489040A040A040A() + iM2491040A040A)) % m2490040A040A040A();
            Object objM2492046F046F = m2492046F046F((CoroutineScope) obj, (Continuation) obj2);
            int iM2491040A040A2 = m2491040A040A();
            int iM2489040A040A040A2 = (iM2491040A040A2 * (m2489040A040A040A() + iM2491040A040A2)) % m2490040A040A040A();
            return objM2492046F046F;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM2491040A040A = m2491040A040A();
            int iM2489040A040A040A = (iM2491040A040A * (m2489040A040A040A() + iM2491040A040A)) % m2490040A040A040A();
            int i = this.f604042E042E042E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0151 c0151 = C0151.this;
                ActivityResult activityResult = this.f603042E042E042E042E;
                int iM2491040A040A2 = ((m2491040A040A() + m2489040A040A040A()) * m2491040A040A()) % m2490040A040A040A();
                m2488040A040A040A040A();
                Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
                this.f604042E042E042E = 1;
                if (C0151.m2376046F046F046F(c0151, activityResult, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: ѯ046Fѯѯ046Fѯѯ, reason: contains not printable characters */
        public final Object m2492046F046F(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0173 c0173Create = create(coroutineScope, continuation);
            int iM2491040A040A = m2491040A040A();
            int iM2489040A040A040A = (iM2491040A040A * (m2489040A040A040A() + iM2491040A040A)) % m2490040A040A040A();
            return c0173Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίααί$αααααίί, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3}, l = {232, 235, 236, 235}, m = "handleFidoClientRegistrationResponse", n = {"this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "authenticatorAttestationResponse", "this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity", "authenticatorAttestationResponse", "this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity", "authenticatorAttestationResponse", "this", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    public static final class C0174 extends ContinuationImpl {

        /* JADX INFO: renamed from: З0417041704170417ЗЗ, reason: contains not printable characters */
        public Object f6050417041704170417;

        /* JADX INFO: renamed from: З0417З04170417ЗЗ, reason: contains not printable characters */
        public Object f607041704170417;

        /* JADX INFO: renamed from: З0417ЗЗЗ0417З, reason: contains not printable characters */
        public Object f60804170417;

        /* JADX INFO: renamed from: ЗЗ041704170417ЗЗ, reason: contains not printable characters */
        public Object f609041704170417;

        /* JADX INFO: renamed from: ЗЗ0417ЗЗ0417З, reason: contains not printable characters */
        public /* synthetic */ Object f61004170417;

        /* JADX INFO: renamed from: ЗЗЗ04170417ЗЗ, reason: contains not printable characters */
        public Object f61104170417;

        /* JADX INFO: renamed from: ЗЗЗ0417З0417З, reason: contains not printable characters */
        public int f61204170417;

        /* JADX INFO: renamed from: ЗЗЗЗЗ0417З, reason: contains not printable characters */
        public Object f6130417;

        public C0174(Continuation<? super C0174> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѝ040D040D040DЍЍЍ, reason: contains not printable characters */
        public static int m2493040D040D040D() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѝ040DЍЍ040DЍЍ, reason: contains not printable characters */
        public static int m2494040D040D() {
            return 2;
        }

        /* JADX INFO: renamed from: ЍЍ040D040DЍЍЍ, reason: contains not printable characters */
        public static int m2495040D040D() {
            return 16;
        }

        /* JADX INFO: renamed from: ЍЍЍЍ040DЍЍ, reason: contains not printable characters */
        public static int m2496040D() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f61004170417 = obj;
            this.f61204170417 |= Integer.MIN_VALUE;
            C0151 c0151 = C0151.this;
            if (((m2495040D040D() + m2496040D()) * m2495040D040D()) % m2494040D040D() != m2493040D040D040D()) {
                int iM2495040D040D = m2495040D040D();
                int iM2496040D = (iM2495040D040D * (m2496040D() + iM2495040D040D)) % m2494040D040D();
            }
            return C0151.m2376046F046F046F(c0151, null, this);
        }
    }

    static {
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != m2364040A040A040A()) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
            int i2 = f538040A040A;
            if ((i2 * (m2366040A040A() + i2)) % m2367040A040A() != 0) {
                f538040A040A = 76;
                f536040A040A040A = 83;
            }
        }
    }

    public C0151(Context context, C0089 c0089, LifecycleOwner lifecycleOwner, ActivityResultRegistry activityResultRegistry, InMobileFIDO.Callback callback, Deferred<AFAServerApi> deferred, Deferred<AuthenticatorSiteConfig> deferred2, C0144 c0144) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activityResultRegistry, "activityResultRegistry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(deferred, "afaRemoteApi");
        Intrinsics.checkNotNullParameter(deferred2, "siteConfig");
        Intrinsics.checkNotNullParameter(c0144, "fidoContext");
        this.f550042E042E = context;
        this.f544042E042E042E = c0089;
        this.f547042E042E042E = deferred;
        this.f542042E042E042E042E = deferred2;
        this.f549042E042E042E = c0144;
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        this.f543042E042E042E042E = lifecycle;
        this.f546042E042E042E042E = LifecycleKt.getCoroutineScope(lifecycle);
        Fido2ApiClient fido2ApiClient = Fido.getFido2ApiClient(context);
        Intrinsics.checkNotNullExpressionValue(fido2ApiClient, "getFido2ApiClient(context)");
        this.f541042E042E042E042E042E = fido2ApiClient;
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncherRegister = activityResultRegistry.register("InMobileFIDO_credentialCreation", lifecycleOwner, new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: rrdmyaixwdidvtq.αααίααί$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                C0151.m2372046F046F046F046F(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister, "activityResultRegistry.r…tyResult)\n        }\n    }");
        this.f551042E042E = activityResultLauncherRegister;
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncherRegister2 = activityResultRegistry.register("InMobileFIDO_authentication", lifecycleOwner, new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: rrdmyaixwdidvtq.αααίααί$$ExternalSyntheticLambda1
            public final void onActivityResult(Object obj) {
                C0151.m2388046F046F(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegister2, "activityResultRegistry.r…tyResult)\n        }\n    }");
        this.f545042E042E042E = activityResultLauncherRegister2;
        this.f548042E042E042E = new C0136(lifecycle, callback);
    }

    /* JADX INFO: renamed from: Њ040AЊЊ040A040AЊ, reason: contains not printable characters */
    public static int m2364040A040A040A() {
        return 0;
    }

    /* JADX INFO: renamed from: ЊЊ040A040AЊ040AЊ, reason: contains not printable characters */
    public static int m2365040A040A040A() {
        return 41;
    }

    /* JADX INFO: renamed from: ЊЊЊ040AЊ040AЊ, reason: contains not printable characters */
    public static int m2366040A040A() {
        return 1;
    }

    /* JADX INFO: renamed from: ЊЊЊЊ040A040AЊ, reason: contains not printable characters */
    public static int m2367040A040A() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #2 {all -> 0x00b7, blocks: (B:61:0x0161, B:31:0x00b1, B:51:0x0129, B:52:0x012e, B:53:0x012f, B:57:0x014e), top: B:106:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: ѯ046F046F046F046Fѯ046F, reason: contains not printable characters */
    private final Object m2369046F046F046F046F046F(ActivityResult activityResult, Continuation<? super Unit> continuation) {
        C0174 c0174;
        C0151 c0151;
        Object obj;
        C0151 c0152;
        PublicKeyCredential publicKeyCredentialM2386046F046F046F;
        C0136 c0136;
        InMobileFidoClientException inMobileFidoClientException;
        AuthenticatorAttestationResponse authenticatorAttestationResponse;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity;
        int i;
        Object objAwait;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2;
        AuthenticatorAttestationResponse authenticatorAttestationResponse2;
        PublicKeyCredential publicKeyCredential;
        C0151 c0153;
        int i2;
        AFAServerApi aFAServerApi;
        Object objM2389046F046F;
        AFAServerApi aFAServerApi2;
        PublicKeyCredential publicKeyCredential2;
        C0151 c0154;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3;
        C0151 c0155;
        AuthenticatorAttestationResponse authenticatorAttestationResponse3;
        String id;
        C0151 c0156;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4;
        int i3;
        C0151 c0157 = this;
        if (continuation instanceof C0174) {
            c0174 = (C0174) continuation;
            int i4 = c0174.f61204170417;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0174.f61204170417 = i4 - Integer.MIN_VALUE;
            } else {
                c0174 = c0157.new C0174(continuation);
            }
        } else {
            c0174 = c0157.new C0174(continuation);
        }
        C0174 c0175 = c0174;
        Object objM233904080408 = c0175.f61004170417;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0175.f61204170417;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(objM233904080408);
                publicKeyCredentialM2386046F046F046F = m2386046F046F046F(activityResult);
                AuthenticatorResponse response = publicKeyCredentialM2386046F046F046F != null ? publicKeyCredentialM2386046F046F046F.getResponse() : null;
                if (response instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) {
                    C0491.m4012047F047F047F(f540042E042E042E042E, null, C0165.f580041704170417, 1, null);
                    try {
                        Result.Companion companion = Result.Companion;
                        byte[] clientDataJSON = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) response).getClientDataJSON();
                        Intrinsics.checkNotNullExpressionValue(clientDataJSON, "authenticatorResponse.clientDataJSON");
                        byte[] attestationObject = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) response).getAttestationObject();
                        Intrinsics.checkNotNullExpressionValue(attestationObject, "authenticatorResponse.attestationObject");
                        authenticatorAttestationResponse = new AuthenticatorAttestationResponse(clientDataJSON, attestationObject, (List) null, 4, (DefaultConstructorMarker) null);
                        C0144 c0144 = c0157.f549042E042E042E;
                        c0175.f61104170417 = c0157;
                        c0175.f607041704170417 = publicKeyCredentialM2386046F046F046F;
                        c0175.f609041704170417 = c0157;
                        c0175.f6050417041704170417 = authenticatorAttestationResponse;
                        c0175.f61204170417 = 1;
                        objM233904080408 = c0144.m233904080408(c0175);
                        if (objM233904080408 != coroutine_suspended) {
                            c0151 = c0157;
                            if (objM233904080408 == null) {
                                i2 = f538040A040A;
                                if (((f535040A040A040A040A + i2) * i2) % f537040A040A040A != f536040A040A040A) {
                                    f538040A040A = m2365040A040A040A();
                                    f536040A040A040A = m2365040A040A040A();
                                }
                                throw new IllegalStateException("Registration request information was not found");
                            }
                            publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objM233904080408;
                            Deferred<AFAServerApi> deferred = c0157.f547042E042E042E;
                            c0175.f61104170417 = c0151;
                            c0175.f607041704170417 = publicKeyCredentialM2386046F046F046F;
                            c0175.f609041704170417 = c0157;
                            c0175.f6050417041704170417 = publicKeyCredentialUserEntity;
                            i = f538040A040A;
                            if ((i * (f535040A040A040A040A + i)) % f537040A040A040A != 0) {
                                f538040A040A = 79;
                                f536040A040A040A = 58;
                            }
                            c0175.f6130417 = authenticatorAttestationResponse;
                            c0175.f61204170417 = 2;
                            objAwait = deferred.await(c0175);
                            if (objAwait == coroutine_suspended) {
                                C0151 c0158 = c0157;
                                publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity;
                                objM233904080408 = objAwait;
                                authenticatorAttestationResponse2 = authenticatorAttestationResponse;
                                publicKeyCredential = publicKeyCredentialM2386046F046F046F;
                                c0153 = c0158;
                                aFAServerApi = (AFAServerApi) objM233904080408;
                                c0175.f61104170417 = c0151;
                                c0175.f607041704170417 = publicKeyCredential;
                                c0175.f609041704170417 = c0153;
                                c0175.f6050417041704170417 = publicKeyCredentialUserEntity2;
                                c0175.f6130417 = authenticatorAttestationResponse2;
                                c0175.f60804170417 = aFAServerApi;
                                c0175.f61204170417 = 3;
                                objM2389046F046F = c0153.m2389046F046F(c0175);
                                if (objM2389046F046F != coroutine_suspended) {
                                    AuthenticatorAttestationResponse authenticatorAttestationResponse4 = authenticatorAttestationResponse2;
                                    aFAServerApi2 = aFAServerApi;
                                    objM233904080408 = objM2389046F046F;
                                    publicKeyCredential2 = publicKeyCredential;
                                    c0154 = c0151;
                                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                    c0155 = c0153;
                                    authenticatorAttestationResponse3 = authenticatorAttestationResponse4;
                                    id = publicKeyCredential2.getId();
                                    Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                                    c0175.f61104170417 = c0154;
                                    c0175.f607041704170417 = c0155;
                                    c0175.f609041704170417 = publicKeyCredentialUserEntity3;
                                    c0175.f6050417041704170417 = null;
                                    c0175.f6130417 = null;
                                    c0175.f60804170417 = null;
                                    c0175.f61204170417 = 4;
                                    if (aFAServerApi2.registrationFinish((String) objM233904080408, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, c0175) != coroutine_suspended) {
                                        c0156 = c0155;
                                        publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                                        c0152 = c0154;
                                        C0456.C0457 c0457 = f540042E042E042E042E;
                                        i3 = f538040A040A;
                                        if ((i3 * (f535040A040A040A040A + i3)) % f537040A040A040A != 0) {
                                            f538040A040A = 9;
                                            f536040A040A040A = 80;
                                        }
                                        C0491.m4012047F047F047F(c0457, null, C0170.f599041704170417, 1, null);
                                        c0156.f548042E042E042E.m22990408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        c0151 = c0157;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        c0152 = c0151;
                    }
                } else {
                    if (response instanceof AuthenticatorErrorResponse) {
                        c0136 = c0157.f548042E042E042E;
                        inMobileFidoClientException = new InMobileFidoClientException(((AuthenticatorErrorResponse) response).getErrorMessage(), ((AuthenticatorErrorResponse) response).getErrorCode());
                    } else if (response == null) {
                        C0491.m4014047F047F(f540042E042E042E042E, null, new C0172("No response from Google FIDO client. Operation may have been aborted."), 1, null);
                        c0157.f548042E042E042E.m229604080408040804080408(new InMobileFidoClientException("No response from Google FIDO client. Operation may have been aborted.", (ErrorCode) null, 2, (DefaultConstructorMarker) null));
                    } else {
                        C0491.m4014047F047F(f540042E042E042E042E, null, new C0159(response), 1, null);
                        c0136 = c0157.f548042E042E042E;
                        inMobileFidoClientException = new InMobileFidoClientException("Google API client returned an unexpected FIDO2 response type for an attestation request: " + Reflection.getOrCreateKotlinClass(response.getClass()).getQualifiedName(), (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                    }
                    c0136.m229604080408040804080408(inMobileFidoClientException);
                }
                return Unit.INSTANCE;
            }
            if (i5 == 1) {
                AuthenticatorAttestationResponse authenticatorAttestationResponse5 = (AuthenticatorAttestationResponse) c0175.f6050417041704170417;
                C0151 c0159 = (C0151) c0175.f609041704170417;
                publicKeyCredentialM2386046F046F046F = (PublicKeyCredential) c0175.f607041704170417;
                c0151 = (C0151) c0175.f61104170417;
                try {
                    ResultKt.throwOnFailure(objM233904080408);
                    authenticatorAttestationResponse = authenticatorAttestationResponse5;
                    c0157 = c0159;
                    if (objM233904080408 == null) {
                        i2 = f538040A040A;
                        if (((f535040A040A040A040A + i2) * i2) % f537040A040A040A != f536040A040A040A) {
                            f538040A040A = m2365040A040A040A();
                            f536040A040A040A = m2365040A040A040A();
                        }
                        throw new IllegalStateException("Registration request information was not found");
                    }
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objM233904080408;
                    Deferred<AFAServerApi> deferred2 = c0157.f547042E042E042E;
                    c0175.f61104170417 = c0151;
                    c0175.f607041704170417 = publicKeyCredentialM2386046F046F046F;
                    c0175.f609041704170417 = c0157;
                    c0175.f6050417041704170417 = publicKeyCredentialUserEntity;
                    i = f538040A040A;
                    if ((i * (f535040A040A040A040A + i)) % f537040A040A040A != 0) {
                        f538040A040A = 79;
                        f536040A040A040A = 58;
                    }
                    c0175.f6130417 = authenticatorAttestationResponse;
                    c0175.f61204170417 = 2;
                    objAwait = deferred2.await(c0175);
                    if (objAwait == coroutine_suspended) {
                        C0151 c01510 = c0157;
                        publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity;
                        objM233904080408 = objAwait;
                        authenticatorAttestationResponse2 = authenticatorAttestationResponse;
                        publicKeyCredential = publicKeyCredentialM2386046F046F046F;
                        c0153 = c01510;
                        aFAServerApi = (AFAServerApi) objM233904080408;
                        c0175.f61104170417 = c0151;
                        c0175.f607041704170417 = publicKeyCredential;
                        c0175.f609041704170417 = c0153;
                        c0175.f6050417041704170417 = publicKeyCredentialUserEntity2;
                        c0175.f6130417 = authenticatorAttestationResponse2;
                        c0175.f60804170417 = aFAServerApi;
                        c0175.f61204170417 = 3;
                        objM2389046F046F = c0153.m2389046F046F(c0175);
                        if (objM2389046F046F != coroutine_suspended) {
                            AuthenticatorAttestationResponse authenticatorAttestationResponse6 = authenticatorAttestationResponse2;
                            aFAServerApi2 = aFAServerApi;
                            objM233904080408 = objM2389046F046F;
                            publicKeyCredential2 = publicKeyCredential;
                            c0154 = c0151;
                            publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                            c0155 = c0153;
                            authenticatorAttestationResponse3 = authenticatorAttestationResponse6;
                            id = publicKeyCredential2.getId();
                            Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                            c0175.f61104170417 = c0154;
                            c0175.f607041704170417 = c0155;
                            c0175.f609041704170417 = publicKeyCredentialUserEntity3;
                            c0175.f6050417041704170417 = null;
                            c0175.f6130417 = null;
                            c0175.f60804170417 = null;
                            c0175.f61204170417 = 4;
                            if (aFAServerApi2.registrationFinish((String) objM233904080408, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, c0175) != coroutine_suspended) {
                                c0156 = c0155;
                                publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                                c0152 = c0154;
                                C0456.C0457 c0458 = f540042E042E042E042E;
                                i3 = f538040A040A;
                                if ((i3 * (f535040A040A040A040A + i3)) % f537040A040A040A != 0) {
                                    f538040A040A = 9;
                                    f536040A040A040A = 80;
                                }
                                C0491.m4012047F047F047F(c0458, null, C0170.f599041704170417, 1, null);
                                c0156.f548042E042E042E.m22990408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                                obj = Result.constructor-impl(Unit.INSTANCE);
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    c0152 = c0151;
                }
            } else {
                if (i5 == 2) {
                    AuthenticatorAttestationResponse authenticatorAttestationResponse7 = (AuthenticatorAttestationResponse) c0175.f6130417;
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = (PublicKeyCredentialUserEntity) c0175.f6050417041704170417;
                    c0153 = (C0151) c0175.f609041704170417;
                    PublicKeyCredential publicKeyCredential3 = (PublicKeyCredential) c0175.f607041704170417;
                    C0151 c01511 = (C0151) c0175.f61104170417;
                    ResultKt.throwOnFailure(objM233904080408);
                    authenticatorAttestationResponse2 = authenticatorAttestationResponse7;
                    publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity5;
                    publicKeyCredential = publicKeyCredential3;
                    c0151 = c01511;
                    aFAServerApi = (AFAServerApi) objM233904080408;
                    c0175.f61104170417 = c0151;
                    c0175.f607041704170417 = publicKeyCredential;
                    c0175.f609041704170417 = c0153;
                    c0175.f6050417041704170417 = publicKeyCredentialUserEntity2;
                    c0175.f6130417 = authenticatorAttestationResponse2;
                    c0175.f60804170417 = aFAServerApi;
                    c0175.f61204170417 = 3;
                    objM2389046F046F = c0153.m2389046F046F(c0175);
                    if (objM2389046F046F != coroutine_suspended) {
                        AuthenticatorAttestationResponse authenticatorAttestationResponse8 = authenticatorAttestationResponse2;
                        aFAServerApi2 = aFAServerApi;
                        objM233904080408 = objM2389046F046F;
                        publicKeyCredential2 = publicKeyCredential;
                        c0154 = c0151;
                        publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                        c0155 = c0153;
                        authenticatorAttestationResponse3 = authenticatorAttestationResponse8;
                        id = publicKeyCredential2.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                        c0175.f61104170417 = c0154;
                        c0175.f607041704170417 = c0155;
                        c0175.f609041704170417 = publicKeyCredentialUserEntity3;
                        c0175.f6050417041704170417 = null;
                        c0175.f6130417 = null;
                        c0175.f60804170417 = null;
                        c0175.f61204170417 = 4;
                        if (aFAServerApi2.registrationFinish((String) objM233904080408, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, c0175) != coroutine_suspended) {
                            c0156 = c0155;
                            publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                            c0152 = c0154;
                            C0456.C0457 c0459 = f540042E042E042E042E;
                            i3 = f538040A040A;
                            if ((i3 * (f535040A040A040A040A + i3)) % f537040A040A040A != 0) {
                                f538040A040A = 9;
                                f536040A040A040A = 80;
                            }
                            C0491.m4012047F047F047F(c0459, null, C0170.f599041704170417, 1, null);
                            c0156.f548042E042E042E.m22990408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                            obj = Result.constructor-impl(Unit.INSTANCE);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i5 == 3) {
                    AFAServerApi aFAServerApi3 = (AFAServerApi) c0175.f60804170417;
                    AuthenticatorAttestationResponse authenticatorAttestationResponse9 = (AuthenticatorAttestationResponse) c0175.f6130417;
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = (PublicKeyCredentialUserEntity) c0175.f6050417041704170417;
                    C0151 c01512 = (C0151) c0175.f609041704170417;
                    PublicKeyCredential publicKeyCredential4 = (PublicKeyCredential) c0175.f607041704170417;
                    c0154 = (C0151) c0175.f61104170417;
                    ResultKt.throwOnFailure(objM233904080408);
                    aFAServerApi2 = aFAServerApi3;
                    c0155 = c01512;
                    authenticatorAttestationResponse3 = authenticatorAttestationResponse9;
                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity6;
                    publicKeyCredential2 = publicKeyCredential4;
                    id = publicKeyCredential2.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                    c0175.f61104170417 = c0154;
                    c0175.f607041704170417 = c0155;
                    c0175.f609041704170417 = publicKeyCredentialUserEntity3;
                    c0175.f6050417041704170417 = null;
                    c0175.f6130417 = null;
                    c0175.f60804170417 = null;
                    c0175.f61204170417 = 4;
                    if (aFAServerApi2.registrationFinish((String) objM233904080408, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, c0175) != coroutine_suspended) {
                        c0156 = c0155;
                        publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                        c0152 = c0154;
                        C0456.C0457 c04510 = f540042E042E042E042E;
                        i3 = f538040A040A;
                        if ((i3 * (f535040A040A040A040A + i3)) % f537040A040A040A != 0) {
                            f538040A040A = 9;
                            f536040A040A040A = 80;
                        }
                        C0491.m4012047F047F047F(c04510, null, C0170.f599041704170417, 1, null);
                        c0156.f548042E042E042E.m22990408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                }
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                publicKeyCredentialUserEntity4 = (PublicKeyCredentialUserEntity) c0175.f609041704170417;
                c0156 = (C0151) c0175.f607041704170417;
                c0152 = (C0151) c0175.f61104170417;
                try {
                    ResultKt.throwOnFailure(objM233904080408);
                    C0456.C0457 c04511 = f540042E042E042E042E;
                    i3 = f538040A040A;
                    if ((i3 * (f535040A040A040A040A + i3)) % f537040A040A040A != 0) {
                        f538040A040A = 9;
                        f536040A040A040A = 80;
                    }
                    C0491.m4012047F047F047F(c04511, null, C0170.f599041704170417, 1, null);
                    c0156.f548042E042E042E.m22990408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    c0151 = c0152;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    c0152 = c0151;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            c0151 = c0154;
        }
        InMobileFidoClientException inMobileFidoClientException2 = Result.exceptionOrNull-impl(obj);
        if (inMobileFidoClientException2 != null) {
            String message = inMobileFidoClientException2.getMessage();
            if (message == null) {
                message = "Unspecified error";
            }
            String str = "Error while attempting to complete registration with the backend: " + message;
            C0491.m4011047F047F047F(f540042E042E042E042E, inMobileFidoClientException2, new C0157(str));
            C0136 c0137 = c0152.f548042E042E042E;
            if (((f538040A040A + m2366040A040A()) * f538040A040A) % f537040A040A040A != f536040A040A040A) {
                f538040A040A = m2365040A040A040A();
                f536040A040A040A = 92;
            }
            InMobileFidoClientException inMobileFidoClientException3 = inMobileFidoClientException2 instanceof InMobileFidoClientException ? inMobileFidoClientException2 : null;
            if (inMobileFidoClientException3 == null) {
                inMobileFidoClientException3 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
            }
            c0137.m229604080408040804080408(inMobileFidoClientException3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѯ046F046Fѯ046F046Fѯ, reason: contains not printable characters */
    public static final /* synthetic */ PublicKeyCredentialRequestOptions m2371046F046F046F046F(C0151 c0151, com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
        if (((m2365040A040A040A() + f535040A040A040A040A) * m2365040A040A040A()) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = 58;
            f536040A040A040A = m2365040A040A040A();
        }
        int iM2365040A040A040A = m2365040A040A040A();
        if ((iM2365040A040A040A * (f535040A040A040A040A + iM2365040A040A040A)) % m2367040A040A() != 0) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = 54;
        }
        return c0151.m2383046F046F046F(publicKeyCredentialRequestOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ѯ046F046Fѯ046Fѯ046F, reason: contains not printable characters */
    public static final void m2372046F046F046F046F(C0151 c0151, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(c0151, "this$0");
        CoroutineScope coroutineScope = c0151.f546042E042E042E042E;
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % m2367040A040A() != f536040A040A040A) {
            f538040A040A = 81;
            f536040A040A040A = 55;
        }
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        C0173 c0173 = c0151.new C0173(activityResult, null);
        int i2 = f538040A040A;
        if (((f535040A040A040A040A + i2) * i2) % m2367040A040A() != f536040A040A040A) {
            f538040A040A = 38;
            f536040A040A040A = m2365040A040A040A();
        }
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, (CoroutineStart) null, c0173, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: renamed from: ѯ046F046Fѯѯ046F046F, reason: contains not printable characters */
    public final byte[] m2373046F046F046F046F(byte[] bArr) throws InvalidParameterException {
        int length = bArr.length;
        if (1 <= length) {
            int iM2365040A040A040A = m2365040A040A040A();
            if ((iM2365040A040A040A * (f535040A040A040A040A + iM2365040A040A040A)) % m2367040A040A() != 0) {
                f538040A040A = 55;
                f536040A040A040A = 11;
            }
            if (length < 65) {
                return bArr;
            }
        }
        throw new InvalidParameterException("User handle must be between 1 and 64 bytes long", (String) null, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: ѯ046F046Fѯѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ Deferred m2374046F046F046F(C0151 c0151) {
        int i = f538040A040A;
        if ((i * (m2366040A040A() + i)) % f537040A040A040A != 0) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = 46;
        }
        return c0151.f542042E042E042E042E;
    }

    /* JADX INFO: renamed from: ѯ046Fѯ046F046F046Fѯ, reason: contains not printable characters */
    public static final /* synthetic */ ActivityResultLauncher m2375046F046F046F046F(C0151 c0151) {
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncher = c0151.f545042E042E042E;
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % m2367040A040A() != f536040A040A040A) {
            int i2 = f538040A040A;
            if ((i2 * (f535040A040A040A040A + i2)) % f537040A040A040A != 0) {
                f538040A040A = 35;
                f536040A040A040A = m2365040A040A040A();
            }
            f538040A040A = 9;
            f536040A040A040A = m2365040A040A040A();
        }
        return activityResultLauncher;
    }

    /* JADX INFO: renamed from: ѯ046Fѯ046Fѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2376046F046F046F(C0151 c0151, ActivityResult activityResult, Continuation continuation) {
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = 11;
            f536040A040A040A = 60;
        }
        return c0151.m2369046F046F046F046F046F(activityResult, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:44:0x0161  */
    /* JADX INFO: renamed from: ѯ046Fѯѯ046Fѯ046F, reason: contains not printable characters */
    public final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions m2377046F046F046F(AuthenticatorSiteConfig authenticatorSiteConfig, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, InMobileFIDO.AuthenticationMode authenticationMode) throws NoWhenBranchMatchedException {
        AuthenticatorSelectionCriteria.Builder builder;
        Boolean bool;
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions.Builder builder2 = new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions.Builder();
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
        }
        PublicKeyCredentialUserEntity user = publicKeyCredentialCreationOptions.getUser();
        builder2.setUser(new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity(user.getId(), user.getName(), "", user.getDisplayName()));
        builder2.setChallenge(publicKeyCredentialCreationOptions.getChallenge());
        builder2.setRp(new PublicKeyCredentialRpEntity(authenticatorSiteConfig.getRelyingPartyDomain(), authenticatorSiteConfig.getRelyingPartyDomain(), (String) null));
        List pubKeyCredParams = publicKeyCredentialCreationOptions.getPubKeyCredParams();
        ArrayList<PublicKeyCredentialParameters> arrayList = new ArrayList();
        for (Object obj : pubKeyCredParams) {
            PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
            EC2Algorithm[] eC2AlgorithmArrValues = EC2Algorithm.values();
            int length = eC2AlgorithmArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (RSAAlgorithm rSAAlgorithm : RSAAlgorithm.values()) {
                        if (publicKeyCredentialParameters.getAlg() != rSAAlgorithm.getAlgoValue()) {
                        }
                    }
                    break;
                }
                if (publicKeyCredentialParameters.getAlg() != eC2AlgorithmArrValues[i2].getAlgoValue()) {
                    i2++;
                }
                arrayList.add(obj);
                break;
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (PublicKeyCredentialParameters publicKeyCredentialParameters2 : arrayList) {
            arrayList2.add(new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters(publicKeyCredentialParameters2.getType(), publicKeyCredentialParameters2.getAlg()));
        }
        builder2.setParameters(arrayList2);
        int[] iArr = C0168.f589042E042E042E;
        int iM2365040A040A040A = m2365040A040A040A();
        if ((iM2365040A040A040A * (f535040A040A040A040A + iM2365040A040A040A)) % f537040A040A040A != 0) {
            f538040A040A = 4;
            f536040A040A040A = m2365040A040A040A();
        }
        int i3 = iArr[authenticationMode.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                builder = new AuthenticatorSelectionCriteria.Builder();
                builder.setAttachment(Attachment.CROSS_PLATFORM);
                builder.setResidentKeyRequirement(ResidentKeyRequirement.RESIDENT_KEY_DISCOURAGED);
                builder.setRequireResidentKey(Boolean.FALSE);
                int i4 = f538040A040A;
                if (((f535040A040A040A040A + i4) * i4) % f537040A040A040A != f536040A040A040A) {
                    f538040A040A = 98;
                    f536040A040A040A = m2365040A040A040A();
                }
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                builder = new AuthenticatorSelectionCriteria.Builder();
                builder.setAttachment(Attachment.PLATFORM);
                builder.setResidentKeyRequirement(ResidentKeyRequirement.RESIDENT_KEY_DISCOURAGED);
                bool = Boolean.FALSE;
            }
            AuthenticatorSelectionCriteria authenticatorSelectionCriteriaBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(authenticatorSelectionCriteriaBuild, "when (authenticationMode…  }.build()\n            }");
            builder2.setAuthenticatorSelection(authenticatorSelectionCriteriaBuild);
            Long timeout = publicKeyCredentialCreationOptions.getTimeout();
            builder2.setTimeoutSeconds(timeout != null ? Double.valueOf(timeout.longValue()) : null);
            com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsBuild = builder2.build();
            Intrinsics.checkNotNullExpressionValue(publicKeyCredentialCreationOptionsBuild, "Builder().apply {\n      …uble())\n        }.build()");
            return publicKeyCredentialCreationOptionsBuild;
        }
        builder = new AuthenticatorSelectionCriteria.Builder();
        builder.setAttachment(Attachment.PLATFORM);
        builder.setResidentKeyRequirement(ResidentKeyRequirement.RESIDENT_KEY_REQUIRED);
        bool = Boolean.TRUE;
        builder.setRequireResidentKey(bool);
        AuthenticatorSelectionCriteria authenticatorSelectionCriteriaBuild2 = builder.build();
        Intrinsics.checkNotNullExpressionValue(authenticatorSelectionCriteriaBuild2, "when (authenticationMode…  }.build()\n            }");
        builder2.setAuthenticatorSelection(authenticatorSelectionCriteriaBuild2);
        Long timeout2 = publicKeyCredentialCreationOptions.getTimeout();
        builder2.setTimeoutSeconds(timeout2 != null ? Double.valueOf(timeout2.longValue()) : null);
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(publicKeyCredentialCreationOptionsBuild2, "Builder().apply {\n      …uble())\n        }.build()");
        return publicKeyCredentialCreationOptionsBuild2;
    }

    /* JADX INFO: renamed from: ѯ046Fѯѯѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ Fido2ApiClient m2378046F046F(C0151 c0151) {
        int iM2365040A040A040A = m2365040A040A040A();
        int i = f535040A040A040A040A;
        int i2 = iM2365040A040A040A + i;
        int i3 = f538040A040A;
        if (((i + i3) * i3) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
        }
        if ((iM2365040A040A040A * i2) % f537040A040A040A != 0) {
            f538040A040A = 9;
            f536040A040A040A = m2365040A040A040A();
        }
        return c0151.f541042E042E042E042E042E;
    }

    /* JADX INFO: renamed from: ѯѯ046F046F046F046Fѯ, reason: contains not printable characters */
    public static final /* synthetic */ C0136 m2379046F046F046F046F(C0151 c0151) {
        int i = f538040A040A;
        int i2 = f535040A040A040A040A;
        int i3 = f537040A040A040A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f536040A040A040A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f538040A040A = 42;
                f536040A040A040A = m2365040A040A040A();
            }
            f538040A040A = 11;
            f536040A040A040A = m2365040A040A040A();
        }
        return c0151.f548042E042E042E;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f A[Catch: all -> 0x010c, TryCatch #3 {all -> 0x010c, blocks: (B:71:0x01a1, B:42:0x0108, B:59:0x014a, B:67:0x015c, B:62:0x014f, B:63:0x0156), top: B:110:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0198  */
    /* JADX WARN: Code duplicated, block: B:70:0x0199  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: ѯѯ046F046F046Fѯ046F, reason: contains not printable characters */
    private final Object m2380046F046F046F046F(ActivityResult activityResult, Continuation<? super Unit> continuation) {
        C0169 c0169;
        C0151 c0151;
        Object obj;
        C0151 c0152;
        PublicKeyCredential publicKeyCredentialM2386046F046F046F;
        AuthenticatorResponse response;
        C0136 c0136;
        InMobileFidoClientException inMobileFidoClientException;
        byte[] userHandle;
        AuthenticatorAssertionResponse authenticatorAssertionResponse;
        Object objAwait;
        byte[] bArr;
        AuthenticatorAssertionResponse authenticatorAssertionResponse2;
        PublicKeyCredential publicKeyCredential;
        C0151 c0153;
        AFAServerApi aFAServerApi;
        Object objM2389046F046F;
        AFAServerApi aFAServerApi2;
        PublicKeyCredential publicKeyCredential2;
        C0151 c0154;
        AuthenticatorAssertionResponse authenticatorAssertionResponse3;
        byte[] bArr2;
        C0151 c0155;
        C0151 c0156 = this;
        if (continuation instanceof C0169) {
            c0169 = (C0169) continuation;
            int i = c0169.f59304170417;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0169.f59304170417 = i - Integer.MIN_VALUE;
            } else {
                c0169 = c0156.new C0169(continuation);
            }
        } else {
            c0169 = c0156.new C0169(continuation);
        }
        C0169 c01610 = c0169;
        Object objM23360408040804080408 = c01610.f5950417;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01610.f59304170417;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objM23360408040804080408);
                publicKeyCredentialM2386046F046F046F = m2386046F046F046F(activityResult);
                response = publicKeyCredentialM2386046F046F046F != null ? publicKeyCredentialM2386046F046F046F.getResponse() : null;
                if (response instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) {
                    C0491.m4012047F047F047F(f540042E042E042E042E, null, C0156.f563041704170417, 1, null);
                    try {
                        Result.Companion companion = Result.Companion;
                        userHandle = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getUserHandle();
                        if (userHandle == null) {
                            C0144 c0144 = c0156.f549042E042E042E;
                            c01610.f598042E042E042E042E = c0156;
                            c01610.f596042E042E042E042E042E = publicKeyCredentialM2386046F046F046F;
                            c01610.f597042E042E042E042E042E = response;
                            c01610.f5920417 = c0156;
                            c01610.f59304170417 = 1;
                            objM23360408040804080408 = c0144.m23360408040804080408(c01610);
                            if (objM23360408040804080408 != coroutine_suspended) {
                                c0151 = c0156;
                                userHandle = (byte[]) objM23360408040804080408;
                                if (userHandle != null) {
                                    throw new InMobileFidoClientException("The user handle associated with this credential could not be identified locally. A user handle is required when using the AFA API.", (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                }
                                byte[] clientDataJSON = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getClientDataJSON();
                                Intrinsics.checkNotNullExpressionValue(clientDataJSON, "authenticatorResponse.clientDataJSON");
                                byte[] authenticatorData = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getAuthenticatorData();
                                Intrinsics.checkNotNullExpressionValue(authenticatorData, "authenticatorResponse.authenticatorData");
                                byte[] signature = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getSignature();
                                Intrinsics.checkNotNullExpressionValue(signature, "authenticatorResponse.signature");
                                authenticatorAssertionResponse = new AuthenticatorAssertionResponse(clientDataJSON, authenticatorData, signature, userHandle);
                                Deferred<AFAServerApi> deferred = c0156.f547042E042E042E;
                                c01610.f598042E042E042E042E = c0151;
                                c01610.f596042E042E042E042E042E = publicKeyCredentialM2386046F046F046F;
                                c01610.f597042E042E042E042E042E = c0156;
                                c01610.f5920417 = authenticatorAssertionResponse;
                                c01610.f5940417 = userHandle;
                                c01610.f59304170417 = 2;
                                objAwait = deferred.await(c01610);
                                if (objAwait != coroutine_suspended) {
                                    C0151 c0157 = c0156;
                                    bArr = userHandle;
                                    objM23360408040804080408 = objAwait;
                                    authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                                    publicKeyCredential = publicKeyCredentialM2386046F046F046F;
                                    c0153 = c0157;
                                    aFAServerApi = (AFAServerApi) objM23360408040804080408;
                                    c01610.f598042E042E042E042E = c0151;
                                    c01610.f596042E042E042E042E042E = publicKeyCredential;
                                    c01610.f597042E042E042E042E042E = c0153;
                                    c01610.f5920417 = aFAServerApi;
                                    c01610.f5940417 = authenticatorAssertionResponse2;
                                    c01610.f59004170417 = bArr;
                                    c01610.f59304170417 = 3;
                                    objM2389046F046F = c0153.m2389046F046F(c01610);
                                    if (objM2389046F046F != coroutine_suspended) {
                                        AuthenticatorAssertionResponse authenticatorAssertionResponse4 = authenticatorAssertionResponse2;
                                        aFAServerApi2 = aFAServerApi;
                                        objM23360408040804080408 = objM2389046F046F;
                                        publicKeyCredential2 = publicKeyCredential;
                                        c0154 = c0151;
                                        authenticatorAssertionResponse3 = authenticatorAssertionResponse4;
                                        C0151 c0158 = c0153;
                                        bArr2 = bArr;
                                        c0155 = c0158;
                                        String id = publicKeyCredential2.getId();
                                        Intrinsics.checkNotNullExpressionValue(id, AnalyticsConstants.EVENT_ID);
                                        c01610.f598042E042E042E042E = c0154;
                                        c01610.f596042E042E042E042E042E = c0155;
                                        c01610.f597042E042E042E042E042E = null;
                                        c01610.f5920417 = null;
                                        c01610.f5940417 = null;
                                        c01610.f59004170417 = null;
                                        c01610.f59304170417 = 4;
                                        objM23360408040804080408 = aFAServerApi2.authenticationFinish((String) objM23360408040804080408, id, bArr2, authenticatorAssertionResponse3, c01610);
                                        if (objM23360408040804080408 != coroutine_suspended) {
                                            c0152 = c0154;
                                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                                            C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                                            c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity.getId(), publicKeyCredentialUserEntity.getName());
                                            obj = Result.constructor-impl(Unit.INSTANCE);
                                        }
                                    }
                                }
                            }
                        } else {
                            c0151 = c0156;
                            byte[] clientDataJSON2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getClientDataJSON();
                            Intrinsics.checkNotNullExpressionValue(clientDataJSON2, "authenticatorResponse.clientDataJSON");
                            byte[] authenticatorData2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getAuthenticatorData();
                            Intrinsics.checkNotNullExpressionValue(authenticatorData2, "authenticatorResponse.authenticatorData");
                            byte[] signature2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getSignature();
                            Intrinsics.checkNotNullExpressionValue(signature2, "authenticatorResponse.signature");
                            authenticatorAssertionResponse = new AuthenticatorAssertionResponse(clientDataJSON2, authenticatorData2, signature2, userHandle);
                            Deferred<AFAServerApi> deferred2 = c0156.f547042E042E042E;
                            c01610.f598042E042E042E042E = c0151;
                            c01610.f596042E042E042E042E042E = publicKeyCredentialM2386046F046F046F;
                            c01610.f597042E042E042E042E042E = c0156;
                            c01610.f5920417 = authenticatorAssertionResponse;
                            c01610.f5940417 = userHandle;
                            c01610.f59304170417 = 2;
                            objAwait = deferred2.await(c01610);
                            if (objAwait != coroutine_suspended) {
                                C0151 c0159 = c0156;
                                bArr = userHandle;
                                objM23360408040804080408 = objAwait;
                                authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                                publicKeyCredential = publicKeyCredentialM2386046F046F046F;
                                c0153 = c0159;
                                aFAServerApi = (AFAServerApi) objM23360408040804080408;
                                c01610.f598042E042E042E042E = c0151;
                                c01610.f596042E042E042E042E042E = publicKeyCredential;
                                c01610.f597042E042E042E042E042E = c0153;
                                c01610.f5920417 = aFAServerApi;
                                c01610.f5940417 = authenticatorAssertionResponse2;
                                c01610.f59004170417 = bArr;
                                c01610.f59304170417 = 3;
                                objM2389046F046F = c0153.m2389046F046F(c01610);
                                if (objM2389046F046F != coroutine_suspended) {
                                    AuthenticatorAssertionResponse authenticatorAssertionResponse5 = authenticatorAssertionResponse2;
                                    aFAServerApi2 = aFAServerApi;
                                    objM23360408040804080408 = objM2389046F046F;
                                    publicKeyCredential2 = publicKeyCredential;
                                    c0154 = c0151;
                                    authenticatorAssertionResponse3 = authenticatorAssertionResponse5;
                                    C0151 c01510 = c0153;
                                    bArr2 = bArr;
                                    c0155 = c01510;
                                    String id2 = publicKeyCredential2.getId();
                                    Intrinsics.checkNotNullExpressionValue(id2, AnalyticsConstants.EVENT_ID);
                                    c01610.f598042E042E042E042E = c0154;
                                    c01610.f596042E042E042E042E042E = c0155;
                                    c01610.f597042E042E042E042E042E = null;
                                    c01610.f5920417 = null;
                                    c01610.f5940417 = null;
                                    c01610.f59004170417 = null;
                                    c01610.f59304170417 = 4;
                                    objM23360408040804080408 = aFAServerApi2.authenticationFinish((String) objM23360408040804080408, id2, bArr2, authenticatorAssertionResponse3, c01610);
                                    if (objM23360408040804080408 != coroutine_suspended) {
                                        c0152 = c0154;
                                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2 = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                                        C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                                        c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity2.getId(), publicKeyCredentialUserEntity2.getName());
                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        c0151 = c0156;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        c0152 = c0151;
                    }
                } else {
                    if (response instanceof AuthenticatorErrorResponse) {
                        c0136 = c0156.f548042E042E042E;
                        inMobileFidoClientException = new InMobileFidoClientException(((AuthenticatorErrorResponse) response).getErrorMessage(), ((AuthenticatorErrorResponse) response).getErrorCode());
                    } else {
                        C0456.C0457 c0457 = f540042E042E042E042E;
                        if (response == null) {
                            C0491.m4014047F047F(c0457, null, new C0166("No response from Google FIDO client. Operation may have been aborted."), 1, null);
                            c0136 = c0156.f548042E042E042E;
                            inMobileFidoClientException = new InMobileFidoClientException("No response from Google FIDO client. Operation may have been aborted.", (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            C0491.m4014047F047F(c0457, null, new C0152(response), 1, null);
                            c0136 = c0156.f548042E042E042E;
                            inMobileFidoClientException = new InMobileFidoClientException("Google API client returned an unexpected FIDO2 response type for an assertion request: " + Reflection.getOrCreateKotlinClass(response.getClass()).getQualifiedName(), (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                        }
                    }
                    c0136.m22970408040804080408(inMobileFidoClientException);
                }
                return Unit.INSTANCE;
            }
            if (i2 == 1) {
                c0156 = (C0151) c01610.f5920417;
                response = (AuthenticatorResponse) c01610.f597042E042E042E042E042E;
                int i3 = f538040A040A;
                if (((f535040A040A040A040A + i3) * i3) % f537040A040A040A != f536040A040A040A) {
                    f538040A040A = 15;
                    f536040A040A040A = m2365040A040A040A();
                }
                int i4 = f538040A040A;
                if (((f535040A040A040A040A + i4) * i4) % f537040A040A040A != f536040A040A040A) {
                    f538040A040A = m2365040A040A040A();
                    f536040A040A040A = m2365040A040A040A();
                }
                publicKeyCredentialM2386046F046F046F = (PublicKeyCredential) c01610.f596042E042E042E042E042E;
                int i5 = f538040A040A;
                if (((f535040A040A040A040A + i5) * i5) % f537040A040A040A != f536040A040A040A) {
                    f538040A040A = m2365040A040A040A();
                    f536040A040A040A = m2365040A040A040A();
                }
                c0151 = (C0151) c01610.f598042E042E042E042E;
                int iM2365040A040A040A = m2365040A040A040A();
                if ((iM2365040A040A040A * (f535040A040A040A040A + iM2365040A040A040A)) % f537040A040A040A != 0) {
                    f538040A040A = m2365040A040A040A();
                    f536040A040A040A = 53;
                }
                try {
                    ResultKt.throwOnFailure(objM23360408040804080408);
                    userHandle = (byte[]) objM23360408040804080408;
                    if (userHandle != null) {
                        throw new InMobileFidoClientException("The user handle associated with this credential could not be identified locally. A user handle is required when using the AFA API.", (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                    }
                    byte[] clientDataJSON3 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getClientDataJSON();
                    Intrinsics.checkNotNullExpressionValue(clientDataJSON3, "authenticatorResponse.clientDataJSON");
                    byte[] authenticatorData3 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getAuthenticatorData();
                    Intrinsics.checkNotNullExpressionValue(authenticatorData3, "authenticatorResponse.authenticatorData");
                    byte[] signature3 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getSignature();
                    Intrinsics.checkNotNullExpressionValue(signature3, "authenticatorResponse.signature");
                    authenticatorAssertionResponse = new AuthenticatorAssertionResponse(clientDataJSON3, authenticatorData3, signature3, userHandle);
                    Deferred<AFAServerApi> deferred3 = c0156.f547042E042E042E;
                    c01610.f598042E042E042E042E = c0151;
                    c01610.f596042E042E042E042E042E = publicKeyCredentialM2386046F046F046F;
                    c01610.f597042E042E042E042E042E = c0156;
                    c01610.f5920417 = authenticatorAssertionResponse;
                    c01610.f5940417 = userHandle;
                    c01610.f59304170417 = 2;
                    objAwait = deferred3.await(c01610);
                    if (objAwait != coroutine_suspended) {
                        C0151 c01511 = c0156;
                        bArr = userHandle;
                        objM23360408040804080408 = objAwait;
                        authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                        publicKeyCredential = publicKeyCredentialM2386046F046F046F;
                        c0153 = c01511;
                        aFAServerApi = (AFAServerApi) objM23360408040804080408;
                        c01610.f598042E042E042E042E = c0151;
                        c01610.f596042E042E042E042E042E = publicKeyCredential;
                        c01610.f597042E042E042E042E042E = c0153;
                        c01610.f5920417 = aFAServerApi;
                        c01610.f5940417 = authenticatorAssertionResponse2;
                        c01610.f59004170417 = bArr;
                        c01610.f59304170417 = 3;
                        objM2389046F046F = c0153.m2389046F046F(c01610);
                        if (objM2389046F046F != coroutine_suspended) {
                            AuthenticatorAssertionResponse authenticatorAssertionResponse6 = authenticatorAssertionResponse2;
                            aFAServerApi2 = aFAServerApi;
                            objM23360408040804080408 = objM2389046F046F;
                            publicKeyCredential2 = publicKeyCredential;
                            c0154 = c0151;
                            authenticatorAssertionResponse3 = authenticatorAssertionResponse6;
                            C0151 c01512 = c0153;
                            bArr2 = bArr;
                            c0155 = c01512;
                            String id3 = publicKeyCredential2.getId();
                            Intrinsics.checkNotNullExpressionValue(id3, AnalyticsConstants.EVENT_ID);
                            c01610.f598042E042E042E042E = c0154;
                            c01610.f596042E042E042E042E042E = c0155;
                            c01610.f597042E042E042E042E042E = null;
                            c01610.f5920417 = null;
                            c01610.f5940417 = null;
                            c01610.f59004170417 = null;
                            c01610.f59304170417 = 4;
                            objM23360408040804080408 = aFAServerApi2.authenticationFinish((String) objM23360408040804080408, id3, bArr2, authenticatorAssertionResponse3, c01610);
                            if (objM23360408040804080408 != coroutine_suspended) {
                                c0152 = c0154;
                                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3 = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                                C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                                c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity3.getId(), publicKeyCredentialUserEntity3.getName());
                                obj = Result.constructor-impl(Unit.INSTANCE);
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    c0152 = c0151;
                }
            } else {
                if (i2 == 2) {
                    bArr = (byte[]) c01610.f5940417;
                    authenticatorAssertionResponse2 = (AuthenticatorAssertionResponse) c01610.f5920417;
                    c0153 = (C0151) c01610.f597042E042E042E042E042E;
                    PublicKeyCredential publicKeyCredential3 = (PublicKeyCredential) c01610.f596042E042E042E042E042E;
                    C0151 c01513 = (C0151) c01610.f598042E042E042E042E;
                    ResultKt.throwOnFailure(objM23360408040804080408);
                    publicKeyCredential = publicKeyCredential3;
                    c0151 = c01513;
                    aFAServerApi = (AFAServerApi) objM23360408040804080408;
                    c01610.f598042E042E042E042E = c0151;
                    c01610.f596042E042E042E042E042E = publicKeyCredential;
                    c01610.f597042E042E042E042E042E = c0153;
                    c01610.f5920417 = aFAServerApi;
                    c01610.f5940417 = authenticatorAssertionResponse2;
                    c01610.f59004170417 = bArr;
                    c01610.f59304170417 = 3;
                    objM2389046F046F = c0153.m2389046F046F(c01610);
                    if (objM2389046F046F != coroutine_suspended) {
                        AuthenticatorAssertionResponse authenticatorAssertionResponse7 = authenticatorAssertionResponse2;
                        aFAServerApi2 = aFAServerApi;
                        objM23360408040804080408 = objM2389046F046F;
                        publicKeyCredential2 = publicKeyCredential;
                        c0154 = c0151;
                        authenticatorAssertionResponse3 = authenticatorAssertionResponse7;
                        C0151 c01514 = c0153;
                        bArr2 = bArr;
                        c0155 = c01514;
                        String id4 = publicKeyCredential2.getId();
                        Intrinsics.checkNotNullExpressionValue(id4, AnalyticsConstants.EVENT_ID);
                        c01610.f598042E042E042E042E = c0154;
                        c01610.f596042E042E042E042E042E = c0155;
                        c01610.f597042E042E042E042E042E = null;
                        c01610.f5920417 = null;
                        c01610.f5940417 = null;
                        c01610.f59004170417 = null;
                        c01610.f59304170417 = 4;
                        objM23360408040804080408 = aFAServerApi2.authenticationFinish((String) objM23360408040804080408, id4, bArr2, authenticatorAssertionResponse3, c01610);
                        if (objM23360408040804080408 != coroutine_suspended) {
                            c0152 = c0154;
                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4 = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                            C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                            c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                            obj = Result.constructor-impl(Unit.INSTANCE);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 == 3) {
                    byte[] bArr3 = (byte[]) c01610.f59004170417;
                    AuthenticatorAssertionResponse authenticatorAssertionResponse8 = (AuthenticatorAssertionResponse) c01610.f5940417;
                    AFAServerApi aFAServerApi3 = (AFAServerApi) c01610.f5920417;
                    C0151 c01515 = (C0151) c01610.f597042E042E042E042E042E;
                    PublicKeyCredential publicKeyCredential4 = (PublicKeyCredential) c01610.f596042E042E042E042E042E;
                    c0154 = (C0151) c01610.f598042E042E042E042E;
                    ResultKt.throwOnFailure(objM23360408040804080408);
                    bArr2 = bArr3;
                    c0155 = c01515;
                    authenticatorAssertionResponse3 = authenticatorAssertionResponse8;
                    aFAServerApi2 = aFAServerApi3;
                    publicKeyCredential2 = publicKeyCredential4;
                    String id5 = publicKeyCredential2.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, AnalyticsConstants.EVENT_ID);
                    c01610.f598042E042E042E042E = c0154;
                    c01610.f596042E042E042E042E042E = c0155;
                    c01610.f597042E042E042E042E042E = null;
                    c01610.f5920417 = null;
                    c01610.f5940417 = null;
                    c01610.f59004170417 = null;
                    c01610.f59304170417 = 4;
                    objM23360408040804080408 = aFAServerApi2.authenticationFinish((String) objM23360408040804080408, id5, bArr2, authenticatorAssertionResponse3, c01610);
                    if (objM23360408040804080408 != coroutine_suspended) {
                        c0152 = c0154;
                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                        C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                        c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity5.getId(), publicKeyCredentialUserEntity5.getName());
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0155 = (C0151) c01610.f596042E042E042E042E042E;
                c0152 = (C0151) c01610.f598042E042E042E042E;
                try {
                    ResultKt.throwOnFailure(objM23360408040804080408);
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = (PublicKeyCredentialUserEntity) objM23360408040804080408;
                    C0491.m4012047F047F047F(f540042E042E042E042E, null, C0171.f6000417, 1, null);
                    c0155.f548042E042E042E.m22980408040804080408(publicKeyCredentialUserEntity6.getId(), publicKeyCredentialUserEntity6.getName());
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    c0151 = c0152;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    c0152 = c0151;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            c0151 = c0154;
        }
        InMobileFidoClientException inMobileFidoClientException2 = Result.exceptionOrNull-impl(obj);
        if (inMobileFidoClientException2 != null) {
            String message = inMobileFidoClientException2.getMessage();
            if (message == null) {
                message = "Unspecified error";
            }
            String str = "Error while attempting to complete authentication with the backend: " + message;
            C0491.m4011047F047F047F(f540042E042E042E042E, inMobileFidoClientException2, new C0158(str));
            C0136 c0137 = c0152.f548042E042E042E;
            InMobileFidoClientException inMobileFidoClientException3 = inMobileFidoClientException2 instanceof InMobileFidoClientException ? inMobileFidoClientException2 : null;
            if (inMobileFidoClientException3 == null) {
                inMobileFidoClientException3 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
            }
            c0137.m22970408040804080408(inMobileFidoClientException3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѯѯ046F046Fѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2381046F046F046F(C0151 c0151, Continuation continuation) {
        if (((m2365040A040A040A() + f535040A040A040A040A) * m2365040A040A040A()) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = 79;
            f536040A040A040A = m2365040A040A040A();
        }
        int i = f538040A040A;
        if ((i * (f535040A040A040A040A + i)) % f537040A040A040A != 0) {
            f538040A040A = 50;
            f536040A040A040A = m2365040A040A040A();
        }
        return c0151.m2389046F046F(continuation);
    }

    /* JADX INFO: renamed from: ѯѯ046Fѯ046Fѯ046F, reason: contains not printable characters */
    private final PublicKeyCredentialRequestOptions m2383046F046F046F(com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        PublicKeyCredentialRequestOptions.Builder builder = new PublicKeyCredentialRequestOptions.Builder();
        String rpId = publicKeyCredentialRequestOptions.getRpId();
        if (rpId == null) {
            int i = f538040A040A;
            if ((i * (f535040A040A040A040A + i)) % f537040A040A040A != 0) {
                f538040A040A = 92;
                f536040A040A040A = 3;
            }
            throw new IllegalArgumentException("Server did not specify rp.id in PublicKeyCredentialRequestOptions");
        }
        builder.setRpId(rpId);
        builder.setChallenge(publicKeyCredentialRequestOptions.getChallenge());
        List allowCredentials = publicKeyCredentialRequestOptions.getAllowCredentials();
        if (allowCredentials != null) {
            List<PublicKeyCredentialDescriptor> list = allowCredentials;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PublicKeyCredentialDescriptor publicKeyCredentialDescriptor : list) {
                int i2 = f538040A040A;
                if ((i2 * (f535040A040A040A040A + i2)) % f537040A040A040A != 0) {
                    f538040A040A = 20;
                    f536040A040A040A = m2365040A040A040A();
                }
                String type = publicKeyCredentialDescriptor.getType();
                byte[] id = publicKeyCredentialDescriptor.getId();
                List<String> transports = publicKeyCredentialDescriptor.getTransports();
                if (transports != null) {
                    arrayList2 = new ArrayList();
                    for (String str : transports) {
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.constructor-impl(Transport.fromString(str));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Transport transport = (Transport) obj;
                        if (transport != null) {
                            arrayList2.add(transport);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                arrayList.add(new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor(type, id, arrayList2));
            }
        } else {
            arrayList = null;
        }
        builder.setAllowList(arrayList);
        Integer timeout = publicKeyCredentialRequestOptions.getTimeout();
        builder.setTimeoutSeconds(timeout != null ? Double.valueOf(timeout.intValue()) : null);
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptionsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(publicKeyCredentialRequestOptionsBuild, "Builder().apply {\n      …uble())\n        }.build()");
        return publicKeyCredentialRequestOptionsBuild;
    }

    /* JADX INFO: renamed from: ѯѯ046Fѯѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ C0456.C0457 m2384046F046F() {
        C0456.C0457 c0457 = f540042E042E042E042E;
        int i = f538040A040A;
        int i2 = f535040A040A040A040A;
        int i3 = i * (i + i2);
        int i4 = f537040A040A040A;
        if (i3 % i4 != 0) {
            f538040A040A = 95;
            f536040A040A040A = 80;
        }
        int i5 = f538040A040A;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = 97;
        }
        return c0457;
    }

    /* JADX INFO: renamed from: ѯѯѯ046F046F046Fѯ, reason: contains not printable characters */
    public static final /* synthetic */ Deferred m2385046F046F046F(C0151 c0151) {
        int i = f538040A040A;
        int i2 = f535040A040A040A040A;
        int i3 = f537040A040A040A;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f538040A040A = 96;
                f536040A040A040A = 7;
            }
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
        }
        return c0151.f547042E042E042E;
    }

    /* JADX INFO: renamed from: ѯѯѯ046F046Fѯ046F, reason: contains not printable characters */
    private final PublicKeyCredential m2386046F046F046F(ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1) {
            return null;
        }
        Intent data = activityResult.getData();
        byte[] byteArrayExtra = data != null ? data.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
        if (byteArrayExtra != null) {
            return PublicKeyCredential.deserializeFromBytes(byteArrayExtra);
        }
        C0456.C0457 c0457 = f540042E042E042E042E;
        C0164 c0164 = C0164.f579042E042E042E042E042E;
        int i = f538040A040A;
        if ((i * (f535040A040A040A040A + i)) % f537040A040A040A != 0) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
        }
        C0491.m4014047F047F(c0457, null, c0164, 1, null);
        return null;
    }

    /* JADX INFO: renamed from: ѯѯѯ046Fѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2387046F046F(C0151 c0151, ActivityResult activityResult, Continuation continuation) {
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = 12;
            f536040A040A040A = 24;
        }
        return c0151.m2380046F046F046F046F(activityResult, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ѯѯѯѯ046Fѯ046F, reason: contains not printable characters */
    public static final void m2388046F046F(C0151 c0151, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(c0151, "this$0");
        CoroutineScope coroutineScope = c0151.f546042E042E042E042E;
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        C0155 c0155 = c0151.new C0155(activityResult, null);
        int iM2366040A040A = f538040A040A + m2366040A040A();
        int i = f538040A040A;
        int i2 = iM2366040A040A * i;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != m2364040A040A040A()) {
            f538040A040A = 40;
            f536040A040A040A = m2365040A040A040A();
        }
        if (i2 % f537040A040A040A != f536040A040A040A) {
            f538040A040A = 66;
            f536040A040A040A = 67;
        }
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, (CoroutineStart) null, c0155, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX INFO: renamed from: ѯѯѯѯѯ046F046F, reason: contains not printable characters */
    private final Object m2389046F046F(Continuation<? super String> continuation) throws InMobileException {
        C0167 c0167;
        if (continuation instanceof C0167) {
            c0167 = (C0167) continuation;
            int i = c0167.f584041704170417;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0167.f584041704170417 = i - Integer.MIN_VALUE;
                int i2 = f538040A040A;
                int i3 = f535040A040A040A040A;
                int i4 = f537040A040A040A;
                if (((i2 + i3) * i2) % i4 != f536040A040A040A) {
                    if ((i2 * (i3 + i2)) % i4 != 0) {
                        f538040A040A = 75;
                        f536040A040A040A = m2365040A040A040A();
                    }
                    f538040A040A = 63;
                    f536040A040A040A = 10;
                }
            } else {
                c0167 = new C0167(continuation);
            }
        } else {
            c0167 = new C0167(continuation);
        }
        Object objM209004230423042304230423 = c0167.f583041704170417;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0167.f584041704170417;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objM209004230423042304230423);
            C0089 c0089 = this.f544042E042E042E;
            List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.C0060.f80046304630463.m194504540454045404540454());
            c0167.f584041704170417 = 1;
            objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0167);
            if (objM209004230423042304230423 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM209004230423042304230423);
        }
        String str = (String) ((C0076) objM209004230423042304230423).m2033045404540454(C0058.C0060.f80046304630463.m194504540454045404540454());
        if (str != null) {
            return str;
        }
        throw new InMobileException("AFA Token unavailable", (String) null, (InMobileException.θθππθθθ) null, 6, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: ѯѯѯѯѯѯ046F, reason: contains not printable characters */
    public static final /* synthetic */ C0144 m2390046F(C0151 c0151) {
        C0144 c0144 = c0151.f549042E042E042E;
        if (((m2365040A040A040A() + f535040A040A040A040A) * m2365040A040A040A()) % f537040A040A040A != f536040A040A040A) {
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = 92;
        }
        return c0144;
    }

    /* JADX INFO: renamed from: ѯ046Fѯѯѯ046F046F, reason: contains not printable characters */
    public final void m2391046F046F046F(byte[] bArr) {
        CoroutineScope coroutineScope = this.f546042E042E042E042E;
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        int i = f538040A040A;
        if (((f535040A040A040A040A + i) * i) % f537040A040A040A != f536040A040A040A) {
            int iM2365040A040A040A = m2365040A040A040A();
            int i2 = f538040A040A;
            if (((f535040A040A040A040A + i2) * i2) % f537040A040A040A != f536040A040A040A) {
                f538040A040A = m2365040A040A040A();
                f536040A040A040A = 99;
            }
            f538040A040A = iM2365040A040A040A;
            f536040A040A040A = m2365040A040A040A();
        }
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, (CoroutineStart) null, new C0153(bArr, this, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: ѯѯ046Fѯѯ046F046F, reason: contains not printable characters */
    public final void m2392046F046F046F(byte[] bArr, String str, String str2, InMobileFIDO.AuthenticationMode authenticationMode) {
        Intrinsics.checkNotNullParameter(bArr, "userHandle");
        Intrinsics.checkNotNullParameter(str, "username");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        int i = f538040A040A;
        int i2 = f535040A040A040A040A;
        int i3 = f537040A040A040A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f536040A040A040A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f538040A040A = 20;
                f536040A040A040A = 79;
            }
            f538040A040A = m2365040A040A040A();
            f536040A040A040A = m2365040A040A040A();
        }
        Intrinsics.checkNotNullParameter(authenticationMode, "authenticationMode");
        BuildersKt.launch$default(this.f546042E042E042E042E, Dispatchers.getDefault(), (CoroutineStart) null, new C0161(bArr, str, str2, authenticationMode, null), 2, (Object) null);
    }
}
