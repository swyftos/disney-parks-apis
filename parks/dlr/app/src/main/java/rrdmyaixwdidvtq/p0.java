package rrdmyaixwdidvtq;

import android.content.Context;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.inmobile.InMobileCallback;
import com.inmobile.InMobileException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MMEWrapperCallback;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aZ\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0007\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aZ\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00162*\u0010\u0007\u001a&\b\u0001\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00170\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u001a*\u00020\u00192\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"T", "", "methodCode", "apiStatsId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "apiSurfaceMethod", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiSurfaceMethodBlocking", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "requireAndroidContext", "(Landroid/content/Context;)Landroid/content/Context;", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/InMobileCallback;", "callback", "", "apiSurfaceMethodLaunch", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;Lkotlin/jvm/functions/Function1;)V", "Lcom/inmobile/MMEWrapperCallback;", "", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/MMEWrapperCallback;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/inmobile/InMobileException;", "asInMobileException", "(Ljava/lang/Throwable;Ljava/lang/String;)Lcom/inmobile/InMobileException;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiCallWrappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCallWrappers.kt\ncom/inmobile/sse/utilities/ApiCallWrappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class p0 {
    public static int a = 23;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$1", f = "ApiCallWrappers.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> r;
        public final /* synthetic */ InMobileCallback<T> s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Function1<? super Continuation<? super T>, ?> function1, InMobileCallback<T> inMobileCallback, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = inMobileCallback;
            this.t = str2;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 37;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, this.s, this.t, continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            aVar.p = obj;
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return o(p0Var, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        
            if (r9 == r0) goto L23;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.q;
                    function1 = this.r;
                    Result.Companion companion = Result.Companion;
                    q0 q0Var = q0.a;
                    int iL2 = ((l() + k()) * l()) % n();
                    m();
                    this.p = function1;
                    this.o = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(obj);
                InMobileCallback<T> inMobileCallback = this.s;
                if (Result.isSuccess-impl(obj2)) {
                    inMobileCallback.onComplete(obj2, (InMobileException) null);
                }
                String str2 = this.t;
                InMobileCallback<T> inMobileCallback2 = this.s;
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    inMobileCallback2.onComplete((Object) null, p0.f(th, str2));
                }
                return Unit.INSTANCE;
                this.p = null;
                this.o = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            a aVarCreate = create(p0Var, continuation);
            int iL = ((l() + k()) * l()) % n();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            m();
            return aVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethod$2$1", f = "ApiCallWrappers.kt", i = {}, l = {32, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int o;
        public final /* synthetic */ String p;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = str;
            this.q = function1;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 31;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            b bVar = new b(this.p, this.q, continuation);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + k()) * l()) % n();
            m();
            Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                String str = this.p;
                this.o = 1;
                if (q0Var.b(str, this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super T>, Object> function1 = this.q;
            this.o = 2;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super T> continuation) {
            b bVarCreate = create(p0Var, continuation);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return bVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodBlocking$1", f = "ApiCallWrappers.kt", i = {}, l = {81, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class c<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> r;
        public final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function1<? super Continuation<? super T>, ?> function1, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = str2;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 29;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.q, this.r, this.s, continuation);
            cVar.p = obj;
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r8 == r0) goto L23;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileException {
            Object obj2;
            Function1<Continuation<? super T>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.q;
                    function1 = this.r;
                    Result.Companion companion = Result.Companion;
                    q0 q0Var = q0.a;
                    int iL = l();
                    int iM = (iL * (m() + iL)) % k();
                    this.p = function1;
                    this.o = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(obj);
                String str2 = this.s;
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    throw p0.f(th, str2);
                }
                int iL2 = ((l() + m()) * l()) % k();
                n();
                return obj2;
                this.p = null;
                this.o = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super T> continuation) throws InMobileException {
            c cVarCreate = create(p0Var, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            Object objInvokeSuspend = cVarCreate.invokeSuspend(Unit.INSTANCE);
            int iL2 = ((l() + m()) * l()) % k();
            n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$2", f = "ApiCallWrappers.kt", i = {}, l = {OppErrorCodes.SERVICES_UNAVAILABLE, OppErrorCodes.GENERIC_ERROR}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ String q;
        public final /* synthetic */ Function1<Continuation<? super Map<String, ?>>, Object> r;
        public final /* synthetic */ MMEWrapperCallback s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Function1<? super Continuation<? super Map<String, ?>>, ?> function1, MMEWrapperCallback mMEWrapperCallback, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = function1;
            this.s = mMEWrapperCallback;
            this.t = str2;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 69;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.q, this.r, this.s, this.t, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            dVar.p = obj;
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r7 == r0) goto L21;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Function1<Continuation<? super Map<String, ?>>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.q;
                    function1 = this.r;
                    Result.Companion companion = Result.Companion;
                    q0 q0Var = q0.a;
                    this.p = function1;
                    this.o = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((Map) obj);
                MMEWrapperCallback mMEWrapperCallback = this.s;
                if (Result.isSuccess-impl(obj2)) {
                    mMEWrapperCallback.onComplete(true, (Map) obj2, (InMobileException) null);
                }
                String str2 = this.t;
                MMEWrapperCallback mMEWrapperCallback2 = this.s;
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    mMEWrapperCallback2.onComplete(false, (Map) null, p0.f(th, str2));
                    int iL2 = l();
                    int iM2 = (iL2 * (m() + iL2)) % k();
                }
                return Unit.INSTANCE;
                this.p = null;
                this.o = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            if (((l() + m()) * l()) % k() != n()) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
            }
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt", f = "ApiCallWrappers.kt", i = {0}, l = {31}, m = "apiSurfaceMethod", n = {"methodCode"}, s = {"L$0"})
    public static final class e<T> extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int q;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 31;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            m();
            return p0.k(null, null, null, this);
        }
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 53;
    }

    public static int d() {
        return 0;
    }

    public static final void e(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull String str, @NotNull String str2, @NotNull MMEWrapperCallback mMEWrapperCallback, @NotNull Function1<? super Continuation<? super Map<String, ?>>, ?> function1) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        int i = a;
        if ((i * (b() + i)) % c != 0) {
            a = c();
            d = c();
        }
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(mMEWrapperCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        m mVarA = j.c.a();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            d = 91;
        }
        kotlinx.coroutines.i.d(p0Var, mVarA, (kotlinx.coroutines.r0) null, new d(str2, function1, mMEWrapperCallback, str, null), 2, (Object) null);
    }

    @NotNull
    public static final InMobileException f(@NotNull Throwable th, @Nullable String str) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof InMobileException) {
            InMobileException inMobileException = (InMobileException) th;
            if (((c() + b) * c()) % c != d) {
                a = 43;
                d = c();
            }
            inMobileException.setMethodCode$sse_stNormalRelease(str);
            return (InMobileException) th;
        }
        s0.a aVar = s0.a;
        aVar.g("An internal exception made its way to the external API surface and will be reduced to a generic InMobileException. Original stacktrace follows.", new Object[0]);
        aVar.k(th);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        InMobileException inMobileException2 = new InMobileException("INMOBILE_EXCEPTION", message, (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
        int i = a;
        if (((b + i) * i) % a() != d) {
            a = 76;
            d = c();
        }
        inMobileException2.setMethodCode$sse_stNormalRelease(str);
        return inMobileException2;
    }

    public static final <T> T g(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Continuation<? super T>, ?> function1) {
        int i = a;
        if (((b + i) * i) % c != d) {
            a = c();
            d = c();
            int i2 = a;
            if ((i2 * (b + i2)) % c != 0) {
                a = 25;
                d = c();
            }
        }
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(function1, "block");
        return (T) kotlinx.coroutines.i.e(j.c.a(), new c(str2, function1, str, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    @NotNull
    public static final Context h(@Nullable Context context) throws InvalidParameterException {
        if (context == null) {
            int i = a;
            if ((i * (b + i)) % c != 0) {
                a = 23;
                d = 50;
            }
            throw new InvalidParameterException("MISSING_PARAMETER : APP", "Context is null during initialize");
        }
        k0.a.a(context);
        int i2 = a;
        if (((b + i2) * i2) % c != d()) {
            a = 20;
            d = 91;
        }
        return context;
    }

    public static final <T> void i(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull String str, @NotNull String str2, @NotNull InMobileCallback<T> inMobileCallback, @NotNull Function1<? super Continuation<? super T>, ?> function1) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(inMobileCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        m mVarA = j.c.a();
        a aVar = new a(str2, function1, inMobileCallback, str, null);
        int i = a;
        int i2 = b;
        int i3 = c;
        if (((i + i2) * i) % i3 != d) {
            if ((i * (i2 + i)) % i3 != 0) {
                a = 10;
                d = c();
            }
            a = 96;
            d = c();
        }
        kotlinx.coroutines.i.d(p0Var, mVarA, (kotlinx.coroutines.r0) null, aVar, 2, (Object) null);
    }

    public static /* synthetic */ InMobileException j(Throwable th, String str, int i, Object obj) {
        int i2 = a;
        int i3 = b;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % a() != d) {
            a = c();
            d = c();
        }
        if ((i4 * i2) % c != d) {
            a = c();
            d = 86;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return f(th, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object k(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Continuation<? super T>, ?> function1, @NotNull Continuation<? super T> continuation) throws InMobileException {
        e eVar;
        Object obj;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.q = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objG = eVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            b = c();
        }
        int i3 = eVar.q;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                kotlinx.coroutines.l0 l0VarA = g1.a();
                b bVar = new b(str2, function1, null);
                eVar.o = str;
                eVar.q = 1;
                objG = kotlinx.coroutines.i.g(l0VarA, bVar, eVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = eVar.o;
                int i4 = a;
                if ((i4 * (b + i4)) % c != 0) {
                    a = c();
                    b = 66;
                }
                str = (String) obj2;
                ResultKt.throwOnFailure(objG);
            }
            obj = Result.constructor-impl(objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return obj;
        }
        throw f(th2, str);
    }
}
