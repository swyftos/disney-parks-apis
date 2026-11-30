package rrdmyaixwdidvtq;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001OBS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010(J\u0013\u0010+\u001a\u00020*H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J-\u00103\u001a\u00020&2\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020-2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00106R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00107R\"\u0010;\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u00010909088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010BR\"\u0010C\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u00010909088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lg/e;", "activityResultRegistry", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "Lkotlinx/coroutines/w0;", "Lcom/inmobile/auth/api/AFAServerApi;", "afaRemoteApi", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "siteConfig", "Lcom/inmobile/auth/FidoSessionStorage;", "fidoContext", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;Landroidx/lifecycle/e0;Lg/e;Lcom/inmobile/auth/InMobileFIDO$Callback;Lkotlinx/coroutines/w0;Lkotlinx/coroutines/w0;Lcom/inmobile/auth/FidoSessionStorage;)V", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "creationOptions", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "authenticationMode", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "copyToGoogleCredentialCreationOptions", "(Lcom/inmobile/auth/api/AuthenticatorSiteConfig;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "requestOptions", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialRequestOptions;", "copyToGoogleCredentialRequestOptions", "(Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialRequestOptions;", "Landroidx/activity/result/ActivityResult;", "activityResult", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "extractFidoClientResponse", "(Landroidx/activity/result/ActivityResult;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "", "handleFidoClientAuthenticationResponse", "(Landroidx/activity/result/ActivityResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFidoClientRegistrationResponse", "", "lookupAfaToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userHandle", "passkeyStartAuthentication", "([B)V", "username", "displayName", "passkeyStartRegistration", "([BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)V", "validateUserHandle", "([B)[B", "Lkotlinx/coroutines/w0;", "Lg/b;", "Landroidx/activity/result/IntentSenderRequest;", "kotlin.jvm.PlatformType", "authenticationIntentLauncher", "Lg/b;", "Lcom/inmobile/auth/CallbackHandler;", "callbackHandler", "Lcom/inmobile/auth/CallbackHandler;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "createCredentialIntentLauncher", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/auth/FidoSessionStorage;", "Lcom/google/android/gms/fido/fido2/Fido2ApiClient;", "gmsFidoClient", "Lcom/google/android/gms/fido/fido2/Fido2ApiClient;", "Landroidx/lifecycle/u;", "lifecycle", "Landroidx/lifecycle/u;", "Lkotlinx/coroutines/p0;", "lifecycleScope", "Lkotlinx/coroutines/p0;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleAwareFidoAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,465:1\n766#2:466\n857#2:467\n858#2:472\n1549#2:473\n1620#2,3:474\n1549#2:477\n1620#2,2:478\n1603#2,9:480\n1855#2:489\n1856#2:491\n1612#2:492\n1622#2:493\n12744#3,2:468\n12744#3,2:470\n1#4:490\n*S KotlinDebug\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent\n*L\n397#1:466\n397#1:467\n397#1:472\n402#1:473\n402#1:474,3\n450#1:477\n450#1:478,2\n454#1:480,9\n454#1:489\n454#1:491\n454#1:492\n450#1:493\n400#1:468,2\n401#1:470,2\n454#1:490\n*E\n"})
public final class p {
    public static final h l = new h(null);
    private static final s0.a m = s0.a;
    public static int n = 97;
    public static int o = 0;
    public static int p = 2;
    public static int q = 1;
    private final Context a;
    private final rrdmyaixwdidvtq.j b;
    private final kotlinx.coroutines.w0<AFAServerApi> c;
    private final kotlinx.coroutines.w0<AuthenticatorSiteConfig> d;
    private final gq0.s e;
    private final androidx.lifecycle.u f;
    private final kotlinx.coroutines.p0 g;
    private final Fido2ApiClient h;
    private final g.b<IntentSenderRequest> i;
    private final g.b<IntentSenderRequest> j;
    private final gq0.q k;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<String> {
        public final /* synthetic */ AuthenticatorResponse a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AuthenticatorResponse authenticatorResponse) {
            super(0);
            this.a = authenticatorResponse;
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 22;
        }

        public static int d() {
            return 2;
        }

        public final String e() {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(this.a.getClass());
            int iC = ((c() + a()) * c()) % d();
            b();
            return "Unexpected FIDO2 response type: " + orCreateKotlinClass.getQualifiedName();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            if (((c() + a()) * c()) % d() != b()) {
                int iC = c();
                int iA = (iC * (a() + iC)) % d();
            }
            return e();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$passkeyStartAuthentication$1", f = "LifecycleAwareFidoAgent.kt", i = {3}, l = {173, 174, 174, 177, 178}, m = "invokeSuspend", n = {"androidAuthOptions"}, s = {"L$1"})
    @SourceDebugExtension({"SMAP\nLifecycleAwareFidoAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleAwareFidoAgent.kt\ncom/inmobile/auth/LifecycleAwareFidoAgent$passkeyStartAuthentication$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,465:1\n1#2:466\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public Object j;
        public Object k;
        public int l;
        private /* synthetic */ Object m;
        public final /* synthetic */ byte[] n;
        public final /* synthetic */ p o;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function0<String> {
            public final /* synthetic */ String a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.a = str;
            }

            public static int a() {
                return 0;
            }

            public static int b() {
                return 2;
            }

            public static int c() {
                return 28;
            }

            public static int d() {
                return 1;
            }

            public final String e() {
                int iC = ((c() + d()) * c()) % b();
                a();
                int iC2 = ((c() + d()) * c()) % b();
                a();
                return this.a;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                int iC = c();
                int iD = (iC * (d() + iC)) % b();
                return e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(byte[] bArr, p pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.n = bArr;
            this.o = pVar;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 10;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.n, this.o, continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            int iM2 = ((m() + k()) * m()) % n();
            l();
            bVar.m = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % n();
            return o(p0Var, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00db  */
        /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:49:0x010a  */
        /* JADX WARN: Code duplicated, block: B:50:0x010b  */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0124, code lost:
        
            if (r12 == r0) goto L53;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            byte[] bArr;
            p pVar;
            AFAServerApi aFAServerApi;
            byte[] bArr2;
            p pVar2;
            byte[] bArr3;
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptionsJ;
            gq0.s sVarE;
            p pVar3;
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.l;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    byte[] bArr4 = this.n;
                    p pVar4 = this.o;
                    Result.Companion companion = Result.INSTANCE;
                    if (bArr4 != null) {
                        pVar4.l(bArr4);
                    }
                    kotlinx.coroutines.w0 w0VarZ = p.z(pVar4);
                    this.m = bArr4;
                    this.j = pVar4;
                    this.l = 1;
                    Object objAwait = w0VarZ.await(this);
                    if (objAwait != coroutine_suspended) {
                        bArr = bArr4;
                        obj = objAwait;
                        pVar = pVar4;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    p pVar5 = (p) this.j;
                    byte[] bArr5 = (byte[]) this.m;
                    ResultKt.throwOnFailure(obj);
                    pVar = pVar5;
                    bArr = bArr5;
                } else {
                    if (i == 2) {
                        aFAServerApi = (AFAServerApi) this.k;
                        pVar = (p) this.j;
                        bArr2 = (byte[]) this.m;
                        ResultKt.throwOnFailure(obj);
                        this.m = bArr2;
                        this.j = pVar;
                        this.k = null;
                        this.l = 3;
                        obj = aFAServerApi.authenticationStart((String) obj, bArr2, this);
                        if (obj == coroutine_suspended) {
                            pVar2 = pVar;
                            bArr3 = bArr2;
                            com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions2 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                            int iM = ((m() + k()) * m()) % n();
                            l();
                            publicKeyCredentialRequestOptionsJ = p.j(pVar2, publicKeyCredentialRequestOptions2);
                            sVarE = p.E(pVar2);
                            this.m = pVar2;
                            this.j = publicKeyCredentialRequestOptionsJ;
                            this.l = 4;
                            if (sVarE.b(bArr3, this) != coroutine_suspended) {
                                pVar3 = pVar2;
                                publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsJ;
                                Task signPendingIntent = p.r(pVar3).getSignPendingIntent(publicKeyCredentialRequestOptions);
                                Intrinsics.checkNotNullExpressionValue(signPendingIntent, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                                this.m = null;
                                this.j = null;
                                this.l = 5;
                                obj = sn0.b.a(signPendingIntent, this);
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        pVar2 = (p) this.j;
                        bArr3 = (byte[]) this.m;
                        ResultKt.throwOnFailure(obj);
                        int iM2 = m();
                        int iK = (iM2 * (k() + iM2)) % n();
                        com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions3 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                        int iM3 = ((m() + k()) * m()) % n();
                        l();
                        publicKeyCredentialRequestOptionsJ = p.j(pVar2, publicKeyCredentialRequestOptions3);
                        sVarE = p.E(pVar2);
                        this.m = pVar2;
                        this.j = publicKeyCredentialRequestOptionsJ;
                        this.l = 4;
                        if (sVarE.b(bArr3, this) != coroutine_suspended) {
                            pVar3 = pVar2;
                            publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsJ;
                            Task signPendingIntent2 = p.r(pVar3).getSignPendingIntent(publicKeyCredentialRequestOptions);
                            Intrinsics.checkNotNullExpressionValue(signPendingIntent2, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                            this.m = null;
                            this.j = null;
                            this.l = 5;
                            obj = sn0.b.a(signPendingIntent2, this);
                        }
                        return coroutine_suspended;
                    }
                    if (i == 4) {
                        Object obj2 = this.j;
                        int iM4 = m();
                        int iK2 = (iM4 * (k() + iM4)) % n();
                        publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj2;
                        pVar3 = (p) this.m;
                        ResultKt.throwOnFailure(obj);
                        Task signPendingIntent3 = p.r(pVar3).getSignPendingIntent(publicKeyCredentialRequestOptions);
                        Intrinsics.checkNotNullExpressionValue(signPendingIntent3, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                        this.m = null;
                        this.j = null;
                        this.l = 5;
                        obj = sn0.b.a(signPendingIntent3, this);
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                p pVar6 = this.o;
                InMobileFidoClientException inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                    String message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "Unspecified error";
                    }
                    String str = "Error while attempting to start authentication negotiation with the server: " + message;
                    w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new a(str));
                    gq0.q qVarS = p.s(pVar6);
                    InMobileFidoClientException inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException ? inMobileFidoClientExceptionM24exceptionOrNullimpl : null;
                    if (inMobileFidoClientException == null) {
                        inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                    }
                    qVarS.c(inMobileFidoClientException);
                }
                p pVar7 = this.o;
                if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                    PendingIntent pendingIntent = (PendingIntent) objM21constructorimpl;
                    Intrinsics.checkNotNullExpressionValue(pendingIntent, "pendingIntent");
                    p.n(pVar7).a(new IntentSenderRequest.a(pendingIntent).a());
                }
                return Unit.INSTANCE;
                AFAServerApi aFAServerApi2 = (AFAServerApi) obj;
                int iM5 = m();
                int iK3 = (iM5 * (k() + iM5)) % n();
                this.m = bArr;
                this.j = pVar;
                this.k = aFAServerApi2;
                this.l = 2;
                Object objU = p.u(pVar, this);
                if (objU != coroutine_suspended) {
                    byte[] bArr6 = bArr;
                    aFAServerApi = aFAServerApi2;
                    obj = objU;
                    bArr2 = bArr6;
                    this.m = bArr2;
                    this.j = pVar;
                    this.k = null;
                    this.l = 3;
                    obj = aFAServerApi.authenticationStart((String) obj, bArr2, this);
                    if (obj == coroutine_suspended) {
                        pVar2 = pVar;
                        bArr3 = bArr2;
                        com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions4 = (com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions) obj;
                        int iM6 = ((m() + k()) * m()) % n();
                        l();
                        publicKeyCredentialRequestOptionsJ = p.j(pVar2, publicKeyCredentialRequestOptions4);
                        sVarE = p.E(pVar2);
                        this.m = pVar2;
                        this.j = publicKeyCredentialRequestOptionsJ;
                        this.l = 4;
                        if (sVarE.b(bArr3, this) != coroutine_suspended) {
                            pVar3 = pVar2;
                            publicKeyCredentialRequestOptions = publicKeyCredentialRequestOptionsJ;
                            Task signPendingIntent4 = p.r(pVar3).getSignPendingIntent(publicKeyCredentialRequestOptions);
                            Intrinsics.checkNotNullExpressionValue(signPendingIntent4, "gmsFidoClient.getSignPen…ntent(androidAuthOptions)");
                            this.m = null;
                            this.j = null;
                            this.l = 5;
                            obj = sn0.b.a(signPendingIntent4, this);
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = ((b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$authenticationIntentLauncher$1$1", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ ActivityResult l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivityResult activityResult, Continuation<? super c> continuation) {
            super(2, continuation);
            this.l = activityResult;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 16;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = p.this.new c(this.l, continuation);
            int iN = ((n() + m()) * n()) % k();
            l();
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return o(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar = p.this;
                ActivityResult activityResult = this.l;
                Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
                this.j = 1;
                Object objB = p.B(pVar, activityResult, this);
                if (((n() + m()) * n()) % k() != l()) {
                    int iN = ((n() + m()) * n()) % k();
                    l();
                }
                if (objB == coroutine_suspended) {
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

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iN = ((n() + m()) * n()) % k();
            l();
            c cVar = (c) create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return cVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class d extends Lambda implements Function0<String> {
        public static final d a = new d();

        static {
            int iD = d();
            int iC = iD * (c() + iD);
            int iD2 = d();
            int iC2 = (iD2 * (c() + iD2)) % a();
            int iA = iC % a();
        }

        public d() {
            super(0);
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 99;
        }

        public final String e() {
            int iD = d();
            int iC = c();
            int iD2 = ((d() + c()) * d()) % a();
            b();
            int iD3 = ((iD + iC) * d()) % a();
            b();
            return "Validating credential...";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iD = d();
            int iC = (iD * (c() + iD)) % a();
            int iD2 = ((d() + c()) * d()) % a();
            b();
            return e();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<String> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.a = str;
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 88;
        }

        public static int d() {
            return 1;
        }

        public final String e() {
            return this.a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String strE = e();
            int iC = c();
            int iD = d();
            int iC2 = c();
            int iD2 = (iC2 * (d() + iC2)) % b();
            int iC3 = ((iC + iD) * c()) % b();
            a();
            return strE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class f extends Lambda implements Function0<String> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.a = str;
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 7;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String str = this.a;
            if (((d() + c()) * d()) % a() != b()) {
                int iD = ((d() + c()) * d()) % a();
                b();
            }
            return str;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class g extends Lambda implements Function0<String> {
        public final /* synthetic */ AuthenticatorResponse a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AuthenticatorResponse authenticatorResponse) {
            super(0);
            this.a = authenticatorResponse;
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 37;
        }

        public static int d() {
            return 2;
        }

        public final String e() {
            int iC = c();
            int iA = a() + iC;
            int iC2 = ((c() + a()) * c()) % d();
            b();
            int iD = (iC * iA) % d();
            return "Unexpected FIDO2 response type: " + Reflection.getOrCreateKotlinClass(this.a.getClass()).getQualifiedName();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String strE = e();
            int iC = c();
            if ((iC * (a() + iC)) % d() != 0) {
                int iC2 = c();
                int iA = (iC2 * (a() + iC2)) % d();
            }
            return strE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/auth/LifecycleAwareFidoAgent$Companion;", "", "<init>", "()V", "Lcom/inmobile/sse/logging/Bio$Companion;", "logger", "Lcom/inmobile/sse/logging/Bio$Companion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class h {
        private h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$passkeyStartRegistration$1", f = "LifecycleAwareFidoAgent.kt", i = {0, 1, 2, 3, 4}, l = {140, 141, 141, 145, 147, 151}, m = "invokeSuspend", n = {"userEntity", "userEntity", "userEntity", "creationOptions", "creationOptions"}, s = {"L$2", "L$2", "L$2", "L$2", "L$2"})
    public static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public Object j;
        public Object k;
        public Object l;
        public int m;
        private /* synthetic */ Object n;
        public final /* synthetic */ byte[] p;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;
        public final /* synthetic */ InMobileFIDO.AuthenticationMode s;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function0<String> {
            public static final a a = new a();

            static {
                int iC = c();
                if ((iC * (d() + iC)) % b() != 0) {
                    int iC2 = c();
                    int iD = (iC2 * (d() + iC2)) % b();
                }
            }

            public a() {
                super(0);
            }

            public static int a() {
                return 0;
            }

            public static int b() {
                return 2;
            }

            public static int c() {
                return 62;
            }

            public static int d() {
                return 1;
            }

            public final String e() {
                if (((c() + d()) * c()) % b() == a()) {
                    return "Prompting for credential creation...";
                }
                int iC = c();
                int iD = (iC * (d() + iC)) % b();
                return "Prompting for credential creation...";
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                int iC = ((c() + d()) * c()) % b();
                a();
                String strE = e();
                int iC2 = ((c() + d()) * c()) % b();
                a();
                return strE;
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class b extends Lambda implements Function0<String> {
            public final /* synthetic */ String a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.a = str;
            }

            public static int a() {
                return 1;
            }

            public static int b() {
                return 0;
            }

            public static int c() {
                return 84;
            }

            public static int d() {
                return 2;
            }

            public final String e() {
                String str = this.a;
                int iC = c();
                int iA = (iC * (a() + iC)) % d();
                return str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                int iC = ((c() + a()) * c()) % d();
                b();
                int iC2 = ((c() + a()) * c()) % d();
                b();
                return e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(byte[] bArr, String str, String str2, InMobileFIDO.AuthenticationMode authenticationMode, Continuation<? super i> continuation) {
            super(2, continuation);
            this.p = bArr;
            this.q = str;
            this.r = str2;
            this.s = authenticationMode;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 20;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            i iVar = p.this.new i(this.p, this.q, this.r, this.s, continuation);
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            iVar.n = obj;
            return iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            Object objO = o(p0Var, continuation);
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return objO;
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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            p pVar;
            InMobileFidoClientException inMobileFidoClientExceptionM24exceptionOrNullimpl;
            p pVar2;
            String message;
            String str;
            InMobileFidoClientException inMobileFidoClientException;
            p pVar3;
            InMobileFIDO.AuthenticationMode authenticationMode;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity;
            AFAServerApi aFAServerApi;
            Object objU;
            AFAServerApi aFAServerApi2;
            p pVar4;
            InMobileFIDO.AuthenticationMode authenticationMode2;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2;
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3;
            InMobileFIDO.AuthenticationMode authenticationMode3;
            p pVar5;
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions;
            gq0.s sVarE;
            p pVar6;
            InMobileFIDO.AuthenticationMode authenticationMode4;
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions2;
            p pVar7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.m) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        pVar3 = p.this;
                        byte[] bArr = this.p;
                        String str2 = this.q;
                        String str3 = this.r;
                        InMobileFIDO.AuthenticationMode authenticationMode5 = this.s;
                        int iM = ((m() + n()) * m()) % l();
                        k();
                        Result.Companion companion = Result.INSTANCE;
                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4 = new PublicKeyCredentialUserEntity(str2, pVar3.l(bArr), str3);
                        kotlinx.coroutines.w0 w0VarZ = p.z(pVar3);
                        this.n = pVar3;
                        this.j = authenticationMode5;
                        this.k = publicKeyCredentialUserEntity4;
                        this.m = 1;
                        obj = w0VarZ.await(this);
                        if (obj != coroutine_suspended) {
                            authenticationMode = authenticationMode5;
                            publicKeyCredentialUserEntity = publicKeyCredentialUserEntity4;
                            aFAServerApi = (AFAServerApi) obj;
                            this.n = pVar3;
                            this.j = authenticationMode;
                            this.k = publicKeyCredentialUserEntity;
                            this.l = aFAServerApi;
                            this.m = 2;
                            objU = p.u(pVar3, this);
                            if (objU == coroutine_suspended) {
                                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = publicKeyCredentialUserEntity;
                                aFAServerApi2 = aFAServerApi;
                                obj = objU;
                                pVar4 = pVar3;
                                authenticationMode2 = authenticationMode;
                                publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity5;
                                this.n = pVar4;
                                this.j = authenticationMode2;
                                this.k = publicKeyCredentialUserEntity2;
                                this.l = null;
                                this.m = 3;
                                obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                                if (obj != coroutine_suspended) {
                                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                    authenticationMode3 = authenticationMode2;
                                    pVar5 = pVar4;
                                    publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                                    sVarE = p.E(pVar5);
                                    this.n = pVar5;
                                    this.j = authenticationMode3;
                                    this.k = publicKeyCredentialCreationOptions;
                                    this.m = 4;
                                    if (sVarE.d(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                        pVar6 = pVar5;
                                        authenticationMode4 = authenticationMode3;
                                        publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                        kotlinx.coroutines.w0 w0VarM = p.m(pVar6);
                                        this.n = pVar6;
                                        this.j = authenticationMode4;
                                        this.k = publicKeyCredentialCreationOptions2;
                                        this.l = pVar6;
                                        this.m = 5;
                                        obj = w0VarM.await(this);
                                        if (obj != coroutine_suspended) {
                                            pVar7 = pVar6;
                                            Task registerPendingIntent = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                            Intrinsics.checkNotNullExpressionValue(registerPendingIntent, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                            this.n = null;
                                            this.j = null;
                                            this.k = null;
                                            this.l = null;
                                            this.m = 6;
                                            obj = sn0.b.a(registerPendingIntent, this);
                                            if (obj == coroutine_suspended) {
                                                int iM2 = ((m() + n()) * m()) % l();
                                                k();
                                                return coroutine_suspended;
                                            }
                                            objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                                            pVar = p.this;
                                            inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                            if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                                                message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                                                if (message == null) {
                                                    message = "Unspecified error";
                                                }
                                                str = "Error while attempting to start registration negotiation with the backend: " + message;
                                                w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                                                gq0.q qVarS = p.s(pVar);
                                                if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                                    inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                                                } else {
                                                    inMobileFidoClientException = null;
                                                }
                                                if (inMobileFidoClientException == null) {
                                                    inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                                }
                                                qVarS.a(inMobileFidoClientException);
                                            }
                                            pVar2 = p.this;
                                            if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                                PendingIntent pendingIntent = (PendingIntent) objM21constructorimpl;
                                                w0.g(p.y(), null, a.a, 1, null);
                                                Intrinsics.checkNotNullExpressionValue(pendingIntent, "pendingIntent");
                                                pVar2.i.a(new IntentSenderRequest.a(pendingIntent).a());
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) this.k;
                        authenticationMode = (InMobileFIDO.AuthenticationMode) this.j;
                        pVar3 = (p) this.n;
                        ResultKt.throwOnFailure(obj);
                        aFAServerApi = (AFAServerApi) obj;
                        this.n = pVar3;
                        this.j = authenticationMode;
                        this.k = publicKeyCredentialUserEntity;
                        this.l = aFAServerApi;
                        this.m = 2;
                        objU = p.u(pVar3, this);
                        if (objU == coroutine_suspended) {
                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = publicKeyCredentialUserEntity;
                            aFAServerApi2 = aFAServerApi;
                            obj = objU;
                            pVar4 = pVar3;
                            authenticationMode2 = authenticationMode;
                            publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity6;
                            this.n = pVar4;
                            this.j = authenticationMode2;
                            this.k = publicKeyCredentialUserEntity2;
                            this.l = null;
                            this.m = 3;
                            obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                            if (obj != coroutine_suspended) {
                                publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                authenticationMode3 = authenticationMode2;
                                pVar5 = pVar4;
                                publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                                sVarE = p.E(pVar5);
                                this.n = pVar5;
                                this.j = authenticationMode3;
                                this.k = publicKeyCredentialCreationOptions;
                                this.m = 4;
                                if (sVarE.d(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                    pVar6 = pVar5;
                                    authenticationMode4 = authenticationMode3;
                                    publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                    kotlinx.coroutines.w0 w0VarM2 = p.m(pVar6);
                                    this.n = pVar6;
                                    this.j = authenticationMode4;
                                    this.k = publicKeyCredentialCreationOptions2;
                                    this.l = pVar6;
                                    this.m = 5;
                                    obj = w0VarM2.await(this);
                                    if (obj != coroutine_suspended) {
                                        pVar7 = pVar6;
                                        Task registerPendingIntent2 = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                        Intrinsics.checkNotNullExpressionValue(registerPendingIntent2, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                        this.n = null;
                                        this.j = null;
                                        this.k = null;
                                        this.l = null;
                                        this.m = 6;
                                        obj = sn0.b.a(registerPendingIntent2, this);
                                        if (obj == coroutine_suspended) {
                                            int iM3 = ((m() + n()) * m()) % l();
                                            k();
                                            return coroutine_suspended;
                                        }
                                        objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                                        pVar = p.this;
                                        inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                        if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                                            message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                                            if (message == null) {
                                                message = "Unspecified error";
                                            }
                                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                                            w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                                            gq0.q qVarS2 = p.s(pVar);
                                            if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                                inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                                            } else {
                                                inMobileFidoClientException = null;
                                            }
                                            if (inMobileFidoClientException == null) {
                                                inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                            }
                                            qVarS2.a(inMobileFidoClientException);
                                        }
                                        pVar2 = p.this;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                            PendingIntent pendingIntent2 = (PendingIntent) objM21constructorimpl;
                                            w0.g(p.y(), null, a.a, 1, null);
                                            Intrinsics.checkNotNullExpressionValue(pendingIntent2, "pendingIntent");
                                            pVar2.i.a(new IntentSenderRequest.a(pendingIntent2).a());
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        aFAServerApi2 = (AFAServerApi) this.l;
                        publicKeyCredentialUserEntity2 = (PublicKeyCredentialUserEntity) this.k;
                        authenticationMode2 = (InMobileFIDO.AuthenticationMode) this.j;
                        pVar4 = (p) this.n;
                        ResultKt.throwOnFailure(obj);
                        this.n = pVar4;
                        this.j = authenticationMode2;
                        this.k = publicKeyCredentialUserEntity2;
                        this.l = null;
                        this.m = 3;
                        obj = aFAServerApi2.registrationStart((String) obj, publicKeyCredentialUserEntity2, this);
                        if (obj != coroutine_suspended) {
                            publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                            authenticationMode3 = authenticationMode2;
                            pVar5 = pVar4;
                            publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                            sVarE = p.E(pVar5);
                            this.n = pVar5;
                            this.j = authenticationMode3;
                            this.k = publicKeyCredentialCreationOptions;
                            this.m = 4;
                            if (sVarE.d(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                                pVar6 = pVar5;
                                authenticationMode4 = authenticationMode3;
                                publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                                kotlinx.coroutines.w0 w0VarM3 = p.m(pVar6);
                                this.n = pVar6;
                                this.j = authenticationMode4;
                                this.k = publicKeyCredentialCreationOptions2;
                                this.l = pVar6;
                                this.m = 5;
                                obj = w0VarM3.await(this);
                                if (obj != coroutine_suspended) {
                                    pVar7 = pVar6;
                                    Task registerPendingIntent3 = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                    Intrinsics.checkNotNullExpressionValue(registerPendingIntent3, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                    this.n = null;
                                    this.j = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = 6;
                                    obj = sn0.b.a(registerPendingIntent3, this);
                                    if (obj == coroutine_suspended) {
                                        int iM4 = ((m() + n()) * m()) % l();
                                        k();
                                        return coroutine_suspended;
                                    }
                                    objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                                    pVar = p.this;
                                    inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                    if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                                        message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                                        if (message == null) {
                                            message = "Unspecified error";
                                        }
                                        str = "Error while attempting to start registration negotiation with the backend: " + message;
                                        w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                                        gq0.q qVarS3 = p.s(pVar);
                                        if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                            inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                                        } else {
                                            inMobileFidoClientException = null;
                                        }
                                        if (inMobileFidoClientException == null) {
                                            inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                        }
                                        qVarS3.a(inMobileFidoClientException);
                                    }
                                    pVar2 = p.this;
                                    if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                        PendingIntent pendingIntent3 = (PendingIntent) objM21constructorimpl;
                                        w0.g(p.y(), null, a.a, 1, null);
                                        Intrinsics.checkNotNullExpressionValue(pendingIntent3, "pendingIntent");
                                        pVar2.i.a(new IntentSenderRequest.a(pendingIntent3).a());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        publicKeyCredentialUserEntity3 = (PublicKeyCredentialUserEntity) this.k;
                        authenticationMode3 = (InMobileFIDO.AuthenticationMode) this.j;
                        pVar5 = (p) this.n;
                        ResultKt.throwOnFailure(obj);
                        publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
                        sVarE = p.E(pVar5);
                        this.n = pVar5;
                        this.j = authenticationMode3;
                        this.k = publicKeyCredentialCreationOptions;
                        this.m = 4;
                        if (sVarE.d(publicKeyCredentialUserEntity3, this) == coroutine_suspended) {
                            pVar6 = pVar5;
                            authenticationMode4 = authenticationMode3;
                            publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions;
                            kotlinx.coroutines.w0 w0VarM4 = p.m(pVar6);
                            this.n = pVar6;
                            this.j = authenticationMode4;
                            this.k = publicKeyCredentialCreationOptions2;
                            this.l = pVar6;
                            this.m = 5;
                            obj = w0VarM4.await(this);
                            if (obj != coroutine_suspended) {
                                pVar7 = pVar6;
                                Task registerPendingIntent4 = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                                Intrinsics.checkNotNullExpressionValue(registerPendingIntent4, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                                this.n = null;
                                this.j = null;
                                this.k = null;
                                this.l = null;
                                this.m = 6;
                                obj = sn0.b.a(registerPendingIntent4, this);
                                if (obj == coroutine_suspended) {
                                    int iM5 = ((m() + n()) * m()) % l();
                                    k();
                                    return coroutine_suspended;
                                }
                                objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                                pVar = p.this;
                                inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                                    message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                                    if (message == null) {
                                        message = "Unspecified error";
                                    }
                                    str = "Error while attempting to start registration negotiation with the backend: " + message;
                                    w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                                    gq0.q qVarS4 = p.s(pVar);
                                    if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                        inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                                    } else {
                                        inMobileFidoClientException = null;
                                    }
                                    if (inMobileFidoClientException == null) {
                                        inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                    }
                                    qVarS4.a(inMobileFidoClientException);
                                }
                                pVar2 = p.this;
                                if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                    PendingIntent pendingIntent4 = (PendingIntent) objM21constructorimpl;
                                    w0.g(p.y(), null, a.a, 1, null);
                                    Intrinsics.checkNotNullExpressionValue(pendingIntent4, "pendingIntent");
                                    pVar2.i.a(new IntentSenderRequest.a(pendingIntent4).a());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 4:
                        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions3 = (PublicKeyCredentialCreationOptions) this.k;
                        InMobileFIDO.AuthenticationMode authenticationMode6 = (InMobileFIDO.AuthenticationMode) this.j;
                        p pVar8 = (p) this.n;
                        ResultKt.throwOnFailure(obj);
                        int iM6 = ((m() + n()) * m()) % l();
                        k();
                        publicKeyCredentialCreationOptions2 = publicKeyCredentialCreationOptions3;
                        pVar6 = pVar8;
                        authenticationMode4 = authenticationMode6;
                        kotlinx.coroutines.w0 w0VarM5 = p.m(pVar6);
                        this.n = pVar6;
                        this.j = authenticationMode4;
                        this.k = publicKeyCredentialCreationOptions2;
                        this.l = pVar6;
                        this.m = 5;
                        obj = w0VarM5.await(this);
                        if (obj != coroutine_suspended) {
                            pVar7 = pVar6;
                            Task registerPendingIntent5 = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                            Intrinsics.checkNotNullExpressionValue(registerPendingIntent5, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                            this.n = null;
                            this.j = null;
                            this.k = null;
                            this.l = null;
                            this.m = 6;
                            obj = sn0.b.a(registerPendingIntent5, this);
                            if (obj == coroutine_suspended) {
                                int iM7 = ((m() + n()) * m()) % l();
                                k();
                                return coroutine_suspended;
                            }
                            objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                            pVar = p.this;
                            inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                            if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                                message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                                if (message == null) {
                                    message = "Unspecified error";
                                }
                                str = "Error while attempting to start registration negotiation with the backend: " + message;
                                w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                                gq0.q qVarS5 = p.s(pVar);
                                if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                    inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                                } else {
                                    inMobileFidoClientException = null;
                                }
                                if (inMobileFidoClientException == null) {
                                    inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                                }
                                qVarS5.a(inMobileFidoClientException);
                            }
                            pVar2 = p.this;
                            if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                PendingIntent pendingIntent5 = (PendingIntent) objM21constructorimpl;
                                w0.g(p.y(), null, a.a, 1, null);
                                Intrinsics.checkNotNullExpressionValue(pendingIntent5, "pendingIntent");
                                pVar2.i.a(new IntentSenderRequest.a(pendingIntent5).a());
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 5:
                        pVar6 = (p) this.l;
                        publicKeyCredentialCreationOptions2 = (PublicKeyCredentialCreationOptions) this.k;
                        authenticationMode4 = (InMobileFIDO.AuthenticationMode) this.j;
                        pVar7 = (p) this.n;
                        int iM8 = ((m() + n()) * m()) % l();
                        k();
                        ResultKt.throwOnFailure(obj);
                        Task registerPendingIntent6 = p.r(pVar7).getRegisterPendingIntent(pVar6.p((AuthenticatorSiteConfig) obj, publicKeyCredentialCreationOptions2, authenticationMode4));
                        Intrinsics.checkNotNullExpressionValue(registerPendingIntent6, "gmsFidoClient.getRegiste…nt(googleCreationOptions)");
                        this.n = null;
                        this.j = null;
                        this.k = null;
                        this.l = null;
                        this.m = 6;
                        obj = sn0.b.a(registerPendingIntent6, this);
                        if (obj == coroutine_suspended) {
                            int iM9 = ((m() + n()) * m()) % l();
                            k();
                            return coroutine_suspended;
                        }
                        objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                        pVar = p.this;
                        inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                        if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                            message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Unspecified error";
                            }
                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                            w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                            gq0.q qVarS6 = p.s(pVar);
                            if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                            } else {
                                inMobileFidoClientException = null;
                            }
                            if (inMobileFidoClientException == null) {
                                inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                            }
                            qVarS6.a(inMobileFidoClientException);
                        }
                        pVar2 = p.this;
                        if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                            PendingIntent pendingIntent6 = (PendingIntent) objM21constructorimpl;
                            w0.g(p.y(), null, a.a, 1, null);
                            Intrinsics.checkNotNullExpressionValue(pendingIntent6, "pendingIntent");
                            pVar2.i.a(new IntentSenderRequest.a(pendingIntent6).a());
                        }
                        return Unit.INSTANCE;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        objM21constructorimpl = Result.m21constructorimpl((PendingIntent) obj);
                        pVar = p.this;
                        inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                        if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
                            message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Unspecified error";
                            }
                            str = "Error while attempting to start registration negotiation with the backend: " + message;
                            w0.f(p.y(), inMobileFidoClientExceptionM24exceptionOrNullimpl, new b(str));
                            gq0.q qVarS7 = p.s(pVar);
                            if (inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException) {
                                inMobileFidoClientException = inMobileFidoClientExceptionM24exceptionOrNullimpl;
                            } else {
                                inMobileFidoClientException = null;
                            }
                            if (inMobileFidoClientException == null) {
                                inMobileFidoClientException = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                            }
                            qVarS7.a(inMobileFidoClientException);
                        }
                        pVar2 = p.this;
                        if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                            PendingIntent pendingIntent7 = (PendingIntent) objM21constructorimpl;
                            w0.g(p.y(), null, a.a, 1, null);
                            Intrinsics.checkNotNullExpressionValue(pendingIntent7, "pendingIntent");
                            pVar2.i.a(new IntentSenderRequest.a(pendingIntent7).a());
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            i iVar = (i) create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return iVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class j extends Lambda implements Function0<String> {
        public static final j a = new j();

        static {
            int iD = d();
            int iC = (iD * (c() + iD)) % a();
            int iD2 = ((d() + c()) * d()) % a();
            b();
        }

        public j() {
            super(0);
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 59;
        }

        public final String e() {
            int iD = d();
            int iC = (iD * (c() + iD)) % a();
            int iD2 = ((d() + c()) * d()) % a();
            b();
            return "No response from FIDO client";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iD = (d() + c()) * d();
            int iD2 = d();
            int iC = (iD2 * (c() + iD2)) % a();
            int iA = iD % a();
            b();
            return e();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class k extends Lambda implements Function0<String> {
        public static final k a = new k();

        public k() {
            super(0);
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 56;
        }

        public static int d() {
            return 1;
        }

        public final String e() {
            int iC = ((c() + d()) * c()) % b();
            a();
            int iC2 = ((c() + d()) * c()) % b();
            a();
            return "Registering new credential";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String strE = e();
            int iC = ((c() + d()) * c()) % b();
            a();
            int iC2 = c();
            int iD = (iC2 * (d() + iC2)) % b();
            return strE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class l extends Lambda implements Function0<String> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.a = str;
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 95;
        }

        public static int d() {
            return 2;
        }

        public final String e() {
            if (((c() + b()) * c()) % d() != a()) {
                int iC = c();
                int iB = (iC * (b() + iC)) % d();
            }
            return this.a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String strE = e();
            int iC = ((c() + b()) * c()) % d();
            a();
            return strE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {361}, m = "lookupAfaToken", n = {}, s = {})
    public static final class m extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 25;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            this.j = obj;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            this.l |= IntCompanionObject.MIN_VALUE;
            return p.u(p.this, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class n {
        public static final /* synthetic */ int[] a;
        public static int b = 58;
        public static int c = 1;
        public static int d = 2;
        public static int e;

        static {
            int[] iArr = new int[InMobileFIDO.AuthenticationMode.values().length];
            try {
                int iOrdinal = InMobileFIDO.AuthenticationMode.CLOUD.ordinal();
                int i = b;
                if ((i * (c + i)) % d != 0) {
                    b = b();
                    c = 30;
                }
                iArr[iOrdinal] = 1;
                int i2 = b;
                if (((c + i2) * i2) % a() != e) {
                    b = 87;
                    e = b();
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
            a = iArr;
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 94;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3}, l = {297, 309, 310, 309}, m = "handleFidoClientAuthenticationResponse", n = {"this", "credential", "authenticatorResponse", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "this", "credential", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "authenticatorAssertionResponse", "userHandle", "this", "credential", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246", "authenticatorAssertionResponse", "userHandle", "this", "$this$handleFidoClientAuthenticationResponse_u24lambda_u246"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$0", "L$1"})
    public static final class o extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 82;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            this.p = obj;
            this.r |= IntCompanionObject.MIN_VALUE;
            p pVar = p.this;
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return p.B(pVar, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.p$p, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0103p extends Lambda implements Function0<String> {
        public static final C0103p a = new C0103p();

        static {
            if (((c() + d()) * c()) % b() != a()) {
                int iC = ((c() + d()) * c()) % b();
                a();
            }
        }

        public C0103p() {
            super(0);
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 1;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            if (((c() + d()) * c()) % b() == a()) {
                return "Credential created and registered";
            }
            int iC = c();
            int iD = (iC * (d() + iC)) % b();
            return "Credential created and registered";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class q extends Lambda implements Function0<String> {
        public static final q a = new q();

        static {
            if (((d() + b()) * d()) % c() != a()) {
                int iD = d();
                int iB = (iD * (b() + iD)) % c();
            }
        }

        public q() {
            super(0);
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 79;
        }

        public final String e() {
            int iD = d();
            int iB = (iD * (b() + iD)) % c();
            int iD2 = ((d() + b()) * d()) % c();
            a();
            return "Authentication successful";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iD = d();
            int iB = (iD * (b() + iD)) % c();
            return e();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class r extends Lambda implements Function0<String> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str) {
            super(0);
            this.a = str;
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 61;
        }

        public static int d() {
            return 1;
        }

        public final String e() {
            if (((c() + d()) * c()) % b() != a()) {
                int iC = c();
                int iD = (iC * (d() + iC)) % b();
            }
            return this.a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iC = c();
            int iD = (iC * (d() + iC)) % b();
            String strE = e();
            int iC2 = c();
            int iD2 = (iC2 * (d() + iC2)) % b();
            return strE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent$createCredentialIntentLauncher$1$1", f = "LifecycleAwareFidoAgent.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class s extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ ActivityResult l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(ActivityResult activityResult, Continuation<? super s> continuation) {
            super(2, continuation);
            this.l = activityResult;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 20;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            if (((n() + l()) * n()) % m() != k()) {
                int iN = ((n() + l()) * n()) % m();
                k();
            }
            return p.this.new s(this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            Object objO = o(p0Var, continuation);
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            return objO;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar = p.this;
                ActivityResult activityResult = this.l;
                int iN2 = ((n() + l()) * n()) % m();
                k();
                Intrinsics.checkNotNullExpressionValue(activityResult, "activityResult");
                this.j = 1;
                if (p.o(pVar, activityResult, this) == coroutine_suspended) {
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

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            s sVar = (s) create(p0Var, continuation);
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            return sVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.LifecycleAwareFidoAgent", f = "LifecycleAwareFidoAgent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3}, l = {232, 235, 236, 235}, m = "handleFidoClientRegistrationResponse", n = {"this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "authenticatorAttestationResponse", "this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity", "authenticatorAttestationResponse", "this", "credential", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity", "authenticatorAttestationResponse", "this", "$this$handleFidoClientRegistrationResponse_u24lambda_u244", "userEntity"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    public static final class t extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public t(Continuation<? super t> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 16;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= IntCompanionObject.MIN_VALUE;
            p pVar = p.this;
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return p.o(pVar, null, this);
        }
    }

    static {
        int i2 = n;
        if (((q + i2) * i2) % p != c()) {
            n = d();
            o = d();
            int i3 = n;
            if ((i3 * (e() + i3)) % f() != 0) {
                n = 76;
                o = 83;
            }
        }
    }

    public p(Context context, rrdmyaixwdidvtq.j dataManager, androidx.lifecycle.e0 lifecycleOwner, g.e activityResultRegistry, InMobileFIDO.Callback callback, kotlinx.coroutines.w0<AFAServerApi> afaRemoteApi, kotlinx.coroutines.w0<AuthenticatorSiteConfig> siteConfig, gq0.s fidoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activityResultRegistry, "activityResultRegistry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(afaRemoteApi, "afaRemoteApi");
        Intrinsics.checkNotNullParameter(siteConfig, "siteConfig");
        Intrinsics.checkNotNullParameter(fidoContext, "fidoContext");
        this.a = context;
        this.b = dataManager;
        this.c = afaRemoteApi;
        this.d = siteConfig;
        this.e = fidoContext;
        androidx.lifecycle.u lifecycle = lifecycleOwner.getLifecycle();
        this.f = lifecycle;
        this.g = androidx.lifecycle.c0.a(lifecycle);
        Fido2ApiClient fido2ApiClient = Fido.getFido2ApiClient(context);
        Intrinsics.checkNotNullExpressionValue(fido2ApiClient, "getFido2ApiClient(context)");
        this.h = fido2ApiClient;
        g.b<IntentSenderRequest> bVarN = activityResultRegistry.n("InMobileFIDO_credentialCreation", lifecycleOwner, new h.j(), new g.a() { // from class: gq0.t
            public final void a(Object obj) {
                rrdmyaixwdidvtq.p.k(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarN, "activityResultRegistry.r…tyResult)\n        }\n    }");
        this.i = bVarN;
        g.b<IntentSenderRequest> bVarN2 = activityResultRegistry.n("InMobileFIDO_authentication", lifecycleOwner, new h.j(), new g.a() { // from class: gq0.u
            public final void a(Object obj) {
                rrdmyaixwdidvtq.p.C(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarN2, "activityResultRegistry.r…tyResult)\n        }\n    }");
        this.j = bVarN2;
        this.k = new gq0.q(lifecycle, callback);
    }

    private final PublicKeyCredential A(ActivityResult activityResult) {
        if (activityResult.b() != -1) {
            return null;
        }
        Intent intentA = activityResult.a();
        byte[] byteArrayExtra = intentA != null ? intentA.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
        if (byteArrayExtra != null) {
            return PublicKeyCredential.deserializeFromBytes(byteArrayExtra);
        }
        s0.a aVar = m;
        j jVar = j.a;
        int i2 = n;
        if ((i2 * (q + i2)) % p != 0) {
            n = d();
            o = d();
        }
        w0.i(aVar, null, jVar, 1, null);
        return null;
    }

    public static final /* synthetic */ Object B(p pVar, ActivityResult activityResult, Continuation continuation) {
        int i2 = n;
        if (((q + i2) * i2) % p != o) {
            n = 12;
            o = 24;
        }
        return pVar.t(activityResult, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(p this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlinx.coroutines.p0 p0Var = this$0.g;
        kotlinx.coroutines.l0 l0VarA = g1.a();
        c cVar = this$0.new c(activityResult, null);
        int iE = n + e();
        int i2 = n;
        int i3 = iE * i2;
        if (((q + i2) * i2) % p != c()) {
            n = 40;
            o = d();
        }
        if (i3 % p != o) {
            n = 66;
            o = 67;
        }
        kotlinx.coroutines.k.d(p0Var, l0VarA, null, cVar, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    private final Object D(Continuation<? super String> continuation) throws InMobileException {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                mVar.l = i2 - IntCompanionObject.MIN_VALUE;
                int i3 = n;
                int i4 = q;
                int i5 = p;
                if (((i3 + i4) * i3) % i5 != o) {
                    if ((i3 * (i4 + i3)) % i5 != 0) {
                        n = 75;
                        o = d();
                    }
                    n = 63;
                    o = 10;
                }
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objA = mVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = mVar.l;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objA);
            rrdmyaixwdidvtq.j jVar = this.b;
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.b.a.d());
            mVar.l = 1;
            objA = jVar.a(listListOf, mVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        String str = (String) ((rrdmyaixwdidvtq.f) objA).f(rrdmyaixwdidvtq.a.b.a.d());
        if (str != null) {
            return str;
        }
        throw new InMobileException("AFA Token unavailable", (String) null, (InMobileException.θθππθθθ) null, 6, (DefaultConstructorMarker) null);
    }

    public static final /* synthetic */ gq0.s E(p pVar) {
        gq0.s sVar = pVar.e;
        if (((d() + q) * d()) % p != o) {
            n = d();
            o = 92;
        }
        return sVar;
    }

    public static int c() {
        return 0;
    }

    public static int d() {
        return 41;
    }

    public static int e() {
        return 1;
    }

    public static int f() {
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
    private final Object h(ActivityResult activityResult, Continuation<? super Unit> continuation) {
        t tVar;
        p pVar;
        Object objM21constructorimpl;
        p pVar2;
        PublicKeyCredential publicKeyCredentialA;
        gq0.q qVar;
        InMobileFidoClientException inMobileFidoClientException;
        AuthenticatorAttestationResponse authenticatorAttestationResponse;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity;
        int i2;
        Object objAwait;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2;
        AuthenticatorAttestationResponse authenticatorAttestationResponse2;
        PublicKeyCredential publicKeyCredential;
        p pVar3;
        int i3;
        AFAServerApi aFAServerApi;
        Object objD;
        AFAServerApi aFAServerApi2;
        PublicKeyCredential publicKeyCredential2;
        p pVar4;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3;
        p pVar5;
        AuthenticatorAttestationResponse authenticatorAttestationResponse3;
        String id;
        p pVar6;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4;
        int i4;
        p pVar7 = this;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i5 = tVar.r;
            if ((i5 & IntCompanionObject.MIN_VALUE) != 0) {
                tVar.r = i5 - IntCompanionObject.MIN_VALUE;
            } else {
                tVar = pVar7.new t(continuation);
            }
        } else {
            tVar = pVar7.new t(continuation);
        }
        t tVar2 = tVar;
        Object objE = tVar2.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = tVar2.r;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(objE);
                publicKeyCredentialA = A(activityResult);
                AuthenticatorResponse response = publicKeyCredentialA != null ? publicKeyCredentialA.getResponse() : null;
                if (response instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) {
                    w0.g(m, null, k.a, 1, null);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        byte[] clientDataJSON = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) response).getClientDataJSON();
                        Intrinsics.checkNotNullExpressionValue(clientDataJSON, "authenticatorResponse.clientDataJSON");
                        byte[] attestationObject = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) response).getAttestationObject();
                        Intrinsics.checkNotNullExpressionValue(attestationObject, "authenticatorResponse.attestationObject");
                        authenticatorAttestationResponse = new AuthenticatorAttestationResponse(clientDataJSON, attestationObject, (List) null, 4, (DefaultConstructorMarker) null);
                        gq0.s sVar = pVar7.e;
                        tVar2.j = pVar7;
                        tVar2.k = publicKeyCredentialA;
                        tVar2.l = pVar7;
                        tVar2.m = authenticatorAttestationResponse;
                        tVar2.r = 1;
                        objE = sVar.e(tVar2);
                        if (objE != coroutine_suspended) {
                            pVar = pVar7;
                            if (objE == null) {
                                i3 = n;
                                if (((q + i3) * i3) % p != o) {
                                    n = d();
                                    o = d();
                                }
                                throw new IllegalStateException("Registration request information was not found");
                            }
                            publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objE;
                            kotlinx.coroutines.w0<AFAServerApi> w0Var = pVar7.c;
                            tVar2.j = pVar;
                            tVar2.k = publicKeyCredentialA;
                            tVar2.l = pVar7;
                            tVar2.m = publicKeyCredentialUserEntity;
                            i2 = n;
                            if ((i2 * (q + i2)) % p != 0) {
                                n = 79;
                                o = 58;
                            }
                            tVar2.n = authenticatorAttestationResponse;
                            tVar2.r = 2;
                            objAwait = w0Var.await(tVar2);
                            if (objAwait == coroutine_suspended) {
                                p pVar8 = pVar7;
                                publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity;
                                objE = objAwait;
                                authenticatorAttestationResponse2 = authenticatorAttestationResponse;
                                publicKeyCredential = publicKeyCredentialA;
                                pVar3 = pVar8;
                                aFAServerApi = (AFAServerApi) objE;
                                tVar2.j = pVar;
                                tVar2.k = publicKeyCredential;
                                tVar2.l = pVar3;
                                tVar2.m = publicKeyCredentialUserEntity2;
                                tVar2.n = authenticatorAttestationResponse2;
                                tVar2.o = aFAServerApi;
                                tVar2.r = 3;
                                objD = pVar3.D(tVar2);
                                if (objD != coroutine_suspended) {
                                    AuthenticatorAttestationResponse authenticatorAttestationResponse4 = authenticatorAttestationResponse2;
                                    aFAServerApi2 = aFAServerApi;
                                    objE = objD;
                                    publicKeyCredential2 = publicKeyCredential;
                                    pVar4 = pVar;
                                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                                    pVar5 = pVar3;
                                    authenticatorAttestationResponse3 = authenticatorAttestationResponse4;
                                    id = publicKeyCredential2.getId();
                                    Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                                    tVar2.j = pVar4;
                                    tVar2.k = pVar5;
                                    tVar2.l = publicKeyCredentialUserEntity3;
                                    tVar2.m = null;
                                    tVar2.n = null;
                                    tVar2.o = null;
                                    tVar2.r = 4;
                                    if (aFAServerApi2.registrationFinish((String) objE, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, tVar2) != coroutine_suspended) {
                                        pVar6 = pVar5;
                                        publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                                        pVar2 = pVar4;
                                        s0.a aVar = m;
                                        i4 = n;
                                        if ((i4 * (q + i4)) % p != 0) {
                                            n = 9;
                                            o = 80;
                                        }
                                        w0.g(aVar, null, C0103p.a, 1, null);
                                        pVar6.k.g(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                                        objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        pVar = pVar7;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                        pVar2 = pVar;
                    }
                } else {
                    if (response instanceof AuthenticatorErrorResponse) {
                        qVar = pVar7.k;
                        inMobileFidoClientException = new InMobileFidoClientException(((AuthenticatorErrorResponse) response).getErrorMessage(), ((AuthenticatorErrorResponse) response).getErrorCode());
                    } else if (response == null) {
                        w0.i(m, null, new r("No response from Google FIDO client. Operation may have been aborted."), 1, null);
                        pVar7.k.a(new InMobileFidoClientException("No response from Google FIDO client. Operation may have been aborted.", (ErrorCode) null, 2, (DefaultConstructorMarker) null));
                    } else {
                        w0.i(m, null, new g(response), 1, null);
                        qVar = pVar7.k;
                        inMobileFidoClientException = new InMobileFidoClientException("Google API client returned an unexpected FIDO2 response type for an attestation request: " + Reflection.getOrCreateKotlinClass(response.getClass()).getQualifiedName(), (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                    }
                    qVar.a(inMobileFidoClientException);
                }
                return Unit.INSTANCE;
            }
            if (i6 == 1) {
                AuthenticatorAttestationResponse authenticatorAttestationResponse5 = (AuthenticatorAttestationResponse) tVar2.m;
                p pVar9 = (p) tVar2.l;
                publicKeyCredentialA = (PublicKeyCredential) tVar2.k;
                pVar = (p) tVar2.j;
                try {
                    ResultKt.throwOnFailure(objE);
                    authenticatorAttestationResponse = authenticatorAttestationResponse5;
                    pVar7 = pVar9;
                    if (objE == null) {
                        i3 = n;
                        if (((q + i3) * i3) % p != o) {
                            n = d();
                            o = d();
                        }
                        throw new IllegalStateException("Registration request information was not found");
                    }
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objE;
                    kotlinx.coroutines.w0<AFAServerApi> w0Var2 = pVar7.c;
                    tVar2.j = pVar;
                    tVar2.k = publicKeyCredentialA;
                    tVar2.l = pVar7;
                    tVar2.m = publicKeyCredentialUserEntity;
                    i2 = n;
                    if ((i2 * (q + i2)) % p != 0) {
                        n = 79;
                        o = 58;
                    }
                    tVar2.n = authenticatorAttestationResponse;
                    tVar2.r = 2;
                    objAwait = w0Var2.await(tVar2);
                    if (objAwait == coroutine_suspended) {
                        p pVar10 = pVar7;
                        publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity;
                        objE = objAwait;
                        authenticatorAttestationResponse2 = authenticatorAttestationResponse;
                        publicKeyCredential = publicKeyCredentialA;
                        pVar3 = pVar10;
                        aFAServerApi = (AFAServerApi) objE;
                        tVar2.j = pVar;
                        tVar2.k = publicKeyCredential;
                        tVar2.l = pVar3;
                        tVar2.m = publicKeyCredentialUserEntity2;
                        tVar2.n = authenticatorAttestationResponse2;
                        tVar2.o = aFAServerApi;
                        tVar2.r = 3;
                        objD = pVar3.D(tVar2);
                        if (objD != coroutine_suspended) {
                            AuthenticatorAttestationResponse authenticatorAttestationResponse6 = authenticatorAttestationResponse2;
                            aFAServerApi2 = aFAServerApi;
                            objE = objD;
                            publicKeyCredential2 = publicKeyCredential;
                            pVar4 = pVar;
                            publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                            pVar5 = pVar3;
                            authenticatorAttestationResponse3 = authenticatorAttestationResponse6;
                            id = publicKeyCredential2.getId();
                            Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                            tVar2.j = pVar4;
                            tVar2.k = pVar5;
                            tVar2.l = publicKeyCredentialUserEntity3;
                            tVar2.m = null;
                            tVar2.n = null;
                            tVar2.o = null;
                            tVar2.r = 4;
                            if (aFAServerApi2.registrationFinish((String) objE, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, tVar2) != coroutine_suspended) {
                                pVar6 = pVar5;
                                publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                                pVar2 = pVar4;
                                s0.a aVar2 = m;
                                i4 = n;
                                if ((i4 * (q + i4)) % p != 0) {
                                    n = 9;
                                    o = 80;
                                }
                                w0.g(aVar2, null, C0103p.a, 1, null);
                                pVar6.k.g(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                                objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                    pVar2 = pVar;
                }
            } else {
                if (i6 == 2) {
                    AuthenticatorAttestationResponse authenticatorAttestationResponse7 = (AuthenticatorAttestationResponse) tVar2.n;
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = (PublicKeyCredentialUserEntity) tVar2.m;
                    pVar3 = (p) tVar2.l;
                    PublicKeyCredential publicKeyCredential3 = (PublicKeyCredential) tVar2.k;
                    p pVar11 = (p) tVar2.j;
                    ResultKt.throwOnFailure(objE);
                    authenticatorAttestationResponse2 = authenticatorAttestationResponse7;
                    publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity5;
                    publicKeyCredential = publicKeyCredential3;
                    pVar = pVar11;
                    aFAServerApi = (AFAServerApi) objE;
                    tVar2.j = pVar;
                    tVar2.k = publicKeyCredential;
                    tVar2.l = pVar3;
                    tVar2.m = publicKeyCredentialUserEntity2;
                    tVar2.n = authenticatorAttestationResponse2;
                    tVar2.o = aFAServerApi;
                    tVar2.r = 3;
                    objD = pVar3.D(tVar2);
                    if (objD != coroutine_suspended) {
                        AuthenticatorAttestationResponse authenticatorAttestationResponse8 = authenticatorAttestationResponse2;
                        aFAServerApi2 = aFAServerApi;
                        objE = objD;
                        publicKeyCredential2 = publicKeyCredential;
                        pVar4 = pVar;
                        publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity2;
                        pVar5 = pVar3;
                        authenticatorAttestationResponse3 = authenticatorAttestationResponse8;
                        id = publicKeyCredential2.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                        tVar2.j = pVar4;
                        tVar2.k = pVar5;
                        tVar2.l = publicKeyCredentialUserEntity3;
                        tVar2.m = null;
                        tVar2.n = null;
                        tVar2.o = null;
                        tVar2.r = 4;
                        if (aFAServerApi2.registrationFinish((String) objE, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, tVar2) != coroutine_suspended) {
                            pVar6 = pVar5;
                            publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                            pVar2 = pVar4;
                            s0.a aVar3 = m;
                            i4 = n;
                            if ((i4 * (q + i4)) % p != 0) {
                                n = 9;
                                o = 80;
                            }
                            w0.g(aVar3, null, C0103p.a, 1, null);
                            pVar6.k.g(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                            objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 == 3) {
                    AFAServerApi aFAServerApi3 = (AFAServerApi) tVar2.o;
                    AuthenticatorAttestationResponse authenticatorAttestationResponse9 = (AuthenticatorAttestationResponse) tVar2.n;
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = (PublicKeyCredentialUserEntity) tVar2.m;
                    p pVar12 = (p) tVar2.l;
                    PublicKeyCredential publicKeyCredential4 = (PublicKeyCredential) tVar2.k;
                    pVar4 = (p) tVar2.j;
                    ResultKt.throwOnFailure(objE);
                    aFAServerApi2 = aFAServerApi3;
                    pVar5 = pVar12;
                    authenticatorAttestationResponse3 = authenticatorAttestationResponse9;
                    publicKeyCredentialUserEntity3 = publicKeyCredentialUserEntity6;
                    publicKeyCredential2 = publicKeyCredential4;
                    id = publicKeyCredential2.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "credential.id");
                    tVar2.j = pVar4;
                    tVar2.k = pVar5;
                    tVar2.l = publicKeyCredentialUserEntity3;
                    tVar2.m = null;
                    tVar2.n = null;
                    tVar2.o = null;
                    tVar2.r = 4;
                    if (aFAServerApi2.registrationFinish((String) objE, id, authenticatorAttestationResponse3, publicKeyCredentialUserEntity3, tVar2) != coroutine_suspended) {
                        pVar6 = pVar5;
                        publicKeyCredentialUserEntity4 = publicKeyCredentialUserEntity3;
                        pVar2 = pVar4;
                        s0.a aVar4 = m;
                        i4 = n;
                        if ((i4 * (q + i4)) % p != 0) {
                            n = 9;
                            o = 80;
                        }
                        w0.g(aVar4, null, C0103p.a, 1, null);
                        pVar6.k.g(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                        objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                }
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                publicKeyCredentialUserEntity4 = (PublicKeyCredentialUserEntity) tVar2.l;
                pVar6 = (p) tVar2.k;
                pVar2 = (p) tVar2.j;
                try {
                    ResultKt.throwOnFailure(objE);
                    s0.a aVar5 = m;
                    i4 = n;
                    if ((i4 * (q + i4)) % p != 0) {
                        n = 9;
                        o = 80;
                    }
                    w0.g(aVar5, null, C0103p.a, 1, null);
                    pVar6.k.g(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                    objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    pVar = pVar2;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                    pVar2 = pVar;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            pVar = pVar4;
        }
        InMobileFidoClientException inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
            String message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unspecified error";
            }
            String str = "Error while attempting to complete registration with the backend: " + message;
            w0.f(m, inMobileFidoClientExceptionM24exceptionOrNullimpl, new e(str));
            gq0.q qVar2 = pVar2.k;
            if (((n + e()) * n) % p != o) {
                n = d();
                o = 92;
            }
            InMobileFidoClientException inMobileFidoClientException2 = inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException ? inMobileFidoClientExceptionM24exceptionOrNullimpl : null;
            if (inMobileFidoClientException2 == null) {
                inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
            }
            qVar2.a(inMobileFidoClientException2);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ PublicKeyCredentialRequestOptions j(p pVar, com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
        if (((d() + q) * d()) % p != o) {
            n = 58;
            o = d();
        }
        int iD = d();
        if ((iD * (q + iD)) % f() != 0) {
            n = d();
            o = 54;
        }
        return pVar.w(publicKeyCredentialRequestOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(p this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlinx.coroutines.p0 p0Var = this$0.g;
        int i2 = n;
        if (((q + i2) * i2) % f() != o) {
            n = 81;
            o = 55;
        }
        kotlinx.coroutines.l0 l0VarA = g1.a();
        s sVar = this$0.new s(activityResult, null);
        int i3 = n;
        if (((q + i3) * i3) % f() != o) {
            n = 38;
            o = d();
        }
        kotlinx.coroutines.k.d(p0Var, l0VarA, null, sVar, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public final byte[] l(byte[] bArr) throws InvalidParameterException {
        int length = bArr.length;
        if (1 <= length) {
            int iD = d();
            if ((iD * (q + iD)) % f() != 0) {
                n = 55;
                o = 11;
            }
            if (length < 65) {
                return bArr;
            }
        }
        throw new InvalidParameterException("User handle must be between 1 and 64 bytes long", (String) null, 2, (DefaultConstructorMarker) null);
    }

    public static final /* synthetic */ kotlinx.coroutines.w0 m(p pVar) {
        int i2 = n;
        if ((i2 * (e() + i2)) % p != 0) {
            n = d();
            o = 46;
        }
        return pVar.d;
    }

    public static final /* synthetic */ g.b n(p pVar) {
        g.b<IntentSenderRequest> bVar = pVar.j;
        int i2 = n;
        if (((q + i2) * i2) % f() != o) {
            int i3 = n;
            if ((i3 * (q + i3)) % p != 0) {
                n = 35;
                o = d();
            }
            n = 9;
            o = d();
        }
        return bVar;
    }

    public static final /* synthetic */ Object o(p pVar, ActivityResult activityResult, Continuation continuation) {
        int i2 = n;
        if (((q + i2) * i2) % p != o) {
            n = 11;
            o = 60;
        }
        return pVar.h(activityResult, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0161  */
    public final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions p(AuthenticatorSiteConfig authenticatorSiteConfig, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, InMobileFIDO.AuthenticationMode authenticationMode) {
        AuthenticatorSelectionCriteria.Builder builder;
        Boolean bool;
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions.Builder builder2 = new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions.Builder();
        int i2 = n;
        if (((q + i2) * i2) % p != o) {
            n = d();
            o = d();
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
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    for (RSAAlgorithm rSAAlgorithm : RSAAlgorithm.values()) {
                        if (publicKeyCredentialParameters.getAlg() != rSAAlgorithm.getAlgoValue()) {
                        }
                    }
                    break;
                }
                if (publicKeyCredentialParameters.getAlg() != eC2AlgorithmArrValues[i3].getAlgoValue()) {
                    i3++;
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
        int[] iArr = n.a;
        int iD = d();
        if ((iD * (q + iD)) % p != 0) {
            n = 4;
            o = d();
        }
        int i4 = iArr[authenticationMode.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                builder = new AuthenticatorSelectionCriteria.Builder();
                builder.setAttachment(Attachment.CROSS_PLATFORM);
                builder.setResidentKeyRequirement(ResidentKeyRequirement.RESIDENT_KEY_DISCOURAGED);
                builder.setRequireResidentKey(Boolean.FALSE);
                int i5 = n;
                if (((q + i5) * i5) % p != o) {
                    n = 98;
                    o = d();
                }
            } else {
                if (i4 != 3) {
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

    public static final /* synthetic */ Fido2ApiClient r(p pVar) {
        int iD = d();
        int i2 = q;
        int i3 = iD + i2;
        int i4 = n;
        if (((i2 + i4) * i4) % p != o) {
            n = d();
            o = d();
        }
        if ((iD * i3) % p != 0) {
            n = 9;
            o = d();
        }
        return pVar.h;
    }

    public static final /* synthetic */ gq0.q s(p pVar) {
        int i2 = n;
        int i3 = q;
        int i4 = p;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = o;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                n = 42;
                o = d();
            }
            n = 11;
            o = d();
        }
        return pVar.k;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f A[Catch: all -> 0x010c, TryCatch #3 {all -> 0x010c, blocks: (B:71:0x01a1, B:42:0x0108, B:59:0x014a, B:67:0x015c, B:62:0x014f, B:63:0x0156), top: B:110:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0198  */
    /* JADX WARN: Code duplicated, block: B:70:0x0199  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    private final Object t(ActivityResult activityResult, Continuation<? super Unit> continuation) {
        o oVar;
        p pVar;
        Object objM21constructorimpl;
        p pVar2;
        PublicKeyCredential publicKeyCredentialA;
        AuthenticatorResponse response;
        gq0.q qVar;
        InMobileFidoClientException inMobileFidoClientException;
        byte[] userHandle;
        AuthenticatorAssertionResponse authenticatorAssertionResponse;
        Object objAwait;
        byte[] bArr;
        AuthenticatorAssertionResponse authenticatorAssertionResponse2;
        PublicKeyCredential publicKeyCredential;
        p pVar3;
        AFAServerApi aFAServerApi;
        Object objD;
        AFAServerApi aFAServerApi2;
        PublicKeyCredential publicKeyCredential2;
        p pVar4;
        AuthenticatorAssertionResponse authenticatorAssertionResponse3;
        byte[] bArr2;
        p pVar5;
        p pVar6 = this;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.r;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                oVar.r = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                oVar = pVar6.new o(continuation);
            }
        } else {
            oVar = pVar6.new o(continuation);
        }
        o oVar2 = oVar;
        Object objA = oVar2.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar2.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objA);
                publicKeyCredentialA = A(activityResult);
                response = publicKeyCredentialA != null ? publicKeyCredentialA.getResponse() : null;
                if (response instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) {
                    w0.g(m, null, d.a, 1, null);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        userHandle = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getUserHandle();
                        if (userHandle == null) {
                            gq0.s sVar = pVar6.e;
                            oVar2.j = pVar6;
                            oVar2.k = publicKeyCredentialA;
                            oVar2.l = response;
                            oVar2.m = pVar6;
                            oVar2.r = 1;
                            objA = sVar.a(oVar2);
                            if (objA != coroutine_suspended) {
                                pVar = pVar6;
                                userHandle = (byte[]) objA;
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
                                kotlinx.coroutines.w0<AFAServerApi> w0Var = pVar6.c;
                                oVar2.j = pVar;
                                oVar2.k = publicKeyCredentialA;
                                oVar2.l = pVar6;
                                oVar2.m = authenticatorAssertionResponse;
                                oVar2.n = userHandle;
                                oVar2.r = 2;
                                objAwait = w0Var.await(oVar2);
                                if (objAwait != coroutine_suspended) {
                                    p pVar7 = pVar6;
                                    bArr = userHandle;
                                    objA = objAwait;
                                    authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                                    publicKeyCredential = publicKeyCredentialA;
                                    pVar3 = pVar7;
                                    aFAServerApi = (AFAServerApi) objA;
                                    oVar2.j = pVar;
                                    oVar2.k = publicKeyCredential;
                                    oVar2.l = pVar3;
                                    oVar2.m = aFAServerApi;
                                    oVar2.n = authenticatorAssertionResponse2;
                                    oVar2.o = bArr;
                                    oVar2.r = 3;
                                    objD = pVar3.D(oVar2);
                                    if (objD != coroutine_suspended) {
                                        AuthenticatorAssertionResponse authenticatorAssertionResponse4 = authenticatorAssertionResponse2;
                                        aFAServerApi2 = aFAServerApi;
                                        objA = objD;
                                        publicKeyCredential2 = publicKeyCredential;
                                        pVar4 = pVar;
                                        authenticatorAssertionResponse3 = authenticatorAssertionResponse4;
                                        p pVar8 = pVar3;
                                        bArr2 = bArr;
                                        pVar5 = pVar8;
                                        String id = publicKeyCredential2.getId();
                                        Intrinsics.checkNotNullExpressionValue(id, "id");
                                        oVar2.j = pVar4;
                                        oVar2.k = pVar5;
                                        oVar2.l = null;
                                        oVar2.m = null;
                                        oVar2.n = null;
                                        oVar2.o = null;
                                        oVar2.r = 4;
                                        objA = aFAServerApi2.authenticationFinish((String) objA, id, bArr2, authenticatorAssertionResponse3, oVar2);
                                        if (objA != coroutine_suspended) {
                                            pVar2 = pVar4;
                                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) objA;
                                            w0.g(m, null, q.a, 1, null);
                                            pVar5.k.e(publicKeyCredentialUserEntity.getId(), publicKeyCredentialUserEntity.getName());
                                            objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                                        }
                                    }
                                }
                            }
                        } else {
                            pVar = pVar6;
                            byte[] clientDataJSON2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getClientDataJSON();
                            Intrinsics.checkNotNullExpressionValue(clientDataJSON2, "authenticatorResponse.clientDataJSON");
                            byte[] authenticatorData2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getAuthenticatorData();
                            Intrinsics.checkNotNullExpressionValue(authenticatorData2, "authenticatorResponse.authenticatorData");
                            byte[] signature2 = ((com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) response).getSignature();
                            Intrinsics.checkNotNullExpressionValue(signature2, "authenticatorResponse.signature");
                            authenticatorAssertionResponse = new AuthenticatorAssertionResponse(clientDataJSON2, authenticatorData2, signature2, userHandle);
                            kotlinx.coroutines.w0<AFAServerApi> w0Var2 = pVar6.c;
                            oVar2.j = pVar;
                            oVar2.k = publicKeyCredentialA;
                            oVar2.l = pVar6;
                            oVar2.m = authenticatorAssertionResponse;
                            oVar2.n = userHandle;
                            oVar2.r = 2;
                            objAwait = w0Var2.await(oVar2);
                            if (objAwait != coroutine_suspended) {
                                p pVar9 = pVar6;
                                bArr = userHandle;
                                objA = objAwait;
                                authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                                publicKeyCredential = publicKeyCredentialA;
                                pVar3 = pVar9;
                                aFAServerApi = (AFAServerApi) objA;
                                oVar2.j = pVar;
                                oVar2.k = publicKeyCredential;
                                oVar2.l = pVar3;
                                oVar2.m = aFAServerApi;
                                oVar2.n = authenticatorAssertionResponse2;
                                oVar2.o = bArr;
                                oVar2.r = 3;
                                objD = pVar3.D(oVar2);
                                if (objD != coroutine_suspended) {
                                    AuthenticatorAssertionResponse authenticatorAssertionResponse5 = authenticatorAssertionResponse2;
                                    aFAServerApi2 = aFAServerApi;
                                    objA = objD;
                                    publicKeyCredential2 = publicKeyCredential;
                                    pVar4 = pVar;
                                    authenticatorAssertionResponse3 = authenticatorAssertionResponse5;
                                    p pVar10 = pVar3;
                                    bArr2 = bArr;
                                    pVar5 = pVar10;
                                    String id2 = publicKeyCredential2.getId();
                                    Intrinsics.checkNotNullExpressionValue(id2, "id");
                                    oVar2.j = pVar4;
                                    oVar2.k = pVar5;
                                    oVar2.l = null;
                                    oVar2.m = null;
                                    oVar2.n = null;
                                    oVar2.o = null;
                                    oVar2.r = 4;
                                    objA = aFAServerApi2.authenticationFinish((String) objA, id2, bArr2, authenticatorAssertionResponse3, oVar2);
                                    if (objA != coroutine_suspended) {
                                        pVar2 = pVar4;
                                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2 = (PublicKeyCredentialUserEntity) objA;
                                        w0.g(m, null, q.a, 1, null);
                                        pVar5.k.e(publicKeyCredentialUserEntity2.getId(), publicKeyCredentialUserEntity2.getName());
                                        objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        pVar = pVar6;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                        pVar2 = pVar;
                    }
                } else {
                    if (response instanceof AuthenticatorErrorResponse) {
                        qVar = pVar6.k;
                        inMobileFidoClientException = new InMobileFidoClientException(((AuthenticatorErrorResponse) response).getErrorMessage(), ((AuthenticatorErrorResponse) response).getErrorCode());
                    } else {
                        s0.a aVar = m;
                        if (response == null) {
                            w0.i(aVar, null, new l("No response from Google FIDO client. Operation may have been aborted."), 1, null);
                            qVar = pVar6.k;
                            inMobileFidoClientException = new InMobileFidoClientException("No response from Google FIDO client. Operation may have been aborted.", (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            w0.i(aVar, null, new a(response), 1, null);
                            qVar = pVar6.k;
                            inMobileFidoClientException = new InMobileFidoClientException("Google API client returned an unexpected FIDO2 response type for an assertion request: " + Reflection.getOrCreateKotlinClass(response.getClass()).getQualifiedName(), (ErrorCode) null, 2, (DefaultConstructorMarker) null);
                        }
                    }
                    qVar.c(inMobileFidoClientException);
                }
                return Unit.INSTANCE;
            }
            if (i3 == 1) {
                pVar6 = (p) oVar2.m;
                response = (AuthenticatorResponse) oVar2.l;
                int i4 = n;
                if (((q + i4) * i4) % p != o) {
                    n = 15;
                    o = d();
                }
                int i5 = n;
                if (((q + i5) * i5) % p != o) {
                    n = d();
                    o = d();
                }
                publicKeyCredentialA = (PublicKeyCredential) oVar2.k;
                int i6 = n;
                if (((q + i6) * i6) % p != o) {
                    n = d();
                    o = d();
                }
                pVar = (p) oVar2.j;
                int iD = d();
                if ((iD * (q + iD)) % p != 0) {
                    n = d();
                    o = 53;
                }
                try {
                    ResultKt.throwOnFailure(objA);
                    userHandle = (byte[]) objA;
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
                    kotlinx.coroutines.w0<AFAServerApi> w0Var3 = pVar6.c;
                    oVar2.j = pVar;
                    oVar2.k = publicKeyCredentialA;
                    oVar2.l = pVar6;
                    oVar2.m = authenticatorAssertionResponse;
                    oVar2.n = userHandle;
                    oVar2.r = 2;
                    objAwait = w0Var3.await(oVar2);
                    if (objAwait != coroutine_suspended) {
                        p pVar11 = pVar6;
                        bArr = userHandle;
                        objA = objAwait;
                        authenticatorAssertionResponse2 = authenticatorAssertionResponse;
                        publicKeyCredential = publicKeyCredentialA;
                        pVar3 = pVar11;
                        aFAServerApi = (AFAServerApi) objA;
                        oVar2.j = pVar;
                        oVar2.k = publicKeyCredential;
                        oVar2.l = pVar3;
                        oVar2.m = aFAServerApi;
                        oVar2.n = authenticatorAssertionResponse2;
                        oVar2.o = bArr;
                        oVar2.r = 3;
                        objD = pVar3.D(oVar2);
                        if (objD != coroutine_suspended) {
                            AuthenticatorAssertionResponse authenticatorAssertionResponse6 = authenticatorAssertionResponse2;
                            aFAServerApi2 = aFAServerApi;
                            objA = objD;
                            publicKeyCredential2 = publicKeyCredential;
                            pVar4 = pVar;
                            authenticatorAssertionResponse3 = authenticatorAssertionResponse6;
                            p pVar12 = pVar3;
                            bArr2 = bArr;
                            pVar5 = pVar12;
                            String id3 = publicKeyCredential2.getId();
                            Intrinsics.checkNotNullExpressionValue(id3, "id");
                            oVar2.j = pVar4;
                            oVar2.k = pVar5;
                            oVar2.l = null;
                            oVar2.m = null;
                            oVar2.n = null;
                            oVar2.o = null;
                            oVar2.r = 4;
                            objA = aFAServerApi2.authenticationFinish((String) objA, id3, bArr2, authenticatorAssertionResponse3, oVar2);
                            if (objA != coroutine_suspended) {
                                pVar2 = pVar4;
                                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity3 = (PublicKeyCredentialUserEntity) objA;
                                w0.g(m, null, q.a, 1, null);
                                pVar5.k.e(publicKeyCredentialUserEntity3.getId(), publicKeyCredentialUserEntity3.getName());
                                objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                    pVar2 = pVar;
                }
            } else {
                if (i3 == 2) {
                    bArr = (byte[]) oVar2.n;
                    authenticatorAssertionResponse2 = (AuthenticatorAssertionResponse) oVar2.m;
                    pVar3 = (p) oVar2.l;
                    PublicKeyCredential publicKeyCredential3 = (PublicKeyCredential) oVar2.k;
                    p pVar13 = (p) oVar2.j;
                    ResultKt.throwOnFailure(objA);
                    publicKeyCredential = publicKeyCredential3;
                    pVar = pVar13;
                    aFAServerApi = (AFAServerApi) objA;
                    oVar2.j = pVar;
                    oVar2.k = publicKeyCredential;
                    oVar2.l = pVar3;
                    oVar2.m = aFAServerApi;
                    oVar2.n = authenticatorAssertionResponse2;
                    oVar2.o = bArr;
                    oVar2.r = 3;
                    objD = pVar3.D(oVar2);
                    if (objD != coroutine_suspended) {
                        AuthenticatorAssertionResponse authenticatorAssertionResponse7 = authenticatorAssertionResponse2;
                        aFAServerApi2 = aFAServerApi;
                        objA = objD;
                        publicKeyCredential2 = publicKeyCredential;
                        pVar4 = pVar;
                        authenticatorAssertionResponse3 = authenticatorAssertionResponse7;
                        p pVar14 = pVar3;
                        bArr2 = bArr;
                        pVar5 = pVar14;
                        String id4 = publicKeyCredential2.getId();
                        Intrinsics.checkNotNullExpressionValue(id4, "id");
                        oVar2.j = pVar4;
                        oVar2.k = pVar5;
                        oVar2.l = null;
                        oVar2.m = null;
                        oVar2.n = null;
                        oVar2.o = null;
                        oVar2.r = 4;
                        objA = aFAServerApi2.authenticationFinish((String) objA, id4, bArr2, authenticatorAssertionResponse3, oVar2);
                        if (objA != coroutine_suspended) {
                            pVar2 = pVar4;
                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity4 = (PublicKeyCredentialUserEntity) objA;
                            w0.g(m, null, q.a, 1, null);
                            pVar5.k.e(publicKeyCredentialUserEntity4.getId(), publicKeyCredentialUserEntity4.getName());
                            objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                        }
                    }
                    return coroutine_suspended;
                }
                if (i3 == 3) {
                    byte[] bArr3 = (byte[]) oVar2.o;
                    AuthenticatorAssertionResponse authenticatorAssertionResponse8 = (AuthenticatorAssertionResponse) oVar2.n;
                    AFAServerApi aFAServerApi3 = (AFAServerApi) oVar2.m;
                    p pVar15 = (p) oVar2.l;
                    PublicKeyCredential publicKeyCredential4 = (PublicKeyCredential) oVar2.k;
                    pVar4 = (p) oVar2.j;
                    ResultKt.throwOnFailure(objA);
                    bArr2 = bArr3;
                    pVar5 = pVar15;
                    authenticatorAssertionResponse3 = authenticatorAssertionResponse8;
                    aFAServerApi2 = aFAServerApi3;
                    publicKeyCredential2 = publicKeyCredential4;
                    String id5 = publicKeyCredential2.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, "id");
                    oVar2.j = pVar4;
                    oVar2.k = pVar5;
                    oVar2.l = null;
                    oVar2.m = null;
                    oVar2.n = null;
                    oVar2.o = null;
                    oVar2.r = 4;
                    objA = aFAServerApi2.authenticationFinish((String) objA, id5, bArr2, authenticatorAssertionResponse3, oVar2);
                    if (objA != coroutine_suspended) {
                        pVar2 = pVar4;
                        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity5 = (PublicKeyCredentialUserEntity) objA;
                        w0.g(m, null, q.a, 1, null);
                        pVar5.k.e(publicKeyCredentialUserEntity5.getId(), publicKeyCredentialUserEntity5.getName());
                        objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                }
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pVar5 = (p) oVar2.k;
                pVar2 = (p) oVar2.j;
                try {
                    ResultKt.throwOnFailure(objA);
                    PublicKeyCredentialUserEntity publicKeyCredentialUserEntity6 = (PublicKeyCredentialUserEntity) objA;
                    w0.g(m, null, q.a, 1, null);
                    pVar5.k.e(publicKeyCredentialUserEntity6.getId(), publicKeyCredentialUserEntity6.getName());
                    objM21constructorimpl = Result.m21constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    pVar = pVar2;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                    pVar2 = pVar;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            pVar = pVar4;
        }
        InMobileFidoClientException inMobileFidoClientExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (inMobileFidoClientExceptionM24exceptionOrNullimpl != null) {
            String message = inMobileFidoClientExceptionM24exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unspecified error";
            }
            String str = "Error while attempting to complete authentication with the backend: " + message;
            w0.f(m, inMobileFidoClientExceptionM24exceptionOrNullimpl, new f(str));
            gq0.q qVar2 = pVar2.k;
            InMobileFidoClientException inMobileFidoClientException2 = inMobileFidoClientExceptionM24exceptionOrNullimpl instanceof InMobileFidoClientException ? inMobileFidoClientExceptionM24exceptionOrNullimpl : null;
            if (inMobileFidoClientException2 == null) {
                inMobileFidoClientException2 = new InMobileFidoClientException(str, (ErrorCode) null, 2, (DefaultConstructorMarker) null);
            }
            qVar2.c(inMobileFidoClientException2);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object u(p pVar, Continuation continuation) {
        if (((d() + q) * d()) % p != o) {
            n = 79;
            o = d();
        }
        int i2 = n;
        if ((i2 * (q + i2)) % p != 0) {
            n = 50;
            o = d();
        }
        return pVar.D(continuation);
    }

    private final PublicKeyCredentialRequestOptions w(com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objM21constructorimpl;
        PublicKeyCredentialRequestOptions.Builder builder = new PublicKeyCredentialRequestOptions.Builder();
        String rpId = publicKeyCredentialRequestOptions.getRpId();
        if (rpId == null) {
            int i2 = n;
            if ((i2 * (q + i2)) % p != 0) {
                n = 92;
                o = 3;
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
                int i3 = n;
                if ((i3 * (q + i3)) % p != 0) {
                    n = 20;
                    o = d();
                }
                String type = publicKeyCredentialDescriptor.getType();
                byte[] id = publicKeyCredentialDescriptor.getId();
                List<String> transports = publicKeyCredentialDescriptor.getTransports();
                if (transports != null) {
                    arrayList2 = new ArrayList();
                    for (String str : transports) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM21constructorimpl = Result.m21constructorimpl(Transport.fromString(str));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m27isFailureimpl(objM21constructorimpl)) {
                            objM21constructorimpl = null;
                        }
                        Transport transport = (Transport) objM21constructorimpl;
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

    public static final /* synthetic */ s0.a y() {
        s0.a aVar = m;
        int i2 = n;
        int i3 = q;
        int i4 = i2 * (i2 + i3);
        int i5 = p;
        if (i4 % i5 != 0) {
            n = 95;
            o = 80;
        }
        int i6 = n;
        if ((i6 * (i3 + i6)) % i5 != 0) {
            n = d();
            o = 97;
        }
        return aVar;
    }

    public static final /* synthetic */ kotlinx.coroutines.w0 z(p pVar) {
        int i2 = n;
        int i3 = q;
        int i4 = p;
        if (((i2 + i3) * i2) % i4 != 0) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                n = 96;
                o = 7;
            }
            n = d();
            o = d();
        }
        return pVar.c;
    }

    public final void q(byte[] bArr) {
        kotlinx.coroutines.p0 p0Var = this.g;
        kotlinx.coroutines.l0 l0VarA = g1.a();
        int i2 = n;
        if (((q + i2) * i2) % p != o) {
            int iD = d();
            int i3 = n;
            if (((q + i3) * i3) % p != o) {
                n = d();
                o = 99;
            }
            n = iD;
            o = d();
        }
        kotlinx.coroutines.k.d(p0Var, l0VarA, null, new b(bArr, this, null), 2, null);
    }

    public final void x(byte[] userHandle, String username, String displayName, InMobileFIDO.AuthenticationMode authenticationMode) {
        Intrinsics.checkNotNullParameter(userHandle, "userHandle");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        int i2 = n;
        int i3 = q;
        int i4 = p;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = o;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                n = 20;
                o = 79;
            }
            n = d();
            o = d();
        }
        Intrinsics.checkNotNullParameter(authenticationMode, "authenticationMode");
        kotlinx.coroutines.k.d(this.g, g1.a(), null, new i(userHandle, username, displayName, authenticationMode, null), 2, null);
    }
}
