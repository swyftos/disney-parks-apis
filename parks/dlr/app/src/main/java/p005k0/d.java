package p005k0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.l0;
import x2.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lk0/d;", "Lx2/l0;", "<init>", "()V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "", "d", "Z", "wasPositioned", "", "Lkotlin/coroutines/Continuation;", "e", "Ljava/util/List;", "continuations", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAwaitFirstLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaitFirstLayoutModifier.kt\nandroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,55:1\n318#2,11:56\n35#3,5:67\n*S KotlinDebug\n*F\n+ 1 AwaitFirstLayoutModifier.kt\nandroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier\n*L\n37#1:56,11\n50#1:67,5\n*E\n"})
public final class d implements l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean wasPositioned;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<Continuation<Unit>> continuations = new ArrayList();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", f = "AwaitFirstLayoutModifier.kt", i = {0}, l = {56}, m = "waitForFirstLayout", n = {"continuation"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f17277o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f17278p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f17280r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17278p = obj;
            this.f17280r |= androidx.customview.widget.a.INVALID_ID;
            return d.this.c(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Ref.ObjectRef objectRef;
        Throwable th;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f17280r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f17280r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f17278p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f17280r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.wasPositioned) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                try {
                    aVar.f17277o = objectRef2;
                    aVar.f17280r = 1;
                    p pVar = new p(IntrinsicsKt.intercepted(aVar), 1);
                    pVar.C();
                    objectRef2.element = pVar;
                    this.continuations.add(pVar);
                    Object objU = pVar.u();
                    if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(aVar);
                    }
                    if (objU == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    List<Continuation<Unit>> list = this.continuations;
                    TypeIntrinsics.asMutableCollection(list).remove(objectRef.element);
                } catch (Throwable th2) {
                    objectRef = objectRef2;
                    th = th2;
                    List<Continuation<Unit>> list2 = this.continuations;
                    TypeIntrinsics.asMutableCollection(list2).remove(objectRef.element);
                    throw th;
                }
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar.f17277o;
            try {
                ResultKt.throwOnFailure(obj);
                List<Continuation<Unit>> list3 = this.continuations;
                TypeIntrinsics.asMutableCollection(list3).remove(objectRef.element);
            } catch (Throwable th3) {
                th = th3;
                List<Continuation<Unit>> list4 = this.continuations;
                TypeIntrinsics.asMutableCollection(list4).remove(objectRef.element);
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // x2.l0
    public void x(@NotNull r coordinates) {
        if (this.wasPositioned) {
            return;
        }
        this.wasPositioned = true;
        List<Continuation<Unit>> list = this.continuations;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Continuation<Unit> continuation = list.get(i6);
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        this.continuations.clear();
    }
}
