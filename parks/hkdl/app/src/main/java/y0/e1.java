package y0;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.l2;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.platform.t2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import p009o0.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010 \u001a\u0004\u0018\u00010\u001f2'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0018¢\u0006\u0002\b\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R/\u00106\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0017R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Ly0/e1;", "Landroidx/compose/ui/Modifier$c;", "Landroidx/compose/ui/platform/l2;", "Lw2/h;", "Lw2/v;", "Ly0/h1$a;", "Ly0/h1;", "serviceAdapter", "Lo0/s2;", "legacyTextFieldState", "La1/n1;", "textFieldSelectionManager", "<init>", "(Ly0/h1;Lo0/s2;La1/n1;)V", "", "O2", "(Ly0/h1;)V", "v2", "()V", "w2", "Lu2/r;", "coordinates", "x", "(Lu2/r;)V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/n2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "G1", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "a", "Ly0/h1;", "b", "Lo0/s2;", "K0", "()Lo0/s2;", "N2", "(Lo0/s2;)V", "c", "La1/n1;", "u0", "()La1/n1;", "P2", "(La1/n1;)V", "<set-?>", "d", "Lk1/o1;", "b0", "()Lu2/r;", "M2", "layoutCoordinates", "Landroidx/compose/ui/platform/t2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/t2;", "softwareKeyboardController", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyAdaptingPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,141:1\n85#2:142\n117#2,2:143\n*S KotlinDebug\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n*L\n100#1:142\n100#1:143,2\n*E\n"})
public final class e1 extends Modifier.c implements l2, w2.h, w2.v, h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private h1 serviceAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private s2 legacyTextFieldState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a1.n1 textFieldSelectionManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 layoutCoordinates = androidx.compose.runtime.k0.d(null, null, 2, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f23625j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<n2, Continuation<?>, Object> f23627l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super n2, ? super Continuation<?>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23627l = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e1.this.new a(this.f23627l, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f23625j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e1 e1Var = e1.this;
                Function2<n2, Continuation<?>, Object> function2 = this.f23627l;
                this.f23625j = 1;
                if (m2.b(e1Var, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e1(h1 h1Var, s2 s2Var, a1.n1 n1Var) {
        this.serviceAdapter = h1Var;
        this.legacyTextFieldState = s2Var;
        this.textFieldSelectionManager = n1Var;
    }

    private void M2(u2.r rVar) {
        this.layoutCoordinates.setValue(rVar);
    }

    @Override // y0.h1.a
    public f2 G1(Function2<? super n2, ? super Continuation<?>, ? extends Object> block) {
        if (getIsAttached()) {
            return kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new a(block, null), 1, (Object) null);
        }
        return null;
    }

    @Override // y0.h1.a
    /* JADX INFO: renamed from: K0, reason: from getter */
    public s2 getLegacyTextFieldState() {
        return this.legacyTextFieldState;
    }

    public void N2(s2 s2Var) {
        this.legacyTextFieldState = s2Var;
    }

    public final void O2(h1 serviceAdapter) {
        if (getIsAttached()) {
            this.serviceAdapter.a();
            this.serviceAdapter.l(this);
        }
        this.serviceAdapter = serviceAdapter;
        if (getIsAttached()) {
            this.serviceAdapter.j(this);
        }
    }

    public void P2(a1.n1 n1Var) {
        this.textFieldSelectionManager = n1Var;
    }

    @Override // y0.h1.a
    public u2.r b0() {
        return (u2.r) this.layoutCoordinates.getValue();
    }

    @Override // y0.h1.a
    public t2 getSoftwareKeyboardController() {
        return (t2) w2.i.a(this, androidx.compose.ui.platform.g1.p());
    }

    @Override // y0.h1.a
    public h3 getViewConfiguration() {
        return (h3) w2.i.a(this, androidx.compose.ui.platform.g1.s());
    }

    @Override // y0.h1.a
    /* JADX INFO: renamed from: u0, reason: from getter */
    public a1.n1 getTextFieldSelectionManager() {
        return this.textFieldSelectionManager;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        this.serviceAdapter.j(this);
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        this.serviceAdapter.l(this);
    }

    @Override // w2.v
    public void x(u2.r coordinates) {
        M2(coordinates);
    }
}
