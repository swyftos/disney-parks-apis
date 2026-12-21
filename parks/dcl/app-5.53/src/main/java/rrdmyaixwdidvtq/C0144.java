package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.auth.webauthn.PublicKeyCredentialUserEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/inmobile/auth/FidoSessionStorage;", "", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "", "getAuthenticationUserHandle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "getRegistrationUserEntity", "userHandle", "", "setAuthenticationUserHandle", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userEntity", "setRegistrationUserEntity", "(Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFidoSessionStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FidoSessionStorage.kt\ncom/inmobile/auth/FidoSessionStorage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 4 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 5 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,71:1\n1#2:72\n113#3:73\n123#3:76\n32#4:74\n32#4:77\n80#5:75\n80#5:78\n*S KotlinDebug\n*F\n+ 1 FidoSessionStorage.kt\ncom/inmobile/auth/FidoSessionStorage\n*L\n49#1:73\n67#1:76\n49#1:74\n67#1:77\n49#1:75\n67#1:78\n*E\n"})
public final class C0144 {

    /* JADX INFO: renamed from: щ04490449щ0449щ0449, reason: contains not printable characters */
    public static int f5160449044904490449 = 2;

    /* JADX INFO: renamed from: щ0449щ04490449щ0449, reason: contains not printable characters */
    public static int f5170449044904490449 = 0;

    /* JADX INFO: renamed from: щ0449щщ0449щ0449, reason: contains not printable characters */
    public static int f518044904490449 = 38;

    /* JADX INFO: renamed from: щщ0449щ0449щ0449, reason: contains not printable characters */
    public static int f519044904490449 = 1;

    /* JADX INFO: renamed from: ѴѴ04740474047404740474, reason: contains not printable characters */
    public static final C0146 f52004740474047404740474 = new C0146(null);

    /* JADX INFO: renamed from: Ю042EЮЮЮЮЮ, reason: contains not printable characters */
    private final C0303 f521042E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$αίίίαία, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage", f = "FidoSessionStorage.kt", i = {}, l = {64}, m = "getRegistrationUserEntity", n = {}, s = {})
    public static final class C0145 extends ContinuationImpl {

        /* JADX INFO: renamed from: ЮЮ042E042EЮЮЮ, reason: contains not printable characters */
        public /* synthetic */ Object f523042E042E;

        /* JADX INFO: renamed from: ЮЮЮЮ042EЮЮ, reason: contains not printable characters */
        public int f524042E;

        public C0145(Continuation<? super C0145> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: щ044904490449щ04490449, reason: contains not printable characters */
        public static int m234004490449044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щ0449щ04490449, reason: contains not printable characters */
        public static int m23410449044904490449() {
            return 0;
        }

        /* JADX INFO: renamed from: щщ04490449щ04490449, reason: contains not printable characters */
        public static int m23420449044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщ0449щ04490449, reason: contains not printable characters */
        public static int m2343044904490449() {
            return 14;
        }

        public final Object invokeSuspend(Object obj) {
            int iM2343044904490449 = ((m2343044904490449() + m23420449044904490449()) * m2343044904490449()) % m234004490449044904490449();
            m23410449044904490449();
            this.f523042E042E = obj;
            int iM23430449044904410 = ((m2343044904490449() + m23420449044904490449()) * m2343044904490449()) % m234004490449044904490449();
            m23410449044904490449();
            this.f524042E |= Integer.MIN_VALUE;
            return C0144.this.m233904080408(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$αίαίαία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/FidoSessionStorage$Companion;", "", "()V", "keyFidoUserEntity", "", "keyFidoUserHandle", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0146 {
        private C0146() {
        }

        public /* synthetic */ C0146(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$αίααίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$setAuthenticationUserHandle$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0147 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042EЮ042EЮЮ, reason: contains not printable characters */
        public int f525042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮ042E042EЮЮ, reason: contains not printable characters */
        public final /* synthetic */ C0144 f526042E042E042E;

        /* JADX INFO: renamed from: ЮЮЮ042E042EЮЮ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f527042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0147(byte[] bArr, C0144 c0144, Continuation<? super C0147> continuation) {
            super(2, continuation);
            this.f527042E042E = bArr;
            this.f526042E042E042E = c0144;
        }

        /* JADX INFO: renamed from: щ0449щ0449044904490449, reason: contains not printable characters */
        public static int m234404490449044904490449() {
            return 0;
        }

        /* JADX INFO: renamed from: щщ04490449044904490449, reason: contains not printable characters */
        public static int m234504490449044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщ0449044904490449, reason: contains not printable characters */
        public static int m23460449044904490449() {
            return 26;
        }

        /* JADX INFO: renamed from: ї0457їїїїї, reason: contains not printable characters */
        public static int m23470457() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0147 c0147 = new C0147(this.f527042E042E, this.f526042E042E042E, continuation);
            int iM23460449044904490449 = ((m23460449044904490449() + m234504490449044904490449()) * m23460449044904490449()) % m23470457();
            m234404490449044904490449();
            return c0147;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM23460449044904490449 = m23460449044904490449();
            int iM234504490449044904490449 = (iM23460449044904490449 * (m234504490449044904490449() + iM23460449044904490449)) % m23470457();
            return m234804080408((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f525042E042E042E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.f527042E042E == null) {
                C0144.m2332040804080408(this.f526042E042E042E).m3072046704670467(EnumC0279.f1080041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127");
            } else {
                C0144.m2332040804080408(this.f526042E042E042E).m307304670467(EnumC0279.f1080041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127", this.f527042E042E);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЈЈЈ0408ЈЈ0408, reason: contains not printable characters */
        public final Object m234804080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            if (((m23460449044904490449() + m234504490449044904490449()) * m23460449044904490449()) % m23470457() != m234404490449044904490449()) {
                int iM23460449044904490449 = m23460449044904490449();
                int iM234504490449044904490449 = (iM23460449044904490449 * (m234504490449044904490449() + iM23460449044904490449)) % m23470457();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$ααίίαία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$getAuthenticationUserHandle$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0148 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЮЮЮ042EЮЮЮ, reason: contains not printable characters */
        public int f529042E;

        public C0148(Continuation<? super C0148> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: щ04490449щщ04490449, reason: contains not printable characters */
        public static int m23490449044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щщщ04490449, reason: contains not printable characters */
        public static int m2350044904490449() {
            return 0;
        }

        /* JADX INFO: renamed from: щщ0449щщ04490449, reason: contains not printable characters */
        public static int m2351044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщщщ04490449, reason: contains not printable characters */
        public static int m235204490449() {
            return 52;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            if (((m235204490449() + m2351044904490449()) * m235204490449()) % m23490449044904490449() != m2350044904490449()) {
                int iM235204490449 = ((m235204490449() + m2351044904490449()) * m235204490449()) % m23490449044904490449();
                m2350044904490449();
            }
            return C0144.this.new C0148(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            int iM235204490449 = ((m235204490449() + m2351044904490449()) * m235204490449()) % m23490449044904490449();
            m2350044904490449();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f529042E == 0) {
                ResultKt.throwOnFailure(obj);
                return C0303.m306104670467(C0144.m2332040804080408(C0144.this), EnumC0279.f1080041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127", null, 4, null);
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM2352044904410 = m235204490449();
            int iM2351044904490449 = (iM2352044904410 * (m2351044904490449() + iM2352044904410)) % m23490449044904490449();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ЈЈ0408ЈЈЈ0408, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            if (((m235204490449() + m2351044904490449()) * m235204490449()) % m23490449044904490449() != m2350044904490449()) {
                int iM235204490449 = m235204490449();
                int iM2351044904490449 = (iM235204490449 * (m2351044904490449() + iM235204490449)) % m23490449044904490449();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$ααίαίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$setRegistrationUserEntity$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0149 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042E042E042EЮЮ, reason: contains not printable characters */
        public final /* synthetic */ String f530042E042E042E042E;

        /* JADX INFO: renamed from: ЮЮ042E042E042EЮЮ, reason: contains not printable characters */
        public int f531042E042E042E;

        /* JADX INFO: renamed from: ЮЮЮЮЮ042EЮ, reason: contains not printable characters */
        public final /* synthetic */ C0144 f532042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0149(String str, C0144 c0144, Continuation<? super C0149> continuation) {
            super(2, continuation);
            this.f530042E042E042E042E = str;
            this.f532042E = c0144;
        }

        /* JADX INFO: renamed from: ї04570457їїїї, reason: contains not printable characters */
        public static int m235404570457() {
            return 1;
        }

        /* JADX INFO: renamed from: ї0457ї0457їїї, reason: contains not printable characters */
        public static int m235504570457() {
            return 0;
        }

        /* JADX INFO: renamed from: її0457їїїї, reason: contains not printable characters */
        public static int m23560457() {
            return 34;
        }

        /* JADX INFO: renamed from: їїї0457їїї, reason: contains not printable characters */
        public static int m23570457() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0149 c0149 = new C0149(this.f530042E042E042E042E, this.f532042E, continuation);
            int iM23560457 = ((m23560457() + m235404570457()) * m23560457()) % m23570457();
            m235504570457();
            int iM23560458 = m23560457();
            int iM235404570457 = (iM23560458 * (m235404570457() + iM23560458)) % m23570457();
            return c0149;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM2358040804080408 = m2358040804080408((CoroutineScope) obj, (Continuation) obj2);
            int iM23560457 = ((m23560457() + m235404570457()) * m23560457()) % m23570457();
            m235504570457();
            return objM2358040804080408;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f531042E042E042E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.f530042E042E042E042E != null) {
                int iM23560457 = m23560457();
                int iM235404570457 = (iM23560457 * (m235404570457() + iM23560457)) % m23570457();
                C0303 c0303M2332040804080408 = C0144.m2332040804080408(this.f532042E);
                EnumC0279 enumC0279 = EnumC0279.f1080041C041C041C;
                int iM23560458 = ((m23560457() + m235404570457()) * m23560457()) % m23570457();
                m235504570457();
                c0303M2332040804080408.m307804670467(enumC0279, "2D4EAD4D-B311-4875-B288-FA1CE00343DE", this.f530042E042E042E042E);
            } else {
                C0144.m2332040804080408(this.f532042E).m3072046704670467(EnumC0279.f1080041C041C041C, "2D4EAD4D-B311-4875-B288-FA1CE00343DE");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ј0408Ј0408ЈЈ0408, reason: contains not printable characters */
        public final Object m2358040804080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            int iM23560457 = ((m23560457() + m235404570457()) * m23560457()) % m23570457();
            m235504570457();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αααίαία$ααααίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$getRegistrationUserEntity$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0150 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ю042EЮЮ042EЮЮ, reason: contains not printable characters */
        public int f533042E042E;

        public C0150(Continuation<? super C0150> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: щ04490449щ044904490449, reason: contains not printable characters */
        public static int m235904490449044904490449() {
            return 2;
        }

        /* JADX INFO: renamed from: щ0449щщ044904490449, reason: contains not printable characters */
        public static int m23600449044904490449() {
            return 0;
        }

        /* JADX INFO: renamed from: щщ0449щ044904490449, reason: contains not printable characters */
        public static int m23610449044904490449() {
            return 1;
        }

        /* JADX INFO: renamed from: щщщщ044904490449, reason: contains not printable characters */
        public static int m2362044904490449() {
            return 32;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM2362044904490449 = ((m2362044904490449() + m23610449044904490449()) * m2362044904490449()) % m235904490449044904490449();
            m23600449044904490449();
            C0150 c0150 = C0144.this.new C0150(continuation);
            int iM23620449044904410 = m2362044904490449();
            int iM23610449044904490449 = (iM23620449044904410 * (m23610449044904490449() + iM23620449044904410)) % m235904490449044904490449();
            return c0150;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2362044904490449 = ((m2362044904490449() + m23610449044904490449()) * m2362044904490449()) % m235904490449044904490449();
            m23600449044904490449();
            int iM23620449044904410 = ((m2362044904490449() + m23610449044904490449()) * m2362044904490449()) % m235904490449044904490449();
            m23600449044904490449();
            return m2363040804080408((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM2362044904490449 = ((m2362044904490449() + m23610449044904490449()) * m2362044904490449()) % m235904490449044904490449();
            m23600449044904490449();
            if (this.f533042E042E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int iM23620449044904410 = m2362044904490449();
            int iM23610449044904490449 = (iM23620449044904410 * (m23610449044904490449() + iM23620449044904410)) % m235904490449044904490449();
            ResultKt.throwOnFailure(obj);
            return C0303.m30570467046704670467(C0144.m2332040804080408(C0144.this), EnumC0279.f1080041C041C041C, "2D4EAD4D-B311-4875-B288-FA1CE00343DE", null, 4, null);
        }

        /* JADX INFO: renamed from: Ј04080408ЈЈЈ0408, reason: contains not printable characters */
        public final Object m2363040804080408(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f518044904490449;
        int i2 = f519044904490449;
        int i3 = (i + i2) * i;
        int i4 = f5160449044904490449;
        if ((i * (i2 + i)) % i4 != 0) {
            f518044904490449 = m2335044904490449();
            f5170449044904490449 = 43;
        }
        if (i3 % i4 != 0) {
            f518044904490449 = m2335044904490449();
            f5170449044904490449 = 66;
        }
    }

    public C0144(C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0303, "storage");
        this.f521042E = c0303;
    }

    /* JADX INFO: renamed from: ЈЈ04080408ЈЈ0408, reason: contains not printable characters */
    public static final /* synthetic */ C0303 m2332040804080408(C0144 c0144) {
        int i = f518044904490449;
        if ((i * (f519044904490449 + i)) % f5160449044904490449 != 0) {
            f518044904490449 = 72;
            f5170449044904490449 = m2335044904490449();
            if (((f518044904490449 + m23340449044904490449()) * f518044904490449) % f5160449044904490449 != f5170449044904490449) {
                f518044904490449 = m2335044904490449();
                f5170449044904490449 = m2335044904490449();
            }
        }
        return c0144.f521042E;
    }

    /* JADX INFO: renamed from: щ0449044904490449щ0449, reason: contains not printable characters */
    public static int m233304490449044904490449() {
        return 2;
    }

    /* JADX INFO: renamed from: щщ044904490449щ0449, reason: contains not printable characters */
    public static int m23340449044904490449() {
        return 1;
    }

    /* JADX INFO: renamed from: щщщ04490449щ0449, reason: contains not printable characters */
    public static int m2335044904490449() {
        return 64;
    }

    /* JADX INFO: renamed from: Ј040804080408ЈЈ0408, reason: contains not printable characters */
    public final Object m23360408040804080408(Continuation<? super byte[]> continuation) {
        CoroutineDispatcher io = Dispatchers.getIO();
        int iM2335044904490449 = m2335044904490449();
        if ((iM2335044904490449 * (f519044904490449 + iM2335044904490449)) % f5160449044904490449 != 0) {
            f518044904490449 = m2335044904490449();
            f5170449044904490449 = m2335044904490449();
            int i = f518044904490449;
            if ((i * (m23340449044904490449() + i)) % m233304490449044904490449() != 0) {
                f518044904490449 = m2335044904490449();
                f5170449044904490449 = 0;
            }
        }
        return BuildersKt.withContext(io, new C0148(null), continuation);
    }

    /* JADX INFO: renamed from: Ј0408ЈЈ0408Ј0408, reason: contains not printable characters */
    public final Object m2337040804080408(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C0147(bArr, this, null), continuation);
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (((f518044904490449 + m23340449044904490449()) * f518044904490449) % f5160449044904490449 != f5170449044904490449) {
            f518044904490449 = 78;
            f5170449044904490449 = m2335044904490449();
        }
        return objWithContext == coroutine_suspended ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ЈЈ0408Ј0408Ј0408, reason: contains not printable characters */
    public final Object m2338040804080408(PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, Continuation<? super Unit> continuation) {
        String strEncodeToString;
        if (publicKeyCredentialUserEntity != null) {
            Json.Default r1 = Json.Default;
            KSerializer kSerializerSerializer = SerializersKt.serializer(r1.getSerializersModule(), Reflection.typeOf(PublicKeyCredentialUserEntity.class));
            Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            strEncodeToString = r1.encodeToString(kSerializerSerializer, publicKeyCredentialUserEntity);
        } else {
            strEncodeToString = null;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C0149(strEncodeToString, this, null), continuation);
        if (objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        Unit unit = Unit.INSTANCE;
        int i = f518044904490449;
        int i2 = f519044904490449;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f5160449044904490449 != f5170449044904490449) {
            f518044904490449 = m2335044904490449();
            f5170449044904490449 = 66;
        }
        if (i3 % f5160449044904490449 != f5170449044904490449) {
            f518044904490449 = 27;
            f5170449044904490449 = 84;
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ЈЈЈЈ0408Ј0408, reason: contains not printable characters */
    public final Object m233904080408(Continuation<? super PublicKeyCredentialUserEntity> continuation) {
        C0145 c0145;
        if (continuation instanceof C0145) {
            c0145 = (C0145) continuation;
            int i = c0145.f524042E;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0145.f524042E = i - Integer.MIN_VALUE;
            } else {
                c0145 = new C0145(continuation);
            }
        } else {
            c0145 = new C0145(continuation);
        }
        Object objWithContext = c0145.f523042E042E;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0145.f524042E;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io = Dispatchers.getIO();
            C0150 c0150 = new C0150(null);
            int i3 = f518044904490449;
            if ((i3 * (f519044904490449 + i3)) % f5160449044904490449 != 0) {
                f518044904490449 = 77;
                f5170449044904490449 = m2335044904490449();
            }
            c0145.f524042E = 1;
            objWithContext = BuildersKt.withContext(io, c0150, c0145);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        String str = (String) objWithContext;
        if (str == null) {
            return null;
        }
        Json.Default r6 = Json.Default;
        SerializersModule serializersModule = r6.getSerializersModule();
        int i4 = f518044904490449;
        if (((f519044904490449 + i4) * i4) % f5160449044904490449 != f5170449044904490449) {
            f518044904490449 = m2335044904490449();
            f5170449044904490449 = 90;
        }
        KSerializer kSerializerSerializer = SerializersKt.serializer(serializersModule, Reflection.nullableTypeOf(PublicKeyCredentialUserEntity.class));
        Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return (PublicKeyCredentialUserEntity) r6.decodeFromString(kSerializerSerializer, str);
    }
}
