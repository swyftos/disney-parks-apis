package androidx.compose.ui.focus;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.d1;
import z2.f1;
import z2.h1;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/d;", "focusDirection", "Lx3/t;", "layoutDirection", "Landroidx/compose/ui/focus/k;", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;ILx3/t;)Landroidx/compose/ui/focus/k;", "Lh2/g;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;ILx3/t;Lh2/g;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "d", "(Landroidx/compose/ui/focus/FocusTargetNode;)Lh2/g;", "b", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "c", "g", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "isEligibleForFocusSearch", "f", "activeChild", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,180:1\n1#2:181\n118#3:182\n118#3:258\n284#4,5:183\n149#4:188\n150#4:193\n151#4,3:197\n154#4:201\n155#4,9:203\n450#4,6:212\n460#4,2:219\n462#4,17:224\n479#4,8:244\n164#4,6:252\n248#4,5:259\n91#4:264\n92#4,8:269\n450#4,6:277\n460#4,2:284\n462#4,8:289\n470#4,9:300\n479#4,8:312\n101#4,7:320\n57#5,4:189\n57#5,4:265\n1107#6:194\n1085#6,2:195\n1107#6:297\n1085#6,2:298\n519#7:200\n44#7:202\n247#8:218\n247#8:283\n240#9,3:221\n243#9,3:241\n240#9,3:286\n243#9,3:309\n*S KotlinDebug\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n*L\n158#1:182\n177#1:258\n158#1:183,5\n158#1:188\n158#1:193\n158#1:197,3\n158#1:201\n158#1:203,9\n158#1:212,6\n158#1:219,2\n158#1:224,17\n158#1:244,8\n158#1:252,6\n177#1:259,5\n177#1:264\n177#1:269,8\n177#1:277,6\n177#1:284,2\n177#1:289,8\n177#1:300,9\n177#1:312,8\n177#1:320,7\n158#1:189,4\n177#1:265,4\n158#1:194\n158#1:195,2\n177#1:297\n177#1:298,2\n158#1:200\n158#1:202\n158#1:218\n177#1:283\n158#1:221,3\n158#1:241,3\n177#1:286,3\n177#1:309,3\n*E\n"})
public final class r {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5029b;

