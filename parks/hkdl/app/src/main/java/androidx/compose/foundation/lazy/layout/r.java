package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p002c0.j1;
import p004d3.ScrollAxisRange;
import p004d3.d0;
import p004d3.f0;
import p006j0.x;
import w2.c2;
import w2.d2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010,¨\u00064"}, d2 = {"Landroidx/compose/foundation/lazy/layout/r;", "Landroidx/compose/ui/Modifier$c;", "Lw2/c2;", "Lkotlin/Function0;", "Lj0/x;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Lc0/j1;ZZ)V", "", "X2", "()V", "W2", "Ld3/f0;", "D0", "(Ld3/f0;)V", "a", "Lkotlin/jvm/functions/Function0;", "b", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "c", "Lc0/j1;", "d", "Z", "e", "Ld3/l;", "f", "Ld3/l;", "scrollAxisRange", "Lkotlin/Function1;", "", "", "g", "Lkotlin/jvm/functions/Function1;", "indexForKeyMapping", "h", "scrollToIndexAction", "V2", "()Z", "isVertical", "Ld3/b;", "T2", "()Ld3/b;", "collectionInfo", "q2", "shouldAutoInvalidate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,270:1\n1#2:271\n97#3,4:272\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n*L\n209#1:272,4\n*E\n"})
final class r extends Modifier.c implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function0<? extends x> itemProviderLambda;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LazyLayoutSemanticState state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j1 orientation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean userScrollEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ScrollAxisRange scrollAxisRange;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Function1<Object, Integer> indexForKeyMapping = new Function1() { // from class: androidx.compose.foundation.lazy.layout.m
        public final Object invoke(Object obj) {
            return Integer.valueOf(r.U2(this.f3946a, obj));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Integer, Boolean> scrollToIndexAction;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3959j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f3961l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i6, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3961l = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(this.f3961l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3959j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                LazyLayoutSemanticState lazyLayoutSemanticState = r.this.state;
                int i7 = this.f3961l;
                this.f3959j = 1;
                if (lazyLayoutSemanticState.scrollToItem(i7, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public r(Function0<? extends x> function0, LazyLayoutSemanticState lazyLayoutSemanticState, j1 j1Var, boolean z6, boolean z7) {
        this.itemProviderLambda = function0;
        this.state = lazyLayoutSemanticState;
        this.orientation = j1Var;
        this.userScrollEnabled = z6;
        this.reverseScrolling = z7;
        X2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float S2(r rVar) {
        return Float.valueOf(rVar.state.getViewport() - rVar.state.getContentPadding());
    }

    private final p004d3.b T2() {
        return this.state.collectionInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int U2(r rVar, Object obj) {
        x xVar = (x) rVar.itemProviderLambda.invoke();
        int itemCount = xVar.getItemCount();
        for (int i6 = 0; i6 < itemCount; i6++) {
            if (Intrinsics.areEqual(xVar.c(i6), obj)) {
                return i6;
            }
        }
        return -1;
    }

    private final boolean V2() {
        return this.orientation == j1.Vertical;
    }

    private final void X2() {
        this.scrollAxisRange = new ScrollAxisRange(new Function0() { // from class: androidx.compose.foundation.lazy.layout.n
            public final Object invoke() {
                return Float.valueOf(r.Y2(this.f3947a));
            }
        }, new Function0() { // from class: androidx.compose.foundation.lazy.layout.o
            public final Object invoke() {
                return Float.valueOf(r.Z2(this.f3948a));
            }
        }, this.reverseScrolling);
        this.scrollToIndexAction = this.userScrollEnabled ? new Function1() { // from class: androidx.compose.foundation.lazy.layout.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r.a3(this.f3949a, ((Integer) obj).intValue()));
            }
        } : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Y2(r rVar) {
        return rVar.state.getScrollOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Z2(r rVar) {
        return rVar.state.getMaxScrollOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a3(r rVar, int i6) {
        x xVar = (x) rVar.itemProviderLambda.invoke();
        if (!(i6 >= 0 && i6 < xVar.getItemCount())) {
            f0.e.a("Can't scroll to index " + i6 + ", it is out of bounds [0, " + xVar.getItemCount() + ')');
        }
        kotlinx.coroutines.i.d(rVar.l2(), (CoroutineContext) null, (r0) null, rVar.new a(i6, null), 3, (Object) null);
        return true;
    }

    @Override // w2.c2
    public void D0(f0 f0Var) {
        d0.B0(f0Var, true);
        d0.u(f0Var, this.indexForKeyMapping);
        if (V2()) {
            ScrollAxisRange scrollAxisRange = this.scrollAxisRange;
            if (scrollAxisRange == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollAxisRange");
                scrollAxisRange = null;
            }
            d0.D0(f0Var, scrollAxisRange);
        } else {
            ScrollAxisRange scrollAxisRange2 = this.scrollAxisRange;
            if (scrollAxisRange2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollAxisRange");
                scrollAxisRange2 = null;
            }
            d0.h0(f0Var, scrollAxisRange2);
        }
        Function1<? super Integer, Boolean> function1 = this.scrollToIndexAction;
        if (function1 != null) {
            d0.X(f0Var, null, function1, 1, null);
        }
        d0.p(f0Var, null, new Function0() { // from class: androidx.compose.foundation.lazy.layout.q
            public final Object invoke() {
                return r.S2(this.f3950a);
            }
        }, 1, null);
        d0.Z(f0Var, T2());
    }

    public final void W2(Function0<? extends x> itemProviderLambda, LazyLayoutSemanticState state, j1 orientation, boolean userScrollEnabled, boolean reverseScrolling) {
        this.itemProviderLambda = itemProviderLambda;
        this.state = state;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            d2.b(this);
        }
        if (this.userScrollEnabled == userScrollEnabled && this.reverseScrolling == reverseScrolling) {
            return;
        }
        this.userScrollEnabled = userScrollEnabled;
        this.reverseScrolling = reverseScrolling;
        X2();
        d2.b(this);
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }
}
