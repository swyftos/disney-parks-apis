package w2;

import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lw2/j;", "", "key", "Lw2/k2;", "a", "(Lw2/j;Ljava/lang/Object;)Lw2/k2;", "T", "b", "(Lw2/k2;)Lw2/k2;", "Lkotlin/Function1;", "", "block", "", "c", "(Lw2/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "(Lw2/k2;Lkotlin/jvm/functions/Function1;)V", "Lw2/j2;", "e", "f", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTraversableNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,218:1\n146#2:219\n146#2:288\n146#2:357\n146#2:426\n146#2:495\n146#2:571\n146#2:647\n146#2:724\n248#3,5:220\n91#3:225\n92#3,8:230\n450#3,6:238\n460#3,2:245\n462#3,8:250\n470#3,9:261\n479#3,8:273\n101#3,7:281\n248#3,5:289\n91#3:294\n92#3,8:299\n450#3,6:307\n460#3,2:314\n462#3,8:319\n470#3,9:330\n479#3,8:342\n101#3,7:350\n248#3,5:358\n91#3:363\n92#3,8:368\n450#3,6:376\n460#3,2:383\n462#3,8:388\n470#3,9:399\n479#3,8:411\n101#3,7:419\n248#3,5:427\n91#3:432\n92#3,8:437\n450#3,6:445\n460#3,2:452\n462#3,8:457\n470#3,9:468\n479#3,8:480\n101#3,7:488\n284#3,5:496\n149#3:501\n150#3:506\n151#3,3:510\n154#3:514\n155#3,9:516\n450#3,6:525\n460#3,2:532\n462#3,17:537\n479#3,8:557\n164#3,6:565\n284#3,5:572\n149#3:577\n150#3:582\n151#3,3:586\n154#3:590\n155#3,9:592\n450#3,6:601\n460#3,2:608\n462#3,17:613\n479#3,8:633\n164#3,6:641\n299#3,6:648\n180#3:654\n181#3:659\n182#3,3:663\n185#3,6:667\n305#3:673\n450#3,6:674\n460#3,2:681\n462#3,17:686\n479#3,8:706\n306#3:714\n191#3,8:715\n307#3:723\n299#3,6:725\n180#3:731\n181#3:736\n182#3,3:740\n185#3,6:744\n305#3:750\n450#3,6:751\n460#3,2:758\n462#3,17:763\n479#3,8:783\n306#3:791\n191#3,8:792\n307#3:800\n57#4,4:226\n57#4,4:295\n57#4,4:364\n57#4,4:433\n57#4,4:502\n57#4,4:578\n57#4,4:655\n57#4,4:732\n247#5:244\n247#5:313\n247#5:382\n247#5:451\n247#5:531\n247#5:607\n247#5:680\n247#5:757\n240#6,3:247\n243#6,3:270\n240#6,3:316\n243#6,3:339\n240#6,3:385\n243#6,3:408\n240#6,3:454\n243#6,3:477\n240#6,3:534\n243#6,3:554\n240#6,3:610\n243#6,3:630\n240#6,3:683\n243#6,3:703\n240#6,3:760\n243#6,3:780\n1107#7:258\n1085#7,2:259\n1107#7:327\n1085#7,2:328\n1107#7:396\n1085#7,2:397\n1107#7:465\n1085#7,2:466\n1107#7:507\n1085#7,2:508\n1107#7:583\n1085#7,2:584\n1107#7:660\n1085#7,2:661\n1107#7:737\n1085#7,2:738\n519#8:513\n44#8:515\n519#8:589\n44#8:591\n519#8:666\n519#8:743\n*S KotlinDebug\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n*L\n54#1:219\n64#1:288\n83#1:357\n103#1:426\n126#1:495\n148#1:571\n175#1:647\n203#1:724\n54#1:220,5\n54#1:225\n54#1:230,8\n54#1:238,6\n54#1:245,2\n54#1:250,8\n54#1:261,9\n54#1:273,8\n54#1:281,7\n64#1:289,5\n64#1:294\n64#1:299,8\n64#1:307,6\n64#1:314,2\n64#1:319,8\n64#1:330,9\n64#1:342,8\n64#1:350,7\n83#1:358,5\n83#1:363\n83#1:368,8\n83#1:376,6\n83#1:383,2\n83#1:388,8\n83#1:399,9\n83#1:411,8\n83#1:419,7\n103#1:427,5\n103#1:432\n103#1:437,8\n103#1:445,6\n103#1:452,2\n103#1:457,8\n103#1:468,9\n103#1:480,8\n103#1:488,7\n126#1:496,5\n126#1:501\n126#1:506\n126#1:510,3\n126#1:514\n126#1:516,9\n126#1:525,6\n126#1:532,2\n126#1:537,17\n126#1:557,8\n126#1:565,6\n148#1:572,5\n148#1:577\n148#1:582\n148#1:586,3\n148#1:590\n148#1:592,9\n148#1:601,6\n148#1:608,2\n148#1:613,17\n148#1:633,8\n148#1:641,6\n175#1:648,6\n175#1:654\n175#1:659\n175#1:663,3\n175#1:667,6\n175#1:673\n175#1:674,6\n175#1:681,2\n175#1:686,17\n175#1:706,8\n175#1:714\n175#1:715,8\n175#1:723\n203#1:725,6\n203#1:731\n203#1:736\n203#1:740,3\n203#1:744,6\n203#1:750\n203#1:751,6\n203#1:758,2\n203#1:763,17\n203#1:783,8\n203#1:791\n203#1:792,8\n203#1:800\n54#1:226,4\n64#1:295,4\n83#1:364,4\n103#1:433,4\n126#1:502,4\n148#1:578,4\n175#1:655,4\n203#1:732,4\n54#1:244\n64#1:313\n83#1:382\n103#1:451\n126#1:531\n148#1:607\n175#1:680\n203#1:757\n54#1:247,3\n54#1:270,3\n64#1:316,3\n64#1:339,3\n83#1:385,3\n83#1:408,3\n103#1:454,3\n103#1:477,3\n126#1:534,3\n126#1:554,3\n148#1:610,3\n148#1:630,3\n175#1:683,3\n175#1:703,3\n203#1:760,3\n203#1:780,3\n54#1:258\n54#1:259,2\n64#1:327\n64#1:328,2\n83#1:396\n83#1:397,2\n103#1:465\n103#1:466,2\n126#1:507\n126#1:508,2\n148#1:583\n148#1:584,2\n175#1:660\n175#1:661,2\n203#1:737\n203#1:738,2\n126#1:513\n126#1:515\n148#1:589\n148#1:591\n175#1:666\n203#1:743\n*E\n"})
public final class l2 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static final k2 a(j jVar, Object obj) throws KotlinNothingValueException {
        d1 nodes;
        int iA = h1.a(262144);
        if (!jVar.getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c parent = jVar.getNode().getParent();
        j0 j0VarP = k.p(jVar);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        Modifier.c cVarI = parent;
                        m1.c cVar = null;
                        while (cVarI != 0) {
                            if (cVarI instanceof k2) {
                                k2 k2Var = (k2) cVarI;
                                if (Intrinsics.areEqual(obj, k2Var.getTraverseKey())) {
                                    return k2Var;
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                Modifier.c delegate = ((m) cVarI).getDelegate();
                                int i6 = 0;
                                cVarI = cVarI;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new m1.c(new Modifier.c[16], 0);
                                            }
                                            if (cVarI != 0) {
                                                cVar.c(cVarI);
                                                cVarI = 0;
                                            }
                                            cVar.c(delegate);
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
    public static final <T extends k2> T b(T t6) throws KotlinNothingValueException {
        d1 nodes;
        int iA = h1.a(262144);
        if (!t6.getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c parent = t6.getNode().getParent();
        j0 j0VarP = k.p(t6);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        Modifier.c cVarI = parent;
                        m1.c cVar = null;
                        while (cVarI != 0) {
                            if (cVarI instanceof k2) {
                                T t7 = (T) cVarI;
                                if (Intrinsics.areEqual(t6.getTraverseKey(), t7.getTraverseKey()) && y1.d.a(t6, t7)) {
                                    return t7;
                                }
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                Modifier.c delegate = ((m) cVarI).getDelegate();
                                int i6 = 0;
                                cVarI = cVarI;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new m1.c(new Modifier.c[16], 0);
                                            }
                                            if (cVarI != 0) {
                                                cVar.c(cVarI);
                                                cVarI = 0;
                                            }
                                            cVar.c(delegate);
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
    public static final void c(w2.j r10, java.lang.Object r11, kotlin.jvm.functions.Function1<? super w2.k2, java.lang.Boolean> r12) throws kotlin.KotlinNothingValueException {
        /*
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = w2.h1.a(r0)
            androidx.compose.ui.Modifier$c r1 = r10.getNode()
            boolean r1 = r1.getIsAttached()
            if (r1 != 0) goto L15
            java.lang.String r1 = "visitAncestors called on an unattached node"
            t2.a.b(r1)
        L15:
            androidx.compose.ui.Modifier$c r1 = r10.getNode()
            androidx.compose.ui.Modifier$c r1 = r1.getParent()
            w2.j0 r10 = w2.k.p(r10)
        L21:
            if (r10 == 0) goto Lc7
            w2.d1 r2 = r10.getNodes()
            androidx.compose.ui.Modifier$c r2 = r2.getHead()
            int r2 = r2.getAggregateChildKindSet()
            r2 = r2 & r0
            r3 = 0
            if (r2 == 0) goto Lb2
        L33:
            if (r1 == 0) goto Lb2
            int r2 = r1.getKindSet()
            r2 = r2 & r0
            if (r2 == 0) goto Lad
            r2 = r1
            r4 = r3
        L3e:
            if (r2 == 0) goto Lad
            boolean r5 = r2 instanceof w2.k2
            r6 = 1
            if (r5 == 0) goto L5f
            w2.k2 r2 = (w2.k2) r2
            java.lang.Object r5 = r2.getTraverseKey()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r5)
            if (r5 == 0) goto L5b
            java.lang.Object r2 = r12.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r6 = r2.booleanValue()
        L5b:
            if (r6 != 0) goto La8
            goto Lc7
        L5f:
            int r5 = r2.getKindSet()
            r5 = r5 & r0
            r7 = 0
            if (r5 == 0) goto L69
            r5 = r6
            goto L6a
        L69:
            r5 = r7
        L6a:
            if (r5 == 0) goto La8
            boolean r5 = r2 instanceof w2.m
            if (r5 == 0) goto La8
            r5 = r2
            w2.m r5 = (w2.m) r5
            androidx.compose.ui.Modifier$c r5 = r5.getDelegate()
            r8 = r7
        L78:
            if (r5 == 0) goto La5
            int r9 = r5.getKindSet()
            r9 = r9 & r0
            if (r9 == 0) goto L83
            r9 = r6
            goto L84
        L83:
            r9 = r7
        L84:
            if (r9 == 0) goto La0
            int r8 = r8 + 1
            if (r8 != r6) goto L8c
            r2 = r5
            goto La0
        L8c:
            if (r4 != 0) goto L97
            m1.c r4 = new m1.c
            r9 = 16
            androidx.compose.ui.Modifier$c[] r9 = new androidx.compose.ui.Modifier.c[r9]
            r4.<init>(r9, r7)
        L97:
            if (r2 == 0) goto L9d
            r4.c(r2)
            r2 = r3
        L9d:
            r4.c(r5)
        La0:
            androidx.compose.ui.Modifier$c r5 = r5.getChild()
            goto L78
        La5:
            if (r8 != r6) goto La8
            goto L3e
        La8:
            androidx.compose.ui.Modifier$c r2 = w2.k.b(r4)
            goto L3e
        Lad:
            androidx.compose.ui.Modifier$c r1 = r1.getParent()
            goto L33
        Lb2:
            w2.j0 r10 = r10.A0()
            if (r10 == 0) goto Lc4
            w2.d1 r1 = r10.getNodes()
            if (r1 == 0) goto Lc4
            androidx.compose.ui.Modifier$c r1 = r1.getTail()
            goto L21
        Lc4:
            r1 = r3
            goto L21
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.l2.c(w2.j, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final <T extends w2.k2> void d(T r11, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.l2.d(w2.k2, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final void e(w2.j r12, java.lang.Object r13, kotlin.jvm.functions.Function1<? super w2.k2, ? extends w2.j2> r14) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.l2.e(w2.j, java.lang.Object, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    public static final <T extends w2.k2> void f(T r13, kotlin.jvm.functions.Function1<? super T, ? extends w2.j2> r14) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.l2.f(w2.k2, kotlin.jvm.functions.Function1):void");
    }
}
