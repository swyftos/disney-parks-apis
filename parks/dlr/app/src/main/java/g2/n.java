package g2;

import androidx.compose.ui.focus.FocusTargetNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.h1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lg2/m;", "", "a", "(Lg2/m;)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusPropertiesModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,44:1\n118#2:45\n284#3,5:46\n149#3:51\n150#3:56\n151#3,3:60\n154#3:64\n155#3,9:66\n450#3,6:75\n460#3,2:82\n462#3,17:87\n479#3,8:107\n164#3,6:115\n57#4,4:52\n1107#5:57\n1085#5,2:58\n519#6:63\n44#6:65\n247#7:81\n240#8,3:84\n243#8,3:104\n*S KotlinDebug\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n*L\n38#1:45\n38#1:46,5\n38#1:51\n38#1:56\n38#1:60,3\n38#1:64\n38#1:66,9\n38#1:75,6\n38#1:82,2\n38#1:87,17\n38#1:107,8\n38#1:115,6\n38#1:52,4\n38#1:57\n38#1:58,2\n38#1:63\n38#1:65\n38#1:81\n38#1:84,3\n38#1:104,3\n*E\n"})
public final class n {
    public static final void a(@NotNull m mVar) {
        int iA = h1.a(1024);
        if (!mVar.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = mVar.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar, mVar.getNode(), false);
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
                                s.a((FocusTargetNode) cVarI);
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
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
                        break;
                    }
                    cVarI = cVarI.getChild();
                }
            }
        }
    }
}
