package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.i;
import androidx.compose.ui.focus.q;
import d2.m;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.h1;
import w2.k;
import w2.l;
import w2.r1;
import y1.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010+\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\b&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010.\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\b&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*¨\u0006/"}, d2 = {"Landroidx/compose/ui/viewinterop/f;", "Landroidx/compose/ui/Modifier$c;", "Ld2/m;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusTargetNode;", "M2", "()Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/i;", "focusProperties", "", "I1", "(Landroidx/compose/ui/focus/i;)V", "Landroid/view/View;", "oldFocus", "newFocus", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "v2", "w2", "a", "Landroid/view/View;", "N2", "()Landroid/view/View;", "setFocusedChild", "(Landroid/view/View;)V", "focusedChild", "Landroid/view/ViewTreeObserver;", "b", "Landroid/view/ViewTreeObserver;", "getAttachedViewTreeObserver", "()Landroid/view/ViewTreeObserver;", "setAttachedViewTreeObserver", "(Landroid/view/ViewTreeObserver;)V", "attachedViewTreeObserver", "Lkotlin/Function1;", "Ld2/c;", "Lkotlin/ExtensionFunctionType;", "c", "Lkotlin/jvm/functions/Function1;", "getOnEnter", "()Lkotlin/jvm/functions/Function1;", "onEnter", "d", "getOnExit", "onExit", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,268:1\n118#2:269\n241#3:270\n203#3,8:271\n211#3,6:283\n450#3,6:289\n460#3,2:296\n462#3,8:301\n470#3,9:312\n479#3,8:324\n218#3,3:332\n57#4,4:279\n247#5:295\n240#6,3:298\n243#6,3:321\n1107#7:309\n1085#7,2:310\n*S KotlinDebug\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n*L\n142#1:269\n142#1:270\n142#1:271,8\n142#1:283,6\n142#1:289,6\n142#1:296,2\n142#1:301,8\n142#1:312,9\n142#1:324,8\n142#1:332,3\n142#1:279,4\n142#1:295\n142#1:298,3\n142#1:321,3\n142#1:309\n142#1:310,2\n*E\n"})
final class f extends Modifier.c implements m, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View focusedChild;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ViewTreeObserver attachedViewTreeObserver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Function1<d2.c, Unit> onEnter = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<d2.c, Unit> onExit = new b();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld2/c;", "", "a", "(Ld2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<d2.c, Unit> {
        a() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(d2.c cVar) throws KotlinNothingValueException {
            View viewG = e.g(f.this);
            if (viewG.isFocused() || viewG.hasFocus()) {
                return;
            }
            if (androidx.compose.ui.focus.f.b(viewG, androidx.compose.ui.focus.f.c(cVar.getRequestedFocusDirection()), e.f(k.q(f.this).getFocusOwner(), l.a(f.this), viewG))) {
                return;
            }
            cVar.a();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((d2.c) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld2/c;", "", "a", "(Ld2/c;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode$onExit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
    static final class b extends Lambda implements Function1<d2.c, Unit> {
        b() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(d2.c cVar) throws KotlinNothingValueException {
            View viewFindNextFocusFromRect;
            View viewG = e.g(f.this);
            if (h.isViewFocusFixEnabled) {
                if (viewG.hasFocus() || viewG.isFocused()) {
                    viewG.clearFocus();
                    return;
                }
                return;
            }
            if (viewG.hasFocus()) {
                d2.l focusOwner = k.q(f.this).getFocusOwner();
                View viewA = l.a(f.this);
                if (!(viewG instanceof ViewGroup)) {
                    if (!viewA.requestFocus()) {
                        throw new IllegalStateException("host view did not take focus");
                    }
                    return;
                }
                Rect rectF = e.f(focusOwner, viewA, viewG);
                Integer numC = androidx.compose.ui.focus.f.c(cVar.getRequestedFocusDirection());
                int iIntValue = numC != null ? numC.intValue() : 130;
                FocusFinder focusFinder = FocusFinder.getInstance();
                f fVar = f.this;
                if (fVar.getFocusedChild() != null) {
                    Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
                    viewFindNextFocusFromRect = focusFinder.findNextFocus((ViewGroup) viewA, fVar.getFocusedChild(), iIntValue);
                } else {
                    Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
                    viewFindNextFocusFromRect = focusFinder.findNextFocusFromRect((ViewGroup) viewA, rectF, iIntValue);
                }
                if (viewFindNextFocusFromRect == null || !e.d(viewG, viewFindNextFocusFromRect)) {
                    if (!viewA.requestFocus()) {
                        throw new IllegalStateException("host view did not take focus");
                    }
                } else {
                    viewFindNextFocusFromRect.requestFocus(iIntValue, rectF);
                    cVar.a();
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((d2.c) obj);
            return Unit.INSTANCE;
        }
    }

    private final FocusTargetNode M2() {
        int iA = h1.a(1024);
        if (!getNode().getIsAttached()) {
            t2.a.b("visitLocalDescendants called on an unattached node");
        }
        Modifier.c node = getNode();
        if ((node.getAggregateChildKindSet() & iA) != 0) {
            boolean z6 = false;
            for (Modifier.c child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iA) != 0) {
                    Modifier.c cVarI = child;
                    m1.c cVar = null;
                    while (cVarI != null) {
                        if (cVarI instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) cVarI;
                            if (z6) {
                                return focusTargetNode;
                            }
                            z6 = true;
                        } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                            int i6 = 0;
                            for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = delegate;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new m1.c(new Modifier.c[16], 0);
                                        }
                                        if (cVarI != null) {
                                            cVar.c(cVarI);
                                            cVarI = null;
                                        }
                                        cVar.c(delegate);
                                    }
                                }
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = k.i(cVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // d2.m
    public void I1(i focusProperties) {
        focusProperties.e(false);
        focusProperties.h(this.onEnter);
        focusProperties.l(this.onExit);
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final View getFocusedChild() {
        return this.focusedChild;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View oldFocus, View newFocus) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        if (k.p(this).getOwner() == null) {
            return;
        }
        View viewG = e.g(this);
        d2.l focusOwner = k.q(this).getFocusOwner();
        r1 r1VarQ = k.q(this);
        boolean z6 = (oldFocus == null || Intrinsics.areEqual(oldFocus, r1VarQ) || !e.d(viewG, oldFocus)) ? false : true;
        boolean z7 = (newFocus == null || Intrinsics.areEqual(newFocus, r1VarQ) || !e.d(viewG, newFocus)) ? false : true;
        if (z6 && z7) {
            this.focusedChild = newFocus;
            return;
        }
        if (z7) {
            this.focusedChild = newFocus;
            FocusTargetNode focusTargetNodeM2 = M2();
            if (focusTargetNodeM2.W0().getHasFocus()) {
                return;
            }
            q.i(focusTargetNodeM2);
            return;
        }
        if (!z6) {
            this.focusedChild = null;
            return;
        }
        this.focusedChild = null;
        if (M2().W0().isFocused()) {
            focusOwner.i(false, true, false, androidx.compose.ui.focus.d.INSTANCE.c());
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        super.v2();
        ViewTreeObserver viewTreeObserver = l.a(this).getViewTreeObserver();
        this.attachedViewTreeObserver = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        ViewTreeObserver viewTreeObserver = this.attachedViewTreeObserver;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.attachedViewTreeObserver = null;
        l.a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.focusedChild = null;
        super.w2();
    }
}
