package androidx.compose.foundation;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J]\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00106\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b5\u0010\"R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010)¨\u0006G"}, d2 = {"Landroidx/compose/foundation/y2;", "Lw2/m;", "Lw2/h;", "Lw2/k1;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "reverseScrolling", "Lc0/w0;", "flingBehavior", "Le0/m;", "interactionSource", "Lc0/s;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "userProvidedOverscrollEffect", "<init>", "(Lc0/y1;Lc0/j1;ZZLc0/w0;Le0/m;Lc0/s;ZLandroidx/compose/foundation/OverscrollEffect;)V", "", "T2", "()V", "V2", "()Landroidx/compose/foundation/OverscrollEffect;", "v2", "w2", "f1", "overscrollEffect", "X2", "(Lc0/y1;Lc0/j1;ZLandroidx/compose/foundation/OverscrollEffect;ZZLc0/w0;Le0/m;Lc0/s;)V", "W2", "()Z", "m1", "c", "Lc0/y1;", "d", "Lc0/j1;", "e", "Z", "f", "g", "Lc0/w0;", "h", "Le0/m;", "i", "Lc0/s;", "j", "k", "Landroidx/compose/foundation/OverscrollEffect;", "l", "q2", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/s;", "m", "Landroidx/compose/foundation/gestures/s;", "scrollableNode", "Lw2/j;", "n", "Lw2/j;", "overscrollNode", "Landroidx/compose/foundation/y1;", "o", "Landroidx/compose/foundation/y1;", "localOverscrollFactory", "p", "localOverscrollFactoryCreatedOverscrollEffect", "q", "shouldReverseDirection", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollingContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollingContainer.kt\nandroidx/compose/foundation/ScrollingContainerNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
final class y2 extends w2.m implements w2.h, w2.k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p002c0.y1 state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p002c0.j1 orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private p002c0.w0 flingBehavior;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private e0.m interactionSource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private p002c0.s bringIntoViewSpec;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean useLocalOverscrollFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private OverscrollEffect userProvidedOverscrollEffect;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.foundation.gestures.s scrollableNode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private w2.j overscrollNode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private y1 localOverscrollFactory;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private OverscrollEffect localOverscrollFactoryCreatedOverscrollEffect;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean shouldReverseDirection;

    public y2(p002c0.y1 y1Var, p002c0.j1 j1Var, boolean z6, boolean z7, p002c0.w0 w0Var, e0.m mVar, p002c0.s sVar, boolean z8, OverscrollEffect overscrollEffect) {
        this.state = y1Var;
        this.orientation = j1Var;
        this.enabled = z6;
        this.reverseScrolling = z7;
        this.flingBehavior = w0Var;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = sVar;
        this.useLocalOverscrollFactory = z8;
        this.userProvidedOverscrollEffect = overscrollEffect;
    }

    private final void T2() {
        w2.j jVar = this.overscrollNode;
        if (jVar != null) {
            if (jVar == null || jVar.getNode().getIsAttached()) {
                return;
            }
            M2(jVar);
            return;
        }
        if (this.useLocalOverscrollFactory) {
            w2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.x2
                public final Object invoke() {
                    return y2.U2(this.f4294a);
                }
            });
        }
        OverscrollEffect overscrollEffectV2 = V2();
        if (overscrollEffectV2 != null) {
            w2.j node = overscrollEffectV2.getNode();
            if (node.getNode().getIsAttached()) {
                return;
            }
            this.overscrollNode = M2(node);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(y2 y2Var) {
        y1 y1Var = (y1) w2.i.a(y2Var, OverscrollKt.getLocalOverscrollFactory());
        y2Var.localOverscrollFactory = y1Var;
        y2Var.localOverscrollFactoryCreatedOverscrollEffect = y1Var != null ? y1Var.a() : null;
        return Unit.INSTANCE;
    }

    public final OverscrollEffect V2() {
        return this.useLocalOverscrollFactory ? this.localOverscrollFactoryCreatedOverscrollEffect : this.userProvidedOverscrollEffect;
    }

    public final boolean W2() {
        u3.t tVarO = u3.t.Ltr;
        if (getIsAttached()) {
            tVarO = w2.k.o(this);
        }
        return p002c0.s1.f10432a.b(tVarO, this.orientation, this.reverseScrolling);
    }

    public final void X2(p002c0.y1 state, p002c0.j1 orientation, boolean useLocalOverscrollFactory, OverscrollEffect overscrollEffect, boolean enabled, boolean reverseScrolling, p002c0.w0 flingBehavior, e0.m interactionSource, p002c0.s bringIntoViewSpec) {
        boolean z6;
        this.state = state;
        this.orientation = orientation;
        boolean z7 = true;
        if (this.useLocalOverscrollFactory != useLocalOverscrollFactory) {
            this.useLocalOverscrollFactory = useLocalOverscrollFactory;
            z6 = true;
        } else {
            z6 = false;
        }
        if (Intrinsics.areEqual(this.userProvidedOverscrollEffect, overscrollEffect)) {
            z7 = false;
        } else {
            this.userProvidedOverscrollEffect = overscrollEffect;
        }
        if (z6 || (z7 && !useLocalOverscrollFactory)) {
            w2.j jVar = this.overscrollNode;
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

    @Override // w2.j
    public void f1() {
        boolean zW2 = W2();
        if (this.shouldReverseDirection != zW2) {
            this.shouldReverseDirection = zW2;
            X2(this.state, this.orientation, this.useLocalOverscrollFactory, V2(), this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
        }
    }

    @Override // w2.k1
    public void m1() {
        y1 y1Var = (y1) w2.i.a(this, OverscrollKt.getLocalOverscrollFactory());
        if (Intrinsics.areEqual(y1Var, this.localOverscrollFactory)) {
            return;
        }
        this.localOverscrollFactory = y1Var;
        this.localOverscrollFactoryCreatedOverscrollEffect = null;
        w2.j jVar = this.overscrollNode;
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

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        this.shouldReverseDirection = W2();
        T2();
        if (this.scrollableNode == null) {
            this.scrollableNode = (androidx.compose.foundation.gestures.s) M2(new androidx.compose.foundation.gestures.s(this.state, V2(), this.flingBehavior, this.orientation, this.enabled, this.shouldReverseDirection, this.interactionSource, this.bringIntoViewSpec));
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        w2.j jVar = this.overscrollNode;
        if (jVar != null) {
            P2(jVar);
        }
    }
}
