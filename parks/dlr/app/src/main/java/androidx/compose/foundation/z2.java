package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J]\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00106\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b5\u0010\"R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010)¨\u0006G"}, d2 = {"Landroidx/compose/foundation/z2;", "Lz2/m;", "Lz2/h;", "Lz2/k1;", "Ld0/z1;", "state", "Ld0/j1;", "orientation", "", "enabled", "reverseScrolling", "Ld0/w0;", "flingBehavior", "Lf0/m;", "interactionSource", "Ld0/s;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "userProvidedOverscrollEffect", "<init>", "(Ld0/z1;Ld0/j1;ZZLd0/w0;Lf0/m;Ld0/s;ZLandroidx/compose/foundation/OverscrollEffect;)V", "", "T2", "()V", "V2", "()Landroidx/compose/foundation/OverscrollEffect;", "v2", "w2", "j1", "overscrollEffect", "X2", "(Ld0/z1;Ld0/j1;ZLandroidx/compose/foundation/OverscrollEffect;ZZLd0/w0;Lf0/m;Ld0/s;)V", "W2", "()Z", "p1", "c", "Ld0/z1;", "d", "Ld0/j1;", "e", "Z", "f", "g", "Ld0/w0;", "h", "Lf0/m;", "i", "Ld0/s;", "j", "k", "Landroidx/compose/foundation/OverscrollEffect;", "l", "q2", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/s;", "m", "Landroidx/compose/foundation/gestures/s;", "scrollableNode", "Lz2/j;", "n", "Lz2/j;", "overscrollNode", "Landroidx/compose/foundation/y1;", "o", "Landroidx/compose/foundation/y1;", "localOverscrollFactory", "p", "localOverscrollFactoryCreatedOverscrollEffect", "q", "shouldReverseDirection", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollingContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollingContainer.kt\nandroidx/compose/foundation/ScrollingContainerNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
final class z2 extends z2.m implements z2.h, z2.k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p001d0.z1 state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p001d0.j1 orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p001d0.w0 flingBehavior;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.m interactionSource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p001d0.s bringIntoViewSpec;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean useLocalOverscrollFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OverscrollEffect userProvidedOverscrollEffect;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.foundation.gestures.s scrollableNode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private z2.j overscrollNode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private y1 localOverscrollFactory;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OverscrollEffect localOverscrollFactoryCreatedOverscrollEffect;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean shouldReverseDirection;

    public z2(@NotNull p001d0.z1 z1Var, @NotNull p001d0.j1 j1Var, boolean z5, boolean z6, @Nullable p001d0.w0 w0Var, @Nullable f0.m mVar, @Nullable p001d0.s sVar, boolean z7, @Nullable OverscrollEffect overscrollEffect) {
        this.state = z1Var;
        this.orientation = j1Var;
        this.enabled = z5;
        this.reverseScrolling = z6;
        this.flingBehavior = w0Var;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = sVar;
        this.useLocalOverscrollFactory = z7;
        this.userProvidedOverscrollEffect = overscrollEffect;
    }

    private final void T2() {
        z2.j jVar = this.overscrollNode;
        if (jVar != null) {
            if (jVar == null || jVar.getNode().getIsAttached()) {
                return;
            }
            M2(jVar);
            return;
        }
        if (this.useLocalOverscrollFactory) {
            z2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.y2
                public final Object invoke() {
                    return z2.U2(this.f4503a);
                }
            });
        }
        OverscrollEffect overscrollEffectV2 = V2();
        if (overscrollEffectV2 != null) {
            z2.j node = overscrollEffectV2.getNode();
            if (node.getNode().getIsAttached()) {
                return;
            }
            this.overscrollNode = M2(node);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(z2 z2Var) {
        y1 y1Var = (y1) z2.i.a(z2Var, OverscrollKt.getLocalOverscrollFactory());
        z2Var.localOverscrollFactory = y1Var;
        z2Var.localOverscrollFactoryCreatedOverscrollEffect = y1Var != null ? y1Var.a() : null;
        return Unit.INSTANCE;
    }

    @Nullable
    public final OverscrollEffect V2() {
        return this.useLocalOverscrollFactory ? this.localOverscrollFactoryCreatedOverscrollEffect : this.userProvidedOverscrollEffect;
    }

    public final boolean W2() {
        x3.t tVarO = x3.t.Ltr;
        if (getIsAttached()) {
            tVarO = z2.k.o(this);
        }
        return p001d0.t1.f10934a.b(tVarO, this.orientation, this.reverseScrolling);
    }

    public final void X2(@NotNull p001d0.z1 state, @NotNull p001d0.j1 orientation, boolean useLocalOverscrollFactory, @Nullable OverscrollEffect overscrollEffect, boolean enabled, boolean reverseScrolling, @Nullable p001d0.w0 flingBehavior, @Nullable f0.m interactionSource, @Nullable p001d0.s bringIntoViewSpec) {
        boolean z5;
        this.state = state;
        this.orientation = orientation;
        boolean z6 = true;
        if (this.useLocalOverscrollFactory != useLocalOverscrollFactory) {
            this.useLocalOverscrollFactory = useLocalOverscrollFactory;
            z5 = true;
        } else {
            z5 = false;
        }
        if (Intrinsics.areEqual(this.userProvidedOverscrollEffect, overscrollEffect)) {
            z6 = false;
        } else {
            this.userProvidedOverscrollEffect = overscrollEffect;
        }
        if (z5 || (z6 && !useLocalOverscrollFactory)) {
            z2.j jVar = this.overscrollNode;
            if (jVar != null) {
                P2(jVar);
            }
            this.overscrollNode = null;
            T2();
        }
        this.enabled = enabled;
        this.reverseScrolling = reverseScrolling;
        this.flingBehavior = flingBehavior;
        this.interactionSource = interactionSource;
        this.bringIntoViewSpec = bringIntoViewSpec;
        this.shouldReverseDirection = W2();
        androidx.compose.foundation.gestures.s sVar = this.scrollableNode;
        if (sVar != null) {
            sVar.F3(state, orientation, V2(), enabled, this.shouldReverseDirection, flingBehavior, interactionSource, bringIntoViewSpec);
        }
    }

    @Override // z2.j
    public void j1() {
        boolean zW2 = W2();
        if (this.shouldReverseDirection != zW2) {
            this.shouldReverseDirection = zW2;
            X2(this.state, this.orientation, this.useLocalOverscrollFactory, V2(), this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
        }
    }

    @Override // z2.k1
    public void p1() {
        y1 y1Var = (y1) z2.i.a(this, OverscrollKt.getLocalOverscrollFactory());
        if (Intrinsics.areEqual(y1Var, this.localOverscrollFactory)) {
            return;
        }
        this.localOverscrollFactory = y1Var;
        this.localOverscrollFactoryCreatedOverscrollEffect = null;
        z2.j jVar = this.overscrollNode;
        if (jVar != null) {
            P2(jVar);
        }
        this.overscrollNode = null;
        T2();
        androidx.compose.foundation.gestures.s sVar = this.scrollableNode;
        if (sVar != null) {
            sVar.F3(this.state, this.orientation, V2(), this.enabled, this.shouldReverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        this.shouldReverseDirection = W2();
        T2();
        if (this.scrollableNode == null) {
            this.scrollableNode = (androidx.compose.foundation.gestures.s) M2(new androidx.compose.foundation.gestures.s(this.state, V2(), this.flingBehavior, this.orientation, this.enabled, this.shouldReverseDirection, this.interactionSource, this.bringIntoViewSpec));
        }
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        z2.j jVar = this.overscrollNode;
        if (jVar != null) {
            P2(jVar);
        }
    }
}
