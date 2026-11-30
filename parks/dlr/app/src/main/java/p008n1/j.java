package p008n1;

import androidx.collection.a1;
import androidx.collection.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002BA\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Ln1/j;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Landroidx/collection/a1;", "", "instances", "reused", "Landroidx/collection/p;", "operations", "", "lastOperation", "", "cause", "<init>", "(Landroidx/collection/a1;Landroidx/collection/a1;Landroidx/collection/p;ILjava/lang/Throwable;)V", "Lkotlin/sequences/Sequence;", "", "e", "()Lkotlin/sequences/Sequence;", "a", "Landroidx/collection/a1;", "b", "c", "Landroidx/collection/p;", "d", "I", "getMessage", "()Ljava/lang/String;", "getMessage$annotations", "()V", "message", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a1<Object> instances;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a1<Object> reused;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p operations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int lastOperation;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", i = {0, 0, 0, 0}, l = {554}, m = "invokeSuspend", n = {"$this$sequence", "currentOperation", "currentInstance", "currentReused"}, s = {"L$0", "I$0", "I$1", "I$2"})
    @SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,567:1\n65#2:568\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n*L\n502#1:568\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19568o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f19569p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f19570q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f19571r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f19572s;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = j.this.new a(continuation);
            aVar.f19572s = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            int i6;
            SequenceScope sequenceScope;
            int i7;
            int i8;
            String str;
            int i9;
            int i10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f19571r;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                i6 = 0;
                sequenceScope = (SequenceScope) this.f19572s;
                i7 = 0;
                i8 = 0;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = this.f19570q;
                int i13 = this.f19569p;
                int i14 = this.f19568o;
                sequenceScope = (SequenceScope) this.f19572s;
                ResultKt.throwOnFailure(obj);
                i7 = i13;
                i8 = i12;
                i6 = i14;
            }
            while (i6 < Math.min(j.this.lastOperation, j.this.operations._size)) {
                int i15 = i6 + 1;
                int iE = j.this.operations.e(i6);
                switch (iE) {
                    case 0:
                        str = "up";
                        break;
                    case 1:
                        int i16 = i7 + 1;
                        str = "down " + j.this.instances.d(i7);
                        i7 = i16;
                        break;
                    case 2:
                        str = "remove " + j.this.operations.e(i15) + ' ' + j.this.operations.e(i6 + 2);
                        i15 = i6 + 3;
                        break;
                    case 3:
                        str = "move " + j.this.operations.e(i15) + ' ' + j.this.operations.e(i6 + 2) + ' ' + j.this.operations.e(i6 + 3);
                        i15 = i6 + 4;
                        break;
                    case 4:
                        str = "clear";
                        break;
                    case 5:
                        i9 = i6 + 2;
                        i10 = i7 + 1;
                        str = "insertBottomUp " + j.this.operations.e(i15) + ' ' + j.this.instances.d(i7);
                        i15 = i9;
                        i7 = i10;
                        break;
                    case 6:
                        i9 = i6 + 2;
                        i10 = i7 + 1;
                        str = "insertTopDown " + j.this.operations.e(i15) + ' ' + j.this.instances.d(i7);
                        i15 = i9;
                        i7 = i10;
                        break;
                    case 7:
                        int i17 = i7 + 1;
                        Object objD = j.this.instances.d(i7);
                        Intrinsics.checkNotNull(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        i7 += 2;
                        str = "apply " + ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objD, 2)) + ' ' + j.this.instances.d(i17);
                        break;
                    case 8:
                        str = "reuse " + j.this.reused.d(i8);
                        i8++;
                        break;
                    default:
                        str = "unknown op: " + iE;
                        break;
                }
                String str2 = i6 + ": " + str;
                this.f19572s = sequenceScope;
                this.f19568o = i15;
                this.f19569p = i7;
                this.f19570q = i8;
                this.f19571r = 1;
                if (sequenceScope.yield(str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i6 = i15;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public j(@NotNull a1<Object> a1Var, @NotNull a1<Object> a1Var2, @NotNull p pVar, int i6, @Nullable Throwable th) {
        super(th);
        this.instances = a1Var;
        this.reused = a1Var2;
        this.operations = pVar;
        this.lastOperation = i6;
    }

    private final Sequence<String> e() {
        return SequencesKt.sequence(new a(null));
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return StringsKt.trimMargin$default("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + CollectionsKt.joinToString$default(CollectionsKt.takeLast(SequencesKt.toList(e()), 10), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "\n            ", (String) null, 1, (Object) null);
    }
}
