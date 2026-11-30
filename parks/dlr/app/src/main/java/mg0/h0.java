package mg0;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.c3;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "content", "Lro0/a;", "node", "Landroidx/compose/ui/e;", "modifier", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Ljg0/b;", "annotatorSettings", "", "b", "(Ljava/lang/String;Lro0/a;Landroidx/compose/ui/e;Lj3/g3;Ljg0/b;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownParagraph.kt\ncom/mikepenz/markdown/compose/elements/MarkdownParagraphKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,33:1\n75#2:34\n1565#3:35\n*S KotlinDebug\n*F\n+ 1 MarkdownParagraph.kt\ncom/mikepenz/markdown/compose/elements/MarkdownParagraphKt\n*L\n18#1:34\n21#1:35\n*E\n"})
public final class h0 {
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x0109  */
    /* JADX WARN: Code duplicated, block: B:87:0x0118  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void b(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable androidx.compose.ui.e eVar, @Nullable g3 g3Var, @Nullable j3.b bVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        g3 g3Var2;
        j3.b bVar2;
        androidx.compose.ui.e eVar3;
        g3 paragraph;
        n1.m mVar2;
        int i4;
        j3.b bVarB;
        androidx.compose.ui.e eVar4;
        g3 g3Var3;
        n1.m mVar3;
        final j3.b bVar3;
        final androidx.compose.ui.e eVar5;
        final g3 g3Var4;
        w3 w3VarC;
        int i5;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(-94693229);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    g3Var2 = g3Var;
                    if (mVarA.changed(g3Var2)) {
                        i5 = 2048;
                    }
                    i3 |= i5;
                } else {
                    g3Var2 = g3Var;
                }
                i5 = Defaults.RESPONSE_BODY_LIMIT;
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    bVar2 = bVar;
                    int i7 = mVarA.changed(bVar2) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    bVar2 = bVar;
                }
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            if ((i3 & 9363) == 9362 || !mVarA.b()) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        paragraph = ((p001qg0.i0) mVarA.l(w2.O())).getParagraph();
                        i3 &= -7169;
                    } else {
                        paragraph = g3Var2;
                    }
                    if ((i2 & 16) != 0) {
                        mVar2 = mVarA;
                        eVar4 = eVar3;
                        g3Var3 = paragraph;
                        i4 = i3 & (-57345);
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                    } else {
                        mVar2 = mVarA;
                        androidx.compose.ui.e eVar6 = eVar3;
                        i4 = i3;
                        bVarB = bVar2;
                        eVar4 = eVar6;
                        g3Var3 = paragraph;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    i4 = i3;
                    g3Var3 = g3Var2;
                    bVarB = bVar2;
                    mVar2 = mVarA;
                    eVar4 = eVar2;
                }
                mVar2.H();
                if (n1.w.P()) {
                    n1.w.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
                }
                j3.e.b bVar4 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar4.w(g3Var3.P());
                j3.a.f(bVar4, str, aVar, bVarB);
                bVar4.r();
                n1.m mVar4 = mVar2;
                u0.i(bVar4.x(), eVar4, g3Var3, null, mVar4, (i4 >> 3) & 1008, 8);
                mVar3 = mVar4;
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVarB;
                eVar5 = eVar4;
                g3Var4 = g3Var3;
            } else {
                mVarA.n();
                eVar5 = eVar2;
                g3Var4 = g3Var2;
                bVar3 = bVar2;
                mVar3 = mVarA;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return h0.c(str, aVar, eVar5, g3Var4, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                    i5 = 2048;
                }
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            i5 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i5;
        } else {
            g3Var2 = g3Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                bVar2 = bVar;
                if (mVarA.changed(bVar2)) {
                }
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            i3 |= i7;
        } else {
            bVar2 = bVar;
        }
        if ((i3 & 9363) == 9362) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((p001qg0.i0) mVarA.l(w2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = g3Var2;
                }
                if ((i2 & 16) != 0) {
                    mVar2 = mVarA;
                    eVar4 = eVar3;
                    g3Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                } else {
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar7 = eVar3;
                    i4 = i3;
                    bVarB = bVar2;
                    eVar4 = eVar7;
                    g3Var3 = paragraph;
                }
            } else {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((p001qg0.i0) mVarA.l(w2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = g3Var2;
                }
                if ((i2 & 16) != 0) {
                    mVar2 = mVarA;
                    eVar4 = eVar3;
                    g3Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                } else {
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar8 = eVar3;
                    i4 = i3;
                    bVarB = bVar2;
                    eVar4 = eVar8;
                    g3Var3 = paragraph;
                }
            }
            mVar2.H();
            if (n1.w.P()) {
                n1.w.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
            }
            j3.e.b bVar5 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar5.w(g3Var3.P());
            j3.a.f(bVar5, str, aVar, bVarB);
            bVar5.r();
            n1.m mVar5 = mVar2;
            u0.i(bVar5.x(), eVar4, g3Var3, null, mVar5, (i4 >> 3) & 1008, 8);
            mVar3 = mVar5;
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVarB;
            eVar5 = eVar4;
            g3Var4 = g3Var3;
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((p001qg0.i0) mVarA.l(w2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = g3Var2;
                }
                if ((i2 & 16) != 0) {
                    mVar2 = mVarA;
                    eVar4 = eVar3;
                    g3Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                } else {
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar9 = eVar3;
                    i4 = i3;
                    bVarB = bVar2;
                    eVar4 = eVar9;
                    g3Var3 = paragraph;
                }
            } else {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((p001qg0.i0) mVarA.l(w2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = g3Var2;
                }
                if ((i2 & 16) != 0) {
                    mVar2 = mVarA;
                    eVar4 = eVar3;
                    g3Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                } else {
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar10 = eVar3;
                    i4 = i3;
                    bVarB = bVar2;
                    eVar4 = eVar10;
                    g3Var3 = paragraph;
                }
            }
            mVar2.H();
            if (n1.w.P()) {
                n1.w.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
            }
            j3.e.b bVar6 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar6.w(g3Var3.P());
            j3.a.f(bVar6, str, aVar, bVarB);
            bVar6.r();
            n1.m mVar6 = mVar2;
            u0.i(bVar6.x(), eVar4, g3Var3, null, mVar6, (i4 >> 3) & 1008, 8);
            mVar3 = mVar6;
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVarB;
            eVar5 = eVar4;
            g3Var4 = g3Var3;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.c(str, aVar, eVar5, g3Var4, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(String str, ro0.a aVar, androidx.compose.ui.e eVar, g3 g3Var, j3.b bVar, int i, int i2, n1.m mVar, int i3) {
        b(str, aVar, eVar, g3Var, bVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
