package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.h1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lg2/p;", "", "a", "(Lg2/p;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequesterModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifierNode.kt\nandroidx/compose/ui/focus/FocusRequesterModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,126:1\n118#2:127\n118#2:243\n118#2:359\n118#2:475\n118#2:591\n118#2:707\n290#3,6:128\n450#3,6:134\n460#3,2:141\n462#3,8:146\n470#3,9:157\n479#3,8:169\n296#3:177\n149#3:178\n150#3,4:183\n154#3:188\n155#3,9:190\n450#3,37:199\n164#3,6:236\n297#3:242\n290#3,6:244\n450#3,6:250\n460#3,2:257\n462#3,8:262\n470#3,9:273\n479#3,8:285\n296#3:293\n149#3:294\n150#3,4:299\n154#3:304\n155#3,9:306\n450#3,37:315\n164#3,6:352\n297#3:358\n290#3,6:360\n450#3,6:366\n460#3,2:373\n462#3,8:378\n470#3,9:389\n479#3,8:401\n296#3:409\n149#3:410\n150#3,4:415\n154#3:420\n155#3,9:422\n450#3,37:431\n164#3,6:468\n297#3:474\n290#3,6:476\n450#3,6:482\n460#3,2:489\n462#3,8:494\n470#3,9:505\n479#3,8:517\n296#3:525\n149#3:526\n150#3,4:531\n154#3:536\n155#3,9:538\n450#3,37:547\n164#3,6:584\n297#3:590\n290#3,6:592\n450#3,6:598\n460#3,2:605\n462#3,8:610\n470#3,9:621\n479#3,8:633\n296#3:641\n149#3:642\n150#3,4:647\n154#3:652\n155#3,9:654\n450#3,37:663\n164#3,6:700\n297#3:706\n290#3,6:708\n450#3,6:714\n460#3,2:721\n462#3,8:726\n470#3,9:737\n479#3,8:749\n296#3:757\n149#3:758\n150#3,4:763\n154#3:768\n155#3,9:770\n450#3,37:779\n164#3,6:816\n297#3:822\n247#4:140\n247#4:256\n247#4:372\n247#4:488\n247#4:604\n247#4:720\n240#5,3:143\n243#5,3:166\n240#5,3:259\n243#5,3:282\n240#5,3:375\n243#5,3:398\n240#5,3:491\n243#5,3:514\n240#5,3:607\n243#5,3:630\n240#5,3:723\n243#5,3:746\n1107#6:154\n1085#6,2:155\n1107#6:270\n1085#6,2:271\n1107#6:386\n1085#6,2:387\n1107#6:502\n1085#6,2:503\n1107#6:618\n1085#6,2:619\n1107#6:734\n1085#6,2:735\n57#7,4:179\n57#7,4:295\n57#7,4:411\n57#7,4:527\n57#7,4:643\n57#7,4:759\n519#8:187\n44#8:189\n519#8:303\n44#8:305\n519#8:419\n44#8:421\n519#8:535\n44#8:537\n519#8:651\n44#8:653\n519#8:767\n44#8:769\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifierNode.kt\nandroidx/compose/ui/focus/FocusRequesterModifierNodeKt\n*L\n39#1:127\n63#1:243\n83#1:359\n96#1:475\n113#1:591\n119#1:707\n39#1:128,6\n39#1:134,6\n39#1:141,2\n39#1:146,8\n39#1:157,9\n39#1:169,8\n39#1:177\n39#1:178\n39#1:183,4\n39#1:188\n39#1:190,9\n39#1:199,37\n39#1:236,6\n39#1:242\n63#1:244,6\n63#1:250,6\n63#1:257,2\n63#1:262,8\n63#1:273,9\n63#1:285,8\n63#1:293\n63#1:294\n63#1:299,4\n63#1:304\n63#1:306,9\n63#1:315,37\n63#1:352,6\n63#1:358\n83#1:360,6\n83#1:366,6\n83#1:373,2\n83#1:378,8\n83#1:389,9\n83#1:401,8\n83#1:409\n83#1:410\n83#1:415,4\n83#1:420\n83#1:422,9\n83#1:431,37\n83#1:468,6\n83#1:474\n96#1:476,6\n96#1:482,6\n96#1:489,2\n96#1:494,8\n96#1:505,9\n96#1:517,8\n96#1:525\n96#1:526\n96#1:531,4\n96#1:536\n96#1:538,9\n96#1:547,37\n96#1:584,6\n96#1:590\n113#1:592,6\n113#1:598,6\n113#1:605,2\n113#1:610,8\n113#1:621,9\n113#1:633,8\n113#1:641\n113#1:642\n113#1:647,4\n113#1:652\n113#1:654,9\n113#1:663,37\n113#1:700,6\n113#1:706\n119#1:708,6\n119#1:714,6\n119#1:721,2\n119#1:726,8\n119#1:737,9\n119#1:749,8\n119#1:757\n119#1:758\n119#1:763,4\n119#1:768\n119#1:770,9\n119#1:779,37\n119#1:816,6\n119#1:822\n39#1:140\n63#1:256\n83#1:372\n96#1:488\n113#1:604\n119#1:720\n39#1:143,3\n39#1:166,3\n63#1:259,3\n63#1:282,3\n83#1:375,3\n83#1:398,3\n96#1:491,3\n96#1:514,3\n113#1:607,3\n113#1:630,3\n119#1:723,3\n119#1:746,3\n39#1:154\n39#1:155,2\n63#1:270\n63#1:271,2\n83#1:386\n83#1:387,2\n96#1:502\n96#1:503,2\n113#1:618\n113#1:619,2\n119#1:734\n119#1:735,2\n39#1:179,4\n63#1:295,4\n83#1:411,4\n96#1:527,4\n113#1:643,4\n119#1:759,4\n39#1:187\n39#1:189\n63#1:303\n63#1:305\n83#1:419\n83#1:421\n96#1:535\n96#1:537\n113#1:651\n113#1:653\n119#1:767\n119#1:769\n*E\n"})
public final class m {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5024l = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(o.a0(focusTargetNode, 0, 1, null));
        }
    }

    public static final boolean a(@NotNull g2.p pVar) {
        int iA = h1.a(1024);
        androidx.compose.ui.e.c node = pVar.getNode();
        p1.c cVar = null;
        while (node != null) {
            if (node instanceof FocusTargetNode) {
                FocusTargetNode focusTargetNode = (FocusTargetNode) node;
                return focusTargetNode.R2().getCanFocus() ? o.a0(focusTargetNode, 0, 1, null) : v.k(focusTargetNode, d.INSTANCE.b(), a.f5024l);
            }
            if ((node.getKindSet() & iA) != 0 && (node instanceof z2.m)) {
                int i6 = 0;
                for (androidx.compose.ui.e.c delegate = ((z2.m) node).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i6++;
                        if (i6 == 1) {
                            node = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                            }
                            if (node != null) {
                                cVar.d(node);
                                node = null;
                            }
                            cVar.d(delegate);
                        }
                    }
                }
                if (i6 == 1) {
                }
            }
            node = z2.k.i(cVar);
        }
        if (!pVar.getNode().getIsAttached()) {
            w2.a.b("visitChildren called on an unattached node");
        }
        p1.c cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c child = pVar.getNode().getChild();
        if (child == null) {
            z2.k.c(cVar2, pVar.getNode(), false);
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) cVarI;
                                return focusTargetNode2.R2().getCanFocus() ? o.a0(focusTargetNode2, 0, 1, null) : v.k(focusTargetNode2, d.INSTANCE.b(), a.f5024l);
                            }
                            if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof z2.m)) {
                                int i7 = 0;
                                for (androidx.compose.ui.e.c delegate2 = ((z2.m) cVarI).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                    if ((delegate2.getKindSet() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            cVarI = delegate2;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.d(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.d(delegate2);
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
        return false;
    }
}
