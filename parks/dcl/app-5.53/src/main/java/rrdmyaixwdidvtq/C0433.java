package rrdmyaixwdidvtq;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aD\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000\u001aX\u0010\u000f\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0001*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00132\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aX\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00152*\u0010\u0005\u001a&\b\u0001\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00160\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"apiSurfaceMethod", "T", "methodCode", "", "apiStatsId", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiSurfaceMethodBlocking", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "requireAndroidContext", "Landroid/content/Context;", "context", "apiSurfaceMethodLaunch", "", "Lkotlinx/coroutines/CoroutineScope;", "callback", "Lcom/inmobile/InMobileCallback;", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;Lkotlin/jvm/functions/Function1;)V", "Lcom/inmobile/MMEWrapperCallback;", "", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/MMEWrapperCallback;Lkotlin/jvm/functions/Function1;)V", "asInMobileException", "Lcom/inmobile/InMobileException;", "", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nApiCallWrappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCallWrappers.kt\ncom/inmobile/sse/utilities/ApiCallWrappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class C0433 {

    /* JADX INFO: renamed from: Ж04160416Ж04160416Ж, reason: contains not printable characters */
    public static int f17730416041604160416 = 2;

    /* JADX INFO: renamed from: Ж0416Ж041604160416Ж, reason: contains not printable characters */
    public static int f17740416041604160416 = 0;

    /* JADX INFO: renamed from: Ж0416ЖЖ04160416Ж, reason: contains not printable characters */
    public static int f1775041604160416 = 23;

    /* JADX INFO: renamed from: ЖЖ0416Ж04160416Ж, reason: contains not printable characters */
    public static int f1776041604160416 = 1;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕΰΰϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$1", f = "ApiCallWrappers.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0434 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: О041E041E041EО041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f1777041E041E041E041E;

        /* JADX INFO: renamed from: О041EО041EО041EО, reason: contains not printable characters */
        private /* synthetic */ Object f1778041E041E041E;

        /* JADX INFO: renamed from: О041EОО041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1779041E041E041E;

        /* JADX INFO: renamed from: ОО041E041EО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1780041E041E041E;

        /* JADX INFO: renamed from: ООО041EО041EО, reason: contains not printable characters */
        public int f1781041E041E;

        /* JADX INFO: renamed from: ОООО041E041EО, reason: contains not printable characters */
        public final /* synthetic */ InMobileCallback<T> f1782041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0434(String str, Function1<? super Continuation<? super T>, ?> function1, InMobileCallback<T> inMobileCallback, String str2, Continuation<? super C0434> continuation) {
            super(2, continuation);
            this.f1780041E041E041E = str;
            this.f1777041E041E041E041E = function1;
            this.f1782041E041E = inMobileCallback;
            this.f1779041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж0416041604160416Ж0416, reason: contains not printable characters */
        public static int m371604160416041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416Ж04160416Ж0416, reason: contains not printable characters */
        public static int m37170416041604160416() {
            return 37;
        }

        /* JADX INFO: renamed from: ЖЖ041604160416Ж0416, reason: contains not printable characters */
        public static int m37180416041604160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖЖЖ04160416, reason: contains not printable characters */
        public static int m371904160416() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0434 c0434 = new C0434(this.f1780041E041E041E, this.f1777041E041E041E041E, this.f1782041E041E, this.f1779041E041E041E, continuation);
            int iM37170416041604160416 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
            m37180416041604160416();
            c0434.f1778041E041E041E = obj;
            return c0434;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416() != m37180416041604160416()) {
                int iM37170416041604160416 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
                m37180416041604160416();
            }
            return m37200424042404240424(coroutineScope, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        
            if (r9 == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM37170416041604160416 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
            m37180416041604160416();
            int i = this.f1781041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f1780041E041E041E;
                    function1 = this.f1777041E041E041E041E;
                    Result.Companion companion = Result.Companion;
                    C0442 c0442 = C0442.f1820041E;
                    int iM37170416041604160417 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
                    m37180416041604160416();
                    this.f1778041E041E041E = function1;
                    this.f1781041E041E = 1;
                    if (c0442.m375504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f1778041E041E041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(obj);
                InMobileCallback<T> inMobileCallback = this.f1782041E041E;
                if (Result.isSuccess-impl(obj2)) {
                    inMobileCallback.onComplete(obj2, (InMobileException) null);
                }
                String str2 = this.f1779041E041E041E;
                InMobileCallback<T> inMobileCallback2 = this.f1782041E041E;
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    inMobileCallback2.onComplete((Object) null, C0433.m371004240424042404240424(th, str2));
                }
                return Unit.INSTANCE;
                this.f1778041E041E041E = null;
                this.f1781041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        /* JADX INFO: renamed from: ФФ04240424Ф04240424, reason: contains not printable characters */
        public final Object m37200424042404240424(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0434 c0434Create = create(coroutineScope, continuation);
            int iM37170416041604160416 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
            int iM37170416041604160417 = ((m37170416041604160416() + m371604160416041604160416()) * m37170416041604160416()) % m371904160416();
            m37180416041604160416();
            m37180416041604160416();
            return c0434Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕΰϕϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethod$2$1", f = "ApiCallWrappers.kt", i = {}, l = {DelegateType.KEEP_UP_TO_DATE, DelegateType.NO_RESERVATION}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0435<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: О041EО041E041EОО, reason: contains not printable characters */
        public final /* synthetic */ String f1783041E041E041E;

        /* JADX INFO: renamed from: ОО041E041E041EОО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f1784041E041E041E;

        /* JADX INFO: renamed from: ООО041E041EОО, reason: contains not printable characters */
        public int f1785041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0435(String str, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super C0435> continuation) {
            super(2, continuation);
            this.f1783041E041E041E = str;
            this.f1784041E041E041E = function1;
        }

        /* JADX INFO: renamed from: Ж041604160416ЖЖ0416, reason: contains not printable characters */
        public static int m37210416041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416Ж0416ЖЖ0416, reason: contains not printable characters */
        public static int m3722041604160416() {
            return 31;
        }

        /* JADX INFO: renamed from: ЖЖ04160416ЖЖ0416, reason: contains not printable characters */
        public static int m3723041604160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖЖ0416Ж0416, reason: contains not printable characters */
        public static int m372404160416() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM3722041604160416 = ((m3722041604160416() + m37210416041604160416()) * m3722041604160416()) % m372404160416();
            m3723041604160416();
            C0435 c0435 = new C0435(this.f1783041E041E041E, this.f1784041E041E041E, continuation);
            int iM3722041604160417 = m3722041604160416();
            int iM37210416041604160416 = (iM3722041604160417 * (m37210416041604160416() + iM3722041604160417)) % m372404160416();
            return c0435;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3722041604160416 = ((m3722041604160416() + m37210416041604160416()) * m3722041604160416()) % m372404160416();
            m3723041604160416();
            Object objM3725042404240424 = m3725042404240424((CoroutineScope) obj, (Continuation) obj2);
            int iM3722041604160417 = m3722041604160416();
            int iM37210416041604160416 = (iM3722041604160417 * (m37210416041604160416() + iM3722041604160417)) % m372404160416();
            return objM3725042404240424;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1785041E041E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0442 c0442 = C0442.f1820041E;
                String str = this.f1783041E041E041E;
                this.f1785041E041E = 1;
                if (c0442.m375504030403(str, this) != coroutine_suspended) {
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
            Function1<Continuation<? super T>, Object> function1 = this.f1784041E041E041E;
            this.f1785041E041E = 2;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        /* JADX INFO: renamed from: ФФФ0424Ф04240424, reason: contains not printable characters */
        public final Object m3725042404240424(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            C0435 c0435Create = create(coroutineScope, continuation);
            if (((m3722041604160416() + m37210416041604160416()) * m3722041604160416()) % m372404160416() != m3723041604160416()) {
                int iM3722041604160416 = m3722041604160416();
                int iM37210416041604160416 = (iM3722041604160416 * (m37210416041604160416() + iM3722041604160416)) % m372404160416();
            }
            return c0435Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕΰϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodBlocking$1", f = "ApiCallWrappers.kt", i = {}, l = {81, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0436<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: О041E041E041E041EОО, reason: contains not printable characters */
        public int f1786041E041E041E041E;

        /* JADX INFO: renamed from: О041E041EОО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1787041E041E041E;

        /* JADX INFO: renamed from: О041EООО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1788041E041E;

        /* JADX INFO: renamed from: ОО041EОО041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f1789041E041E;

        /* JADX INFO: renamed from: ООООО041EО, reason: contains not printable characters */
        private /* synthetic */ Object f1790041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0436(String str, Function1<? super Continuation<? super T>, ?> function1, String str2, Continuation<? super C0436> continuation) {
            super(2, continuation);
            this.f1788041E041E = str;
            this.f1789041E041E = function1;
            this.f1787041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж04160416Ж0416Ж0416, reason: contains not printable characters */
        public static int m37260416041604160416() {
            return 2;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖ0416Ж0416, reason: contains not printable characters */
        public static int m3727041604160416() {
            return 29;
        }

        /* JADX INFO: renamed from: ЖЖ0416Ж0416Ж0416, reason: contains not printable characters */
        public static int m3728041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: ЖЖЖ04160416Ж0416, reason: contains not printable characters */
        public static int m3729041604160416() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0436 c0436 = new C0436(this.f1788041E041E, this.f1789041E041E, this.f1787041E041E041E, continuation);
            c0436.f1790041E = obj;
            return c0436;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3727041604160416 = ((m3727041604160416() + m3728041604160416()) * m3727041604160416()) % m37260416041604160416();
            m3729041604160416();
            int iM3727041604160417 = m3727041604160416();
            int iM3728041604160416 = (iM3727041604160417 * (m3728041604160416() + iM3727041604160417)) % m37260416041604160416();
            return m37300424042404240424((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r8 == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object obj2;
            Function1<Continuation<? super T>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1786041E041E041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f1788041E041E;
                    function1 = this.f1789041E041E;
                    Result.Companion companion = Result.Companion;
                    C0442 c0442 = C0442.f1820041E;
                    int iM3727041604160416 = m3727041604160416();
                    int iM3728041604160416 = (iM3727041604160416 * (m3728041604160416() + iM3727041604160416)) % m37260416041604160416();
                    this.f1790041E = function1;
                    this.f1786041E041E041E041E = 1;
                    if (c0442.m375504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f1790041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(obj);
                String str2 = this.f1787041E041E041E;
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    throw C0433.m371004240424042404240424(th, str2);
                }
                int iM3727041604160417 = ((m3727041604160416() + m3728041604160416()) * m3727041604160416()) % m37260416041604160416();
                m3729041604160416();
                return obj2;
                this.f1790041E = null;
                this.f1786041E041E041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: renamed from: Ф0424Ф0424Ф04240424, reason: contains not printable characters */
        public final Object m37300424042404240424(CoroutineScope coroutineScope, Continuation<? super T> continuation) throws InMobileException {
            C0436 c0436Create = create(coroutineScope, continuation);
            int iM3727041604160416 = ((m3727041604160416() + m3728041604160416()) * m3727041604160416()) % m37260416041604160416();
            m3729041604160416();
            Object objInvokeSuspend = c0436Create.invokeSuspend(Unit.INSTANCE);
            int iM3727041604160417 = ((m3727041604160416() + m3728041604160416()) * m3727041604160416()) % m37260416041604160416();
            m3729041604160416();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕϕΰΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$2", f = "ApiCallWrappers.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0437 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: О041E041E041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1791041E041E041E041E041E;

        /* JADX INFO: renamed from: О041E041EО041E041EО, reason: contains not printable characters */
        private /* synthetic */ Object f1792041E041E041E041E;

        /* JADX INFO: renamed from: О041EО041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super Map<String, ?>>, Object> f1793041E041E041E041E;

        /* JADX INFO: renamed from: ОО041E041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ MMEWrapperCallback f1794041E041E041E041E;

        /* JADX INFO: renamed from: ОО041EО041E041EО, reason: contains not printable characters */
        public int f1795041E041E041E;

        /* JADX INFO: renamed from: ООО041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f1796041E041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0437(String str, Function1<? super Continuation<? super Map<String, ?>>, ?> function1, MMEWrapperCallback mMEWrapperCallback, String str2, Continuation<? super C0437> continuation) {
            super(2, continuation);
            this.f1796041E041E041E = str;
            this.f1793041E041E041E041E = function1;
            this.f1794041E041E041E041E = mMEWrapperCallback;
            this.f1791041E041E041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж04160416ЖЖ04160416, reason: contains not printable characters */
        public static int m37310416041604160416() {
            return 2;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖЖ04160416, reason: contains not printable characters */
        public static int m3732041604160416() {
            return 69;
        }

        /* JADX INFO: renamed from: ЖЖ0416ЖЖ04160416, reason: contains not printable characters */
        public static int m3733041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: ЖЖЖ0416Ж04160416, reason: contains not printable characters */
        public static int m3734041604160416() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0437 c0437 = new C0437(this.f1796041E041E041E, this.f1793041E041E041E041E, this.f1794041E041E041E041E, this.f1791041E041E041E041E041E, continuation);
            int iM3732041604160416 = ((m3732041604160416() + m3733041604160416()) * m3732041604160416()) % m37310416041604160416();
            m3734041604160416();
            int iM3732041604160417 = m3732041604160416();
            int iM3733041604160416 = (iM3732041604160417 * (m3733041604160416() + iM3732041604160417)) % m37310416041604160416();
            c0437.f1792041E041E041E041E = obj;
            return c0437;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3732041604160416 = ((m3732041604160416() + m3733041604160416()) * m3732041604160416()) % m37310416041604160416();
            m3734041604160416();
            int iM3732041604160417 = m3732041604160416();
            int iM3733041604160416 = (iM3732041604160417 * (m3733041604160416() + iM3732041604160417)) % m37310416041604160416();
            return m373504240424042404240424((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r7 == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Function1<Continuation<? super Map<String, ?>>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1795041E041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f1796041E041E041E;
                    function1 = this.f1793041E041E041E041E;
                    Result.Companion companion = Result.Companion;
                    C0442 c0442 = C0442.f1820041E;
                    this.f1792041E041E041E041E = function1;
                    this.f1795041E041E041E = 1;
                    if (c0442.m375504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f1792041E041E041E041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((Map) obj);
                MMEWrapperCallback mMEWrapperCallback = this.f1794041E041E041E041E;
                if (Result.isSuccess-impl(obj2)) {
                    mMEWrapperCallback.onComplete(true, (Map) obj2, (InMobileException) null);
                }
                String str2 = this.f1791041E041E041E041E041E;
                MMEWrapperCallback mMEWrapperCallback2 = this.f1794041E041E041E041E;
                int iM3732041604160416 = m3732041604160416();
                int iM3733041604160416 = (iM3732041604160416 * (m3733041604160416() + iM3732041604160416)) % m37310416041604160416();
                Throwable th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    mMEWrapperCallback2.onComplete(false, (Map) null, C0433.m371004240424042404240424(th, str2));
                    int iM3732041604160417 = m3732041604160416();
                    int iM3733041604160417 = (iM3732041604160417 * (m3733041604160416() + iM3732041604160417)) % m37310416041604160416();
                }
                return Unit.INSTANCE;
                this.f1792041E041E041E041E = null;
                this.f1795041E041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        /* JADX INFO: renamed from: Ф042404240424Ф04240424, reason: contains not printable characters */
        public final Object m373504240424042404240424(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            if (((m3732041604160416() + m3733041604160416()) * m3732041604160416()) % m37310416041604160416() != m3734041604160416()) {
                int iM3732041604160416 = m3732041604160416();
                int iM3733041604160416 = (iM3732041604160416 * (m3733041604160416() + iM3732041604160416)) % m37310416041604160416();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕϕϕΰϕΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt", f = "ApiCallWrappers.kt", i = {0}, l = {DelegateType.CONNECT_TO_NETWORK}, m = "apiSurfaceMethod", n = {"methodCode"}, s = {"L$0"})
    public static final class C0438<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: О041E041EО041EОО, reason: contains not printable characters */
        public int f1797041E041E041E;

        /* JADX INFO: renamed from: О041EОО041EОО, reason: contains not printable characters */
        public Object f1798041E041E;

        /* JADX INFO: renamed from: ОО041EО041EОО, reason: contains not printable characters */
        public /* synthetic */ Object f1799041E041E;

        public C0438(Continuation<? super C0438> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ж04160416ЖЖЖ0416, reason: contains not printable characters */
        public static int m3736041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖЖЖ0416, reason: contains not printable characters */
        public static int m373704160416() {
            return 31;
        }

        /* JADX INFO: renamed from: ЖЖ0416ЖЖЖ0416, reason: contains not printable characters */
        public static int m373804160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖ0416ЖЖ0416, reason: contains not printable characters */
        public static int m373904160416() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1799041E041E = obj;
            this.f1797041E041E041E |= Integer.MIN_VALUE;
            int iM373704160416 = ((m373704160416() + m3736041604160416()) * m373704160416()) % m373904160416();
            m373804160416();
            return C0433.m3715042404240424(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: Ж04160416041604160416Ж, reason: contains not printable characters */
    public static int m370504160416041604160416() {
        return 2;
    }

    /* JADX INFO: renamed from: ЖЖ0416041604160416Ж, reason: contains not printable characters */
    public static int m37060416041604160416() {
        return 1;
    }

    /* JADX INFO: renamed from: ЖЖЖ041604160416Ж, reason: contains not printable characters */
    public static int m3707041604160416() {
        return 53;
    }

    /* JADX INFO: renamed from: ЖЖЖЖЖЖ0416, reason: contains not printable characters */
    public static int m37080416() {
        return 0;
    }

    /* JADX INFO: renamed from: Ф04240424Ф042404240424, reason: contains not printable characters */
    public static final void m370904240424042404240424(CoroutineScope coroutineScope, String str, String str2, MMEWrapperCallback mMEWrapperCallback, Function1<? super Continuation<? super Map<String, ?>>, ?> function1) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        int i = f1775041604160416;
        if ((i * (m37060416041604160416() + i)) % f17730416041604160416 != 0) {
            f1775041604160416 = m3707041604160416();
            f17740416041604160416 = m3707041604160416();
        }
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(mMEWrapperCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        C0102 c0102M2093042304230423 = C0089.f2440463046304630463.m2093042304230423();
        int i2 = f1775041604160416;
        if ((i2 * (f1776041604160416 + i2)) % f17730416041604160416 != 0) {
            f1775041604160416 = m3707041604160416();
            f17740416041604160416 = 91;
        }
        BuildersKt.launch$default(coroutineScope, c0102M2093042304230423, (CoroutineStart) null, new C0437(str2, function1, mMEWrapperCallback, str, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: Ф0424Ф0424042404240424, reason: contains not printable characters */
    public static final InMobileException m371004240424042404240424(Throwable th, String str) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof InMobileException) {
            InMobileException inMobileException = (InMobileException) th;
            if (((m3707041604160416() + f1776041604160416) * m3707041604160416()) % f17730416041604160416 != f17740416041604160416) {
                f1775041604160416 = 43;
                f17740416041604160416 = m3707041604160416();
            }
            inMobileException.setMethodCode$sse_stNormalRelease(str);
            return (InMobileException) th;
        }
        C0456.C0457 c0457 = C0456.f1863043E043E;
        c0457.m3806047F047F047F("An internal exception made its way to the external API surface and will be reduced to a generic InMobileException. Original stacktrace follows.", new Object[0]);
        c0457.m3810047F047F047F(th);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        InMobileException inMobileException2 = new InMobileException("INMOBILE_EXCEPTION", message, (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
        int i = f1775041604160416;
        if (((f1776041604160416 + i) * i) % m370504160416041604160416() != f17740416041604160416) {
            f1775041604160416 = 76;
            f17740416041604160416 = m3707041604160416();
        }
        inMobileException2.setMethodCode$sse_stNormalRelease(str);
        return inMobileException2;
    }

    /* JADX INFO: renamed from: Ф0424ФФ042404240424, reason: contains not printable characters */
    public static final <T> T m37110424042404240424(String str, String str2, Function1<? super Continuation<? super T>, ?> function1) {
        int i = f1775041604160416;
        if (((f1776041604160416 + i) * i) % f17730416041604160416 != f17740416041604160416) {
            f1775041604160416 = m3707041604160416();
            f17740416041604160416 = m3707041604160416();
            int i2 = f1775041604160416;
            if ((i2 * (f1776041604160416 + i2)) % f17730416041604160416 != 0) {
                f1775041604160416 = 25;
                f17740416041604160416 = m3707041604160416();
            }
        }
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(function1, "block");
        return (T) BuildersKt.runBlocking(C0089.f2440463046304630463.m2093042304230423(), new C0436(str2, function1, str, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: renamed from: ФФ04240424042404240424, reason: contains not printable characters */
    public static final Context m371204240424042404240424(Context context) throws InvalidParameterException {
        if (context == null) {
            int i = f1775041604160416;
            if ((i * (f1776041604160416 + i)) % f17730416041604160416 != 0) {
                f1775041604160416 = 23;
                f17740416041604160416 = 50;
            }
            throw new InvalidParameterException("MISSING_PARAMETER : APP", "Context is null during initialize");
        }
        C0336.f1351044A044A.m320804070407(context);
        int i2 = f1775041604160416;
        if (((f1776041604160416 + i2) * i2) % f17730416041604160416 != m37080416()) {
            f1775041604160416 = 20;
            f17740416041604160416 = 91;
        }
        return context;
    }

    /* JADX INFO: renamed from: ФФ0424Ф042404240424, reason: contains not printable characters */
    public static final <T> void m37130424042404240424(CoroutineScope coroutineScope, String str, String str2, InMobileCallback<T> inMobileCallback, Function1<? super Continuation<? super T>, ?> function1) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(str, "methodCode");
        Intrinsics.checkNotNullParameter(str2, "apiStatsId");
        Intrinsics.checkNotNullParameter(inMobileCallback, "callback");
        Intrinsics.checkNotNullParameter(function1, "block");
        C0102 c0102M2093042304230423 = C0089.f2440463046304630463.m2093042304230423();
        C0434 c0434 = new C0434(str2, function1, inMobileCallback, str, null);
        int i = f1775041604160416;
        int i2 = f1776041604160416;
        int i3 = f17730416041604160416;
        if (((i + i2) * i) % i3 != f17740416041604160416) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1775041604160416 = 10;
                f17740416041604160416 = m3707041604160416();
            }
            f1775041604160416 = 96;
            f17740416041604160416 = m3707041604160416();
        }
        BuildersKt.launch$default(coroutineScope, c0102M2093042304230423, (CoroutineStart) null, c0434, 2, (Object) null);
    }

    /* JADX INFO: renamed from: ФФФ0424042404240424, reason: contains not printable characters */
    public static /* synthetic */ InMobileException m37140424042404240424(Throwable th, String str, int i, Object obj) {
        int i2 = f1775041604160416;
        int i3 = f1776041604160416;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % m370504160416041604160416() != f17740416041604160416) {
            f1775041604160416 = m3707041604160416();
            f17740416041604160416 = m3707041604160416();
        }
        if ((i4 * i2) % f17730416041604160416 != f17740416041604160416) {
            f1775041604160416 = m3707041604160416();
            f17740416041604160416 = 86;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return m371004240424042404240424(th, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ФФФФ042404240424, reason: contains not printable characters */
    public static final <T> Object m3715042404240424(String str, String str2, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super T> continuation) throws InMobileException {
        C0438 c0438;
        Object obj;
        if (continuation instanceof C0438) {
            c0438 = (C0438) continuation;
            int i = c0438.f1797041E041E041E;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0438.f1797041E041E041E = i - Integer.MIN_VALUE;
            } else {
                c0438 = new C0438(continuation);
            }
        } else {
            c0438 = new C0438(continuation);
        }
        Object objWithContext = c0438.f1799041E041E;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = f1775041604160416;
        if ((i2 * (f1776041604160416 + i2)) % f17730416041604160416 != 0) {
            f1775041604160416 = m3707041604160416();
            f1776041604160416 = m3707041604160416();
        }
        int i3 = c0438.f1797041E041E041E;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Result.Companion companion = Result.Companion;
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C0435 c0435 = new C0435(str2, function1, null);
                c0438.f1798041E041E = str;
                c0438.f1797041E041E041E = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, c0435, c0438);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = c0438.f1798041E041E;
                int i4 = f1775041604160416;
                if ((i4 * (f1776041604160416 + i4)) % f17730416041604160416 != 0) {
                    f1775041604160416 = m3707041604160416();
                    f1776041604160416 = 66;
                }
                str = (String) obj2;
                ResultKt.throwOnFailure(objWithContext);
            }
            obj = Result.constructor-impl(objWithContext);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return obj;
        }
        throw m371004240424042404240424(th2, str);
    }
}
