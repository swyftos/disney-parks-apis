package androidx.compose.ui.focus;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.d1;
import z2.h1;
import z2.j0;
import z2.l1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0003\u001a'\u0010\t\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "i", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "forced", "refreshFocusEvents", "b", "(Landroidx/compose/ui/focus/FocusTargetNode;ZZ)Z", "d", "a", "Landroidx/compose/ui/focus/d;", "focusDirection", "Lh2/g;", "previouslyFocusedRect", "j", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/d;Lh2/g;)Z", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "Lg2/b;", "h", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Lg2/b;", "e", "f", "g", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusTransactions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n1#1,324:1\n1107#2:325\n1085#2,2:326\n1107#2:367\n1085#2,2:368\n1107#2:397\n1085#2,2:398\n1107#2:439\n1085#2,2:440\n1107#2:527\n1085#2,2:528\n118#3:328\n118#3:400\n118#3:486\n248#4,5:329\n91#4:334\n92#4,8:339\n450#4,6:347\n460#4,2:354\n462#4,8:359\n470#4,9:370\n479#4,8:382\n101#4,7:390\n248#4,5:401\n91#4:406\n92#4,8:411\n450#4,6:419\n460#4,2:426\n462#4,8:431\n470#4,9:442\n479#4,8:454\n101#4,7:462\n278#4:487\n248#4,5:488\n91#4:493\n92#4,8:498\n450#4,5:506\n279#4:511\n455#4:512\n460#4,2:514\n462#4,8:519\n470#4,9:530\n479#4,8:542\n101#4,7:550\n281#4:557\n57#5,4:335\n57#5,4:407\n57#5,4:494\n247#6:353\n247#6:425\n247#6:513\n240#7,3:356\n243#7,3:379\n240#7,3:428\n243#7,3:451\n240#7,3:516\n243#7,3:539\n448#8,8:469\n448#8,8:477\n1#9:485\n221#10,4:558\n194#10,8:562\n226#10:570\n202#10,4:571\n227#10,3:575\n245#10,4:578\n194#10,8:582\n250#10:590\n202#10,4:591\n251#10,3:595\n*S KotlinDebug\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n*L\n67#1:325\n67#1:326,2\n68#1:367\n68#1:368,2\n75#1:397\n75#1:398,2\n76#1:439\n76#1:440,2\n280#1:527\n280#1:528,2\n68#1:328\n76#1:400\n280#1:486\n68#1:329,5\n68#1:334\n68#1:339,8\n68#1:347,6\n68#1:354,2\n68#1:359,8\n68#1:370,9\n68#1:382,8\n68#1:390,7\n76#1:401,5\n76#1:406\n76#1:411,8\n76#1:419,6\n76#1:426,2\n76#1:431,8\n76#1:442,9\n76#1:454,8\n76#1:462,7\n280#1:487\n280#1:488,5\n280#1:493\n280#1:498,8\n280#1:506,5\n280#1:511\n280#1:512\n280#1:514,2\n280#1:519,8\n280#1:530,9\n280#1:542,8\n280#1:550,7\n280#1:557\n68#1:335,4\n76#1:407,4\n280#1:494,4\n68#1:353\n76#1:425\n280#1:513\n68#1:356,3\n68#1:379,3\n76#1:428,3\n76#1:451,3\n280#1:516,3\n280#1:539,3\n94#1:469,8\n105#1:477,8\n308#1:558,4\n308#1:562,8\n308#1:570\n308#1:571,4\n308#1:575,3\n318#1:578,4\n318#1:582,8\n318#1:590\n318#1:591,4\n318#1:595,3\n*E\n"})
public final class q {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5026a;

