package rrdmyaixwdidvtq;

import android.content.Context;
import com.inmobile.InMobileCallback;
import com.inmobile.InMobileException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MMEConstants;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.asn1.eac.EACTags;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aD\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000\u001aX\u0010\u000f\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0001*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00132\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aX\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00152*\u0010\u0005\u001a&\b\u0001\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00160\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"apiSurfaceMethod", "T", "methodCode", "", "apiStatsId", BlockContactsIQ.ELEMENT, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiSurfaceMethodBlocking", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "requireAndroidContext", "Landroid/content/Context;", "context", "apiSurfaceMethodLaunch", "", "Lkotlinx/coroutines/CoroutineScope;", "callback", "Lcom/inmobile/InMobileCallback;", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;Lkotlin/jvm/functions/Function1;)V", "Lcom/inmobile/MMEWrapperCallback;", "", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/MMEWrapperCallback;Lkotlin/jvm/functions/Function1;)V", "asInMobileException", "Lcom/inmobile/InMobileException;", "", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiCallWrappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCallWrappers.kt\ncom/inmobile/sse/utilities/ApiCallWrappersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class C0666 {

    /* JADX INFO: renamed from: Ж04160416Ж04160416Ж, reason: contains not printable characters */
    public static int f44360416041604160416 = 2;

    /* JADX INFO: renamed from: Ж0416Ж041604160416Ж, reason: contains not printable characters */
    public static int f44370416041604160416 = 0;

    /* JADX INFO: renamed from: Ж0416ЖЖ04160416Ж, reason: contains not printable characters */
    public static int f4438041604160416 = 23;

    /* JADX INFO: renamed from: ЖЖ0416Ж04160416Ж, reason: contains not printable characters */
    public static int f4439041604160416 = 1;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕΰΰϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$1", f = "ApiCallWrappers.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0667 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: О041E041E041EО041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f4440041E041E041E041E;

        /* JADX INFO: renamed from: О041EО041EО041EО, reason: contains not printable characters */
        private /* synthetic */ Object f4441041E041E041E;

        /* JADX INFO: renamed from: О041EОО041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4442041E041E041E;

        /* JADX INFO: renamed from: ОО041E041EО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4443041E041E041E;

        /* JADX INFO: renamed from: ООО041EО041EО, reason: contains not printable characters */
        public int f4444041E041E;

        /* JADX INFO: renamed from: ОООО041E041EО, reason: contains not printable characters */
        public final /* synthetic */ InMobileCallback<T> f4445041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0667(String str, Function1<? super Continuation<? super T>, ?> function1, InMobileCallback<T> inMobileCallback, String str2, Continuation<? super C0667> continuation) {
            super(2, continuation);
            this.f4443041E041E041E = str;
            this.f4440041E041E041E041E = function1;
            this.f4445041E041E = inMobileCallback;
            this.f4442041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж0416041604160416Ж0416, reason: contains not printable characters */
        public static int m1104604160416041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416Ж04160416Ж0416, reason: contains not printable characters */
        public static int m110470416041604160416() {
            return 37;
        }

        /* JADX INFO: renamed from: ЖЖ041604160416Ж0416, reason: contains not printable characters */
        public static int m110480416041604160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖЖЖ04160416, reason: contains not printable characters */
        public static int m1104904160416() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0667 c0667 = new C0667(this.f4443041E041E041E, this.f4440041E041E041E041E, this.f4445041E041E, this.f4442041E041E041E, continuation);
            int iM110470416041604160416 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
            m110480416041604160416();
            c0667.f4441041E041E041E = obj;
            return c0667;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416() != m110480416041604160416()) {
                int iM110470416041604160416 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
                m110480416041604160416();
            }
            return m110500424042404240424(coroutineScope2, continuation2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        
            if (r9 == r0) goto L23;
         */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM7411constructorimpl;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM110470416041604160416 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
            m110480416041604160416();
            int i = this.f4444041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f4443041E041E041E;
                    function1 = this.f4440041E041E041E041E;
                    Result.Companion companion = Result.INSTANCE;
                    C0675 c0675 = C0675.f4483041E;
                    int iM110470416041604160417 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
                    m110480416041604160416();
                    this.f4441041E041E041E = function1;
                    this.f4444041E041E = 1;
                    if (c0675.m1108504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f4441041E041E041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM7411constructorimpl = Result.m7411constructorimpl(obj);
                InMobileCallback<T> inMobileCallback = this.f4445041E041E;
                if (Result.m7418isSuccessimpl(objM7411constructorimpl)) {
                    inMobileCallback.onComplete((T) objM7411constructorimpl, null);
                }
                String str2 = this.f4442041E041E041E;
                InMobileCallback<T> inMobileCallback2 = this.f4445041E041E;
                Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                if (thM7414exceptionOrNullimpl != null) {
                    inMobileCallback2.onComplete(null, C0666.m1104004240424042404240424(thM7414exceptionOrNullimpl, str2));
                }
                return Unit.INSTANCE;
                this.f4441041E041E041E = null;
                this.f4444041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: ФФ04240424Ф04240424, reason: contains not printable characters */
        public final Object m110500424042404240424(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0667 c0667 = (C0667) create(coroutineScope, continuation);
            int iM110470416041604160416 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
            int iM110470416041604160417 = ((m110470416041604160416() + m1104604160416041604160416()) * m110470416041604160416()) % m1104904160416();
            m110480416041604160416();
            m110480416041604160416();
            return c0667.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕΰϕϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethod$2$1", f = "ApiCallWrappers.kt", i = {}, l = {32, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0668<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: О041EО041E041EОО, reason: contains not printable characters */
        public final /* synthetic */ String f4446041E041E041E;

        /* JADX INFO: renamed from: ОО041E041E041EОО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f4447041E041E041E;

        /* JADX INFO: renamed from: ООО041E041EОО, reason: contains not printable characters */
        public int f4448041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0668(String str, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super C0668> continuation) {
            super(2, continuation);
            this.f4446041E041E041E = str;
            this.f4447041E041E041E = function1;
        }

        /* JADX INFO: renamed from: Ж041604160416ЖЖ0416, reason: contains not printable characters */
        public static int m110510416041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416Ж0416ЖЖ0416, reason: contains not printable characters */
        public static int m11052041604160416() {
            return 31;
        }

        /* JADX INFO: renamed from: ЖЖ04160416ЖЖ0416, reason: contains not printable characters */
        public static int m11053041604160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖЖ0416Ж0416, reason: contains not printable characters */
        public static int m1105404160416() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM11052041604160416 = ((m11052041604160416() + m110510416041604160416()) * m11052041604160416()) % m1105404160416();
            m11053041604160416();
            C0668 c0668 = new C0668(this.f4446041E041E041E, this.f4447041E041E041E, continuation);
            int iM11052041604160417 = m11052041604160416();
            int iM110510416041604160416 = (iM11052041604160417 * (m110510416041604160416() + iM11052041604160417)) % m1105404160416();
            return c0668;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
            int iM11052041604160416 = ((m11052041604160416() + m110510416041604160416()) * m11052041604160416()) % m1105404160416();
            m11053041604160416();
            Object objM11055042404240424 = m11055042404240424(coroutineScope, (Continuation) obj);
            int iM11052041604160417 = m11052041604160416();
            int iM110510416041604160416 = (iM11052041604160417 * (m110510416041604160416() + iM11052041604160417)) % m1105404160416();
            return objM11055042404240424;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4448041E041E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0675 c0675 = C0675.f4483041E;
                String str = this.f4446041E041E041E;
                this.f4448041E041E = 1;
                if (c0675.m1108504030403(str, this) != coroutine_suspended) {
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
            Function1<Continuation<? super T>, Object> function1 = this.f4447041E041E041E;
            this.f4448041E041E = 2;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        /* JADX INFO: renamed from: ФФФ0424Ф04240424, reason: contains not printable characters */
        public final Object m11055042404240424(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            C0668 c0668 = (C0668) create(coroutineScope, continuation);
            if (((m11052041604160416() + m110510416041604160416()) * m11052041604160416()) % m1105404160416() != m11053041604160416()) {
                int iM11052041604160416 = m11052041604160416();
                int iM110510416041604160416 = (iM11052041604160416 * (m110510416041604160416() + iM11052041604160416)) % m1105404160416();
            }
            return c0668.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕΰϕΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodBlocking$1", f = "ApiCallWrappers.kt", i = {}, l = {EACTags.ANSWER_TO_RESET, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0669<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: О041E041E041E041EОО, reason: contains not printable characters */
        public int f4449041E041E041E041E;

        /* JADX INFO: renamed from: О041E041EОО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4450041E041E041E;

        /* JADX INFO: renamed from: О041EООО041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4451041E041E;

        /* JADX INFO: renamed from: ОО041EОО041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super T>, Object> f4452041E041E;

        /* JADX INFO: renamed from: ООООО041EО, reason: contains not printable characters */
        private /* synthetic */ Object f4453041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0669(String str, Function1<? super Continuation<? super T>, ?> function1, String str2, Continuation<? super C0669> continuation) {
            super(2, continuation);
            this.f4451041E041E = str;
            this.f4452041E041E = function1;
            this.f4450041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж04160416Ж0416Ж0416, reason: contains not printable characters */
        public static int m110560416041604160416() {
            return 2;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖ0416Ж0416, reason: contains not printable characters */
        public static int m11057041604160416() {
            return 29;
        }

        /* JADX INFO: renamed from: ЖЖ0416Ж0416Ж0416, reason: contains not printable characters */
        public static int m11058041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: ЖЖЖ04160416Ж0416, reason: contains not printable characters */
        public static int m11059041604160416() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0669 c0669 = new C0669(this.f4451041E041E, this.f4452041E041E, this.f4450041E041E041E, continuation);
            c0669.f4453041E = obj;
            return c0669;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
            int iM11057041604160416 = ((m11057041604160416() + m11058041604160416()) * m11057041604160416()) % m110560416041604160416();
            m11059041604160416();
            int iM11057041604160417 = m11057041604160416();
            int iM11058041604160416 = (iM11057041604160417 * (m11058041604160416() + iM11057041604160417)) % m110560416041604160416();
            return m110600424042404240424(coroutineScope, (Continuation) obj);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            if (r8 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object objM7411constructorimpl;
            Function1<Continuation<? super T>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4449041E041E041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f4451041E041E;
                    function1 = this.f4452041E041E;
                    Result.Companion companion = Result.INSTANCE;
                    C0675 c0675 = C0675.f4483041E;
                    int iM11057041604160416 = m11057041604160416();
                    int iM11058041604160416 = (iM11057041604160416 * (m11058041604160416() + iM11057041604160416)) % m110560416041604160416();
                    this.f4453041E = function1;
                    this.f4449041E041E041E041E = 1;
                    if (c0675.m1108504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f4453041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM7411constructorimpl = Result.m7411constructorimpl(obj);
                String str2 = this.f4450041E041E041E;
                Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                if (thM7414exceptionOrNullimpl != null) {
                    throw C0666.m1104004240424042404240424(thM7414exceptionOrNullimpl, str2);
                }
                int iM11057041604160417 = ((m11057041604160416() + m11058041604160416()) * m11057041604160416()) % m110560416041604160416();
                m11059041604160416();
                return objM7411constructorimpl;
                this.f4453041E = null;
                this.f4449041E041E041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: Ф0424Ф0424Ф04240424, reason: contains not printable characters */
        public final Object m110600424042404240424(CoroutineScope coroutineScope, Continuation<? super T> continuation) throws InMobileException {
            Continuation<Unit> continuationCreate = create(coroutineScope, continuation);
            int iM11057041604160416 = ((m11057041604160416() + m11058041604160416()) * m11057041604160416()) % m110560416041604160416();
            m11059041604160416();
            Object objInvokeSuspend = ((C0669) continuationCreate).invokeSuspend(Unit.INSTANCE);
            int iM11057041604160417 = ((m11057041604160416() + m11058041604160416()) * m11057041604160416()) % m110560416041604160416();
            m11059041604160416();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕϕΰΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt$apiSurfaceMethodLaunch$2", f = "ApiCallWrappers.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0670 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: О041E041E041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4454041E041E041E041E041E;

        /* JADX INFO: renamed from: О041E041EО041E041EО, reason: contains not printable characters */
        private /* synthetic */ Object f4455041E041E041E041E;

        /* JADX INFO: renamed from: О041EО041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ Function1<Continuation<? super Map<String, ?>>, Object> f4456041E041E041E041E;

        /* JADX INFO: renamed from: ОО041E041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ MMEWrapperCallback f4457041E041E041E041E;

        /* JADX INFO: renamed from: ОО041EО041E041EО, reason: contains not printable characters */
        public int f4458041E041E041E;

        /* JADX INFO: renamed from: ООО041E041E041EО, reason: contains not printable characters */
        public final /* synthetic */ String f4459041E041E041E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0670(String str, Function1<? super Continuation<? super Map<String, ?>>, ?> function1, MMEWrapperCallback mMEWrapperCallback, String str2, Continuation<? super C0670> continuation) {
            super(2, continuation);
            this.f4459041E041E041E = str;
            this.f4456041E041E041E041E = function1;
            this.f4457041E041E041E041E = mMEWrapperCallback;
            this.f4454041E041E041E041E041E = str2;
        }

        /* JADX INFO: renamed from: Ж04160416ЖЖ04160416, reason: contains not printable characters */
        public static int m110610416041604160416() {
            return 2;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖЖ04160416, reason: contains not printable characters */
        public static int m11062041604160416() {
            return 69;
        }

        /* JADX INFO: renamed from: ЖЖ0416ЖЖ04160416, reason: contains not printable characters */
        public static int m11063041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: ЖЖЖ0416Ж04160416, reason: contains not printable characters */
        public static int m11064041604160416() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0670 c0670 = new C0670(this.f4459041E041E041E, this.f4456041E041E041E041E, this.f4457041E041E041E041E, this.f4454041E041E041E041E041E, continuation);
            int iM11062041604160416 = ((m11062041604160416() + m11063041604160416()) * m11062041604160416()) % m110610416041604160416();
            m11064041604160416();
            int iM11062041604160417 = m11062041604160416();
            int iM11063041604160416 = (iM11062041604160417 * (m11063041604160416() + iM11062041604160417)) % m110610416041604160416();
            c0670.f4455041E041E041E041E = obj;
            return c0670;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM11062041604160416 = ((m11062041604160416() + m11063041604160416()) * m11062041604160416()) % m110610416041604160416();
            m11064041604160416();
            int iM11062041604160417 = m11062041604160416();
            int iM11063041604160416 = (iM11062041604160417 * (m11063041604160416() + iM11062041604160417)) % m110610416041604160416();
            return m1106504240424042404240424(coroutineScope, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (r7 == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM7411constructorimpl;
            Function1<Continuation<? super Map<String, ?>>, Object> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4458041E041E041E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.f4459041E041E041E;
                    function1 = this.f4456041E041E041E041E;
                    Result.Companion companion = Result.INSTANCE;
                    C0675 c0675 = C0675.f4483041E;
                    this.f4455041E041E041E041E = function1;
                    this.f4458041E041E041E = 1;
                    if (c0675.m1108504030403(str, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    function1 = (Function1) this.f4455041E041E041E041E;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM7411constructorimpl = Result.m7411constructorimpl((Map) obj);
                MMEWrapperCallback mMEWrapperCallback = this.f4457041E041E041E041E;
                if (Result.m7418isSuccessimpl(objM7411constructorimpl)) {
                    mMEWrapperCallback.onComplete(true, (Map) objM7411constructorimpl, null);
                }
                String str2 = this.f4454041E041E041E041E041E;
                MMEWrapperCallback mMEWrapperCallback2 = this.f4457041E041E041E041E;
                int iM11062041604160416 = m11062041604160416();
                int iM11063041604160416 = (iM11062041604160416 * (m11063041604160416() + iM11062041604160416)) % m110610416041604160416();
                Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                if (thM7414exceptionOrNullimpl != null) {
                    mMEWrapperCallback2.onComplete(false, null, C0666.m1104004240424042404240424(thM7414exceptionOrNullimpl, str2));
                    int iM11062041604160417 = m11062041604160416();
                    int iM11063041604160417 = (iM11062041604160417 * (m11063041604160416() + iM11062041604160417)) % m110610416041604160416();
                }
                return Unit.INSTANCE;
                this.f4455041E041E041E041E = null;
                this.f4458041E041E041E = 2;
                obj = function1.invoke(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: Ф042404240424Ф04240424, reason: contains not printable characters */
        public final Object m1106504240424042404240424(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            if (((m11062041604160416() + m11063041604160416()) * m11062041604160416()) % m110610416041604160416() != m11064041604160416()) {
                int iM11062041604160416 = m11062041604160416();
                int iM11063041604160416 = (iM11062041604160416 * (m11063041604160416() + iM11062041604160416)) % m110610416041604160416();
            }
            return ((C0670) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ$ϕϕϕϕΰϕΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiCallWrappersKt", f = "ApiCallWrappers.kt", i = {0}, l = {31}, m = "apiSurfaceMethod", n = {"methodCode"}, s = {"L$0"})
    public static final class C0671<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: О041E041EО041EОО, reason: contains not printable characters */
        public int f4460041E041E041E;

        /* JADX INFO: renamed from: О041EОО041EОО, reason: contains not printable characters */
        public Object f4461041E041E;

        /* JADX INFO: renamed from: ОО041EО041EОО, reason: contains not printable characters */
        public /* synthetic */ Object f4462041E041E;

        public C0671(Continuation<? super C0671> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ж04160416ЖЖЖ0416, reason: contains not printable characters */
        public static int m11066041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: Ж0416ЖЖЖЖ0416, reason: contains not printable characters */
        public static int m1106704160416() {
            return 31;
        }

        /* JADX INFO: renamed from: ЖЖ0416ЖЖЖ0416, reason: contains not printable characters */
        public static int m1106804160416() {
            return 0;
        }

        /* JADX INFO: renamed from: ЖЖЖ0416ЖЖ0416, reason: contains not printable characters */
        public static int m1106904160416() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f4462041E041E = obj;
            this.f4460041E041E041E |= Integer.MIN_VALUE;
            int iM1106704160416 = ((m1106704160416() + m11066041604160416()) * m1106704160416()) % m1106904160416();
            m1106804160416();
            return C0666.m11045042404240424(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: Ж04160416041604160416Ж, reason: contains not printable characters */
    public static int m1103504160416041604160416() {
        return 2;
    }

    /* JADX INFO: renamed from: ЖЖ0416041604160416Ж, reason: contains not printable characters */
    public static int m110360416041604160416() {
        return 1;
    }

    /* JADX INFO: renamed from: ЖЖЖ041604160416Ж, reason: contains not printable characters */
    public static int m11037041604160416() {
        return 53;
    }

    /* JADX INFO: renamed from: ЖЖЖЖЖЖ0416, reason: contains not printable characters */
    public static int m110380416() {
        return 0;
    }

    /* JADX INFO: renamed from: Ф04240424Ф042404240424, reason: contains not printable characters */
    public static final void m1103904240424042404240424(CoroutineScope coroutineScope, String methodCode, String apiStatsId, MMEWrapperCallback callback, Function1<? super Continuation<? super Map<String, ?>>, ?> block) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        int i = f4438041604160416;
        if ((i * (m110360416041604160416() + i)) % f44360416041604160416 != 0) {
            f4438041604160416 = m11037041604160416();
            f44370416041604160416 = m11037041604160416();
        }
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(block, "block");
        C0335 c0335M9423042304230423 = C0322.f29070463046304630463.m9423042304230423();
        int i2 = f4438041604160416;
        if ((i2 * (f4439041604160416 + i2)) % f44360416041604160416 != 0) {
            f4438041604160416 = m11037041604160416();
            f44370416041604160416 = 91;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, c0335M9423042304230423, null, new C0670(apiStatsId, block, callback, methodCode, null), 2, null);
    }

    /* JADX INFO: renamed from: Ф0424Ф0424042404240424, reason: contains not printable characters */
    public static final InMobileException m1104004240424042404240424(Throwable th, String str) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof InMobileException) {
            InMobileException inMobileException = (InMobileException) th;
            if (((m11037041604160416() + f4439041604160416) * m11037041604160416()) % f44360416041604160416 != f44370416041604160416) {
                f4438041604160416 = 43;
                f44370416041604160416 = m11037041604160416();
            }
            inMobileException.setMethodCode$sse_stNormalRelease(str);
            return (InMobileException) th;
        }
        C0689.C0690 c0690 = C0689.f4526043E043E;
        c0690.m11136047F047F047F("An internal exception made its way to the external API surface and will be reduced to a generic InMobileException. Original stacktrace follows.", new Object[0]);
        c0690.m11140047F047F047F(th);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        InMobileException inMobileException2 = new InMobileException(MMEConstants.INMOBILE_EXCEPTION, message, null, 4, null);
        int i = f4438041604160416;
        if (((f4439041604160416 + i) * i) % m1103504160416041604160416() != f44370416041604160416) {
            f4438041604160416 = 76;
            f44370416041604160416 = m11037041604160416();
        }
        inMobileException2.setMethodCode$sse_stNormalRelease(str);
        return inMobileException2;
    }

    /* JADX INFO: renamed from: Ф0424ФФ042404240424, reason: contains not printable characters */
    public static final <T> T m110410424042404240424(String methodCode, String apiStatsId, Function1<? super Continuation<? super T>, ?> block) {
        int i = f4438041604160416;
        if (((f4439041604160416 + i) * i) % f44360416041604160416 != f44370416041604160416) {
            f4438041604160416 = m11037041604160416();
            f44370416041604160416 = m11037041604160416();
            int i2 = f4438041604160416;
            if ((i2 * (f4439041604160416 + i2)) % f44360416041604160416 != 0) {
                f4438041604160416 = 25;
                f44370416041604160416 = m11037041604160416();
            }
        }
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) BuildersKt.runBlocking(C0322.f29070463046304630463.m9423042304230423(), new C0669(apiStatsId, block, methodCode, null));
    }

    /* JADX INFO: renamed from: ФФ04240424042404240424, reason: contains not printable characters */
    public static final Context m1104204240424042404240424(Context context) {
        if (context == null) {
            int i = f4438041604160416;
            if ((i * (f4439041604160416 + i)) % f44360416041604160416 != 0) {
                f4438041604160416 = 23;
                f44370416041604160416 = 50;
            }
            throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_APP, "Context is null during initialize");
        }
        C0569.f4014044A044A.m1053804070407(context);
        int i2 = f4438041604160416;
        if (((f4439041604160416 + i2) * i2) % f44360416041604160416 != m110380416()) {
            f4438041604160416 = 20;
            f44370416041604160416 = 91;
        }
        return context;
    }

    /* JADX INFO: renamed from: ФФ0424Ф042404240424, reason: contains not printable characters */
    public static final <T> void m110430424042404240424(CoroutineScope coroutineScope, String methodCode, String apiStatsId, InMobileCallback<T> callback, Function1<? super Continuation<? super T>, ?> block) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(methodCode, "methodCode");
        Intrinsics.checkNotNullParameter(apiStatsId, "apiStatsId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(block, "block");
        C0335 c0335M9423042304230423 = C0322.f29070463046304630463.m9423042304230423();
        C0667 c0667 = new C0667(apiStatsId, block, callback, methodCode, null);
        int i = f4438041604160416;
        int i2 = f4439041604160416;
        int i3 = f44360416041604160416;
        if (((i + i2) * i) % i3 != f44370416041604160416) {
            if ((i * (i2 + i)) % i3 != 0) {
                f4438041604160416 = 10;
                f44370416041604160416 = m11037041604160416();
            }
            f4438041604160416 = 96;
            f44370416041604160416 = m11037041604160416();
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, c0335M9423042304230423, null, c0667, 2, null);
    }

    /* JADX INFO: renamed from: ФФФ0424042404240424, reason: contains not printable characters */
    public static /* synthetic */ InMobileException m110440424042404240424(Throwable th, String str, int i, Object obj) {
        int i2 = f4438041604160416;
        int i3 = f4439041604160416;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % m1103504160416041604160416() != f44370416041604160416) {
            f4438041604160416 = m11037041604160416();
            f44370416041604160416 = m11037041604160416();
        }
        if ((i4 * i2) % f44360416041604160416 != f44370416041604160416) {
            f4438041604160416 = m11037041604160416();
            f44370416041604160416 = 86;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return m1104004240424042404240424(th, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ФФФФ042404240424, reason: contains not printable characters */
    public static final <T> Object m11045042404240424(String str, String str2, Function1<? super Continuation<? super T>, ?> function1, Continuation<? super T> continuation) {
        C0671 c0671;
        Object objM7411constructorimpl;
        if (continuation instanceof C0671) {
            c0671 = (C0671) continuation;
            int i = c0671.f4460041E041E041E;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0671.f4460041E041E041E = i - Integer.MIN_VALUE;
            } else {
                c0671 = new C0671(continuation);
            }
        } else {
            c0671 = new C0671(continuation);
        }
        Object objWithContext = c0671.f4462041E041E;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = f4438041604160416;
        if ((i2 * (f4439041604160416 + i2)) % f44360416041604160416 != 0) {
            f4438041604160416 = m11037041604160416();
            f4439041604160416 = m11037041604160416();
        }
        int i3 = c0671.f4460041E041E041E;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Result.Companion companion = Result.INSTANCE;
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                C0668 c0668 = new C0668(str2, function1, null);
                c0671.f4461041E041E = str;
                c0671.f4460041E041E041E = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, c0668, c0671);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = c0671.f4461041E041E;
                int i4 = f4438041604160416;
                if ((i4 * (f4439041604160416 + i4)) % f44360416041604160416 != 0) {
                    f4438041604160416 = m11037041604160416();
                    f4439041604160416 = 66;
                }
                str = (String) obj;
                ResultKt.throwOnFailure(objWithContext);
            }
            objM7411constructorimpl = Result.m7411constructorimpl(objWithContext);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl == null) {
            return objM7411constructorimpl;
        }
        throw m1104004240424042404240424(thM7414exceptionOrNullimpl, str);
    }
}
