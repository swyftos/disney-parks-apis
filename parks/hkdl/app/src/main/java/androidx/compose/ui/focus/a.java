package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.d1;
import w2.h1;
import w2.j0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/d;", "direction", "Lkotlin/Function1;", "Lu2/e$a;", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBeyondBoundsLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,59:1\n118#2:60\n278#3:61\n248#3,5:62\n91#3:67\n92#3,8:72\n450#3,5:80\n279#3:85\n455#3:86\n460#3,2:88\n462#3,8:93\n470#3,9:104\n479#3,8:116\n101#3,7:124\n281#3:131\n57#4,4:68\n247#5:87\n240#6,3:90\n243#6,3:113\n1107#7:101\n1085#7,2:102\n*S KotlinDebug\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n*L\n39#1:60\n39#1:61\n39#1:62,5\n39#1:67\n39#1:72,8\n39#1:80,5\n39#1:85\n39#1:86\n39#1:88,2\n39#1:93,8\n39#1:104,9\n39#1:116,8\n39#1:124,7\n39#1:131\n39#1:68,4\n39#1:87\n39#1:90,3\n39#1:113,3\n39#1:101\n39#1:102,2\n*E\n"})
public final class a {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final <T> T a(FocusTargetNode focusTargetNode, int i6, Function1<? super u2.e.a, ? extends T> function1) throws KotlinNothingValueException {
        Modifier.c cVarI;
        u2.e eVarS2;
        int iC;
        d1 nodes;
        int iA = h1.a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c parent = focusTargetNode.getNode().getParent();
        j0 j0VarP = w2.k.p(focusTargetNode);
        loop0: while (true) {
            if (j0VarP == null) {
                cVarI = null;
                break;
            }
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        cVarI = parent;
                        m1.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                int i7 = 0;
                                for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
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
                                if (i7 == 1) {
                                }
                            }
                            cVarI = w2.k.i(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
        if ((focusTargetNode2 != null && Intrinsics.areEqual(focusTargetNode2.S2(), focusTargetNode.S2())) || (eVarS2 = focusTargetNode.S2()) == null) {
            return null;
        }
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.h())) {
            iC = u2.e.b.INSTANCE.a();
        } else if (d.l(i6, companion.a())) {
            iC = u2.e.b.INSTANCE.d();
        } else if (d.l(i6, companion.d())) {
            iC = u2.e.b.INSTANCE.e();
        } else if (d.l(i6, companion.g())) {
            iC = u2.e.b.INSTANCE.f();
        } else if (d.l(i6, companion.e())) {
            iC = u2.e.b.INSTANCE.b();
        } else {
            if (!d.l(i6, companion.f())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iC = u2.e.b.INSTANCE.c();
        }
        return (T) eVarS2.c1(iC, function1);
    }
}
