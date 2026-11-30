package b1;

import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import j3.e3;
import j3.f3;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;
import q3.LocaleList;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00152'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016¢\u0006\u0002\b\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u001eJ<\u0010#\u001a\u00020\u0012*\u00020 2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120!¢\u0006\u0002\b\u0019H\u0000¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R/\u0010=\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lb1/t;", "Lb1/s;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroid/content/Context;", "context", "Lb1/z;", "selectedTextType", "Lq3/e;", "localeList", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;Lb1/z;Lq3/e;)V", "", "text", "Lj3/e3;", "selection", "Landroid/view/textclassifier/TextClassifier;", "textClassifier", "", "l", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "o", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lr0/a;", "Lkotlin/Function1;", "child", "k", "(Lr0/a;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V", "Landroid/view/textclassifier/TextClassification;", "q", "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;", "Lkotlin/coroutines/CoroutineContext;", "Landroid/content/Context;", "c", "Lb1/z;", "d", "Lq3/e;", "Lwo0/a;", "e", "Lwo0/a;", "mutex", "f", "Landroid/view/textclassifier/TextClassifier;", "textClassificationSession", "Lb1/i1;", "<set-?>", "g", "Ln1/b2;", "n", "()Lb1/i1;", "p", "(Lb1/i1;)V", "textClassificationResult", "h", "Ljava/lang/Object;", "AssistantItemKey", "Landroid/os/LocaleList;", "m", "()Landroid/os/LocaleList;", "androidLocalList", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,346:1\n85#2:347\n117#2,2:348\n1#3:350\n116#4,10:351\n116#4,10:361\n71#5,5:371\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n*L\n120#1:347\n120#1:348,2\n176#1:351,10\n188#1:361,10\n214#1:371,5\n*E\n"})
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z selectedTextType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final LocaleList localeList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextClassifier textClassificationSession;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final wo0.a mutex = wo0.g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 textClassificationResult = q4.d(null, null, 2, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object AssistantItemKey = new Object();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {351, 361}, m = "classifyText-M8tDOmk", n = {"text", "textClassifier", "$this$withLock_u24default$iv", "selection", "text", "textClassification", "$this$withLock_u24default$iv", "selection"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f8086o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f8087p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f8088q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        long f8089r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f8090s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8092u;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8090s = obj;
            this.f8092u |= androidx.customview.widget.a.INVALID_ID;
            return t.this.l(null, 0L, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenu$2", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<TextClassifier, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8093o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f8094p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ CharSequence f8096r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f8097s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence, long j6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8096r = charSequence;
            this.f8097s = j6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TextClassifier textClassifier, Continuation<? super Unit> continuation) {
            return create(textClassifier, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = t.this.new b(this.f8096r, this.f8097s, continuation);
            bVar.f8094p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8093o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = (TextClassifier) this.f8094p;
                t tVar = t.this;
                CharSequence charSequence = this.f8096r;
                long j6 = this.f8097s;
                this.f8093o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f8098o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f8099p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f8100q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f8102s;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8103o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ TextClassifier f8104p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f8105q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(TextClassifier textClassifier, Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8104p = textClassifier;
                this.f8105q = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f8104p, this.f8105q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f8103o;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = this.f8104p;
                if (textClassifier == null) {
                    return null;
                }
                Function2<TextClassifier, Continuation<? super T>, Object> function2 = this.f8105q;
                this.f8103o = 1;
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

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8106o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ t f8107p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(t tVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f8107p = tVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f8107p, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8106o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifierA = j1.f7927a.a(this.f8107p.context, this.f8107p.selectedTextType);
                this.f8107p.textClassificationSession = textClassifierA;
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
            this.f8102s = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new c(this.f8102s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0092 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            wo0.a aVar;
            t tVar;
            wo0.a aVar2;
            TextClassifier textClassifier;
            Object objE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8100q;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = t.this.mutex;
                    tVar = t.this;
                    this.f8098o = aVar;
                    this.f8099p = tVar;
                    this.f8100q = 1;
                    if (aVar.q((Object) null, this) != coroutine_suspended) {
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
                    aVar2 = (wo0.a) this.f8098o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.E((Object) null);
                        a aVar3 = new a(textClassifier, this.f8102s, null);
                        this.f8098o = null;
                        this.f8099p = null;
                        this.f8100q = 3;
                        objE = m3.e(200L, aVar3, this);
                        if (objE == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objE;
                    } catch (Throwable th) {
                        th = th;
                        aVar2.E((Object) null);
                        throw th;
                    }
                }
                tVar = (t) this.f8099p;
                wo0.a aVar4 = (wo0.a) this.f8098o;
                ResultKt.throwOnFailure(obj);
                aVar = aVar4;
                textClassifier = tVar.textClassificationSession;
                if (textClassifier == null || textClassifier.isDestroyed()) {
                    b bVar = new b(tVar, null);
                    this.f8098o = aVar;
                    this.f8099p = null;
                    this.f8100q = 2;
                    Object objE2 = m3.e(300L, bVar, this);
                    if (objE2 != coroutine_suspended) {
                        aVar2 = aVar;
                        obj = objE2;
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.E((Object) null);
                        a aVar5 = new a(textClassifier, this.f8102s, null);
                        this.f8098o = null;
                        this.f8099p = null;
                        this.f8100q = 3;
                        objE = m3.e(200L, aVar5, this);
                        if (objE == coroutine_suspended) {
                            return objE;
                        }
                    }
                } else {
                    aVar.E((Object) null);
                    a aVar6 = new a(textClassifier, this.f8102s, null);
                    this.f8098o = null;
                    this.f8099p = null;
                    this.f8100q = 3;
                    objE = m3.e(200L, aVar6, this);
                    if (objE == coroutine_suspended) {
                        return objE;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar;
                aVar2.E((Object) null);
                throw th;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Lj3/e3;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)Lj3/e3;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 1}, l = {351, 158}, m = "invokeSuspend", n = {"suggestedSelection", "$this$withLock_u24default$iv", "newSelection", "newSelection"}, s = {"L$0", "L$1", "J$0", "J$0"})
    @SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,346:1\n116#2,10:347\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n*L\n149#1:347,10\n*E\n"})
    static final class d extends SuspendLambda implements Function2<TextClassifier, Continuation<? super e3>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f8108o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f8109p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f8110q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        long f8111r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f8112s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f8113t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ CharSequence f8114u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f8115v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ t f8116w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence, long j6, t tVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8114u = charSequence;
            this.f8115v = j6;
            this.f8116w = tVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TextClassifier textClassifier, Continuation<? super e3> continuation) {
            return create(textClassifier, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f8114u, this.f8115v, this.f8116w, continuation);
            dVar.f8113t = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            long jB;
            long j6;
            wo0.a aVar;
            CharSequence charSequence;
            TextSelection textSelection;
            t tVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8112s;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                TextClassifier textClassifier = (TextClassifier) this.f8113t;
                TextSelection.Request.Builder defaultLocales = new TextSelection.Request.Builder(this.f8114u, e3.l(this.f8115v), e3.k(this.f8115v)).setDefaultLocales(this.f8116w.m());
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31) {
                    defaultLocales.setIncludeTextClassification(true);
                }
                TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
                jB = f3.b(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                if (i7 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                    t tVar2 = this.f8116w;
                    CharSequence charSequence2 = this.f8114u;
                    this.f8111r = jB;
                    this.f8112s = 2;
                    if (tVar2.l(charSequence2, jB, textClassifier, this) != coroutine_suspended) {
                        j6 = jB;
                        jB = j6;
                    }
                } else {
                    aVar = this.f8116w.mutex;
                    t tVar3 = this.f8116w;
                    charSequence = this.f8114u;
                    this.f8113t = textSelectionSuggestSelection;
                    this.f8108o = aVar;
                    this.f8109p = tVar3;
                    this.f8110q = charSequence;
                    this.f8111r = jB;
                    this.f8112s = 1;
                    if (aVar.q((Object) null, this) != coroutine_suspended) {
                        textSelection = textSelectionSuggestSelection;
                        tVar = tVar3;
                        CharSequence charSequence3 = charSequence;
                        wo0.a aVar2 = aVar;
                        TextClassification textClassification = textSelection.getTextClassification();
                        Intrinsics.checkNotNull(textClassification);
                        tVar.p(new TextClassificationResult(charSequence3, jB, textClassification, null));
                        Unit unit = Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                long j7 = this.f8111r;
                charSequence = (CharSequence) this.f8110q;
                tVar = (t) this.f8109p;
                aVar = (wo0.a) this.f8108o;
                textSelection = (TextSelection) this.f8113t;
                ResultKt.throwOnFailure(obj);
                jB = j7;
                CharSequence charSequence4 = charSequence;
                wo0.a aVar3 = aVar;
                try {
                    TextClassification textClassification2 = textSelection.getTextClassification();
                    Intrinsics.checkNotNull(textClassification2);
                    tVar.p(new TextClassificationResult(charSequence4, jB, textClassification2, null));
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    aVar3.E((Object) null);
                }
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = this.f8111r;
                ResultKt.throwOnFailure(obj);
                jB = j6;
            }
            return e3.b(jB);
        }
    }

    public t(@NotNull CoroutineContext coroutineContext, @NotNull Context context, @NotNull z zVar, @Nullable LocaleList localeList) {
        this.coroutineContext = coroutineContext;
        this.context = context;
        this.selectedTextType = zVar;
        this.localeList = localeList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(CharSequence charSequence, long j6, TextClassifier textClassifier, Continuation<? super Unit> continuation) {
        a aVar;
        wo0.a aVar2;
        TextClassifier textClassifier2;
        long j7;
        CharSequence charSequence2;
        TextClassification textClassificationClassifyText;
        wo0.a aVar3;
        long j8;
        CharSequence charSequence3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f8092u;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f8092u = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f8090s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f8092u;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar2 = this.mutex;
                aVar.f8086o = charSequence;
                aVar.f8087p = textClassifier;
                aVar.f8088q = aVar2;
                aVar.f8089r = j6;
                aVar.f8092u = 1;
                if (aVar2.q((Object) null, aVar) != coroutine_suspended) {
                    textClassifier2 = textClassifier;
                    j7 = j6;
                    charSequence2 = charSequence;
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                j7 = aVar.f8089r;
                aVar2 = (wo0.a) aVar.f8088q;
                textClassifier2 = (TextClassifier) aVar.f8087p;
                charSequence2 = (CharSequence) aVar.f8086o;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j9 = aVar.f8089r;
                aVar3 = (wo0.a) aVar.f8088q;
                textClassificationClassifyText = (TextClassification) aVar.f8087p;
                CharSequence charSequence4 = (CharSequence) aVar.f8086o;
                ResultKt.throwOnFailure(obj);
                charSequence3 = charSequence4;
                j8 = j9;
            }
            try {
                p(new TextClassificationResult(charSequence3, j8, textClassificationClassifyText, null));
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                aVar3.E((Object) null);
            }
            TextClassificationResult textClassificationResultN = n();
            if (textClassificationResultN != null && w.g(textClassificationResultN, charSequence2, j7)) {
                Unit unit2 = Unit.INSTANCE;
                aVar2.E((Object) null);
                return unit2;
            }
            Unit unit3 = Unit.INSTANCE;
            aVar2.E((Object) null);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, e3.l(j7), e3.k(j7)).setDefaultLocales(m()).build());
            wo0.a aVar4 = this.mutex;
            aVar.f8086o = charSequence2;
            aVar.f8087p = textClassificationClassifyText;
            aVar.f8088q = aVar4;
            aVar.f8089r = j7;
            aVar.f8092u = 2;
            if (aVar4.q((Object) null, aVar) != coroutine_suspended) {
                aVar3 = aVar4;
                j8 = j7;
                charSequence3 = charSequence2;
                p(new TextClassificationResult(charSequence3, j8, textClassificationClassifyText, null));
                Unit unit4 = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            aVar2.E((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final android.os.LocaleList m() {
        android.os.LocaleList localeListC;
        LocaleList localeList = this.localeList;
        return (localeList == null || (localeListC = j1.f7927a.c(localeList)) == null) ? new android.os.LocaleList(q3.d.INSTANCE.a().getPlatformLocale()) : localeListC;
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

    @Override // b1.s
    @Nullable
    public Object a(@NotNull CharSequence charSequence, long j6, @NotNull Continuation<? super Unit> continuation) {
        return (charSequence.length() == 0 || e3.h(j6)) ? Unit.INSTANCE : o(new b(charSequence, j6, null), continuation);
    }

    @Override // b1.s
    @Nullable
    public Object b(@NotNull CharSequence charSequence, long j6, @NotNull Continuation<? super e3> continuation) {
        if (charSequence.length() == 0 || e3.h(j6)) {
            return null;
        }
        return o(new d(charSequence, j6, this, null), continuation);
    }

    public final void k(@NotNull r0.a aVar, @NotNull CharSequence charSequence, long j6, @NotNull Function1<? super r0.a, Unit> function1) {
        TextClassification textClassificationQ = q(charSequence, j6);
        if (textClassificationQ == null) {
            function1.invoke(aVar);
            return;
        }
        if (!textClassificationQ.getActions().isEmpty()) {
            r0.c.c(aVar, this.AssistantItemKey, textClassificationQ, 0);
        } else if (j1.f7927a.b(textClassificationQ)) {
            r0.c.c(aVar, this.AssistantItemKey, textClassificationQ, -1);
        }
        function1.invoke(aVar);
        List<RemoteAction> actions = textClassificationQ.getActions();
        int size = actions.size();
        for (int i6 = 0; i6 < size; i6++) {
            actions.get(i6);
            if (i6 > 0) {
                r0.c.c(aVar, this.AssistantItemKey, textClassificationQ, i6);
            }
        }
    }

    @Nullable
    public final TextClassification q(@NotNull CharSequence text, long selection) {
        if (!wo0.a.a.b(this.mutex, (Object) null, 1, (Object) null)) {
            return null;
        }
        TextClassificationResult textClassificationResultN = n();
        TextClassification textClassification = (textClassificationResultN == null || !w.g(textClassificationResultN, text, selection)) ? null : textClassificationResultN.getTextClassification();
        wo0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        return textClassification;
    }
}