        static {
            int[] iArr = new int[x3.t.values().length];
            try {
                iArr[x3.t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x3.t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5028a = iArr;
            int[] iArr2 = new int[g2.r.values().length];
            try {
                iArr2[g2.r.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[g2.r.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[g2.r.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[g2.r.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f5029b = iArr2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final k a(@NotNull FocusTargetNode focusTargetNode, int i6, @NotNull x3.t tVar) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        k end;
        k kVar;
        k start;
        i iVarR2 = focusTargetNode.R2();
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.e())) {
            return iVarR2.getNext();
        }
        if (d.l(i6, companion.f())) {
            return iVarR2.getPrevious();
        }
        if (d.l(i6, companion.h())) {
            return iVarR2.getUp();
        }
        if (d.l(i6, companion.a())) {
            return iVarR2.getDown();
        }
        if (d.l(i6, companion.d())) {
            int i7 = a.f5028a[tVar.ordinal()];
            if (i7 == 1) {
                start = iVarR2.getStart();
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = iVarR2.getEnd();
            }
            kVar = start != k.INSTANCE.b() ? start : null;
            return kVar == null ? iVarR2.getLeft() : kVar;
        }
        if (d.l(i6, companion.g())) {
            int i8 = a.f5028a[tVar.ordinal()];
            if (i8 == 1) {
                end = iVarR2.getEnd();
            } else {
                if (i8 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                end = iVarR2.getStart();
            }
            kVar = end != k.INSTANCE.b() ? end : null;
            return kVar == null ? iVarR2.getRight() : kVar;
        }
        if (!d.l(i6, companion.b()) && !d.l(i6, companion.c())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        g2.a aVar = new g2.a(i6, null);
        g2.l focusOwner = z2.k.q(focusTargetNode).getFocusOwner();
        FocusTargetNode focusTargetNodeD = focusOwner.d();
        if (d.l(i6, companion.b())) {
            iVarR2.j().invoke(aVar);
        } else {
            iVarR2.k().invoke(aVar);
        }
        if (aVar.getIsCanceled()) {
            return k.INSTANCE.a();
        }
        return focusTargetNodeD != focusOwner.d() ? k.INSTANCE.c() : k.INSTANCE.b();
    }

    @Nullable
    public static final FocusTargetNode b(@NotNull FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeD = z2.k.q(focusTargetNode).getFocusOwner().d();
        if (focusTargetNodeD == null || !focusTargetNodeD.getIsAttached()) {
            return null;
        }
        return focusTargetNodeD;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final FocusTargetNode c(FocusTargetNode focusTargetNode) throws KotlinNothingValueException {
        d1 nodes;
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = focusTargetNode.getNode().getParent();
        j0 j0VarP = z2.k.p(focusTargetNode);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        androidx.compose.ui.e.c cVarI = parent;
                        p1.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
                                if (focusTargetNode2.R2().getCanFocus()) {
                                    return focusTargetNode2;
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i6 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar.d(delegate);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    @NotNull
    public static final h2.g d(@NotNull FocusTargetNode focusTargetNode) {
        h2.g gVarM;
        f1 coordinator = focusTargetNode.getCoordinator();
        return (coordinator == null || (gVarM = x2.s.d(coordinator).M(coordinator, false)) == null) ? h2.g.INSTANCE.a() : gVarM;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final Boolean e(@NotNull FocusTargetNode focusTargetNode, int i6, @NotNull x3.t tVar, @Nullable h2.g gVar, @NotNull Function1<? super FocusTargetNode, Boolean> function1) throws NoWhenBranchMatchedException {
        int iG;
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.e()) || d.l(i6, companion.f())) {
            return Boolean.valueOf(u.f(focusTargetNode, i6, function1));
        }
        if (d.l(i6, companion.d()) || d.l(i6, companion.g()) || d.l(i6, companion.h()) || d.l(i6, companion.a())) {
            return v.t(focusTargetNode, i6, gVar, function1);
        }
        if (!d.l(i6, companion.b())) {
            if (d.l(i6, companion.c())) {
                FocusTargetNode focusTargetNodeB = b(focusTargetNode);
                FocusTargetNode focusTargetNodeC = focusTargetNodeB != null ? c(focusTargetNodeB) : null;
                return Boolean.valueOf((focusTargetNodeC == null || Intrinsics.areEqual(focusTargetNodeC, focusTargetNode)) ? false : ((Boolean) function1.invoke(focusTargetNodeC)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) d.n(i6))).toString());
        }
        int i7 = a.f5028a[tVar.ordinal()];
        if (i7 == 1) {
            iG = companion.g();
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iG = companion.d();
        }
        FocusTargetNode focusTargetNodeB2 = b(focusTargetNode);
        if (focusTargetNodeB2 != null) {
            return v.t(focusTargetNodeB2, iG, gVar, function1);
        }
        return null;
    }

    @Nullable
    public static final FocusTargetNode f(@NotNull FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.getNode().getIsAttached()) {
            return null;
        }
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = focusTargetNode.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar, focusTargetNode.getNode(), false);
        } else {
            cVar.d(child);
        }
        while (cVar.getSize() != 0) {
            androidx.compose.ui.e.c cVarI = (androidx.compose.ui.e.c) cVar.u(cVar.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                z2.k.c(cVar, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        p1.c cVar2 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
                                if (focusTargetNode2.getNode().getIsAttached()) {
                                    int i6 = a.f5029b[focusTargetNode2.Z0().ordinal()];
                                    if (i6 == 1 || i6 == 2 || i6 == 3) {
                                        return focusTargetNode2;
                                    }
                                    if (i6 != 4) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i7 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar2.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar2.d(delegate);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar2);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
        return null;
    }

    public static final boolean g(@NotNull FocusTargetNode focusTargetNode) {
        j0 layoutNode;
        f1 coordinator;
        j0 layoutNode2;
        f1 coordinator2 = focusTargetNode.getCoordinator();
        return (coordinator2 == null || (layoutNode = coordinator2.getLayoutNode()) == null || !layoutNode.v() || (coordinator = focusTargetNode.getCoordinator()) == null || (layoutNode2 = coordinator.getLayoutNode()) == null || !layoutNode2.t()) ? false : true;
    }
}
