package a1;

import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import g3.x2;
import g3.y2;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m3;
import n3.LocaleList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00152'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016¢\u0006\u0002\b\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u001eJ<\u0010#\u001a\u00020\u0012*\u00020 2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120!¢\u0006\u0002\b\u0019H\u0000¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R/\u0010=\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"La1/t;", "La1/s;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroid/content/Context;", "context", "La1/z;", "selectedTextType", "Ln3/e;", "localeList", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;La1/z;Ln3/e;)V", "", "text", "Lg3/x2;", "selection", "Landroid/view/textclassifier/TextClassifier;", "textClassifier", "", "l", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "o", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lq0/a;", "Lkotlin/Function1;", "child", "k", "(Lq0/a;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V", "Landroid/view/textclassifier/TextClassification;", "q", "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;", "Lkotlin/coroutines/CoroutineContext;", "Landroid/content/Context;", "c", "La1/z;", "d", "Ln3/e;", "Lrn0/a;", "e", "Lrn0/a;", "mutex", "f", "Landroid/view/textclassifier/TextClassifier;", "textClassificationSession", "La1/i1;", "<set-?>", "g", "Lk1/o1;", "n", "()La1/i1;", "p", "(La1/i1;)V", "textClassificationResult", "h", "Ljava/lang/Object;", "AssistantItemKey", "Landroid/os/LocaleList;", "m", "()Landroid/os/LocaleList;", "androidLocalList", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,346:1\n85#2:347\n117#2,2:348\n1#3:350\n116#4,10:351\n116#4,10:361\n71#5,5:371\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n*L\n120#1:347\n120#1:348,2\n176#1:351,10\n188#1:361,10\n214#1:371,5\n*E\n"})
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z selectedTextType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LocaleList localeList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextClassifier textClassificationSession;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final rn0.a mutex = rn0.g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 textClassificationResult = androidx.compose.runtime.k0.d(null, null, 2, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Object AssistantItemKey = new Object();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {351, 361}, m = "classifyText-M8tDOmk", n = {"text", "textClassifier", "$this$withLock_u24default$iv", "selection", "text", "textClassification", "$this$withLock_u24default$iv", "selection"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f273j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f274k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f275l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f276m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f277n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f279p;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f277n = obj;
            this.f279p |= Integer.MIN_VALUE;
            return t.this.l(null, 0L, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenu$2", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<TextClassifier, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f280j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f281k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ CharSequence f283m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f284n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence, long j6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f283m = charSequence;
            this.f284n = j6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TextClassifier textClassifier, Continuation<? super Unit> continuation) {
            return create(textClassifier, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = t.this.new b(this.f283m, this.f284n, continuation);
            bVar.f281k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f280j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = (TextClassifier) this.f281k;
                t tVar = t.this;
                CharSequence charSequence = this.f283m;
                long j6 = this.f284n;
                this.f280j = 1;
                if (tVar.l(charSequence, j6, textClassifier, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 1}, l = {351, 256, 265}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,346:1\n116#2,10:347\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n*L\n252#1:347,10\n*E\n"})
    static final class c<T> extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f285j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f286k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f287l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f289n;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f290j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ TextClassifier f291k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f292l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(TextClassifier textClassifier, Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f291k = textClassifier;
                this.f292l = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f291k, this.f292l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f290j;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = this.f291k;
                if (textClassifier == null) {
                    return null;
                }
                Function2<TextClassifier, Continuation<? super T>, Object> function2 = this.f292l;
                this.f290j = 1;
                Object objInvoke = function2.invoke(textClassifier, this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super T> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/view/textclassifier/TextClassifier;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super TextClassifier>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f293j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ t f294k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(t tVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f294k = tVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f294k, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f293j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifierA = j1.f114a.a(this.f294k.context, this.f294k.selectedTextType);
                this.f294k.textClassificationSession = textClassifierA;
                return textClassifierA;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super TextClassifier> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f289n = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new c(this.f289n, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0092 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            rn0.a aVar;
            t tVar;
            rn0.a aVar2;
            TextClassifier textClassifier;
            Object objE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f287l;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = t.this.mutex;
                    tVar = t.this;
                    this.f285j = aVar;
                    this.f286k = tVar;
                    this.f287l = 1;
                    if (aVar.i((Object) null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    aVar2 = (rn0.a) this.f285j;
                    try {
                        ResultKt.throwOnFailure(obj);
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.k((Object) null);
                        a aVar3 = new a(textClassifier, this.f289n, null);
                        this.f285j = null;
                        this.f286k = null;
                        this.f287l = 3;
                        objE = m3.e(200L, aVar3, this);
                        if (objE == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objE;
                    } catch (Throwable th) {
                        th = th;
                        aVar2.k((Object) null);
                        throw th;
                    }
                }
                tVar = (t) this.f286k;
                rn0.a aVar4 = (rn0.a) this.f285j;
                ResultKt.throwOnFailure(obj);
                aVar = aVar4;
                textClassifier = tVar.textClassificationSession;
                if (textClassifier == null || textClassifier.isDestroyed()) {
                    b bVar = new b(tVar, null);
                    this.f285j = aVar;
                    this.f286k = null;
                    this.f287l = 2;
                    Object objE2 = m3.e(300L, bVar, this);
                    if (objE2 != coroutine_suspended) {
                        aVar2 = aVar;
                        obj = objE2;
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.k((Object) null);
                        a aVar5 = new a(textClassifier, this.f289n, null);
                        this.f285j = null;
                        this.f286k = null;
                        this.f287l = 3;
                        objE = m3.e(200L, aVar5, this);
                        if (objE == coroutine_suspended) {
                            return objE;
                        }
                    }
                } else {
                    aVar.k((Object) null);
                    a aVar6 = new a(textClassifier, this.f289n, null);
                    this.f285j = null;
                    this.f286k = null;
                    this.f287l = 3;
                    objE = m3.e(200L, aVar6, this);
                    if (objE == coroutine_suspended) {
                        return objE;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar;
                aVar2.k((Object) null);
                throw th;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Lg3/x2;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)Lg3/x2;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 1}, l = {351, 158}, m = "invokeSuspend", n = {"suggestedSelection", "$this$withLock_u24default$iv", "newSelection", "newSelection"}, s = {"L$0", "L$1", "J$0", "J$0"})
    @SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,346:1\n116#2,10:347\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n*L\n149#1:347,10\n*E\n"})
    static final class d extends SuspendLambda implements Function2<TextClassifier, Continuation<? super x2>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f295j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f296k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f297l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f298m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f299n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private /* synthetic */ Object f300o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ CharSequence f301p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f302q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ t f303r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence, long j6, t tVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f301p = charSequence;
            this.f302q = j6;
            this.f303r = tVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TextClassifier textClassifier, Continuation<? super x2> continuation) {
            return create(textClassifier, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f301p, this.f302q, this.f303r, continuation);
            dVar.f300o = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            long jB;
            long j6;
            rn0.a aVar;
            CharSequence charSequence;
            TextSelection textSelection;
            t tVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f299n;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = (TextClassifier) this.f300o;
                TextSelection.Request.Builder defaultLocales = new TextSelection.Request.Builder(this.f301p, x2.l(this.f302q), x2.k(this.f302q)).setDefaultLocales(this.f303r.m());
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31) {
                    defaultLocales.setIncludeTextClassification(true);
                }
                TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
                jB = y2.b(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                if (i7 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                    t tVar2 = this.f303r;
                    CharSequence charSequence2 = this.f301p;
                    this.f298m = jB;
                    this.f299n = 2;
                    if (tVar2.l(charSequence2, jB, textClassifier, this) != coroutine_suspended) {
                        j6 = jB;
                        jB = j6;
                    }
                } else {
                    aVar = this.f303r.mutex;
                    t tVar3 = this.f303r;
                    charSequence = this.f301p;
                    this.f300o = textSelectionSuggestSelection;
                    this.f295j = aVar;
                    this.f296k = tVar3;
                    this.f297l = charSequence;
                    this.f298m = jB;
                    this.f299n = 1;
                    if (aVar.i((Object) null, this) != coroutine_suspended) {
                        textSelection = textSelectionSuggestSelection;
                        tVar = tVar3;
                        CharSequence charSequence3 = charSequence;
                        rn0.a aVar2 = aVar;
                        TextClassification textClassification = textSelection.getTextClassification();
                        Intrinsics.checkNotNull(textClassification);
                        tVar.p(new TextClassificationResult(charSequence3, jB, textClassification, null));
                        Unit unit = Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                long j7 = this.f298m;
                charSequence = (CharSequence) this.f297l;
                tVar = (t) this.f296k;
                aVar = (rn0.a) this.f295j;
                textSelection = (TextSelection) this.f300o;
                ResultKt.throwOnFailure(obj);
                jB = j7;
                CharSequence charSequence4 = charSequence;
                rn0.a aVar3 = aVar;
                try {
                    TextClassification textClassification2 = textSelection.getTextClassification();
                    Intrinsics.checkNotNull(textClassification2);
                    tVar.p(new TextClassificationResult(charSequence4, jB, textClassification2, null));
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    aVar3.k((Object) null);
                }
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = this.f298m;
                ResultKt.throwOnFailure(obj);
                jB = j6;
            }
            return x2.b(jB);
        }
    }

    public t(CoroutineContext coroutineContext, Context context, z zVar, LocaleList localeList) {
        this.coroutineContext = coroutineContext;
        this.context = context;
        this.selectedTextType = zVar;
        this.localeList = localeList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(CharSequence charSequence, long j6, TextClassifier textClassifier, Continuation<? super Unit> continuation) {
        a aVar;
        rn0.a aVar2;
        TextClassifier textClassifier2;
        long j7;
        CharSequence charSequence2;
        TextClassification textClassificationClassifyText;
        rn0.a aVar3;
        long j8;
        CharSequence charSequence3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f279p;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f279p = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f277n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f279p;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar2 = this.mutex;
                aVar.f273j = charSequence;
                aVar.f274k = textClassifier;
                aVar.f275l = aVar2;
                aVar.f276m = j6;
                aVar.f279p = 1;
                if (aVar2.i((Object) null, aVar) != coroutine_suspended) {
                    textClassifier2 = textClassifier;
                    j7 = j6;
                    charSequence2 = charSequence;
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                j7 = aVar.f276m;
                aVar2 = (rn0.a) aVar.f275l;
                textClassifier2 = (TextClassifier) aVar.f274k;
                charSequence2 = (CharSequence) aVar.f273j;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j9 = aVar.f276m;
                aVar3 = (rn0.a) aVar.f275l;
                textClassificationClassifyText = (TextClassification) aVar.f274k;
                CharSequence charSequence4 = (CharSequence) aVar.f273j;
                ResultKt.throwOnFailure(obj);
                charSequence3 = charSequence4;
                j8 = j9;
            }
            try {
                p(new TextClassificationResult(charSequence3, j8, textClassificationClassifyText, null));
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                aVar3.k((Object) null);
            }
            TextClassificationResult textClassificationResultN = n();
            if (textClassificationResultN != null && w.g(textClassificationResultN, charSequence2, j7)) {
                Unit unit2 = Unit.INSTANCE;
                aVar2.k((Object) null);
                return unit2;
            }
            Unit unit3 = Unit.INSTANCE;
            aVar2.k((Object) null);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, x2.l(j7), x2.k(j7)).setDefaultLocales(m()).build());
            rn0.a aVar4 = this.mutex;
            aVar.f273j = charSequence2;
            aVar.f274k = textClassificationClassifyText;
            aVar.f275l = aVar4;
            aVar.f276m = j7;
            aVar.f279p = 2;
            if (aVar4.i((Object) null, aVar) != coroutine_suspended) {
                aVar3 = aVar4;
                j8 = j7;
                charSequence3 = charSequence2;
                p(new TextClassificationResult(charSequence3, j8, textClassificationClassifyText, null));
                Unit unit4 = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            aVar2.k((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final android.os.LocaleList m() {
        android.os.LocaleList localeListC;
        LocaleList localeList = this.localeList;
        return (localeList == null || (localeListC = j1.f114a.c(localeList)) == null) ? new android.os.LocaleList(n3.d.INSTANCE.a().getPlatformLocale()) : localeListC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TextClassificationResult n() {
        return (TextClassificationResult) this.textClassificationResult.getValue();
    }

    private final <T> Object o(Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return kotlinx.coroutines.i.g(this.coroutineContext, new c(function2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(TextClassificationResult textClassificationResult) {
        this.textClassificationResult.setValue(textClassificationResult);
    }

    @Override // a1.s
    public Object a(CharSequence charSequence, long j6, Continuation<? super Unit> continuation) {
        return (charSequence.length() == 0 || x2.h(j6)) ? Unit.INSTANCE : o(new b(charSequence, j6, null), continuation);
    }

    @Override // a1.s
    public Object b(CharSequence charSequence, long j6, Continuation<? super x2> continuation) {
        if (charSequence.length() == 0 || x2.h(j6)) {
            return null;
        }
        return o(new d(charSequence, j6, this, null), continuation);
    }

    public final void k(q0.a aVar, CharSequence charSequence, long j6, Function1<? super q0.a, Unit> function1) {
        TextClassification textClassificationQ = q(charSequence, j6);
        if (textClassificationQ == null) {
            function1.invoke(aVar);
            return;
        }
        if (!textClassificationQ.getActions().isEmpty()) {
            q0.c.c(aVar, this.AssistantItemKey, textClassificationQ, 0);
        } else if (j1.f114a.b(textClassificationQ)) {
            q0.c.c(aVar, this.AssistantItemKey, textClassificationQ, -1);
        }
        function1.invoke(aVar);
        List<RemoteAction> actions = textClassificationQ.getActions();
        int size = actions.size();
        for (int i6 = 0; i6 < size; i6++) {
            actions.get(i6);
            if (i6 > 0) {
                q0.c.c(aVar, this.AssistantItemKey, textClassificationQ, i6);
            }
        }
    }

    public final TextClassification q(CharSequence text, long selection) {
        if (!rn0.a.a.b(this.mutex, (Object) null, 1, (Object) null)) {
            return null;
        }
        TextClassificationResult textClassificationResultN = n();
        TextClassification textClassification = (textClassificationResultN == null || !w.g(textClassificationResultN, text, selection)) ? null : textClassificationResultN.getTextClassification();
        rn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        return textClassification;
    }
}
