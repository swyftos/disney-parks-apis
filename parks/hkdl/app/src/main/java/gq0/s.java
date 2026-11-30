package gq0;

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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/inmobile/auth/FidoSessionStorage;", "", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "", "getAuthenticationUserHandle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "getRegistrationUserEntity", "userHandle", "", "setAuthenticationUserHandle", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userEntity", "setRegistrationUserEntity", "(Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFidoSessionStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FidoSessionStorage.kt\ncom/inmobile/auth/FidoSessionStorage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 4 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 5 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,71:1\n1#2:72\n113#3:73\n123#3:76\n32#4:74\n32#4:77\n80#5:75\n80#5:78\n*S KotlinDebug\n*F\n+ 1 FidoSessionStorage.kt\ncom/inmobile/auth/FidoSessionStorage\n*L\n49#1:73\n67#1:76\n49#1:74\n67#1:77\n49#1:75\n67#1:78\n*E\n"})
public final class s {
    public static final b b = new b(null);
    public static int c = 38;
    public static int d = 1;
    public static int e = 2;
    public static int f;
    private final h0 a;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage", f = "FidoSessionStorage.kt", i = {}, l = {64}, m = "getRegistrationUserEntity", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public a(Continuation<? super a> continuation) {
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
            return 14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iN = ((n() + m()) * n()) % k();
            l();
            this.j = obj;
            int iN2 = ((n() + m()) * n()) % k();
            l();
            this.l |= IntCompanionObject.MIN_VALUE;
            return s.this.e(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/auth/FidoSessionStorage$Companion;", "", "<init>", "()V", "", "keyFidoUserEntity", "Ljava/lang/String;", "keyFidoUserHandle", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$setAuthenticationUserHandle$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ byte[] k;
        public final /* synthetic */ s l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(byte[] bArr, s sVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = bArr;
            this.l = sVar;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 26;
        }

        public static int n() {
            return 2;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            if (((m() + l()) * m()) % n() != k()) {
                int iM = m();
                int iL = (iM * (l() + iM)) % n();
            }
            return ((c) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.k, this.l, continuation);
            int iM = ((m() + l()) * m()) % n();
            k();
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iL = (iM * (l() + iM)) % n();
            return a(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k == null) {
                s.c(this.l).j(d0.f1041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127");
            } else {
                s.c(this.l).l(d0.f1041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127", this.k);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)[B"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$getAuthenticationUserHandle$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super byte[]>, Object> {
        public int j;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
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
            return 52;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            if (((n() + m()) * n()) % k() != l()) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
            }
            return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            if (((n() + m()) * n()) % k() != l()) {
                int iN = ((n() + m()) * n()) % k();
                l();
            }
            return s.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iN = ((n() + m()) * n()) % k();
            l();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j == 0) {
                ResultKt.throwOnFailure(obj);
                return h0.q(s.c(s.this), d0.f1041C041C041C, "13EF1C59-12C6-4F19-808C-68B7E5BF4127", null, 4, null);
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iN2 = n();
            int iM = (iN2 * (m() + iN2)) % k();
            throw illegalStateException;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$setRegistrationUserEntity$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String k;
        public final /* synthetic */ s l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, s sVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = sVar;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 34;
        }

        public static int n() {
            return 2;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = ((e) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            int iM = ((m() + k()) * m()) % n();
            l();
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.k, this.l, continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            Object objA = a(p0Var, continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            return objA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k != null) {
                int iM = m();
                int iK = (iM * (k() + iM)) % n();
                h0 h0VarC = s.c(this.l);
                d0 d0Var = d0.f1041C041C041C;
                int iM2 = ((m() + k()) * m()) % n();
                l();
                h0VarC.u(d0Var, "2D4EAD4D-B311-4875-B288-FA1CE00343DE", this.k);
            } else {
                s.c(this.l).j(d0.f1041C041C041C, "2D4EAD4D-B311-4875-B288-FA1CE00343DE");
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.FidoSessionStorage$getRegistrationUserEntity$2", f = "FidoSessionStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
        public int j;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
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
            return 32;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super String> continuation) {
            return ((f) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iN = ((n() + m()) * n()) % k();
            l();
            f fVar = s.this.new f(continuation);
            int iN2 = n();
            int iM = (iN2 * (m() + iN2)) % k();
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super String> continuation) {
            int iN = ((n() + m()) * n()) % k();
            l();
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return a(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iN = ((n() + m()) * n()) % k();
            l();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int iN2 = n();
            int iM = (iN2 * (m() + iN2)) % k();
            ResultKt.throwOnFailure(obj);
            return h0.h(s.c(s.this), d0.f1041C041C041C, "2D4EAD4D-B311-4875-B288-FA1CE00343DE", null, 4, null);
        }
    }

    static {
        int i = c;
        int i2 = d;
        int i3 = (i + i2) * i;
        int i4 = e;
        if ((i * (i2 + i)) % i4 != 0) {
            c = h();
            f = 43;
        }
        if (i3 % i4 != 0) {
            c = h();
            f = 66;
        }
    }

    public s(h0 storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.a = storage;
    }

    public static final /* synthetic */ h0 c(s sVar) {
        int i = c;
        if ((i * (d + i)) % e != 0) {
            c = 72;
            f = h();
            if (((c + g()) * c) % e != f) {
                c = h();
                f = h();
            }
        }
        return sVar.a;
    }

    public static int f() {
        return 2;
    }

    public static int g() {
        return 1;
    }

    public static int h() {
        return 64;
    }

    public final Object a(Continuation<? super byte[]> continuation) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        int iH = h();
        if ((iH * (d + iH)) % e != 0) {
            c = h();
            f = h();
            int i = c;
            if ((i * (g() + i)) % f() != 0) {
                c = h();
                f = 0;
            }
        }
        return kotlinx.coroutines.i.g(l0VarB, new d(null), continuation);
    }

    public final Object b(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.b(), new c(bArr, this, null), continuation);
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (((c + g()) * c) % e != f) {
            c = 78;
            f = h();
        }
        return objG == coroutine_suspended ? objG : Unit.INSTANCE;
    }

    public final Object d(PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, Continuation<? super Unit> continuation) {
        String strEncodeToString;
        if (publicKeyCredentialUserEntity != null) {
            Json.Companion companion = Json.INSTANCE;
            KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(companion.getSerializersModule(), Reflection.typeOf(PublicKeyCredentialUserEntity.class));
            Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            strEncodeToString = companion.encodeToString(kSerializerSerializer, publicKeyCredentialUserEntity);
        } else {
            strEncodeToString = null;
        }
        Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.b(), new e(strEncodeToString, this, null), continuation);
        if (objG == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objG;
        }
        Unit unit = Unit.INSTANCE;
        int i = c;
        int i2 = d;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % e != f) {
            c = h();
            f = 66;
        }
        if (i3 % e != f) {
            c = 27;
            f = 84;
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Continuation<? super PublicKeyCredentialUserEntity> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.l;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.l = i - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
            f fVar = new f(null);
            int i3 = c;
            if ((i3 * (d + i3)) % e != 0) {
                c = 77;
                f = h();
            }
            aVar.l = 1;
            objG = kotlinx.coroutines.i.g(l0VarB, fVar, aVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        String str = (String) objG;
        if (str == null) {
            return null;
        }
        Json.Companion companion = Json.INSTANCE;
        SerializersModule serializersModule = companion.getSerializersModule();
        int i4 = c;
        if (((d + i4) * i4) % e != f) {
            c = h();
            f = 90;
        }
        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(serializersModule, Reflection.nullableTypeOf(PublicKeyCredentialUserEntity.class));
        Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return (PublicKeyCredentialUserEntity) companion.decodeFromString(kSerializerSerializer, str);
    }
}
