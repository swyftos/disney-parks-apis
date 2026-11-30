package androidx.compose.ui.focus;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import z2.d1;
import z2.h1;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a/\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a7\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a'\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a'\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/d;", "direction", "Lkotlin/Function1;", "", "onFound", "f", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;Lkotlin/jvm/functions/Function1;)Z", "b", "focusedItem", "d", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "i", "h", "g", "e", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,272:1\n194#1,2:350\n196#1,2:353\n199#1,5:356\n209#1,2:361\n211#1,2:364\n214#1,5:367\n1085#2,2:273\n1107#2:288\n1085#2,2:372\n1107#2:386\n1085#2,2:454\n1107#2:468\n1107#2:579\n1085#2,2:580\n1#3:275\n118#4:276\n118#4:374\n118#4:456\n118#4:538\n284#5,5:277\n149#5:282\n150#5:287\n151#5,3:289\n154#5:293\n155#5,9:295\n450#5,6:304\n460#5,2:311\n462#5,17:316\n479#5,8:336\n164#5,6:344\n284#5,5:375\n149#5:380\n150#5:385\n151#5,3:387\n154#5:391\n155#5,9:393\n450#5,6:402\n460#5,2:409\n462#5,17:414\n479#5,8:434\n164#5,6:442\n284#5,5:457\n149#5:462\n150#5:467\n151#5,3:469\n154#5:473\n155#5,9:475\n450#5,6:484\n460#5,2:491\n462#5,17:496\n479#5,8:516\n164#5,6:524\n278#5:539\n248#5,5:540\n91#5:545\n92#5,8:550\n450#5,5:558\n279#5:563\n455#5:564\n460#5,2:566\n462#5,8:571\n470#5,9:582\n479#5,8:594\n101#5,7:602\n281#5:609\n57#6,4:283\n57#6,4:381\n57#6,4:463\n57#6,4:546\n519#7:292\n44#7:294\n48#7:352\n472#7:355\n48#7:363\n472#7:366\n519#7:390\n44#7:392\n195#7,6:448\n519#7:472\n44#7:474\n448#7,8:530\n48#7:610\n472#7:611\n472#7:612\n48#7:613\n472#7:614\n472#7:615\n247#8:310\n247#8:408\n247#8:490\n247#8:565\n240#9,3:313\n243#9,3:333\n240#9,3:411\n243#9,3:431\n240#9,3:493\n243#9,3:513\n240#9,3:568\n243#9,3:591\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n*L\n145#1:350,2\n145#1:353,2\n145#1:356,5\n149#1:361,2\n149#1:364,2\n149#1:367,5\n141#1:273,2\n141#1:288\n169#1:372,2\n169#1:386\n178#1:454,2\n178#1:468\n188#1:579\n188#1:580,2\n141#1:276\n169#1:374\n178#1:456\n188#1:538\n141#1:277,5\n141#1:282\n141#1:287\n141#1:289,3\n141#1:293\n141#1:295,9\n141#1:304,6\n141#1:311,2\n141#1:316,17\n141#1:336,8\n141#1:344,6\n169#1:375,5\n169#1:380\n169#1:385\n169#1:387,3\n169#1:391\n169#1:393,9\n169#1:402,6\n169#1:409,2\n169#1:414,17\n169#1:434,8\n169#1:442,6\n178#1:457,5\n178#1:462\n178#1:467\n178#1:469,3\n178#1:473\n178#1:475,9\n178#1:484,6\n178#1:491,2\n178#1:496,17\n178#1:516,8\n178#1:524,6\n188#1:539\n188#1:540,5\n188#1:545\n188#1:550,8\n188#1:558,5\n188#1:563\n188#1:564\n188#1:566,2\n188#1:571,8\n188#1:582,9\n188#1:594,8\n188#1:602,7\n188#1:609\n141#1:283,4\n169#1:381,4\n178#1:463,4\n188#1:546,4\n141#1:292\n141#1:294\n145#1:352\n145#1:355\n149#1:363\n149#1:366\n169#1:390\n169#1:392\n171#1:448,6\n178#1:472\n178#1:474\n180#1:530,8\n195#1:610\n197#1:611\n199#1:612\n210#1:613\n212#1:614\n214#1:615\n141#1:310\n169#1:408\n178#1:490\n188#1:565\n141#1:313,3\n141#1:333,3\n169#1:411,3\n169#1:431,3\n178#1:493,3\n178#1:513,3\n188#1:568,3\n188#1:591,3\n*E\n"})
public final class u {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5035a;

