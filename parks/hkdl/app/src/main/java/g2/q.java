package g2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.r;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ie.l;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import k1.l3;
import k1.o1;
import k1.q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import ud.a0;
import ud.b0;
import ud.j;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008d\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022H\b\u0002\u0010\u0011\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aF\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a \u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0082@¢\u0006\u0004\b\u001f\u0010 \u001a*\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*\u001a2\u0010+\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b+\u0010,\u001a1\u0010/\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100\u001a!\u00104\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00108\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b8\u00107¨\u0006;²\u0006\f\u0010:\u001a\u0002098\nX\u008a\u0084\u0002"}, d2 = {"Lyd/m;", "spec", "", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "cacheKey", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "failCount", "", "previousException", "Lkotlin/coroutines/Continuation;", "", "", "onRetry", "Lyd/k;", "r", "(Lyd/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Lyd/k;", "Landroid/content/Context;", "context", "Lud/j;", "m", "(Landroid/content/Context;Lyd/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWarmingCache", "Lcom/airbnb/lottie/r;", "n", "(Landroid/content/Context;Lyd/m;Ljava/lang/String;Z)Lcom/airbnb/lottie/r;", "T", "h", "(Lcom/airbnb/lottie/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", "l", "(Landroid/content/Context;Lud/j;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lud/a0;", "asset", "p", "(Landroid/content/Context;Lud/a0;Ljava/lang/String;)V", "o", "(Lud/a0;)V", "k", "(Landroid/content/Context;Lud/j;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbe/c;", "font", "q", "(Landroid/content/Context;Lbe/c;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "typeface", "style", "t", "(Landroid/graphics/Typeface;Ljava/lang/String;)Landroid/graphics/Typeface;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "i", "Lyd/l;", "result", "lottie-compose_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nrememberLottieComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 rememberLottieComposition.kt\ncom/airbnb/lottie/compose/RememberLottieCompositionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,332:1\n74#2:333\n1116#3,6:334\n1116#3,6:340\n314#4,11:346\n81#5:357\n*S KotlinDebug\n*F\n+ 1 rememberLottieComposition.kt\ncom/airbnb/lottie/compose/RememberLottieCompositionKt\n*L\n85#1:333\n86#1:334,6\n89#1:340,6\n205#1:346,11\n86#1:357\n*E\n"})
public final class q {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "c", "kotlin.jvm.PlatformType", "onResult", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class a<T> implements b0 {
        final /* synthetic */ n<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super T> nVar) {
            this.a = nVar;
        }

        @Override // ud.b0
        public final void onResult(T t) {
            if (this.a.isCompleted()) {
                return;
            }
            this.a.resumeWith(Result.constructor-impl(t));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "kotlin.jvm.PlatformType", "e", "", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0})
    static final class b<T> implements b0 {
        final /* synthetic */ n<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(n<? super T> nVar) {
            this.a = nVar;
        }

        @Override // ud.b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable th) {
            if (this.a.isCompleted()) {
                return;
            }
            n<T> nVar = this.a;
            Result.Companion companion = Result.Companion;
            Intrinsics.checkNotNull(th);
            nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(th)));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ j k;
        final /* synthetic */ Context l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(j jVar, Context context, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = jVar;
            this.l = context;
            this.m = str;
            this.n = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (be.c cVar : this.k.g().values()) {
                Context context = this.l;
                Intrinsics.checkNotNull(cVar);
                q.q(context, cVar, this.m, this.n);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ j k;
        final /* synthetic */ Context l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j jVar, Context context, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = jVar;
            this.l = context;
            this.m = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (a0 a0Var : this.k.j().values()) {
                Intrinsics.checkNotNull(a0Var);
                q.o(a0Var);
                q.p(this.l, a0Var, this.m);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt", f = "rememberLottieComposition.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {128, 129, 130}, m = "lottieComposition", n = {"context", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "context", "fontAssetsFolder", "fontFileExtension", "composition", "composition"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class e extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        /* synthetic */ Object n;
        int o;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.o |= Integer.MIN_VALUE;
            return q.m(null, null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function3<Integer, Throwable, Continuation<? super Boolean>, Object> {
        int j;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        public final Object invoke(int i, Throwable th, Continuation<? super Boolean> continuation) {
            return new f(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Number) obj).intValue(), (Throwable) obj2, (Continuation<? super Boolean>) obj3);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", i = {0, 0, 1, 1}, l = {93, 95}, m = "invokeSuspend", n = {"exception", "failedCount", "exception", "failedCount"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        int l;
        final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> m;
        final /* synthetic */ Context n;
        final /* synthetic */ m o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;
        final /* synthetic */ String s;
        final /* synthetic */ o1<l> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, m mVar, String str, String str2, String str3, String str4, o1<l> o1Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.m = function3;
            this.n = context;
            this.o = mVar;
            this.p = str;
            this.q = str2;
            this.r = str3;
            this.s = str4;
            this.t = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(5:24|47|26|27|28) */
        /* JADX WARN: Code duplicated, block: B:18:0x0045 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0065 A[PHI: r0 r4 r13
  0x0065: PHI (r0v4 int) = (r0v7 int), (r0v8 int) binds: [B:23:0x0063, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0065: PHI (r4v5 java.lang.Throwable) = (r4v7 java.lang.Throwable), (r4v8 java.lang.Throwable) binds: [B:23:0x0063, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0065: PHI (r13v9 'this' yd.q$g) = (r13v10 'this' yd.q$g), (r13v11 'this' yd.q$g) binds: [B:23:0x0063, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[ADDED_TO_REGION] */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            if (r14 == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() != false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
        
            if (r14 == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
        
            r11 = r13;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:45:0x0091). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a8 -> B:33:0x009f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            Throwable th;
            g gVar;
            Throwable th2;
            g gVar2;
            int i2;
            Throwable th3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.l;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i = 0;
                    th = null;
                    if (!q.s(this.t).A()) {
                        if (i != 0) {
                            Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function3 = this.m;
                            Integer numBoxInt = Boxing.boxInt(i);
                            Intrinsics.checkNotNull(th);
                            this.j = th;
                            this.k = i;
                            this.l = 1;
                            obj = function3.invoke(numBoxInt, th, this);
                        } else {
                            Throwable th4 = th;
                            i2 = i;
                            th3 = th4;
                            Context context = this.n;
                            m mVar = this.o;
                            String strJ = q.j(this.p);
                            String strJ2 = q.j(this.q);
                            String strI = q.i(this.r);
                            String str = this.s;
                            this.j = th3;
                            this.k = i2;
                            this.l = 2;
                            gVar2 = this;
                            obj = q.m(context, mVar, strJ, strJ2, strI, str, gVar2);
                        }
                        return coroutine_suspended;
                    }
                    gVar = this;
                    if (!q.s(gVar.t).u() && th != null) {
                        q.s(gVar.t).i(th);
                    }
                    return Unit.INSTANCE;
                }
                if (i3 == 1) {
                    i = this.k;
                    th = (Throwable) this.j;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = this.k;
                    th3 = (Throwable) this.j;
                    try {
                        ResultKt.throwOnFailure(obj);
                        gVar2 = this;
                    } catch (Throwable th5) {
                        th2 = th5;
                        gVar2 = this;
                        int i4 = i2;
                        th = th2;
                        i = i4 + 1;
                        this = gVar2;
                        if (!q.s(this.t).A()) {
                            if (i != 0) {
                                Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function4 = this.m;
                                Integer numBoxInt2 = Boxing.boxInt(i);
                                Intrinsics.checkNotNull(th);
                                this.j = th;
                                this.k = i;
                                this.l = 1;
                                obj = function4.invoke(numBoxInt2, th, this);
                            } else {
                                Throwable th6 = th;
                                i2 = i;
                                th3 = th6;
                                Context context2 = this.n;
                                m mVar2 = this.o;
                                String strJ3 = q.j(this.p);
                                String strJ4 = q.j(this.q);
                                String strI2 = q.i(this.r);
                                String str2 = this.s;
                                this.j = th3;
                                this.k = i2;
                                this.l = 2;
                                gVar2 = this;
                                obj = q.m(context2, mVar2, strJ3, strJ4, strI2, str2, gVar2);
                            }
                            return coroutine_suspended;
                        }
                        gVar = this;
                        if (!q.s(gVar.t).u()) {
                            q.s(gVar.t).i(th);
                        }
                        return Unit.INSTANCE;
                    }
                }
            } catch (Throwable th7) {
                Throwable th8 = th7;
                th2 = th8;
                int i5 = i2;
                th = th2;
                i = i5 + 1;
                this = gVar2;
                if (!q.s(this.t).A()) {
                    if (i != 0) {
                        Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function5 = this.m;
                        Integer numBoxInt3 = Boxing.boxInt(i);
                        Intrinsics.checkNotNull(th);
                        this.j = th;
                        this.k = i;
                        this.l = 1;
                        obj = function5.invoke(numBoxInt3, th, this);
                    } else {
                        Throwable th9 = th;
                        i2 = i;
                        th3 = th9;
                        Context context3 = this.n;
                        m mVar3 = this.o;
                        String strJ5 = q.j(this.p);
                        String strJ6 = q.j(this.q);
                        String strI3 = q.i(this.r);
                        String str3 = this.s;
                        this.j = th3;
                        this.k = i2;
                        this.l = 2;
                        gVar2 = this;
                        obj = q.m(context3, mVar3, strJ5, strJ6, strI3, str3, gVar2);
                    }
                    return coroutine_suspended;
                }
                gVar = this;
                if (!q.s(gVar.t).u()) {
                    q.s(gVar.t).i(th);
                }
                return Unit.INSTANCE;
            }
            q.s(gVar2.t).f((j) obj);
            int i6 = i2;
            th = th3;
            i = i6;
            this = gVar2;
            if (!q.s(this.t).A()) {
                if (i != 0) {
                    Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function6 = this.m;
                    Integer numBoxInt4 = Boxing.boxInt(i);
                    Intrinsics.checkNotNull(th);
                    this.j = th;
                    this.k = i;
                    this.l = 1;
                    obj = function6.invoke(numBoxInt4, th, this);
                } else {
                    Throwable th10 = th;
                    i2 = i;
                    th3 = th10;
                    Context context4 = this.n;
                    m mVar4 = this.o;
                    String strJ7 = q.j(this.p);
                    String strJ8 = q.j(this.q);
                    String strI4 = q.i(this.r);
                    String str4 = this.s;
                    this.j = th3;
                    this.k = i2;
                    this.l = 2;
                    gVar2 = this;
                    obj = q.m(context4, mVar4, strJ7, strJ8, strI4, str4, gVar2);
                }
                return coroutine_suspended;
            }
            gVar = this;
            if (!q.s(gVar.t).u()) {
                q.s(gVar.t).i(th);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final <T> Object h(r<T> rVar, Continuation<? super T> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        rVar.d(new a(pVar)).c(new b(pVar));
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(String str) {
        if (StringsKt.isBlank(str) || StringsKt.startsWith$default(str, ".", false, 2, (Object) null)) {
            return str;
        }
        return "." + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (StringsKt.endsWith$default(str, '/', false, 2, (Object) null)) {
            return str;
        }
        return str + "/";
    }

    private static final Object k(Context context, j jVar, String str, String str2, Continuation<? super Unit> continuation) {
        Object objG;
        return (!jVar.g().isEmpty() && (objG = i.g(g1.b(), new c(jVar, context, str, str2, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objG : Unit.INSTANCE;
    }

    private static final Object l(Context context, j jVar, String str, Continuation<? super Unit> continuation) {
        Object objG;
        return (jVar.s() && (objG = i.g(g1.b(), new d(jVar, context, str, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(Context context, m mVar, String str, String str2, String str3, String str4, Continuation<? super j> continuation) throws NoWhenBranchMatchedException, FileNotFoundException {
        e eVar;
        String str5;
        Context context2;
        j jVar;
        String str6;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.o = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objH = eVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.o;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            r<j> rVarN = n(context, mVar, str4, false);
            if (rVarN == null) {
                throw new IllegalArgumentException(("Unable to create parsing task for " + mVar + ".").toString());
            }
            eVar.j = context;
            eVar.k = str;
            eVar.l = str2;
            eVar.m = str3;
            eVar.o = 1;
            objH = h(rVarN, eVar);
            if (objH != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str3 = (String) eVar.m;
            str2 = (String) eVar.l;
            str = (String) eVar.k;
            context = (Context) eVar.j;
            ResultKt.throwOnFailure(objH);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j jVar2 = (j) eVar.j;
                ResultKt.throwOnFailure(objH);
                return jVar2;
            }
            jVar = (j) eVar.m;
            str6 = (String) eVar.l;
            str5 = (String) eVar.k;
            context2 = (Context) eVar.j;
            ResultKt.throwOnFailure(objH);
        }
        eVar.j = jVar;
        eVar.k = null;
        eVar.l = null;
        eVar.m = null;
        eVar.o = 3;
        if (k(context2, jVar, str5, str6, eVar) != coroutine_suspended) {
            return coroutine_suspended;
        }
        return jVar;
        j jVar3 = (j) objH;
        eVar.j = context;
        eVar.k = str2;
        eVar.l = str3;
        eVar.m = jVar3;
        eVar.o = 2;
        if (l(context, jVar3, str, eVar) != coroutine_suspended) {
            str5 = str2;
            context2 = context;
            jVar = jVar3;
            str6 = str3;
            eVar.j = jVar;
            eVar.k = null;
            eVar.l = null;
            eVar.m = null;
            eVar.o = 3;
            if (k(context2, jVar, str5, str6, eVar) != coroutine_suspended) {
                return jVar;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final r<j> n(Context context, m mVar, String str, boolean z) throws NoWhenBranchMatchedException, FileNotFoundException {
        if (mVar instanceof m.e) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? v.F(context, ((m.e) mVar).getResId()) : v.G(context, ((m.e) mVar).getResId(), str);
        }
        if (mVar instanceof m.f) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? v.J(context, ((m.f) mVar).getUrl()) : v.K(context, ((m.f) mVar).getUrl(), str);
        }
        if (mVar instanceof m.c) {
            if (z) {
                return null;
            }
            m.c cVar = (m.c) mVar;
            FileInputStream fileInputStream = new FileInputStream(cVar.a());
            if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
                str = cVar.a();
            }
            if (StringsKt.endsWith$default(cVar.a(), "zip", false, 2, (Object) null)) {
                return v.M(new ZipInputStream(fileInputStream), str);
            }
            return StringsKt.endsWith$default(cVar.a(), "tgs", false, 2, (Object) null) ? v.v(new GZIPInputStream(fileInputStream), str) : v.v(fileInputStream, str);
        }
        if (mVar instanceof m.a) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? v.p(context, ((m.a) mVar).a()) : v.q(context, ((m.a) mVar).a(), str);
        }
        if (mVar instanceof m.d) {
            if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((m.d) mVar).a().hashCode());
            }
            return v.D(((m.d) mVar).a(), str);
        }
        if (!(mVar instanceof m.b)) {
            throw new NoWhenBranchMatchedException();
        }
        m.b bVar = (m.b) mVar;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(bVar.a());
        if (Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__")) {
            str = bVar.a().toString();
        }
        return v.t(context, inputStreamOpenInputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(a0 a0Var) {
        if (a0Var.b() != null) {
            return;
        }
        String strC = a0Var.c();
        Intrinsics.checkNotNull(strC);
        if (!StringsKt.startsWith$default(strC, "data:", false, 2, (Object) null) || StringsKt.indexOf$default(strC, "base64,", 0, false, 6, (Object) null) <= 0) {
            return;
        }
        try {
            String strSubstring = strC.substring(StringsKt.indexOf$default(strC, ',', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            a0Var.g(BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e2) {
            ie.e.d("data URL did not have correct base64 format.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Context context, a0 a0Var, String str) {
        if (a0Var.b() != null || str == null) {
            return;
        }
        String strC = a0Var.c();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str + strC);
            Intrinsics.checkNotNull(inputStreamOpen);
            Bitmap bitmapDecodeStream = null;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen, (Rect) null, options);
            } catch (IllegalArgumentException e2) {
                ie.e.d("Unable to decode image.", e2);
            }
            if (bitmapDecodeStream != null) {
                a0Var.g(l.m(bitmapDecodeStream, a0Var.f(), a0Var.d()));
            }
        } catch (IOException e3) {
            ie.e.d("Unable to open asset.", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Context context, be.c cVar, String str, String str2) {
        String str3 = str + cVar.a() + str2;
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                Intrinsics.checkNotNull(typefaceCreateFromAsset);
                String strC = cVar.c();
                Intrinsics.checkNotNullExpressionValue(strC, "getStyle(...)");
                cVar.e(t(typefaceCreateFromAsset, strC));
            } catch (Exception e2) {
                ie.e.b("Failed to create " + cVar.a() + " typeface with style=" + cVar.c() + "!", e2);
            }
        } catch (Exception e3) {
            ie.e.b("Failed to find typeface in assets with path " + str3 + ".", e3);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmOverloads
    public static final k r(m mVar, String str, String str2, String str3, String str4, Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Composer composer, int i, int i2) throws NoWhenBranchMatchedException, FileNotFoundException {
        Intrinsics.checkNotNullParameter(mVar, "spec");
        composer.N(-1248473602);
        String str5 = (i2 & 2) != 0 ? null : str;
        String str6 = (i2 & 4) != 0 ? "fonts/" : str2;
        String str7 = (i2 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i2 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> fVar = (i2 & 32) != 0 ? new f(null) : function3;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1248473602, i, -1, "com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:83)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        composer.N(1388713953);
        int i3 = i & 14;
        int i4 = i3 ^ 6;
        boolean z = (i4 > 4 && composer.changed(mVar)) || (i & 6) == 4;
        Object objO = composer.O();
        if (z || objO == Composer.a.a()) {
            objO = d0.i(new l(), (l3) null, 2, (Object) null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        composer.Z();
        composer.N(1388714244);
        boolean z2 = ((i4 > 4 && composer.changed(mVar)) || (i & 6) == 4) | ((((57344 & i) ^ 24576) > 16384 && composer.changed(str8)) || (i & 24576) == 16384);
        Object objO2 = composer.O();
        if (z2 || objO2 == Composer.a.a()) {
            objO2 = n(context, mVar, str8, true);
            composer.I(objO2);
        }
        composer.Z();
        q0.f(mVar, str8, new g(fVar, context, mVar, str5, str6, str7, str8, o1Var, null), composer, i3 | 512 | ((i >> 9) & 112));
        l lVarS = s(o1Var);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.Z();
        return lVarS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l s(o1<l> o1Var) {
        return (l) o1Var.getValue();
    }

    private static final Typeface t(Typeface typeface, String str) {
        int i = 0;
        boolean zContains$default = StringsKt.contains$default(str, "Italic", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(str, "Bold", false, 2, (Object) null);
        if (zContains$default && zContains$default2) {
            i = 3;
        } else if (zContains$default) {
            i = 2;
        } else if (zContains$default2) {
            i = 1;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
