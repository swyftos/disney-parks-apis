package z2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lz2/j;", "", "key", "Lz2/k2;", "a", "(Lz2/j;Ljava/lang/Object;)Lz2/k2;", "T", "b", "(Lz2/k2;)Lz2/k2;", "Lkotlin/Function1;", "", "block", "", "c", "(Lz2/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "(Lz2/k2;Lkotlin/jvm/functions/Function1;)V", "Lz2/j2;", "e", "f", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTraversableNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,218:1\n146#2:219\n146#2:288\n146#2:357\n146#2:426\n146#2:495\n146#2:571\n146#2:647\n146#2:724\n248#3,5:220\n91#3:225\n92#3,8:230\n450#3,6:238\n460#3,2:245\n462#3,8:250\n470#3,9:261\n479#3,8:273\n101#3,7:281\n248#3,5:289\n91#3:294\n92#3,8:299\n450#3,6:307\n460#3,2:314\n462#3,8:319\n470#3,9:330\n479#3,8:342\n101#3,7:350\n248#3,5:358\n91#3:363\n92#3,8:368\n450#3,6:376\n460#3,2:383\n462#3,8:388\n470#3,9:399\n479#3,8:411\n101#3,7:419\n248#3,5:427\n91#3:432\n92#3,8:437\n450#3,6:445\n460#3,2:452\n462#3,8:457\n470#3,9:468\n479#3,8:480\n101#3,7:488\n284#3,5:496\n149#3:501\n150#3:506\n151#3,3:510\n154#3:514\n155#3,9:516\n450#3,6:525\n460#3,2:532\n462#3,17:537\n479#3,8:557\n164#3,6:565\n284#3,5:572\n149#3:577\n150#3:582\n151#3,3:586\n154#3:590\n155#3,9:592\n450#3,6:601\n460#3,2:608\n462#3,17:613\n479#3,8:633\n164#3,6:641\n299#3,6:648\n180#3:654\n181#3:659\n182#3,3:663\n185#3,6:667\n305#3:673\n450#3,6:674\n460#3,2:681\n462#3,17:686\n479#3,8:706\n306#3:714\n191#3,8:715\n307#3:723\n299#3,6:725\n180#3:731\n181#3:736\n182#3,3:740\n185#3,6:744\n305#3:750\n450#3,6:751\n460#3,2:758\n462#3,17:763\n479#3,8:783\n306#3:791\n191#3,8:792\n307#3:800\n57#4,4:226\n57#4,4:295\n57#4,4:364\n57#4,4:433\n57#4,4:502\n57#4,4:578\n57#4,4:655\n57#4,4:732\n247#5:244\n247#5:313\n247#5:382\n247#5:451\n247#5:531\n247#5:607\n247#5:680\n247#5:757\n240#6,3:247\n243#6,3:270\n240#6,3:316\n243#6,3:339\n240#6,3:385\n243#6,3:408\n240#6,3:454\n243#6,3:477\n240#6,3:534\n243#6,3:554\n240#6,3:610\n243#6,3:630\n240#6,3:683\n243#6,3:703\n240#6,3:760\n243#6,3:780\n1107#7:258\n1085#7,2:259\n1107#7:327\n1085#7,2:328\n1107#7:396\n1085#7,2:397\n1107#7:465\n1085#7,2:466\n1107#7:507\n1085#7,2:508\n1107#7:583\n1085#7,2:584\n1107#7:660\n1085#7,2:661\n1107#7:737\n1085#7,2:738\n519#8:513\n44#8:515\n519#8:589\n44#8:591\n519#8:666\n519#8:743\n*S KotlinDebug\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n*L\n54#1:219\n64#1:288\n83#1:357\n103#1:426\n126#1:495\n148#1:571\n175#1:647\n203#1:724\n54#1:220,5\n54#1:225\n54#1:230,8\n54#1:238,6\n54#1:245,2\n54#1:250,8\n54#1:261,9\n54#1:273,8\n54#1:281,7\n64#1:289,5\n64#1:294\n64#1:299,8\n64#1:307,6\n64#1:314,2\n64#1:319,8\n64#1:330,9\n64#1:342,8\n64#1:350,7\n83#1:358,5\n83#1:363\n83#1:368,8\n83#1:376,6\n83#1:383,2\n83#1:388,8\n83#1:399,9\n83#1:411,8\n83#1:419,7\n103#1:427,5\n103#1:432\n103#1:437,8\n103#1:445,6\n103#1:452,2\n103#1:457,8\n103#1:468,9\n103#1:480,8\n103#1:488,7\n126#1:496,5\n126#1:501\n126#1:506\n126#1:510,3\n126#1:514\n126#1:516,9\n126#1:525,6\n126#1:532,2\n126#1:537,17\n126#1:557,8\n126#1:565,6\n148#1:572,5\n148#1:577\n148#1:582\n148#1:586,3\n148#1:590\n148#1:592,9\n148#1:601,6\n148#1:608,2\n148#1:613,17\n148#1:633,8\n148#1:641,6\n175#1:648,6\n175#1:654\n175#1:659\n175#1:663,3\n175#1:667,6\n175#1:673\n175#1:674,6\n175#1:681,2\n175#1:686,17\n175#1:706,8\n175#1:714\n175#1:715,8\n175#1:723\n203#1:725,6\n203#1:731\n203#1:736\n203#1:740,3\n203#1:744,6\n203#1:750\n203#1:751,6\n203#1:758,2\n203#1:763,17\n203#1:783,8\n203#1:791\n203#1:792,8\n203#1:800\n54#1:226,4\n64#1:295,4\n83#1:364,4\n103#1:433,4\n126#1:502,4\n148#1:578,4\n175#1:655,4\n203#1:732,4\n54#1:244\n64#1:313\n83#1:382\n103#1:451\n126#1:531\n148#1:607\n175#1:680\n203#1:757\n54#1:247,3\n54#1:270,3\n64#1:316,3\n64#1:339,3\n83#1:385,3\n83#1:408,3\n103#1:454,3\n103#1:477,3\n126#1:534,3\n126#1:554,3\n148#1:610,3\n148#1:630,3\n175#1:683,3\n175#1:703,3\n203#1:760,3\n203#1:780,3\n54#1:258\n54#1:259,2\n64#1:327\n64#1:328,2\n83#1:396\n83#1:397,2\n103#1:465\n103#1:466,2\n126#1:507\n126#1:508,2\n148#1:583\n148#1:584,2\n175#1:660\n175#1:661,2\n203#1:737\n203#1:738,2\n126#1:513\n126#1:515\n148#1:589\n148#1:591\n175#1:666\n203#1:743\n*E\n"})
public final class l2 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Nullable
    public static final k2 a(@NotNull j jVar, @Nullable Object obj) throws KotlinNothingValueException {
        d1 nodes;
        int iA = h1.a(262144);
        if (!jVar.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = jVar.getNode().getParent();
        j0 j0VarP = k.p(jVar);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        androidx.compose.ui.e.c cVarI = parent;
                        p1.c cVar = null;
                        while (cVarI != 0) {
                            if (cVarI instanceof k2) {
                                k2 k2Var = (k2) cVarI;
                                if (Intrinsics.areEqual(obj, k2Var.getTraverseKey())) {
                                    return k2Var;
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                androidx.compose.ui.e.c delegate = ((m) cVarI).getDelegate();
                                int i6 = 0;
                                cVarI = cVarI;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != 0) {
                                                cVar.d(cVarI);
                                                cVarI = 0;
                                            }
                                            cVar.d(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarI = cVarI;
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = k.i(cVar);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    @Nullable
    public static final <T extends k2> T b(@NotNull T t5) throws KotlinNothingValueException {
        d1 nodes;
        int iA = h1.a(262144);
        if (!t5.getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = t5.getNode().getParent();
        j0 j0VarP = k.p(t5);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        androidx.compose.ui.e.c cVarI = parent;
                        p1.c cVar = null;
                        while (cVarI != 0) {
                            if (cVarI instanceof k2) {
                                T t6 = (T) cVarI;
                                if (Intrinsics.areEqual(t5.getTraverseKey(), t6.getTraverseKey()) && b2.d.a(t5, t6)) {
                                    return t6;
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                androidx.compose.ui.e.c delegate = ((m) cVarI).getDelegate();
                                int i6 = 0;
                                cVarI = cVarI;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != 0) {
                                                cVar.d(cVarI);
                                                cVarI = 0;
                                            }
                                            cVar.d(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarI = cVarI;
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = k.i(cVar);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final void c(@org.jetbrains.annotations.NotNull z2.j r10, @org.jetbrains.annotations.Nullable java.lang.Object r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super z2.k2, java.lang.Boolean> r12) throws kotlin.KotlinNothingValueException {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.l2.c(z2.j, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final <T extends z2.k2> void d(@org.jetbrains.annotations.NotNull T r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.l2.d(z2.k2, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final void e(@org.jetbrains.annotations.NotNull z2.j r12, @org.jetbrains.annotations.Nullable java.lang.Object r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super z2.k2, ? extends z2.j2> r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.l2.e(z2.j, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final <T extends z2.k2> void f(@org.jetbrains.annotations.NotNull T r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, ? extends z2.j2> r14) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.l2.f(z2.k2, kotlin.jvm.functions.Function1):void");
    }
}
