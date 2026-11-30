package gq0;

import com.inmobile.MMEConstants;
import com.inmobile.MMEWrapperSuspendable;
import io.flutter.Build;
import io.heap.core.common.proto.TrackProtos$Message;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ?\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/inmobile/sse/MMEWrapperSuspendableImpl;", "Lcom/inmobile/MMEWrapperSuspendable;", "Lcom/inmobile/sse/MMEWrapperCommon;", "impl", "<init>", "(Lcom/inmobile/sse/MMEWrapperCommon;)V", "", "", "", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "sendDeviceData", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/MMEWrapperCommon;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p0 implements MMEWrapperSuspendable {
    public static int b = 3;
    public static int c = 1;
    public static int d = 2;
    public static int e;
    private final r0 a;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperSuspendableImpl$start$2", f = "MMEWrapperSuspendableImpl.kt", i = {}, l = {TrackProtos$Message.ACTIVE_CONTEXTS_FIELD_NUMBER, TrackProtos$Message.IDENTITY_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;

        public a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 17;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        public final Object a(Continuation<? super Map<String, ?>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return p0.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0VarA = p0.a(p0.this);
                this.j = 1;
                if (r0VarA.f(this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iL = ((l() + k()) * l()) % n();
                m();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            r0 r0VarA2 = p0.a(p0.this);
            this.j = 2;
            Object objE = r0VarA2.e(this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperSuspendableImpl$sendDeviceData$2", f = "MMEWrapperSuspendableImpl.kt", i = {}, l = {Build.API_LEVELS.API_31, 32, Build.API_LEVELS.API_33}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super b> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = map;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 21;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        public final Object a(Continuation<? super Map<String, ?>> continuation) {
            int iL = l();
            int iK = k();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int iL3 = ((iL + iK) * l()) % n();
            m();
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            b bVar = p0.this.new b(this.l, this.m, continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return a(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0085 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0VarA = p0.a(p0.this);
                int iL = ((l() + k()) * l()) % n();
                m();
                this.j = 1;
                if (r0VarA.f(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            int iL2 = ((l() + k()) * l()) % n();
            m();
            r0 r0VarA2 = p0.a(p0.this);
            String str = this.l;
            Map<MMEConstants.DISCLOSURES, Boolean> map = this.m;
            this.j = 3;
            objG = r0VarA2.g(str, map, this);
            if (objG != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objG;
            r0 r0VarA3 = p0.a(p0.this);
            this.j = 2;
            if (r0VarA3.e(this) != coroutine_suspended) {
                int iL3 = ((l() + k()) * l()) % n();
                m();
                r0 r0VarA4 = p0.a(p0.this);
                String str2 = this.l;
                Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.m;
                this.j = 3;
                objG = r0VarA4.g(str2, map2, this);
                if (objG != coroutine_suspended) {
                    return objG;
                }
            }
            return coroutine_suspended;
        }
    }

    public p0(r0 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.a = impl;
    }

    public static final /* synthetic */ r0 a(p0 p0Var) {
        r0 r0Var = p0Var.a;
        int i = b;
        if ((i * (b() + i)) % d != 0) {
            b = 17;
            e = 26;
        }
        return r0Var;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 99;
    }

    public Object sendDeviceData(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super Map<String, ?>> continuation) {
        int i = b;
        if (((c + i) * i) % d != e) {
            b = 16;
            e = 74;
        }
        b bVar = new b(str, map, null);
        int i2 = b;
        if ((i2 * (c + i2)) % d != 0) {
            b = 47;
            e = c();
        }
        return rrdmyaixwdidvtq.p0.k("9002", "MMEWrapperSuspendable:sendDeviceData:", bVar, continuation);
    }

    public Object start(Continuation<? super Map<String, ?>> continuation) {
        a aVar = new a(null);
        int i = b;
        if ((i * (c + i)) % d != 0) {
            b = 90;
            c = c();
        }
        return rrdmyaixwdidvtq.p0.k("9001", "MMEWrapperSuspendable:start:", aVar, continuation);
    }
}
