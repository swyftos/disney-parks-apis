package com.disney.wdpro.photopasslib.ui.compose.widget;

import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import i1.jg;
import j3.g3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001au\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0017\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource;", "source", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/v;", "fontSize", "Ln3/e0;", "fontWeight", "Lu3/j;", "textAlign", "lineHeight", "Lu3/v;", "overflow", "", "maxLines", "Lj3/g3;", "style", "", "PhotoPassGlueText-jsLyaag", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource;JJLn3/e0;Lu3/j;JIILj3/g3;Ln1/m;II)V", "PhotoPassGlueText", "PhotoPassGlueTextResIdPreview", "(Ln1/m;I)V", "PhotoPassGlueTextRawPreview", "PhotoPassGlueTextFormattedPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGlueText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGlueText.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,146:1\n75#2:147\n*S KotlinDebug\n*F\n+ 1 PhotoPassGlueText.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextKt\n*L\n84#1:147\n*E\n"})
public final class PhotoPassGlueTextKt {
    /* JADX WARN: Code duplicated, block: B:102:0x012d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0143  */
    /* JADX WARN: Code duplicated, block: B:112:0x014c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0156  */
    /* JADX WARN: Code duplicated, block: B:121:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x017b  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0182  */
    /* JADX WARN: Code duplicated, block: B:126:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x0197  */
    /* JADX WARN: Code duplicated, block: B:135:0x019b  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01de  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:157:0x020f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0214  */
    /* JADX WARN: Code duplicated, block: B:161:0x0227  */
    /* JADX WARN: Code duplicated, block: B:163:0x022b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0280  */
    /* JADX WARN: Code duplicated, block: B:168:0x0296  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:173:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    /* JADX INFO: renamed from: PhotoPassGlueText-jsLyaag, reason: not valid java name */
    public static final void m412PhotoPassGlueTextjsLyaag(@Nullable androidx.compose.ui.e eVar, @NotNull final PhotoPassGlueTextSource photoPassGlueTextSource, long j, long j2, @Nullable n3.e0 e0Var, @Nullable u3.j jVar, long j3, int i, int i2, @Nullable g3 g3Var, @Nullable n1.m mVar, final int i3, final int i4) {
        int i5;
        long j4;
        int i6;
        long j5;
        int i7;
        int i8;
        n3.e0 e0Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        final int i19;
        final long j6;
        final long j7;
        final n3.e0 e0Var3;
        final u3.j jVar2;
        final long j8;
        final int i20;
        final g3 g3Var2;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        long j9;
        long jA;
        long jA2;
        int iA;
        int i21;
        g3 g3Var3;
        long j10;
        u3.j jVar3;
        long j11;
        n3.e0 e0Var4;
        int i22;
        int i23;
        long j12;
        String text;
        PhotoPassGlueTextSource.FromResource fromResource;
        String strA;
        Intrinsics.checkNotNullParameter(photoPassGlueTextSource, "source");
        n1.m mVarA = mVar.A(1614574988);
        int i24 = i4 & 1;
        if (i24 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (mVarA.changed(eVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= mVarA.changed(photoPassGlueTextSource) ? 32 : 16;
        }
        int i25 = i4 & 4;
        if (i25 == 0) {
            if ((i3 & 384) == 0) {
                j4 = j;
                i5 |= mVarA.x(j4) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    j5 = j2;
                    if (mVarA.x(j5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        e0Var2 = e0Var;
                        if (mVarA.changed(e0Var2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (mVarA.changed(jVar)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        i13 = i24;
                    } else {
                        i13 = i24;
                        if ((i3 & 1572864) == 0) {
                            if (mVarA.x(j3)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i5 |= i14;
                        }
                    }
                    i15 = i4 & 128;
                    if (i15 != 0) {
                        if ((i3 & 12582912) == 0) {
                            if (mVarA.w(i)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i5 |= i16;
                        }
                        i17 = i4 & 256;
                        if (i17 != 0) {
                            if ((i3 & 100663296) == 0) {
                                if (mVarA.w(i2)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i5 |= i18;
                            }
                            if ((i3 & 805306368) != 0) {
                                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                            }
                            if ((i5 & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (mVarA.e(z, i5 & 1)) {
                                mVarA.Q();
                                if ((i3 & 1) != 0 || mVarA.p()) {
                                    if (i13 != 0) {
                                        eVar3 = androidx.compose.ui.e.a;
                                    } else {
                                        eVar3 = eVar;
                                    }
                                    if (i25 != 0) {
                                        j9 = androidx.compose.ui.graphics.i0.b.j();
                                    } else {
                                        j9 = j4;
                                    }
                                    if (i6 != 0) {
                                        jA = x3.v.b.a();
                                    } else {
                                        jA = j5;
                                    }
                                    if (i8 != 0) {
                                        e0Var2 = null;
                                    }
                                    u3.j jVar4 = i10 == 0 ? jVar : null;
                                    if (i12 != 0) {
                                        jA2 = x3.v.b.a();
                                    } else {
                                        jA2 = j3;
                                    }
                                    if (i15 != 0) {
                                        iA = u3.v.a.a();
                                    } else {
                                        iA = i;
                                    }
                                    if (i17 != 0) {
                                        i21 = Integer.MAX_VALUE;
                                    } else {
                                        i21 = i2;
                                    }
                                    if ((i4 & 512) != 0) {
                                        i5 &= -1879048193;
                                        g3Var3 = (g3) mVarA.l(jg.q());
                                    } else {
                                        g3Var3 = g3Var;
                                    }
                                    j10 = jA;
                                    jVar3 = jVar4;
                                    j11 = jA2;
                                    e0Var4 = e0Var2;
                                    i22 = iA;
                                    i23 = i21;
                                    j12 = j9;
                                } else {
                                    mVarA.n();
                                    if ((i4 & 512) != 0) {
                                        i5 &= -1879048193;
                                    }
                                    eVar3 = eVar;
                                    jVar3 = jVar;
                                    j11 = j3;
                                    i22 = i;
                                    i23 = i2;
                                    g3Var3 = g3Var;
                                    j12 = j4;
                                    j10 = j5;
                                    e0Var4 = e0Var2;
                                }
                                mVarA.H();
                                if (n1.w.P()) {
                                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                                }
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                    mVarA.s(465245335);
                                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                    if (fromResource.getFormatArgs().length == 0) {
                                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                    } else {
                                        Object[] formatArgs = fromResource.getFormatArgs();
                                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs, formatArgs.length));
                                    }
                                    mVarA.q();
                                } else {
                                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                        mVarA.s(1123384561);
                                        mVarA.q();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    mVarA.s(1123396304);
                                    mVarA.q();
                                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                                }
                                String str = text;
                                int i26 = i5 << 3;
                                androidx.compose.ui.e eVar4 = eVar3;
                                jg.j(str, eVar4, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i26 & 57344) | (i26 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                                mVar2 = mVarA;
                                if (n1.w.P()) {
                                    n1.w.X();
                                }
                                eVar2 = eVar4;
                                j6 = j12;
                                j7 = j10;
                                e0Var3 = e0Var4;
                                jVar2 = jVar3;
                                j8 = j11;
                                i20 = i22;
                                i19 = i23;
                                g3Var2 = g3Var3;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                eVar2 = eVar;
                                i19 = i2;
                                j6 = j4;
                                j7 = j5;
                                e0Var3 = e0Var2;
                                jVar2 = jVar;
                                j8 = j3;
                                i20 = i;
                                g3Var2 = g3Var;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                    public final Object invoke(Object obj, Object obj2) {
                                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i5 |= 100663296;
                        if ((i3 & 805306368) != 0) {
                            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i5 & 1)) {
                            mVarA.Q();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            } else {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                            }
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                mVarA.s(465245335);
                                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                if (fromResource.getFormatArgs().length == 0) {
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                } else {
                                    Object[] formatArgs2 = fromResource.getFormatArgs();
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs2, formatArgs2.length));
                                }
                                mVarA.q();
                            } else {
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                    mVarA.s(1123384561);
                                    mVarA.q();
                                    throw new NoWhenBranchMatchedException();
                                }
                                mVarA.s(1123396304);
                                mVarA.q();
                                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                            }
                            String str2 = text;
                            int i27 = i5 << 3;
                            androidx.compose.ui.e eVar5 = eVar3;
                            jg.j(str2, eVar5, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i27 & 57344) | (i27 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                            mVar2 = mVarA;
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar5;
                            j6 = j12;
                            j7 = j10;
                            e0Var3 = e0Var4;
                            jVar2 = jVar3;
                            j8 = j11;
                            i20 = i22;
                            i19 = i23;
                            g3Var2 = g3Var3;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            i19 = i2;
                            j6 = j4;
                            j7 = j5;
                            e0Var3 = e0Var2;
                            jVar2 = jVar;
                            j8 = j3;
                            i20 = i;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 12582912;
                    i17 = i4 & 256;
                    if (i17 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (mVarA.w(i2)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i5 |= i18;
                        }
                        if ((i3 & 805306368) != 0) {
                            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i5 & 1)) {
                            mVarA.Q();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            } else {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                            }
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                mVarA.s(465245335);
                                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                if (fromResource.getFormatArgs().length == 0) {
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                } else {
                                    Object[] formatArgs3 = fromResource.getFormatArgs();
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs3, formatArgs3.length));
                                }
                                mVarA.q();
                            } else {
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                    mVarA.s(1123384561);
                                    mVarA.q();
                                    throw new NoWhenBranchMatchedException();
                                }
                                mVarA.s(1123396304);
                                mVarA.q();
                                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                            }
                            String str3 = text;
                            int i28 = i5 << 3;
                            androidx.compose.ui.e eVar6 = eVar3;
                            jg.j(str3, eVar6, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i28 & 57344) | (i28 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                            mVar2 = mVarA;
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar6;
                            j6 = j12;
                            j7 = j10;
                            e0Var3 = e0Var4;
                            jVar2 = jVar3;
                            j8 = j11;
                            i20 = i22;
                            i19 = i23;
                            g3Var2 = g3Var3;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            i19 = i2;
                            j6 = j4;
                            j7 = j5;
                            e0Var3 = e0Var2;
                            jVar2 = jVar;
                            j8 = j3;
                            i20 = i;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs4 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs4, formatArgs4.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str4 = text;
                        int i29 = i5 << 3;
                        androidx.compose.ui.e eVar7 = eVar3;
                        jg.j(str4, eVar7, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i29 & 57344) | (i29 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar7;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                e0Var2 = e0Var;
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (mVarA.changed(jVar)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    i13 = i24;
                } else {
                    i13 = i24;
                    if ((i3 & 1572864) == 0) {
                        if (mVarA.x(j3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = i4 & 128;
                if (i15 != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (mVarA.w(i)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    i17 = i4 & 256;
                    if (i17 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (mVarA.w(i2)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i5 |= i18;
                        }
                        if ((i3 & 805306368) != 0) {
                            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i5 & 1)) {
                            mVarA.Q();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            } else {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                            }
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                mVarA.s(465245335);
                                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                if (fromResource.getFormatArgs().length == 0) {
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                } else {
                                    Object[] formatArgs5 = fromResource.getFormatArgs();
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs5, formatArgs5.length));
                                }
                                mVarA.q();
                            } else {
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                    mVarA.s(1123384561);
                                    mVarA.q();
                                    throw new NoWhenBranchMatchedException();
                                }
                                mVarA.s(1123396304);
                                mVarA.q();
                                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                            }
                            String str5 = text;
                            int i210 = i5 << 3;
                            androidx.compose.ui.e eVar8 = eVar3;
                            jg.j(str5, eVar8, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i210 & 57344) | (i210 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                            mVar2 = mVarA;
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar8;
                            j6 = j12;
                            j7 = j10;
                            e0Var3 = e0Var4;
                            jVar2 = jVar3;
                            j8 = j11;
                            i20 = i22;
                            i19 = i23;
                            g3Var2 = g3Var3;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            i19 = i2;
                            j6 = j4;
                            j7 = j5;
                            e0Var3 = e0Var2;
                            jVar2 = jVar;
                            j8 = j3;
                            i20 = i;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs6 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs6, formatArgs6.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str6 = text;
                        int i211 = i5 << 3;
                        androidx.compose.ui.e eVar9 = eVar3;
                        jg.j(str6, eVar9, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i211 & 57344) | (i211 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar9;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 12582912;
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs7 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs7, formatArgs7.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str7 = text;
                        int i212 = i5 << 3;
                        androidx.compose.ui.e eVar10 = eVar3;
                        jg.j(str7, eVar10, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i212 & 57344) | (i212 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar10;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs8 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs8, formatArgs8.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str8 = text;
                    int i213 = i5 << 3;
                    androidx.compose.ui.e eVar11 = eVar3;
                    jg.j(str8, eVar11, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i213 & 57344) | (i213 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar11;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            j5 = j2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    e0Var2 = e0Var;
                    if (mVarA.changed(e0Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (mVarA.changed(jVar)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    i13 = i24;
                } else {
                    i13 = i24;
                    if ((i3 & 1572864) == 0) {
                        if (mVarA.x(j3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = i4 & 128;
                if (i15 != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (mVarA.w(i)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    i17 = i4 & 256;
                    if (i17 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (mVarA.w(i2)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i5 |= i18;
                        }
                        if ((i3 & 805306368) != 0) {
                            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i5 & 1)) {
                            mVarA.Q();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            } else {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                            }
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                mVarA.s(465245335);
                                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                if (fromResource.getFormatArgs().length == 0) {
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                } else {
                                    Object[] formatArgs9 = fromResource.getFormatArgs();
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs9, formatArgs9.length));
                                }
                                mVarA.q();
                            } else {
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                    mVarA.s(1123384561);
                                    mVarA.q();
                                    throw new NoWhenBranchMatchedException();
                                }
                                mVarA.s(1123396304);
                                mVarA.q();
                                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                            }
                            String str9 = text;
                            int i214 = i5 << 3;
                            androidx.compose.ui.e eVar12 = eVar3;
                            jg.j(str9, eVar12, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i214 & 57344) | (i214 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                            mVar2 = mVarA;
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar12;
                            j6 = j12;
                            j7 = j10;
                            e0Var3 = e0Var4;
                            jVar2 = jVar3;
                            j8 = j11;
                            i20 = i22;
                            i19 = i23;
                            g3Var2 = g3Var3;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            i19 = i2;
                            j6 = j4;
                            j7 = j5;
                            e0Var3 = e0Var2;
                            jVar2 = jVar;
                            j8 = j3;
                            i20 = i;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs10 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs10, formatArgs10.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str10 = text;
                        int i215 = i5 << 3;
                        androidx.compose.ui.e eVar13 = eVar3;
                        jg.j(str10, eVar13, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i215 & 57344) | (i215 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar13;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 12582912;
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs11 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs11, formatArgs11.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str11 = text;
                        int i216 = i5 << 3;
                        androidx.compose.ui.e eVar14 = eVar3;
                        jg.j(str11, eVar14, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i216 & 57344) | (i216 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar14;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs12 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs12, formatArgs12.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str12 = text;
                    int i217 = i5 << 3;
                    androidx.compose.ui.e eVar15 = eVar3;
                    jg.j(str12, eVar15, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i217 & 57344) | (i217 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar15;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            e0Var2 = e0Var;
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA.changed(jVar)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                i13 = i24;
            } else {
                i13 = i24;
                if ((i3 & 1572864) == 0) {
                    if (mVarA.x(j3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = i4 & 128;
            if (i15 != 0) {
                if ((i3 & 12582912) == 0) {
                    if (mVarA.w(i)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs13 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs13, formatArgs13.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str13 = text;
                        int i218 = i5 << 3;
                        androidx.compose.ui.e eVar16 = eVar3;
                        jg.j(str13, eVar16, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i218 & 57344) | (i218 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar16;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs14 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs14, formatArgs14.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str14 = text;
                    int i219 = i5 << 3;
                    androidx.compose.ui.e eVar17 = eVar3;
                    jg.j(str14, eVar17, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i219 & 57344) | (i219 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar17;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 12582912;
            i17 = i4 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (mVarA.w(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs15 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs15, formatArgs15.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str15 = text;
                    int i2110 = i5 << 3;
                    androidx.compose.ui.e eVar18 = eVar3;
                    jg.j(str15, eVar18, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2110 & 57344) | (i2110 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar18;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i3 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                } else {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                }
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                    mVarA.s(465245335);
                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                    if (fromResource.getFormatArgs().length == 0) {
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                    } else {
                        Object[] formatArgs16 = fromResource.getFormatArgs();
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs16, formatArgs16.length));
                    }
                    mVarA.q();
                } else {
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                        mVarA.s(1123384561);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1123396304);
                    mVarA.q();
                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                }
                String str16 = text;
                int i2111 = i5 << 3;
                androidx.compose.ui.e eVar19 = eVar3;
                jg.j(str16, eVar19, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2111 & 57344) | (i2111 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar19;
                j6 = j12;
                j7 = j10;
                e0Var3 = e0Var4;
                jVar2 = jVar3;
                j8 = j11;
                i20 = i22;
                i19 = i23;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                i19 = i2;
                j6 = j4;
                j7 = j5;
                e0Var3 = e0Var2;
                jVar2 = jVar;
                j8 = j3;
                i20 = i;
                g3Var2 = g3Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        j4 = j;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                j5 = j2;
                if (mVarA.x(j5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    e0Var2 = e0Var;
                    if (mVarA.changed(e0Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (mVarA.changed(jVar)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    i13 = i24;
                } else {
                    i13 = i24;
                    if ((i3 & 1572864) == 0) {
                        if (mVarA.x(j3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = i4 & 128;
                if (i15 != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (mVarA.w(i)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    i17 = i4 & 256;
                    if (i17 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (mVarA.w(i2)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i5 |= i18;
                        }
                        if ((i3 & 805306368) != 0) {
                            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i5 & 1)) {
                            mVarA.Q();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            } else {
                                if (i13 != 0) {
                                    eVar3 = androidx.compose.ui.e.a;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i25 != 0) {
                                    j9 = androidx.compose.ui.graphics.i0.b.j();
                                } else {
                                    j9 = j4;
                                }
                                if (i6 != 0) {
                                    jA = x3.v.b.a();
                                } else {
                                    jA = j5;
                                }
                                if (i8 != 0) {
                                    e0Var2 = null;
                                }
                                if (i10 == 0) {
                                }
                                if (i12 != 0) {
                                    jA2 = x3.v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i15 != 0) {
                                    iA = u3.v.a.a();
                                } else {
                                    iA = i;
                                }
                                if (i17 != 0) {
                                    i21 = Integer.MAX_VALUE;
                                } else {
                                    i21 = i2;
                                }
                                if ((i4 & 512) != 0) {
                                    i5 &= -1879048193;
                                    g3Var3 = (g3) mVarA.l(jg.q());
                                } else {
                                    g3Var3 = g3Var;
                                }
                                j10 = jA;
                                jVar3 = jVar4;
                                j11 = jA2;
                                e0Var4 = e0Var2;
                                i22 = iA;
                                i23 = i21;
                                j12 = j9;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                            }
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                                mVarA.s(465245335);
                                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                                if (fromResource.getFormatArgs().length == 0) {
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                                } else {
                                    Object[] formatArgs17 = fromResource.getFormatArgs();
                                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs17, formatArgs17.length));
                                }
                                mVarA.q();
                            } else {
                                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                    mVarA.s(1123384561);
                                    mVarA.q();
                                    throw new NoWhenBranchMatchedException();
                                }
                                mVarA.s(1123396304);
                                mVarA.q();
                                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                            }
                            String str17 = text;
                            int i2112 = i5 << 3;
                            androidx.compose.ui.e eVar110 = eVar3;
                            jg.j(str17, eVar110, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2112 & 57344) | (i2112 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                            mVar2 = mVarA;
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            eVar2 = eVar110;
                            j6 = j12;
                            j7 = j10;
                            e0Var3 = e0Var4;
                            jVar2 = jVar3;
                            j8 = j11;
                            i20 = i22;
                            i19 = i23;
                            g3Var2 = g3Var3;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            i19 = i2;
                            j6 = j4;
                            j7 = j5;
                            e0Var3 = e0Var2;
                            jVar2 = jVar;
                            j8 = j3;
                            i20 = i;
                            g3Var2 = g3Var;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs18 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs18, formatArgs18.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str18 = text;
                        int i2113 = i5 << 3;
                        androidx.compose.ui.e eVar111 = eVar3;
                        jg.j(str18, eVar111, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2113 & 57344) | (i2113 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar111;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 12582912;
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs19 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs19, formatArgs19.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str19 = text;
                        int i2114 = i5 << 3;
                        androidx.compose.ui.e eVar112 = eVar3;
                        jg.j(str19, eVar112, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2114 & 57344) | (i2114 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar112;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs110 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs110, formatArgs110.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str110 = text;
                    int i2115 = i5 << 3;
                    androidx.compose.ui.e eVar113 = eVar3;
                    jg.j(str110, eVar113, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2115 & 57344) | (i2115 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar113;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            e0Var2 = e0Var;
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA.changed(jVar)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                i13 = i24;
            } else {
                i13 = i24;
                if ((i3 & 1572864) == 0) {
                    if (mVarA.x(j3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = i4 & 128;
            if (i15 != 0) {
                if ((i3 & 12582912) == 0) {
                    if (mVarA.w(i)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs111 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs111, formatArgs111.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str111 = text;
                        int i2116 = i5 << 3;
                        androidx.compose.ui.e eVar114 = eVar3;
                        jg.j(str111, eVar114, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2116 & 57344) | (i2116 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar114;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs112 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs112, formatArgs112.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str112 = text;
                    int i2117 = i5 << 3;
                    androidx.compose.ui.e eVar115 = eVar3;
                    jg.j(str112, eVar115, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2117 & 57344) | (i2117 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar115;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 12582912;
            i17 = i4 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (mVarA.w(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs113 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs113, formatArgs113.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str113 = text;
                    int i2118 = i5 << 3;
                    androidx.compose.ui.e eVar116 = eVar3;
                    jg.j(str113, eVar116, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2118 & 57344) | (i2118 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar116;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i3 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                } else {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                }
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                    mVarA.s(465245335);
                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                    if (fromResource.getFormatArgs().length == 0) {
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                    } else {
                        Object[] formatArgs114 = fromResource.getFormatArgs();
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs114, formatArgs114.length));
                    }
                    mVarA.q();
                } else {
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                        mVarA.s(1123384561);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1123396304);
                    mVarA.q();
                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                }
                String str114 = text;
                int i2119 = i5 << 3;
                androidx.compose.ui.e eVar117 = eVar3;
                jg.j(str114, eVar117, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i2119 & 57344) | (i2119 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar117;
                j6 = j12;
                j7 = j10;
                e0Var3 = e0Var4;
                jVar2 = jVar3;
                j8 = j11;
                i20 = i22;
                i19 = i23;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                i19 = i2;
                j6 = j4;
                j7 = j5;
                e0Var3 = e0Var2;
                jVar2 = jVar;
                j8 = j3;
                i20 = i;
                g3Var2 = g3Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        j5 = j2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                e0Var2 = e0Var;
                if (mVarA.changed(e0Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA.changed(jVar)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                i13 = i24;
            } else {
                i13 = i24;
                if ((i3 & 1572864) == 0) {
                    if (mVarA.x(j3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = i4 & 128;
            if (i15 != 0) {
                if ((i3 & 12582912) == 0) {
                    if (mVarA.w(i)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 256;
                if (i17 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (mVarA.w(i2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i5 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        } else {
                            if (i13 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i25 != 0) {
                                j9 = androidx.compose.ui.graphics.i0.b.j();
                            } else {
                                j9 = j4;
                            }
                            if (i6 != 0) {
                                jA = x3.v.b.a();
                            } else {
                                jA = j5;
                            }
                            if (i8 != 0) {
                                e0Var2 = null;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                jA2 = x3.v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i15 != 0) {
                                iA = u3.v.a.a();
                            } else {
                                iA = i;
                            }
                            if (i17 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i2;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                g3Var3 = (g3) mVarA.l(jg.q());
                            } else {
                                g3Var3 = g3Var;
                            }
                            j10 = jA;
                            jVar3 = jVar4;
                            j11 = jA2;
                            e0Var4 = e0Var2;
                            i22 = iA;
                            i23 = i21;
                            j12 = j9;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                        }
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                            mVarA.s(465245335);
                            fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                            strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                            if (fromResource.getFormatArgs().length == 0) {
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                            } else {
                                Object[] formatArgs115 = fromResource.getFormatArgs();
                                text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs115, formatArgs115.length));
                            }
                            mVarA.q();
                        } else {
                            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                                mVarA.s(1123384561);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(1123396304);
                            mVarA.q();
                            text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                        }
                        String str115 = text;
                        int i21110 = i5 << 3;
                        androidx.compose.ui.e eVar118 = eVar3;
                        jg.j(str115, eVar118, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21110 & 57344) | (i21110 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                        mVar2 = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar2 = eVar118;
                        j6 = j12;
                        j7 = j10;
                        e0Var3 = e0Var4;
                        jVar2 = jVar3;
                        j8 = j11;
                        i20 = i22;
                        i19 = i23;
                        g3Var2 = g3Var3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        i19 = i2;
                        j6 = j4;
                        j7 = j5;
                        e0Var3 = e0Var2;
                        jVar2 = jVar;
                        j8 = j3;
                        i20 = i;
                        g3Var2 = g3Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs116 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs116, formatArgs116.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str116 = text;
                    int i21111 = i5 << 3;
                    androidx.compose.ui.e eVar119 = eVar3;
                    jg.j(str116, eVar119, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21111 & 57344) | (i21111 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar119;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 12582912;
            i17 = i4 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (mVarA.w(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs117 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs117, formatArgs117.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str117 = text;
                    int i21112 = i5 << 3;
                    androidx.compose.ui.e eVar1110 = eVar3;
                    jg.j(str117, eVar1110, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21112 & 57344) | (i21112 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar1110;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i3 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                } else {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                }
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                    mVarA.s(465245335);
                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                    if (fromResource.getFormatArgs().length == 0) {
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                    } else {
                        Object[] formatArgs118 = fromResource.getFormatArgs();
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs118, formatArgs118.length));
                    }
                    mVarA.q();
                } else {
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                        mVarA.s(1123384561);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1123396304);
                    mVarA.q();
                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                }
                String str118 = text;
                int i21113 = i5 << 3;
                androidx.compose.ui.e eVar1111 = eVar3;
                jg.j(str118, eVar1111, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21113 & 57344) | (i21113 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar1111;
                j6 = j12;
                j7 = j10;
                e0Var3 = e0Var4;
                jVar2 = jVar3;
                j8 = j11;
                i20 = i22;
                i19 = i23;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                i19 = i2;
                j6 = j4;
                j7 = j5;
                e0Var3 = e0Var2;
                jVar2 = jVar;
                j8 = j3;
                i20 = i;
                g3Var2 = g3Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        e0Var2 = e0Var;
        i10 = i4 & 32;
        if (i10 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (mVarA.changed(jVar)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i5 |= i11;
        }
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
            i13 = i24;
        } else {
            i13 = i24;
            if ((i3 & 1572864) == 0) {
                if (mVarA.x(j3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
        }
        i15 = i4 & 128;
        if (i15 != 0) {
            if ((i3 & 12582912) == 0) {
                if (mVarA.w(i)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            i17 = i4 & 256;
            if (i17 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (mVarA.w(i2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    } else {
                        if (i13 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i25 != 0) {
                            j9 = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            j9 = j4;
                        }
                        if (i6 != 0) {
                            jA = x3.v.b.a();
                        } else {
                            jA = j5;
                        }
                        if (i8 != 0) {
                            e0Var2 = null;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            jA2 = x3.v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i15 != 0) {
                            iA = u3.v.a.a();
                        } else {
                            iA = i;
                        }
                        if (i17 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i2;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            g3Var3 = (g3) mVarA.l(jg.q());
                        } else {
                            g3Var3 = g3Var;
                        }
                        j10 = jA;
                        jVar3 = jVar4;
                        j11 = jA2;
                        e0Var4 = e0Var2;
                        i22 = iA;
                        i23 = i21;
                        j12 = j9;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                    }
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                        mVarA.s(465245335);
                        fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                        strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                        if (fromResource.getFormatArgs().length == 0) {
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                        } else {
                            Object[] formatArgs119 = fromResource.getFormatArgs();
                            text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs119, formatArgs119.length));
                        }
                        mVarA.q();
                    } else {
                        if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                            mVarA.s(1123384561);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(1123396304);
                        mVarA.q();
                        text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                    }
                    String str119 = text;
                    int i21114 = i5 << 3;
                    androidx.compose.ui.e eVar1112 = eVar3;
                    jg.j(str119, eVar1112, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21114 & 57344) | (i21114 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                    mVar2 = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar1112;
                    j6 = j12;
                    j7 = j10;
                    e0Var3 = e0Var4;
                    jVar2 = jVar3;
                    j8 = j11;
                    i20 = i22;
                    i19 = i23;
                    g3Var2 = g3Var3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    i19 = i2;
                    j6 = j4;
                    j7 = j5;
                    e0Var3 = e0Var2;
                    jVar2 = jVar;
                    j8 = j3;
                    i20 = i;
                    g3Var2 = g3Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i3 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                } else {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                }
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                    mVarA.s(465245335);
                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                    if (fromResource.getFormatArgs().length == 0) {
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                    } else {
                        Object[] formatArgs1110 = fromResource.getFormatArgs();
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs1110, formatArgs1110.length));
                    }
                    mVarA.q();
                } else {
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                        mVarA.s(1123384561);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1123396304);
                    mVarA.q();
                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                }
                String str1110 = text;
                int i21115 = i5 << 3;
                androidx.compose.ui.e eVar1113 = eVar3;
                jg.j(str1110, eVar1113, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21115 & 57344) | (i21115 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar1113;
                j6 = j12;
                j7 = j10;
                e0Var3 = e0Var4;
                jVar2 = jVar3;
                j8 = j11;
                i20 = i22;
                i19 = i23;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                i19 = i2;
                j6 = j4;
                j7 = j5;
                e0Var3 = e0Var2;
                jVar2 = jVar;
                j8 = j3;
                i20 = i;
                g3Var2 = g3Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 12582912;
        i17 = i4 & 256;
        if (i17 != 0) {
            if ((i3 & 100663296) == 0) {
                if (mVarA.w(i2)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i5 |= i18;
            }
            if ((i3 & 805306368) != 0) {
                i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                } else {
                    if (i13 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i25 != 0) {
                        j9 = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        j9 = j4;
                    }
                    if (i6 != 0) {
                        jA = x3.v.b.a();
                    } else {
                        jA = j5;
                    }
                    if (i8 != 0) {
                        e0Var2 = null;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        jA2 = x3.v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i15 != 0) {
                        iA = u3.v.a.a();
                    } else {
                        iA = i;
                    }
                    if (i17 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i2;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        g3Var3 = (g3) mVarA.l(jg.q());
                    } else {
                        g3Var3 = g3Var;
                    }
                    j10 = jA;
                    jVar3 = jVar4;
                    j11 = jA2;
                    e0Var4 = e0Var2;
                    i22 = iA;
                    i23 = i21;
                    j12 = j9;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
                }
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                    mVarA.s(465245335);
                    fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                    strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                    if (fromResource.getFormatArgs().length == 0) {
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                    } else {
                        Object[] formatArgs1111 = fromResource.getFormatArgs();
                        text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs1111, formatArgs1111.length));
                    }
                    mVarA.q();
                } else {
                    if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                        mVarA.s(1123384561);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1123396304);
                    mVarA.q();
                    text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
                }
                String str1111 = text;
                int i21116 = i5 << 3;
                androidx.compose.ui.e eVar1114 = eVar3;
                jg.j(str1111, eVar1114, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21116 & 57344) | (i21116 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar1114;
                j6 = j12;
                j7 = j10;
                e0Var3 = e0Var4;
                jVar2 = jVar3;
                j8 = j11;
                i20 = i22;
                i19 = i23;
                g3Var2 = g3Var3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                i19 = i2;
                j6 = j4;
                j7 = j5;
                e0Var3 = e0Var2;
                jVar2 = jVar;
                j8 = j3;
                i20 = i;
                g3Var2 = g3Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 100663296;
        if ((i3 & 805306368) != 0) {
            i5 |= ((i4 & 512) == 0 || !mVarA.changed(g3Var)) ? 268435456 : 536870912;
        }
        if ((i5 & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i5 & 1)) {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i25 != 0) {
                    j9 = androidx.compose.ui.graphics.i0.b.j();
                } else {
                    j9 = j4;
                }
                if (i6 != 0) {
                    jA = x3.v.b.a();
                } else {
                    jA = j5;
                }
                if (i8 != 0) {
                    e0Var2 = null;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    jA2 = x3.v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i15 != 0) {
                    iA = u3.v.a.a();
                } else {
                    iA = i;
                }
                if (i17 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i2;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    g3Var3 = (g3) mVarA.l(jg.q());
                } else {
                    g3Var3 = g3Var;
                }
                j10 = jA;
                jVar3 = jVar4;
                j11 = jA2;
                e0Var4 = e0Var2;
                i22 = iA;
                i23 = i21;
                j12 = j9;
            } else {
                if (i13 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i25 != 0) {
                    j9 = androidx.compose.ui.graphics.i0.b.j();
                } else {
                    j9 = j4;
                }
                if (i6 != 0) {
                    jA = x3.v.b.a();
                } else {
                    jA = j5;
                }
                if (i8 != 0) {
                    e0Var2 = null;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    jA2 = x3.v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i15 != 0) {
                    iA = u3.v.a.a();
                } else {
                    iA = i;
                }
                if (i17 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i2;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    g3Var3 = (g3) mVarA.l(jg.q());
                } else {
                    g3Var3 = g3Var;
                }
                j10 = jA;
                jVar3 = jVar4;
                j11 = jA2;
                e0Var4 = e0Var2;
                i22 = iA;
                i23 = i21;
                j12 = j9;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1614574988, i5, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueText (PhotoPassGlueText.kt:84)");
            }
            if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromResource) {
                mVarA.s(465245335);
                fromResource = (PhotoPassGlueTextSource.FromResource) photoPassGlueTextSource;
                strA = e3.h.a(fromResource.getResId(), mVarA, 0);
                if (fromResource.getFormatArgs().length == 0) {
                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(strA);
                } else {
                    Object[] formatArgs1112 = fromResource.getFormatArgs();
                    text = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(strA, Arrays.copyOf(formatArgs1112, formatArgs1112.length));
                }
                mVarA.q();
            } else {
                if (photoPassGlueTextSource instanceof PhotoPassGlueTextSource.FromString) {
                    mVarA.s(1123384561);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1123396304);
                mVarA.q();
                text = ((PhotoPassGlueTextSource.FromString) photoPassGlueTextSource).getText();
            }
            String str1112 = text;
            int i21117 = i5 << 3;
            androidx.compose.ui.e eVar1115 = eVar3;
            jg.j(str1112, eVar1115, j12, (i3) null, j10, (n3.z) null, e0Var4, (n3.m) null, 0L, (u3.k) null, jVar3, j11, i22, false, i23, 0, (Function1) null, g3Var3, mVarA, (i21117 & 57344) | (i21117 & 112) | (i5 & 896) | ((i5 << 6) & 3670016), ((i5 >> 15) & 1022) | ((i5 >> 12) & 57344) | (29360128 & (i5 >> 6)), 107432);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar1115;
            j6 = j12;
            j7 = j10;
            e0Var3 = e0Var4;
            jVar2 = jVar3;
            j8 = j11;
            i20 = i22;
            i19 = i23;
            g3Var2 = g3Var3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
            i19 = i2;
            j6 = j4;
            j7 = j5;
            e0Var3 = e0Var2;
            jVar2 = jVar;
            j8 = j3;
            i20 = i;
            g3Var2 = g3Var;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGlueTextKt.PhotoPassGlueText_jsLyaag$lambda$0(eVar2, photoPassGlueTextSource, j6, j7, e0Var3, jVar2, j8, i20, i19, g3Var2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PhotoPassGlueTextFormattedPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-29660491);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-29660491, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextFormattedPreview (PhotoPassGlueText.kt:132)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGlueTextKt.INSTANCE.getLambda$305284650$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.e0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGlueTextKt.PhotoPassGlueTextFormattedPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGlueTextFormattedPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGlueTextFormattedPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGlueTextRawPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1435175671);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1435175671, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextRawPreview (PhotoPassGlueText.kt:124)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGlueTextKt.INSTANCE.m407getLambda$910242754$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.f0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGlueTextKt.PhotoPassGlueTextRawPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGlueTextRawPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGlueTextRawPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGlueTextResIdPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1250299466);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1250299466, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextResIdPreview (PhotoPassGlueText.kt:115)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGlueTextKt.INSTANCE.getLambda$699060139$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.c0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGlueTextKt.PhotoPassGlueTextResIdPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGlueTextResIdPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGlueTextResIdPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGlueText_jsLyaag$lambda$0(androidx.compose.ui.e eVar, PhotoPassGlueTextSource photoPassGlueTextSource, long j, long j2, n3.e0 e0Var, u3.j jVar, long j3, int i, int i2, g3 g3Var, int i3, int i4, n1.m mVar, int i5) {
        m412PhotoPassGlueTextjsLyaag(eVar, photoPassGlueTextSource, j, j2, e0Var, jVar, j3, i, i2, g3Var, mVar, b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
