package gh0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.v2;
import g3.z2;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", "Landroidx/compose/ui/Modifier;", "modifier", "Lg3/z2;", "style", "Ldh0/b;", "annotatorSettings", MMEConstants.EMPTY, "b", "(Ljava/lang/String;Loo0/a;Landroidx/compose/ui/Modifier;Lg3/z2;Ldh0/b;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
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
    public static final void b(final String str, final oo0.a aVar, Modifier modifier, z2 z2Var, g3.b bVar, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        z2 z2Var2;
        g3.b bVar2;
        Modifier modifier3;
        z2 paragraph;
        Composer composer2;
        int i4;
        g3.b bVarB;
        Modifier modifier4;
        z2 z2Var3;
        Composer composer3;
        final g3.b bVar3;
        final Modifier modifier5;
        final z2 z2Var4;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(-94693229);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    z2Var2 = z2Var;
                    int i6 = composerD.changed(z2Var2) ? 2048 : 1024;
                    i3 |= i6;
                } else {
                    z2Var2 = z2Var;
                }
                i3 |= i6;
            } else {
                z2Var2 = z2Var;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    bVar2 = bVar;
                    int i7 = composerD.changed(bVar2) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    bVar2 = bVar;
                }
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            if ((i3 & 9363) == 9362 || !composerD.c()) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i5 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        paragraph = ((kotlin.i0) composerD.p(g2.O())).getParagraph();
                        i3 &= -7169;
                    } else {
                        paragraph = z2Var2;
                    }
                    if ((i2 & 16) != 0) {
                        composer2 = composerD;
                        modifier4 = modifier3;
                        z2Var3 = paragraph;
                        i4 = i3 & (-57345);
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                    } else {
                        composer2 = composerD;
                        Modifier modifier6 = modifier3;
                        i4 = i3;
                        bVarB = bVar2;
                        modifier4 = modifier6;
                        z2Var3 = paragraph;
                    }
                } else {
                    composerD.r();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    i4 = i3;
                    z2Var3 = z2Var2;
                    bVarB = bVar2;
                    composer2 = composerD;
                    modifier4 = modifier2;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
                }
                g3.e.b bVar4 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar4.v(z2Var3.P());
                g3.a.f(bVar4, str, aVar, bVarB);
                bVar4.q();
                Composer composer4 = composer2;
                u0.h(bVar4.w(), modifier4, z2Var3, null, composer4, (i4 >> 3) & 1008, 8);
                composer3 = composer4;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVarB;
                modifier5 = modifier4;
                z2Var4 = z2Var3;
            } else {
                composerD.r();
                modifier5 = modifier2;
                z2Var4 = z2Var2;
                bVar3 = bVar2;
                composer3 = composerD;
            }
            d3VarF = composer3.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return h0.c(str, aVar, modifier5, z2Var4, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                z2Var2 = z2Var;
                if (composerD.changed(z2Var2)) {
                }
                i3 |= i6;
            } else {
                z2Var2 = z2Var;
            }
            i3 |= i6;
        } else {
            z2Var2 = z2Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                bVar2 = bVar;
                if (composerD.changed(bVar2)) {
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
            composerD.S();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((kotlin.i0) composerD.p(g2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = z2Var2;
                }
                if ((i2 & 16) != 0) {
                    composer2 = composerD;
                    modifier4 = modifier3;
                    z2Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                } else {
                    composer2 = composerD;
                    Modifier modifier7 = modifier3;
                    i4 = i3;
                    bVarB = bVar2;
                    modifier4 = modifier7;
                    z2Var3 = paragraph;
                }
            } else {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((kotlin.i0) composerD.p(g2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = z2Var2;
                }
                if ((i2 & 16) != 0) {
                    composer2 = composerD;
                    modifier4 = modifier3;
                    z2Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                } else {
                    composer2 = composerD;
                    Modifier modifier8 = modifier3;
                    i4 = i3;
                    bVarB = bVar2;
                    modifier4 = modifier8;
                    z2Var3 = paragraph;
                }
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
            }
            g3.e.b bVar5 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar5.v(z2Var3.P());
            g3.a.f(bVar5, str, aVar, bVarB);
            bVar5.q();
            Composer composer5 = composer2;
            u0.h(bVar5.w(), modifier4, z2Var3, null, composer5, (i4 >> 3) & 1008, 8);
            composer3 = composer5;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVarB;
            modifier5 = modifier4;
            z2Var4 = z2Var3;
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((kotlin.i0) composerD.p(g2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = z2Var2;
                }
                if ((i2 & 16) != 0) {
                    composer2 = composerD;
                    modifier4 = modifier3;
                    z2Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                } else {
                    composer2 = composerD;
                    Modifier modifier9 = modifier3;
                    i4 = i3;
                    bVarB = bVar2;
                    modifier4 = modifier9;
                    z2Var3 = paragraph;
                }
            } else {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    paragraph = ((kotlin.i0) composerD.p(g2.O())).getParagraph();
                    i3 &= -7169;
                } else {
                    paragraph = z2Var2;
                }
                if ((i2 & 16) != 0) {
                    composer2 = composerD;
                    modifier4 = modifier3;
                    z2Var3 = paragraph;
                    i4 = i3 & (-57345);
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                } else {
                    composer2 = composerD;
                    Modifier modifier10 = modifier3;
                    i4 = i3;
                    bVarB = bVar2;
                    modifier4 = modifier10;
                    z2Var3 = paragraph;
                }
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-94693229, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownParagraph (MarkdownParagraph.kt:19)");
            }
            g3.e.b bVar6 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar6.v(z2Var3.P());
            g3.a.f(bVar6, str, aVar, bVarB);
            bVar6.q();
            Composer composer6 = composer2;
            u0.h(bVar6.w(), modifier4, z2Var3, null, composer6, (i4 >> 3) & 1008, 8);
            composer3 = composer6;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVarB;
            modifier5 = modifier4;
            z2Var4 = z2Var3;
        }
        d3VarF = composer3.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.g0
                public final Object invoke(Object obj, Object obj2) {
                    return h0.c(str, aVar, modifier5, z2Var4, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(String str, oo0.a aVar, Modifier modifier, z2 z2Var, g3.b bVar, int i, int i2, Composer composer, int i3) {
        b(str, aVar, modifier, z2Var, bVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
