package rrdmyaixwdidvtq;

import android.content.Context;
import com.inmobile.InMobileCallback;
import com.inmobile.InMobileException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MMEWrapperCallback;
import io.flutter.Build;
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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ String l;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> m;
        public final /* synthetic */ InMobileCallback<T> n;
        public final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function1<? super Continuation<? super T>, ?> function1, InMobileCallback<T> inMobileCallback, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = str;
            this.m = function1;
            this.n = inMobileCallback;
            this.o = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, this.n, this.o, continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            aVar.k = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p0 p0Var2 = p0Var;
            Continuation<? super Unit> continuation2 = continuation;
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return o(p0Var2, continuation2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        
            if (r9 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.l;
                    function1 = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    q0 q0Var = q0.a;
                    int iL2 = ((l() + k()) * l()) % n();
                    m();
                    this.k = function1;
                    this.j = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.k;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM21constructorimpl = Result.m21constructorimpl(obj);
                InMobileCallback<T> inMobileCallback = this.n;
                if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                    inMobileCallback.onComplete(objM21constructorimpl, (InMobileException) null);
                }
                String str2 = this.o;
                InMobileCallback<T> inMobileCallback2 = this.n;
                Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    inMobileCallback2.onComplete((Object) null, p0.f(thM24exceptionOrNullimpl, str2));
                }
                return Unit.INSTANCE;
                this.k = null;
                this.j = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            a aVar = (a) create(p0Var, continuation);
            int iL = ((l() + k()) * l()) % n();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            m();
            return aVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethod$2$1", f = "ApiCallWrappers.kt", i = {}, l = {32, Build.API_LEVELS.API_33}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int j;
        public final /* synthetic */ String k;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = function1;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            b bVar = new b(this.k, this.l, continuation);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Object obj) {
            int iL = ((l() + k()) * l()) % n();
            m();
            Object objO = o(p0Var, (Continuation) obj);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return objO;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q0 q0Var = q0.a;
                String str = this.k;
                this.j = 1;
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
            Function1<Continuation<? super T>, Object> function1 = this.l;
            this.j = 2;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super T> continuation) {
            b bVar = (b) create(p0Var, continuation);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return bVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodBlocking$1", f = "ApiCallWrappers.kt", i = {}, l = {81, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class c<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ String l;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> m;
        public final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function1<? super Continuation<? super T>, ?> function1, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.l = str;
            this.m = function1;
            this.n = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.l, this.m, this.n, continuation);
            cVar.k = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Object obj) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o(p0Var, (Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r8 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object objM21constructorimpl;
            Function1<Continuation<? super T>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.l;
                    function1 = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    q0 q0Var = q0.a;
                    int iL = l();
                    int iM = (iL * (m() + iL)) % k();
                    this.k = function1;
                    this.j = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.k;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM21constructorimpl = Result.m21constructorimpl(obj);
                String str2 = this.n;
                Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    throw p0.f(thM24exceptionOrNullimpl, str2);
                }
                int iL2 = ((l() + m()) * l()) % k();
                n();
                return objM21constructorimpl;
                this.k = null;
                this.j = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super T> continuation) throws InMobileException {
            Continuation<Unit> continuationCreate = create(p0Var, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            Object objInvokeSuspend = ((c) continuationCreate).invokeSuspend(Unit.INSTANCE);
            int iL2 = ((l() + m()) * l()) % k();
            n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$2", f = "ApiCallWrappers.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ String l;
        public final /* synthetic */ Function1<Continuation<? super Map<String, ?>>, Object> m;
        public final /* synthetic */ MMEWrapperCallback n;
        public final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Function1<? super Continuation<? super Map<String, ?>>, ?> function1, MMEWrapperCallback mMEWrapperCallback, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.l = str;
            this.m = function1;
            this.n = mMEWrapperCallback;
            this.o = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.l, this.m, this.n, this.o, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            dVar.k = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            return o(p0Var, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r7 == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            Function1<Continuation<? super Map<String, ?>>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.l;
                    function1 = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    q0 q0Var = q0.a;
                    this.k = function1;
                    this.j = 1;
                    if (q0Var.b(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.k;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM21constructorimpl = Result.m21constructorimpl((Map) obj);
                MMEWrapperCallback mMEWrapperCallback = this.n;
                if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                    mMEWrapperCallback.onComplete(true, (Map) objM21constructorimpl, (InMobileException) null);
                }
                String str2 = this.o;
                MMEWrapperCallback mMEWrapperCallback2 = this.n;
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    mMEWrapperCallback2.onComplete(false, (Map) null, p0.f(thM24exceptionOrNullimpl, str2));
                    int iL2 = l();
                    int iM2 = (iL2 * (m() + iL2)) % k();
                }
                return Unit.INSTANCE;
                this.k = null;
                this.j = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            if (((l() + m()) * l()) % k() != n()) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
            }
            return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt", f = "ApiCallWrappers.kt", i = {0}, l = {Build.API_LEVELS.API_31}, m = "apiSurfaceMethod", n = {"methodCode"}, s = {"L$0"})
    public static final class e<T> extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int l;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.l |= IntCompanionObject.MIN_VALUE;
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

    public static final void e(kotlinx.coroutines.p0 p0Var, String methodCode, String apiStatsId, MMEWrapperCallback callback, Function1<? super Continuation<? super Map<String, ?>>, ?> block) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        int i = a;
        if ((i * (b() + i)) % c != 0) {
            a = c();
            d = c();
        }
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(block, "block");
        m mVarA = j.c.a();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            d = 91;
        }
        kotlinx.coroutines.k.d(p0Var, mVarA, null, new d(apiStatsId, block, callback, methodCode, null), 2, null);
    }

    public static final InMobileException f(Throwable th, String str) {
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

    public static final <T> T g(String methodCode, String apiStatsId, Function1<? super Continuation<? super T>, ?> block) {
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
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) kotlinx.coroutines.i.e(j.c.a(), new c(apiStatsId, block, methodCode, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public static final Context h(Context context) throws InvalidParameterException {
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

    public static final <T> void i(kotlinx.coroutines.p0 p0Var, String methodCode, String apiStatsId, InMobileCallback<T> callback, Function1<? super Continuation<? super T>, ?> block) {
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(block, "block");
        m mVarA = j.c.a();
        a aVar = new a(apiStatsId, block, callback, methodCode, null);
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
        kotlinx.coroutines.k.d(p0Var, mVarA, null, aVar, 2, null);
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
    public static final <T> Object k(String str, String str2, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super T> continuation) throws InMobileException {
        e eVar;
        Object objM21constructorimpl;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.l;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                eVar.l = i - IntCompanionObject.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objG = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = c();
            b = c();
        }
        int i3 = eVar.l;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.l0 l0VarA = g1.a();
                b bVar = new b(str2, function1, null);
                eVar.j = str;
                eVar.l = 1;
                objG = kotlinx.coroutines.i.g(l0VarA, bVar, eVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = eVar.j;
                int i4 = a;
                if ((i4 * (b + i4)) % c != 0) {
                    a = c();
                    b = 66;
                }
                str = (String) obj;
                ResultKt.throwOnFailure(objG);
            }
            objM21constructorimpl = Result.m21constructorimpl(objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (thM24exceptionOrNullimpl == null) {
            return objM21constructorimpl;
        }
        throw f(thM24exceptionOrNullimpl, str);
    }
}
