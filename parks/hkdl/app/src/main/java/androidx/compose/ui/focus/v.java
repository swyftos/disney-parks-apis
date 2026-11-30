package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.h1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\u001a;\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/d;", "direction", "Le2/g;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "t", "(Landroidx/compose/ui/focus/FocusTargetNode;ILe2/g;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "k", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "focusedItem", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;Le2/g;ILkotlin/jvm/functions/Function1;)Z", "r", "Lw2/j;", "Lm1/c;", "accessibleChildren", "", "i", "(Lw2/j;Lm1/c;)V", "focusRect", "j", "(Lm1/c;Le2/g;I)Landroidx/compose/ui/focus/FocusTargetNode;", "proposedCandidate", "currentCandidate", "focusedRect", "m", "(Le2/g;Le2/g;Le2/g;I)Z", "source", "rect1", "rect2", "c", "s", "(Le2/g;)Le2/g;", "h", "b", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwoDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 10 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,430:1\n1085#2,2:431\n1085#2,2:437\n1107#2:451\n1085#2,2:452\n1107#2:528\n1085#2,2:529\n340#3:433\n516#3:434\n472#3:435\n519#3:457\n44#3:459\n519#3:515\n519#3:534\n44#3:536\n424#3,8:596\n1#4:436\n118#5:439\n118#5:516\n284#6,5:440\n149#6:445\n150#6:450\n151#6,3:454\n154#6:458\n155#6,9:460\n450#6,6:469\n460#6,2:476\n462#6,17:481\n479#6,8:501\n164#6,6:509\n284#6,5:517\n149#6:522\n150#6:527\n151#6,3:531\n154#6:535\n155#6,9:537\n450#6,6:546\n460#6,2:553\n462#6,17:558\n479#6,8:578\n164#6,6:586\n57#7,4:446\n57#7,4:523\n247#8:475\n247#8:552\n240#9,3:478\n243#9,3:498\n240#9,3:555\n243#9,3:575\n57#10:592\n57#10:593\n62#10:594\n62#10:595\n62#10:605\n57#10:606\n69#11:604\n69#11:607\n69#11:608\n*S KotlinDebug\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n*L\n125#1:431,2\n192#1:437,2\n193#1:451\n193#1:452,2\n222#1:528\n222#1:529,2\n130#1:433\n130#1:434\n130#1:435\n193#1:457\n193#1:459\n199#1:515\n222#1:534\n222#1:536\n254#1:596,8\n193#1:439\n222#1:516\n193#1:440,5\n193#1:445\n193#1:450\n193#1:454,3\n193#1:458\n193#1:460,9\n193#1:469,6\n193#1:476,2\n193#1:481,17\n193#1:501,8\n193#1:509,6\n222#1:517,5\n222#1:522\n222#1:527\n222#1:531,3\n222#1:535\n222#1:537,9\n222#1:546,6\n222#1:553,2\n222#1:558,17\n222#1:578,8\n222#1:586,6\n193#1:446,4\n222#1:523,4\n193#1:475\n222#1:552\n193#1:478,3\n193#1:498,3\n222#1:555,3\n222#1:575,3\n246#1:592\n247#1:593\n248#1:594\n249#1:595\n313#1:605\n316#1:606\n304#1:604\n383#1:607\n398#1:608\n*E\n"})
public final class v {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4986a;

