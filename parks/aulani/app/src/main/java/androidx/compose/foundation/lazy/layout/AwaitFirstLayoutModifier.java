package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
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
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "Landroidx/compose/ui/layout/OnGloballyPositionedModifier;", "<init>", "()V", "wasPositioned", "", "continuations", "", "Lkotlin/coroutines/Continuation;", "", "waitForFirstLayout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AwaitFirstLayoutModifier implements OnGloballyPositionedModifier {
    public static final int $stable = 0;
    private final List<Continuation<Unit>> continuations;
    private boolean wasPositioned;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", f = "AwaitFirstLayoutModifier.kt", i = {0}, l = {56}, m = "waitForFirstLayout", n = {"continuation"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ AwaitFirstLayoutModifier this$0;

        AnonymousClass1(AwaitFirstLayoutModifier r1, Continuation<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.waitForFirstLayout((Continuation) this);
        }
    }

    static {
    }

    public AwaitFirstLayoutModifier() {
        this.continuations = new ArrayList();
    }

    public static final /* synthetic */ List access$getContinuations$p(AwaitFirstLayoutModifier r0) {
        return r0.continuations;
    }

    public final Object waitForFirstLayout(Continuation<? super Unit> r7) {
        if ((r7 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L18;
        if (r2 != 1) goto L17;
        Ref.ObjectRef r3 = (Ref.ObjectRef) r0.L$0;
        ResultKt.throwOnFailure(r8);     // Catch: Throwable -> L14
    L27:
        List<Continuation<Unit>> r6 = this.continuations;
        TypeIntrinsics.asMutableCollection(r6).remove(r3.element);
    L33:
        return Unit.INSTANCE;
    L14:
        Throwable th = th;
    L30:
        List<Continuation<Unit>> r9 = this.continuations;
        TypeIntrinsics.asMutableCollection(r9).remove(r3.element);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.throwOnFailure(r8);
        if (this.wasPositioned == true) goto L33;
        Ref.ObjectRef r10 = new Ref.ObjectRef();
        r0.L$0 = r10;     // Catch: Throwable -> L28
        r0.label = 1;     // Catch: Throwable -> L28
        CancellableContinuation r4 = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation) r0), 1);     // Catch: Throwable -> L28
        r4.initCancellability();     // Catch: Throwable -> L28
        CancellableContinuation r5 = r4;     // Catch: Throwable -> L28
        r10.element = r5;     // Catch: Throwable -> L28
        access$getContinuations$p(this).add(r5);     // Catch: Throwable -> L28
        Object r11 = r4.getResult();     // Catch: Throwable -> L28
        if (r11 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L24;
        DebugProbesKt.probeCoroutineSuspended((Continuation) r0);     // Catch: Throwable -> L28
    L24:
        if (r11 != r1) goto L26;
        return r1;
    L26:
        r3 = r10;
    L28:
        th = move-exception;
        r3 = r10;
        th = th;
    L7:
        r0 = new AnonymousClass1(this, r7);
        goto L8
    }

    public void onGloballyPositioned(LayoutCoordinates r5) {
        if (this.wasPositioned == true) goto L10;
        this.wasPositioned = true;
        List<Continuation<Unit>> r6 = this.continuations;
        int r0 = r6.size();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        Continuation<Unit> r2 = r6.get(r1);
        Result.Companion r3 = Result.Companion;
        r2.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        r1 = r1 + 1;
        goto L5
    L7:
        this.continuations.clear();
        return;
    }
}