        static {
            int[] iArr = new int[g2.r.values().length];
            try {
                iArr[g2.r.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g2.r.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g2.r.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g2.r.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f5026a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f5027l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FocusTargetNode focusTargetNode) {
            super(0);
            this.f5027l = focusTargetNode;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke() throws KotlinNothingValueException {
            m18invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m18invoke() throws KotlinNothingValueException {
            this.f5027l.R2();
        }
    }

    private static final boolean a(FocusTargetNode focusTargetNode, boolean z5, boolean z6) {
        FocusTargetNode focusTargetNodeF = r.f(focusTargetNode);
        if (focusTargetNodeF != null) {
            return b(focusTargetNodeF, z5, z6);
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean b(@NotNull FocusTargetNode focusTargetNode, boolean z5, boolean z6) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        int i6 = a.f5026a[focusTargetNode.Z0().ordinal()];
        if (i6 == 1) {
            z2.k.q(focusTargetNode).getFocusOwner().m(null);
            if (z6) {
                focusTargetNode.Q2(g2.r.Active, g2.r.Inactive);
            }
            return true;
        }
        if (i6 == 2) {
            if (z5) {
                z2.k.q(focusTargetNode).getFocusOwner().m(null);
                if (z6) {
                    focusTargetNode.Q2(g2.r.Captured, g2.r.Inactive);
                }
            }
            return z5;
        }
        if (i6 != 3) {
            if (i6 == 4) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!a(focusTargetNode, z5, z6)) {
            return false;
        }
        if (z6) {
            focusTargetNode.Q2(g2.r.ActiveParent, g2.r.Inactive);
        }
        return true;
    }

    public static /* synthetic */ boolean c(FocusTargetNode focusTargetNode, boolean z5, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        return b(focusTargetNode, z5, z6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean d(FocusTargetNode focusTargetNode) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        l1.a(focusTargetNode, new b(focusTargetNode));
        int i6 = a.f5026a[focusTargetNode.Z0().ordinal()];
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3 && i6 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            z2.k.q(focusTargetNode).getFocusOwner().m(focusTargetNode);
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final g2.b e(@NotNull FocusTargetNode focusTargetNode, int i6) throws NoWhenBranchMatchedException {
        int i7 = a.f5026a[focusTargetNode.Z0().ordinal()];
        if (i7 != 1) {
            if (i7 == 2) {
                return g2.b.Cancelled;
            }
            if (i7 == 3) {
                g2.b bVarE = e(l(focusTargetNode), i6);
                if (bVarE == g2.b.None) {
                    bVarE = null;
                }
                return bVarE == null ? g(focusTargetNode, i6) : bVarE;
            }
            if (i7 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return g2.b.None;
    }

    private static final g2.b f(FocusTargetNode focusTargetNode, int i6) {
        if (!focusTargetNode.isProcessingCustomEnter) {
            focusTargetNode.isProcessingCustomEnter = true;
            try {
                i iVarR2 = focusTargetNode.R2();
                g2.a aVar = new g2.a(i6, null);
                g2.l focusOwner = z2.k.q(focusTargetNode).getFocusOwner();
                FocusTargetNode focusTargetNodeD = focusOwner.getActiveFocusTargetNode();
                iVarR2.j().invoke(aVar);
                FocusTargetNode focusTargetNodeD2 = focusOwner.getActiveFocusTargetNode();
                if (aVar.getIsCanceled()) {
                    k.Companion companion = k.INSTANCE;
                    k kVarA = companion.a();
                    if (kVarA == companion.a()) {
                        return g2.b.Cancelled;
                    }
                    if (kVarA == companion.c()) {
                        return g2.b.Redirected;
                    }
                    return k.g(kVarA, 0, 1, null) ? g2.b.Redirected : g2.b.RedirectCancelled;
                }
                if (focusTargetNodeD != focusTargetNodeD2 && focusTargetNodeD2 != null) {
                    k.Companion companion2 = k.INSTANCE;
                    k kVarC = companion2.c();
                    if (kVarC == companion2.a()) {
                        return g2.b.Cancelled;
                    }
                    if (kVarC == companion2.c()) {
                        return g2.b.Redirected;
                    }
                    return k.g(kVarC, 0, 1, null) ? g2.b.Redirected : g2.b.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomEnter = false;
            }
        }
        return g2.b.None;
    }

    private static final g2.b g(FocusTargetNode focusTargetNode, int i6) {
        if (!focusTargetNode.isProcessingCustomExit) {
            focusTargetNode.isProcessingCustomExit = true;
            try {
                i iVarR2 = focusTargetNode.R2();
                g2.a aVar = new g2.a(i6, null);
                g2.l focusOwner = z2.k.q(focusTargetNode).getFocusOwner();
                FocusTargetNode focusTargetNodeD = focusOwner.getActiveFocusTargetNode();
                iVarR2.k().invoke(aVar);
                FocusTargetNode focusTargetNodeD2 = focusOwner.getActiveFocusTargetNode();
                if (aVar.getIsCanceled()) {
                    k.Companion companion = k.INSTANCE;
                    k kVarA = companion.a();
                    if (kVarA == companion.a()) {
                        return g2.b.Cancelled;
                    }
                    if (kVarA == companion.c()) {
                        return g2.b.Redirected;
                    }
                    return k.g(kVarA, 0, 1, null) ? g2.b.Redirected : g2.b.RedirectCancelled;
                }
                if (focusTargetNodeD != focusTargetNodeD2 && focusTargetNodeD2 != null) {
                    k.Companion companion2 = k.INSTANCE;
                    k kVarC = companion2.c();
                    if (kVarC == companion2.a()) {
                        return g2.b.Cancelled;
                    }
                    if (kVarC == companion2.c()) {
                        return g2.b.Redirected;
                    }
                    return k.g(kVarC, 0, 1, null) ? g2.b.Redirected : g2.b.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomExit = false;
            }
        }
        return g2.b.None;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final g2.b h(@NotNull FocusTargetNode focusTargetNode, int i6) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        androidx.compose.ui.e.c cVarI;
        d1 nodes;
        int i7 = a.f5026a[focusTargetNode.Z0().ordinal()];
        if (i7 == 1 || i7 == 2) {
            return g2.b.None;
        }
        if (i7 == 3) {
            return e(l(focusTargetNode), i6);
        }
        if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = focusTargetNode.getNode().getParent();
        j0 j0VarP = z2.k.p(focusTargetNode);
        loop0: while (true) {
            if (j0VarP == null) {
                cVarI = null;
                break;
            }
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        cVarI = parent;
                        p1.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i8 = 0;
                                for (androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i8++;
                                        if (i8 == 1) {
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
                                if (i8 == 1) {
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
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
        if (focusTargetNode2 == null) {
            return g2.b.None;
        }
        int i9 = a.f5026a[focusTargetNode2.Z0().ordinal()];
        if (i9 == 1) {
            return f(focusTargetNode2, i6);
        }
        if (i9 == 2) {
            return g2.b.Cancelled;
        }
        if (i9 == 3) {
            return h(focusTargetNode2, i6);
        }
        if (i9 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        g2.b bVarH = h(focusTargetNode2, i6);
        g2.b bVar = bVarH != g2.b.None ? bVarH : null;
        return bVar == null ? f(focusTargetNode2, i6) : bVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean i(@NotNull FocusTargetNode focusTargetNode) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        p1.c cVar;
        int i6;
        d1 nodes;
        d1 nodes2;
        g2.l focusOwner = z2.k.q(focusTargetNode).getFocusOwner();
        FocusTargetNode focusTargetNodeD = focusOwner.getActiveFocusTargetNode();
        g2.r rVarZ0 = focusTargetNode.Z0();
        int i7 = 1;
        if (focusTargetNodeD == focusTargetNode) {
            focusTargetNode.Q2(rVarZ0, rVarZ0);
            return true;
        }
        p1.c cVar2 = null;
        int i8 = 0;
        if (focusTargetNodeD == null && !k(focusTargetNode, null, null, 3, null)) {
            return false;
        }
        int i9 = 1024;
        int i10 = 16;
        if (focusTargetNodeD != null) {
            cVar = new p1.c(new FocusTargetNode[16], 0);
            int iA = h1.a(1024);
            if (!focusTargetNodeD.getNode().getIsAttached()) {
                w2.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c parent = focusTargetNodeD.getNode().getParent();
            j0 j0VarP = z2.k.p(focusTargetNodeD);
            while (j0VarP != null) {
                if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA) != 0) {
                            p1.c cVar3 = cVar2;
                            androidx.compose.ui.e.c cVarI = parent;
                            while (cVarI != null) {
                                i9 = i9;
                                if (cVarI instanceof FocusTargetNode) {
                                    cVar.d((FocusTargetNode) cVarI);
                                } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                    androidx.compose.ui.e.c delegate = ((z2.m) cVarI).getDelegate();
                                    int i11 = 0;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == i7) {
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
                                        delegate = delegate.getChild();
                                        i7 = 1;
                                    }
                                    if (i11 == i7) {
                                    }
                                }
                                cVarI = z2.k.i(cVar3);
                                i7 = 1;
                            }
                        }
                        parent = parent.getParent();
                        i9 = i9;
                        i7 = 1;
                        cVar2 = null;
                    }
                }
                int i12 = i9;
                j0VarP = j0VarP.A0();
                parent = (j0VarP == null || (nodes2 = j0VarP.getNodes()) == null) ? null : nodes2.getTail();
                i9 = i12;
                i7 = 1;
                cVar2 = null;
            }
        } else {
            cVar = null;
        }
        int i13 = i9;
        p1.c cVar4 = new p1.c(new FocusTargetNode[16], 0);
        int iA2 = h1.a(i13);
        if (!focusTargetNode.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent2 = focusTargetNode.getNode().getParent();
        j0 j0VarP2 = z2.k.p(focusTargetNode);
        int i14 = 1;
        while (j0VarP2 != null) {
            if ((j0VarP2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                while (parent2 != null) {
                    if ((parent2.getKindSet() & iA2) != 0) {
                        androidx.compose.ui.e.c cVarI2 = parent2;
                        p1.c cVar5 = null;
                        while (cVarI2 != null) {
                            if (cVarI2 instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI2;
                                Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.s(focusTargetNode2)) : null;
                                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                    cVar4.d(focusTargetNode2);
                                }
                                if (focusTargetNode2 == focusTargetNodeD) {
                                    i14 = i8;
                                }
                            } else {
                                if ((cVarI2.getKindSet() & iA2) != 0 && (cVarI2 instanceof z2.m)) {
                                    androidx.compose.ui.e.c delegate2 = ((z2.m) cVarI2).getDelegate();
                                    int i15 = i8;
                                    while (delegate2 != null) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                cVarI2 = delegate2;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new p1.c(new androidx.compose.ui.e.c[i10], 0);
                                                }
                                                if (cVarI2 != null) {
                                                    cVar5.d(cVarI2);
                                                    cVarI2 = null;
                                                }
                                                cVar5.d(delegate2);
                                            }
                                        }
                                        delegate2 = delegate2.getChild();
                                        i10 = 16;
                                    }
                                    if (i15 == 1) {
                                    }
                                }
                                i8 = 0;
                                i10 = 16;
                            }
                            cVarI2 = z2.k.i(cVar5);
                            i8 = 0;
                            i10 = 16;
                        }
                    }
                    parent2 = parent2.getParent();
                    i8 = 0;
                    i10 = 16;
                }
            }
            j0VarP2 = j0VarP2.A0();
            parent2 = (j0VarP2 == null || (nodes = j0VarP2.getNodes()) == null) ? null : nodes.getTail();
            i8 = 0;
            i10 = 16;
        }
        if (i14 == 0 || focusTargetNodeD == null) {
            i6 = 1;
        } else {
            i6 = 1;
            if (!c(focusTargetNodeD, false, true, 1, null)) {
                return false;
            }
        }
        d(focusTargetNode);
        if (cVar != null) {
            int size = cVar.getSize() - i6;
            Object[] objArr = cVar.content;
            if (size < objArr.length) {
                while (size >= 0) {
                    FocusTargetNode focusTargetNode3 = (FocusTargetNode) objArr[size];
                    if (focusOwner.getActiveFocusTargetNode() != focusTargetNode) {
                        return false;
                    }
                    focusTargetNode3.Q2(g2.r.ActiveParent, g2.r.Inactive);
                    size--;
                }
            }
        }
        int size2 = cVar4.getSize() - 1;
        Object[] objArr2 = cVar4.content;
        if (size2 < objArr2.length) {
            while (size2 >= 0) {
                FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr2[size2];
                if (focusOwner.getActiveFocusTargetNode() != focusTargetNode) {
                    return false;
                }
                focusTargetNode4.Q2(focusTargetNode4 == focusTargetNodeD ? g2.r.Active : g2.r.Inactive, g2.r.ActiveParent);
                size2--;
            }
        }
        if (focusOwner.getActiveFocusTargetNode() != focusTargetNode) {
            return false;
        }
        focusTargetNode.Q2(rVarZ0, g2.r.Active);
        if (focusOwner.getActiveFocusTargetNode() != focusTargetNode) {
            return false;
        }
        if (!b2.h.isViewFocusFixEnabled || z2.k.p(focusTargetNode).Z() != null) {
            return true;
        }
        j(focusTargetNode, d.i(d.INSTANCE.e()), null);
        return true;
    }

    private static final boolean j(FocusTargetNode focusTargetNode, d dVar, h2.g gVar) {
        return z2.k.q(focusTargetNode).getFocusOwner().a(dVar, gVar);
    }

    static /* synthetic */ boolean k(FocusTargetNode focusTargetNode, d dVar, h2.g gVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            dVar = null;
        }
        if ((i6 & 2) != 0) {
            gVar = null;
        }
        return j(focusTargetNode, dVar, gVar);
    }

    private static final FocusTargetNode l(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeF = r.f(focusTargetNode);
        if (focusTargetNodeF != null) {
            return focusTargetNodeF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