        static {
            int[] iArr = new int[g2.r.values().length];
            try {
                iArr[g2.r.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g2.r.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g2.r.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g2.r.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f5035a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx2/e$a;", "", "a", "(Lx2/e$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<x2.e.a, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f5036l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f5037p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f5038q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f5039r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<FocusTargetNode, Boolean> f5040s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, FocusTargetNode focusTargetNode3, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f5036l = focusTargetNode;
            this.f5037p = focusTargetNode2;
            this.f5038q = focusTargetNode3;
            this.f5039r = i6;
            this.f5040s = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(x2.e.a aVar) {
            if (this.f5036l != z2.k.q(this.f5037p).getFocusOwner().getActiveFocusTargetNode()) {
                return Boolean.TRUE;
            }
            boolean zI = u.i(this.f5037p, this.f5038q, this.f5039r, this.f5040s);
            Boolean boolValueOf = Boolean.valueOf(zI);
            if (zI || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean b(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        g2.r rVarZ0 = focusTargetNode.Z0();
        int[] iArr = a.f5035a;
        int i6 = iArr[rVarZ0.ordinal()];
        if (i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                return g(focusTargetNode, function1);
            }
            if (i6 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!g(focusTargetNode, function1)) {
                if (!(focusTargetNode.R2().getCanFocus() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        FocusTargetNode focusTargetNodeF = r.f(focusTargetNode);
        if (focusTargetNodeF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i7 = iArr[focusTargetNodeF.Z0().ordinal()];
        if (i7 == 1) {
            return b(focusTargetNodeF, function1) || d(focusTargetNode, focusTargetNodeF, d.INSTANCE.f(), function1) || (focusTargetNodeF.R2().getCanFocus() && ((Boolean) function1.invoke(focusTargetNodeF)).booleanValue());
        }
        if (i7 == 2 || i7 == 3) {
            return d(focusTargetNode, focusTargetNodeF, d.INSTANCE.f(), function1);
        }
        if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean c(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) throws NoWhenBranchMatchedException {
        int i6 = a.f5035a[focusTargetNode.Z0().ordinal()];
        if (i6 == 1) {
            FocusTargetNode focusTargetNodeF = r.f(focusTargetNode);
            if (focusTargetNodeF != null) {
                return c(focusTargetNodeF, function1) || d(focusTargetNode, focusTargetNodeF, d.INSTANCE.e(), function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i6 == 2 || i6 == 3) {
            return h(focusTargetNode, function1);
        }
        if (i6 == 4) {
            return focusTargetNode.R2().getCanFocus() ? ((Boolean) function1.invoke(focusTargetNode)).booleanValue() : h(focusTargetNode, function1);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final boolean d(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
        if (i(focusTargetNode, focusTargetNode2, i6, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(focusTargetNode, i6, new b(z2.k.q(focusTargetNode).getFocusOwner().getActiveFocusTargetNode(), focusTargetNode, focusTargetNode2, i6, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final boolean e(FocusTargetNode focusTargetNode) throws KotlinNothingValueException {
        androidx.compose.ui.e.c cVar;
        d1 nodes;
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = focusTargetNode.getNode().getParent();
        j0 j0VarP = z2.k.p(focusTargetNode);
        loop0: while (true) {
            cVar = null;
            if (j0VarP == null) {
                break;
            }
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        androidx.compose.ui.e.c cVarI = parent;
                        p1.c cVar2 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                cVar = cVarI;
                                break loop0;
                            }
                            if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i6 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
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
                                if (i6 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar2);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        return cVar == null;
    }

    public static final boolean f(@NotNull FocusTargetNode focusTargetNode, int i6, @NotNull Function1<? super FocusTargetNode, Boolean> function1) {
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.e())) {
            return c(focusTargetNode, function1);
        }
        if (d.l(i6, companion.f())) {
            return b(focusTargetNode, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean g(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        p1.c cVar = new p1.c(new FocusTargetNode[16], 0);
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = focusTargetNode.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar2, focusTargetNode.getNode(), false);
        } else {
            cVar2.d(child);
        }
        while (cVar2.getSize() != 0) {
            androidx.compose.ui.e.c cVarI = (androidx.compose.ui.e.c) cVar2.u(cVar2.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                z2.k.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        p1.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                cVar.d((FocusTargetNode) cVarI);
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i6 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.d(delegate);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
        cVar.A(t.f5034a);
        int size = cVar.getSize() - 1;
        Object[] objArr = cVar.content;
        if (size < objArr.length) {
            while (size >= 0) {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[size];
                if (r.g(focusTargetNode2) && b(focusTargetNode2, function1)) {
                    return true;
                }
                size--;
            }
        }
        return false;
    }

    private static final boolean h(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        p1.c cVar = new p1.c(new FocusTargetNode[16], 0);
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = focusTargetNode.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar2, focusTargetNode.getNode(), false);
        } else {
            cVar2.d(child);
        }
        while (cVar2.getSize() != 0) {
            androidx.compose.ui.e.c cVarI = (androidx.compose.ui.e.c) cVar2.u(cVar2.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                z2.k.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        p1.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                cVar.d((FocusTargetNode) cVarI);
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i6 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.d(delegate);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
        cVar.A(t.f5034a);
        Object[] objArr = cVar.content;
        int size = cVar.getSize();
        for (int i7 = 0; i7 < size; i7++) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i7];
            if (r.g(focusTargetNode2) && c(focusTargetNode2, function1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
        if (focusTargetNode.Z0() != g2.r.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        p1.c cVar = new p1.c(new FocusTargetNode[16], 0);
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = focusTargetNode.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar2, focusTargetNode.getNode(), false);
        } else {
            cVar2.d(child);
        }
        while (cVar2.getSize() != 0) {
            androidx.compose.ui.e.c cVarI = (androidx.compose.ui.e.c) cVar2.u(cVar2.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                z2.k.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        p1.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                cVar.d((FocusTargetNode) cVarI);
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i7 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.d(delegate);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
        cVar.A(t.f5034a);
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.e())) {
            IntRange intRangeUntil = RangesKt.until(0, cVar.getSize());
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                boolean z5 = false;
                while (true) {
                    if (z5) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) cVar.content[first];
                        if (r.g(focusTargetNode3) && c(focusTargetNode3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(cVar.content[first], focusTargetNode2)) {
                        z5 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!d.l(i6, companion.f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            IntRange intRangeUntil2 = RangesKt.until(0, cVar.getSize());
            int first2 = intRangeUntil2.getFirst();
            int last2 = intRangeUntil2.getLast();
            if (first2 <= last2) {
                boolean z6 = false;
                while (true) {
                    if (z6) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) cVar.content[last2];
                        if (r.g(focusTargetNode4) && b(focusTargetNode4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(cVar.content[last2], focusTargetNode2)) {
                        z6 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (d.l(i6, d.INSTANCE.e()) || !focusTargetNode.R2().getCanFocus() || e(focusTargetNode)) {
            return false;
        }
        return ((Boolean) function1.invoke(focusTargetNode)).booleanValue();
    }
}