        static {
            int[] iArr = new int[d2.r.values().length];
            try {
                iArr[d2.r.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d2.r.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d2.r.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d2.r.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4986a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu2/e$a;", "", "a", "(Lu2/e$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<u2.e.a, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f4987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f4988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e2.g f4989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<FocusTargetNode, Boolean> f4991e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, e2.g gVar, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f4987a = focusTargetNode;
            this.f4988b = focusTargetNode2;
            this.f4989c = gVar;
            this.f4990d = i6;
            this.f4991e = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(u2.e.a aVar) {
            if (this.f4987a != w2.k.q(this.f4988b).getFocusOwner().e()) {
                return Boolean.TRUE;
            }
            boolean zR = v.r(this.f4988b, this.f4989c, this.f4990d, this.f4991e);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final FocusTargetNode b(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.W0() != d2.r.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        FocusTargetNode focusTargetNodeB = r.b(focusTargetNode);
        if (focusTargetNodeB != null) {
            return focusTargetNodeB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(e2.g gVar, e2.g gVar2, e2.g gVar3, int i6) {
        if (d(gVar3, i6, gVar) || !d(gVar2, i6, gVar)) {
            return false;
        }
        if (!e(gVar3, i6, gVar)) {
            return true;
        }
        d.Companion companion = d.INSTANCE;
        return d.l(i6, companion.d()) || d.l(i6, companion.g()) || f(gVar2, i6, gVar) < g(gVar3, i6, gVar);
    }

    private static final boolean d(e2.g gVar, int i6, e2.g gVar2) {
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.d()) || d.l(i6, companion.g())) {
            return gVar.getBottom() > gVar2.getTop() && gVar.getTop() < gVar2.getBottom();
        }
        if (d.l(i6, companion.h()) || d.l(i6, companion.a())) {
            return gVar.getRight() > gVar2.getLeft() && gVar.getLeft() < gVar2.getRight();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    private static final boolean e(e2.g gVar, int i6, e2.g gVar2) {
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.d())) {
            return gVar2.getLeft() >= gVar.getRight();
        }
        if (d.l(i6, companion.g())) {
            return gVar2.getRight() <= gVar.getLeft();
        }
        if (d.l(i6, companion.h())) {
            return gVar2.getTop() >= gVar.getBottom();
        }
        if (d.l(i6, companion.a())) {
            return gVar2.getBottom() <= gVar.getTop();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float f(e2.g gVar, int i6, e2.g gVar2) {
        float top;
        float bottom;
        float top2;
        float bottom2;
        float f6;
        d.Companion companion = d.INSTANCE;
        if (!d.l(i6, companion.d())) {
            if (d.l(i6, companion.g())) {
                top = gVar.getLeft();
                bottom = gVar2.getRight();
            } else if (d.l(i6, companion.h())) {
                top2 = gVar2.getTop();
                bottom2 = gVar.getBottom();
            } else {
                if (!d.l(i6, companion.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                top = gVar.getTop();
                bottom = gVar2.getBottom();
            }
            f6 = top - bottom;
            if (f6 < 0.0f) {
                return 0.0f;
            }
            return f6;
        }
        top2 = gVar2.getLeft();
        bottom2 = gVar.getRight();
        f6 = top2 - bottom2;
        if (f6 < 0.0f) {
            return 0.0f;
        }
        return f6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    private static final float g(e2.g gVar, int i6, e2.g gVar2) {
        float bottom;
        float bottom2;
        float top;
        float top2;
        float f6;
        d.Companion companion = d.INSTANCE;
        if (!d.l(i6, companion.d())) {
            if (d.l(i6, companion.g())) {
                bottom = gVar.getRight();
                bottom2 = gVar2.getRight();
            } else if (d.l(i6, companion.h())) {
                top = gVar2.getTop();
                top2 = gVar.getTop();
            } else {
                if (!d.l(i6, companion.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                bottom = gVar.getBottom();
                bottom2 = gVar2.getBottom();
            }
            f6 = bottom - bottom2;
            if (f6 < 1.0f) {
                return 1.0f;
            }
            return f6;
        }
        top = gVar2.getLeft();
        top2 = gVar.getLeft();
        f6 = top - top2;
        if (f6 < 1.0f) {
            return 1.0f;
        }
        return f6;
    }

    private static final e2.g h(e2.g gVar) {
        return new e2.g(gVar.getRight(), gVar.getBottom(), gVar.getRight(), gVar.getBottom());
    }

    private static final void i(w2.j jVar, m1.c<FocusTargetNode> cVar) {
        int iA = h1.a(1024);
        if (!jVar.getNode().getIsAttached()) {
            t2.a.b("visitChildren called on an unattached node");
        }
        m1.c cVar2 = new m1.c(new Modifier.c[16], 0);
        Modifier.c child = jVar.getNode().getChild();
        if (child == null) {
            w2.k.c(cVar2, jVar.getNode(), false);
        } else {
            cVar2.c(child);
        }
        while (cVar2.getSize() != 0) {
            Modifier.c cVarI = (Modifier.c) cVar2.u(cVar2.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                w2.k.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        m1.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode = (FocusTargetNode) cVarI;
                                if (focusTargetNode.getIsAttached() && !w2.k.p(focusTargetNode).getIsDeactivated()) {
                                    if (focusTargetNode.R2().getCanFocus()) {
                                        cVar.c(focusTargetNode);
                                    } else {
                                        i(focusTargetNode, cVar);
                                    }
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                int i6 = 0;
                                for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new m1.c(new Modifier.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.c(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.c(delegate);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = w2.k.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
    }

    private static final FocusTargetNode j(m1.c<FocusTargetNode> cVar, e2.g gVar, int i6) {
        e2.g gVarS;
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.d())) {
            gVarS = gVar.s((gVar.getRight() - gVar.getLeft()) + 1, 0.0f);
        } else if (d.l(i6, companion.g())) {
            gVarS = gVar.s(-((gVar.getRight() - gVar.getLeft()) + 1), 0.0f);
        } else if (d.l(i6, companion.h())) {
            gVarS = gVar.s(0.0f, (gVar.getBottom() - gVar.getTop()) + 1);
        } else {
            if (!d.l(i6, companion.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = gVar.s(0.0f, -((gVar.getBottom() - gVar.getTop()) + 1));
        }
        FocusTargetNode[] focusTargetNodeArr = cVar.content;
        int size = cVar.getSize();
        FocusTargetNode focusTargetNode = null;
        for (int i7 = 0; i7 < size; i7++) {
            FocusTargetNode focusTargetNode2 = focusTargetNodeArr[i7];
            if (r.g(focusTargetNode2)) {
                e2.g gVarD = r.d(focusTargetNode2);
                if (m(gVarD, gVarS, gVar, i6)) {
                    focusTargetNode = focusTargetNode2;
                    gVarS = gVarD;
                }
            }
        }
        return focusTargetNode;
    }

    public static final boolean k(FocusTargetNode focusTargetNode, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
        e2.g gVarS;
        m1.c cVar = new m1.c(new FocusTargetNode[16], 0);
        i(focusTargetNode, cVar);
        if (cVar.getSize() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (cVar.getSize() == 0 ? null : cVar.content[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetNode2)).booleanValue();
            }
            return false;
        }
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.b())) {
            i6 = companion.g();
        }
        if (d.l(i6, companion.g()) || d.l(i6, companion.a())) {
            gVarS = s(r.d(focusTargetNode));
        } else {
            if (!d.l(i6, companion.d()) && !d.l(i6, companion.h())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = h(r.d(focusTargetNode));
        }
        FocusTargetNode focusTargetNodeJ = j(cVar, gVarS, i6);
        if (focusTargetNodeJ != null) {
            return ((Boolean) function1.invoke(focusTargetNodeJ)).booleanValue();
        }
        return false;
    }

    private static final boolean l(FocusTargetNode focusTargetNode, e2.g gVar, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
        if (r(focusTargetNode, gVar, i6, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(focusTargetNode, i6, new b(w2.k.q(focusTargetNode).getFocusOwner().e(), focusTargetNode, gVar, i6, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(e2.g gVar, e2.g gVar2, e2.g gVar3, int i6) {
        if (!n(gVar, i6, gVar3)) {
            return false;
        }
        if (n(gVar2, i6, gVar3) && !c(gVar3, gVar, gVar2, i6)) {
            return !c(gVar3, gVar2, gVar, i6) && q(i6, gVar3, gVar) < q(i6, gVar3, gVar2);
        }
        return true;
    }

    private static final boolean n(e2.g gVar, int i6, e2.g gVar2) {
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.d())) {
            return (gVar2.getRight() > gVar.getRight() || gVar2.getLeft() >= gVar.getRight()) && gVar2.getLeft() > gVar.getLeft();
        }
        if (d.l(i6, companion.g())) {
            return (gVar2.getLeft() < gVar.getLeft() || gVar2.getRight() <= gVar.getLeft()) && gVar2.getRight() < gVar.getRight();
        }
        if (d.l(i6, companion.h())) {
            return (gVar2.getBottom() > gVar.getBottom() || gVar2.getTop() >= gVar.getBottom()) && gVar2.getTop() > gVar.getTop();
        }
        if (d.l(i6, companion.a())) {
            return (gVar2.getTop() < gVar.getTop() || gVar2.getBottom() <= gVar.getTop()) && gVar2.getBottom() < gVar.getBottom();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float o(e2.g gVar, int i6, e2.g gVar2) {
        float top;
        float bottom;
        float top2;
        float bottom2;
        float f6;
        d.Companion companion = d.INSTANCE;
        if (!d.l(i6, companion.d())) {
            if (d.l(i6, companion.g())) {
                top = gVar.getLeft();
                bottom = gVar2.getRight();
            } else if (d.l(i6, companion.h())) {
                top2 = gVar2.getTop();
                bottom2 = gVar.getBottom();
            } else {
                if (!d.l(i6, companion.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                top = gVar.getTop();
                bottom = gVar2.getBottom();
            }
            f6 = top - bottom;
            if (f6 < 0.0f) {
                return 0.0f;
            }
            return f6;
        }
        top2 = gVar2.getLeft();
        bottom2 = gVar.getRight();
        f6 = top2 - bottom2;
        if (f6 < 0.0f) {
            return 0.0f;
        }
        return f6;
    }

    private static final float p(e2.g gVar, int i6, e2.g gVar2) {
        float f6;
        float f7;
        float top;
        float bottom;
        float top2;
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.d()) || d.l(i6, companion.g())) {
            float top3 = gVar2.getTop();
            float bottom2 = gVar2.getBottom() - gVar2.getTop();
            f6 = 2;
            f7 = top3 + (bottom2 / f6);
            top = gVar.getTop();
            bottom = gVar.getBottom();
            top2 = gVar.getTop();
        } else {
            if (!d.l(i6, companion.h()) && !d.l(i6, companion.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float left = gVar2.getLeft();
            float right = gVar2.getRight() - gVar2.getLeft();
            f6 = 2;
            f7 = left + (right / f6);
            top = gVar.getLeft();
            bottom = gVar.getRight();
            top2 = gVar.getLeft();
        }
        return f7 - (top + ((bottom - top2) / f6));
    }

    private static final long q(int i6, e2.g gVar, e2.g gVar2) {
        long jO = (long) o(gVar2, i6, gVar);
        long jP = (long) p(gVar2, i6, gVar);
        return (((long) 13) * jO * jO) + (jP * jP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(FocusTargetNode focusTargetNode, e2.g gVar, int i6, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusTargetNode focusTargetNodeJ;
        m1.c cVar = new m1.c(new FocusTargetNode[16], 0);
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            t2.a.b("visitChildren called on an unattached node");
        }
        m1.c cVar2 = new m1.c(new Modifier.c[16], 0);
        Modifier.c child = focusTargetNode.getNode().getChild();
        if (child == null) {
            w2.k.c(cVar2, focusTargetNode.getNode(), false);
        } else {
            cVar2.c(child);
        }
        while (cVar2.getSize() != 0) {
            Modifier.c cVarI = (Modifier.c) cVar2.u(cVar2.getSize() - 1);
            if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                w2.k.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.getKindSet() & iA) != 0) {
                        m1.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
                                if (focusTargetNode2.getIsAttached()) {
                                    cVar.c(focusTargetNode2);
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                int i7 = 0;
                                for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new m1.c(new Modifier.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.c(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.c(delegate);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            cVarI = w2.k.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
        while (cVar.getSize() != 0 && (focusTargetNodeJ = j(cVar, gVar, i6)) != null) {
            if (focusTargetNodeJ.R2().getCanFocus()) {
                return ((Boolean) function1.invoke(focusTargetNodeJ)).booleanValue();
            }
            if (l(focusTargetNodeJ, gVar, i6, function1)) {
                return true;
            }
            cVar.s(focusTargetNodeJ);
        }
        return false;
    }

    private static final e2.g s(e2.g gVar) {
        return new e2.g(gVar.getLeft(), gVar.getTop(), gVar.getLeft(), gVar.getTop());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Boolean t(FocusTargetNode focusTargetNode, int i6, e2.g gVar, Function1<? super FocusTargetNode, Boolean> function1) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        d2.r rVarW0 = focusTargetNode.W0();
        int[] iArr = a.f4986a;
        int i7 = iArr[rVarW0.ordinal()];
        if (i7 != 1) {
            if (i7 == 2 || i7 == 3) {
                return Boolean.valueOf(k(focusTargetNode, i6, function1));
            }
            if (i7 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (focusTargetNode.R2().getCanFocus()) {
                return (Boolean) function1.invoke(focusTargetNode);
            }
            return gVar == null ? Boolean.valueOf(k(focusTargetNode, i6, function1)) : Boolean.valueOf(r(focusTargetNode, gVar, i6, function1));
        }
        FocusTargetNode focusTargetNodeF = r.f(focusTargetNode);
        if (focusTargetNodeF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i8 = iArr[focusTargetNodeF.W0().ordinal()];
        if (i8 == 1) {
            Boolean boolT = t(focusTargetNodeF, i6, gVar, function1);
            if (!Intrinsics.areEqual(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (gVar == null) {
                gVar = r.d(b(focusTargetNodeF));
            }
            return Boolean.valueOf(l(focusTargetNode, gVar, i6, function1));
        }
        if (i8 == 2 || i8 == 3) {
            if (gVar == null) {
                gVar = r.d(focusTargetNodeF);
            }
            return Boolean.valueOf(l(focusTargetNode, gVar, i6, function1));
        }
        if (i8 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
