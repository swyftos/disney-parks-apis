package z0;

import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.platform.o2;
import androidx.compose.ui.platform.p2;
import androidx.compose.ui.platform.v2;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import p009p0.s2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010 \u001a\u0004\u0018\u00010\u001f2'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0018¢\u0006\u0002\b\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R/\u00106\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0017R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lz0/e1;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/platform/n2;", "Lz2/h;", "Lz2/v;", "Lz0/h1$a;", "Lz0/h1;", "serviceAdapter", "Lp0/s2;", "legacyTextFieldState", "Lb1/n1;", "textFieldSelectionManager", "<init>", "(Lz0/h1;Lp0/s2;Lb1/n1;)V", "", "O2", "(Lz0/h1;)V", "v2", "()V", "w2", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/p2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "H1", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "a", "Lz0/h1;", "b", "Lp0/s2;", "L0", "()Lp0/s2;", "N2", "(Lp0/s2;)V", "c", "Lb1/n1;", "s0", "()Lb1/n1;", "P2", "(Lb1/n1;)V", "<set-?>", "d", "Ln1/b2;", "d0", "()Lx2/r;", "M2", "layoutCoordinates", "Landroidx/compose/ui/platform/v2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/v2;", "softwareKeyboardController", "Landroidx/compose/ui/platform/j3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/j3;", "viewConfiguration", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyAdaptingPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,141:1\n85#2:142\n117#2,2:143\n*S KotlinDebug\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n*L\n100#1:142\n100#1:143,2\n*E\n"})
public final class e1 extends androidx.compose.ui.e.c implements n2, z2.h, z2.v, h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h1 serviceAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2 legacyTextFieldState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b1.n1 textFieldSelectionManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 layoutCoordinates = q4.d(null, null, 2, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f23134o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<p2, Continuation<?>, Object> f23136q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super p2, ? super Continuation<?>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23136q = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e1.this.new a(this.f23136q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f23134o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e1 e1Var = e1.this;
                Function2<p2, Continuation<?>, Object> function2 = this.f23136q;
                this.f23134o = 1;
                if (o2.b(e1Var, function2, this) == coroutine_suspended) {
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

    public e1(@NotNull h1 h1Var, @NotNull s2 s2Var, @NotNull b1.n1 n1Var) {
        this.serviceAdapter = h1Var;
        this.legacyTextFieldState = s2Var;
        this.textFieldSelectionManager = n1Var;
    }

    private void M2(x2.r rVar) {
        this.layoutCoordinates.setValue(rVar);
    }

    @Override // z0.h1.a
    @Nullable
    public f2 H1(@NotNull Function2<? super p2, ? super Continuation<?>, ? extends Object> block) {
        if (getIsAttached()) {
            return kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new a(block, null), 1, (Object) null);
        }
        return null;
    }

    @Override // z0.h1.a
    @NotNull
    /* JADX INFO: renamed from: L0, reason: from getter */
    public s2 getLegacyTextFieldState() {
        return this.legacyTextFieldState;
    }

    public void N2(@NotNull s2 s2Var) {
        this.legacyTextFieldState = s2Var;
    }

    public final void O2(@NotNull h1 serviceAdapter) {
        if (getIsAttached()) {
            this.serviceAdapter.a();
            this.serviceAdapter.l(this);
        }
        this.serviceAdapter = serviceAdapter;
        if (getIsAttached()) {
            this.serviceAdapter.j(this);
        }
    }

    public void P2(@NotNull b1.n1 n1Var) {
        this.textFieldSelectionManager = n1Var;
    }

    @Override // z0.h1.a
    @Nullable
    public x2.r d0() {
        return (x2.r) this.layoutCoordinates.getValue();
    }

    @Override // z0.h1.a
    @Nullable
    public v2 getSoftwareKeyboardController() {
        return (v2) z2.i.a(this, androidx.compose.ui.platform.g1.p());
    }

    @Override // z0.h1.a
    @NotNull
    public j3 getViewConfiguration() {
        return (j3) z2.i.a(this, androidx.compose.ui.platform.g1.s());
    }

    @Override // z0.h1.a
    @NotNull
    /* JADX INFO: renamed from: s0, reason: from getter */
    public b1.n1 getTextFieldSelectionManager() {
        return this.textFieldSelectionManager;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        this.serviceAdapter.j(this);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.serviceAdapter.l(this);
    }

    @Override // z2.v
    public void x(@NotNull x2.r coordinates) {
        M2(coordinates);
    }
}
