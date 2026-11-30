package hh0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.v1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g2.g;
import g3.u2;
import g3.z2;
import java.util.Map;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.u;
import n3.e;
import o0.d2;
import o0.i3;
import oo0.g2;
import r3.h;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aË\u0001\u0010!\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dH\u0001¢\u0006\u0004\b!\u0010\"\u001aß\u0001\u0010'\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020%0$2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {MMEConstants.EMPTY, "text", "Lg3/z2;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/v;", "fontSize", "Lk3/y;", "fontStyle", "Lk3/d0;", "fontWeight", "Lk3/l;", "fontFamily", "letterSpacing", "Lr3/k;", "textDecoration", "Lr3/j;", "textAlign", "lineHeight", "Lr3/v;", "overflow", MMEConstants.EMPTY, "softWrap", MMEConstants.EMPTY, "maxLines", "minLines", "Lkotlin/Function1;", "Lg3/u2;", MMEConstants.EMPTY, "onTextLayout", "d", "(Ljava/lang/String;Lg3/z2;Landroidx/compose/ui/Modifier;JJLk3/y;Lk3/d0;Lk3/l;JLr3/k;IJIZIILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lg3/e;", MMEConstants.EMPTY, "Lo0/d2;", "inlineContent", "e", "(Lg3/e;Lg3/z2;Landroidx/compose/ui/Modifier;JJLk3/y;Lk3/d0;Lk3/l;JLr3/k;IJIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nTextWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextWrapper.kt\ncom/mikepenz/markdown/compose/elements/material/TextWrapperKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,124:1\n635#2:125\n635#2:126\n635#2:140\n635#2:141\n75#3:127\n75#3:142\n1247#4,6:128\n1247#4,6:134\n1247#4,6:143\n*S KotlinDebug\n*F\n+ 1 TextWrapper.kt\ncom/mikepenz/markdown/compose/elements/material/TextWrapperKt\n*L\n42#1:125\n44#1:126\n94#1:140\n96#1:141\n47#1:127\n99#1:142\n68#1:128,6\n91#1:134,6\n121#1:143,6\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements l0 {
        final /* synthetic */ long a;

        a(long j) {
            this.a = j;
        }

        public final long a() {
            return this.a;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements l0 {
        final /* synthetic */ long a;

        b(long j) {
            this.a = j;
        }

        public final long a() {
            return this.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0139  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0194  */
    /* JADX WARN: Code duplicated, block: B:132:0x0197  */
    /* JADX WARN: Code duplicated, block: B:134:0x019d  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01db  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:165:0x0200  */
    /* JADX WARN: Code duplicated, block: B:167:0x0206  */
    /* JADX WARN: Code duplicated, block: B:170:0x020d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0215  */
    /* JADX WARN: Code duplicated, block: B:175:0x021a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0220  */
    /* JADX WARN: Code duplicated, block: B:179:0x0226  */
    /* JADX WARN: Code duplicated, block: B:180:0x0229  */
    /* JADX WARN: Code duplicated, block: B:184:0x0239  */
    /* JADX WARN: Code duplicated, block: B:190:0x026a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0271  */
    /* JADX WARN: Code duplicated, block: B:200:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x029d  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:208:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:210:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:212:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:214:0x02be  */
    /* JADX WARN: Code duplicated, block: B:215:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:218:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:221:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:222:0x02da  */
    /* JADX WARN: Code duplicated, block: B:224:0x02de  */
    /* JADX WARN: Code duplicated, block: B:225:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:227:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:228:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:232:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:234:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:235:0x0301  */
    /* JADX WARN: Code duplicated, block: B:238:0x0306  */
    /* JADX WARN: Code duplicated, block: B:240:0x030a  */
    /* JADX WARN: Code duplicated, block: B:242:0x031d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0329  */
    /* JADX WARN: Code duplicated, block: B:248:0x033d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0340  */
    /* JADX WARN: Code duplicated, block: B:251:0x034a  */
    /* JADX WARN: Code duplicated, block: B:252:0x034f  */
    /* JADX WARN: Code duplicated, block: B:255:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:257:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:260:0x0428  */
    /* JADX WARN: Code duplicated, block: B:264:0x0447  */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:86:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:90:0x011a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x0135  */
    public static final void d(final String str, final z2 z2Var, Modifier modifier, long j, long j2, y yVar, d0 d0Var, l lVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Function1<? super u2, Unit> function1, Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        int i10;
        long jI;
        int i11;
        int i12;
        long jA;
        int i13;
        int i14;
        final y yVar2;
        int i15;
        int i16;
        d0 d0Var2;
        int i17;
        int i18;
        l lVar2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        long jA2;
        k kVar2;
        int iG;
        long jA3;
        int iA;
        boolean z2;
        int i40;
        Function1<? super u2, Unit> function2;
        long j5;
        int i41;
        Modifier modifier3;
        int i42;
        boolean z3;
        int i43;
        int i44;
        long j6;
        final l lVar3;
        int i45;
        long text;
        long j7;
        Composer composer2;
        boolean zA;
        Object objO;
        final Function1<? super u2, Unit> function3;
        final d0 d0Var3;
        final long j8;
        final Modifier modifier4;
        final boolean z4;
        final k kVar3;
        final int i46;
        final int i47;
        final int i48;
        final long j9;
        final int i49;
        final long j10;
        final long j11;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(-1931234560);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (composerD.changed(str) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i5 & 48) == 0) {
            i8 |= composerD.changed(z2Var) ? 32 : 16;
        }
        int i50 = i7 & 4;
        if (i50 == 0) {
            if ((i5 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                i8 |= 3072;
                i10 = i50;
                jI = j;
            } else {
                i10 = i50;
                jI = j;
                if ((i5 & 3072) == 0) {
                    if (composerD.A(jI)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                i8 |= 24576;
                jA = j2;
            } else {
                jA = j2;
                if ((i5 & 24576) == 0) {
                    if (composerD.A(jA)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                yVar2 = yVar;
            } else {
                yVar2 = yVar;
                if ((i5 & 196608) == 0) {
                    if (composerD.changed(yVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            i16 = i7 & 64;
            if (i16 != 0) {
                i8 |= 1572864;
                d0Var2 = d0Var;
            } else {
                d0Var2 = d0Var;
                if ((i5 & 1572864) == 0) {
                    if (composerD.changed(d0Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
            }
            i18 = i7 & 128;
            if (i18 != 0) {
                i8 |= 12582912;
                lVar2 = lVar;
            } else {
                lVar2 = lVar;
                if ((i5 & 12582912) == 0) {
                    if (composerD.changed(lVar2)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i8 |= i19;
                }
            }
            i20 = i7 & 256;
            if (i20 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (composerD.A(j3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    if ((i5 & 805306368) == 0) {
                        if (composerD.changed(kVar)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i8 |= i23;
                    }
                    if ((i6 & 6) == 0) {
                        i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                    } else {
                        i24 = i6;
                    }
                    i25 = i7 & 2048;
                    if (i25 != 0) {
                        i24 |= 48;
                    } else if ((i6 & 48) != 0) {
                        if (composerD.A(j4)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i24 |= i26;
                    }
                    i27 = i24;
                    i28 = i7 & 4096;
                    if (i28 != 0) {
                        i30 = i27 | 384;
                    } else {
                        i29 = i27;
                        if ((i6 & 384) != 0) {
                            if (composerD.z(i2)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i29 |= i31;
                        }
                        i30 = i29;
                    }
                    i32 = i7 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i6 & 3072) == 0) {
                            i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    i35 = i7 & 16384;
                    if (i35 != 0) {
                        i36 = i34;
                        if ((i6 & 24576) == 0) {
                            i36 |= composerD.z(i3) ? 16384 : 8192;
                        }
                        i37 = i7 & 32768;
                        if (i37 != 0) {
                            i36 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            i36 |= composerD.z(i4) ? 131072 : 65536;
                        }
                        i38 = i7 & 65536;
                        if (i38 != 0) {
                            i36 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function1)) {
                                i39 = 1048576;
                            } else {
                                i39 = 524288;
                            }
                            i36 |= i39;
                        }
                        if ((i8 & 306783379) != 306783378 && (i36 & 599187) == 599186 && composerD.c()) {
                            composerD.r();
                            lVar3 = lVar2;
                            j11 = jI;
                            i46 = i;
                            i49 = i2;
                            z4 = z;
                            i48 = i3;
                            i47 = i4;
                            function3 = function1;
                            composer2 = composerD;
                            j9 = jA;
                            d0Var3 = d0Var2;
                            modifier4 = modifier2;
                            j8 = j3;
                            kVar3 = kVar;
                            j10 = j4;
                        } else {
                            composerD.S();
                            if ((i5 & 1) != 0 || composerD.s()) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.a;
                                }
                                if (i9 != 0) {
                                    jI = i0.b.i();
                                }
                                if (i12 != 0) {
                                    jA = v.b.a();
                                }
                                if (i14 != 0) {
                                    yVar2 = null;
                                }
                                if (i16 != 0) {
                                    d0Var2 = null;
                                }
                                if (i18 != 0) {
                                    lVar2 = null;
                                }
                                if (i20 != 0) {
                                    jA2 = v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                if (i22 != 0) {
                                    kVar2 = null;
                                } else {
                                    kVar2 = kVar;
                                }
                                if ((i7 & 1024) != 0) {
                                    iG = j.b.g();
                                    i36 &= -15;
                                } else {
                                    iG = i;
                                }
                                if (i25 != 0) {
                                    jA3 = v.b.a();
                                } else {
                                    jA3 = j4;
                                }
                                if (i28 != 0) {
                                    iA = r3.v.a.a();
                                } else {
                                    iA = i2;
                                }
                                if (i32 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = z;
                                }
                                if (i35 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                int i51 = i37 == 0 ? i4 : 1;
                                if (i38 != 0) {
                                    function2 = null;
                                } else {
                                    function2 = function1;
                                }
                                j5 = jI;
                                i41 = iG;
                                modifier3 = modifier2;
                                i42 = iA;
                                z3 = z2;
                                i43 = i51;
                                i44 = i40;
                                j6 = jA3;
                            } else {
                                composerD.r();
                                if ((i7 & 1024) != 0) {
                                    i36 &= -15;
                                }
                                jA2 = j3;
                                kVar2 = kVar;
                                i41 = i;
                                j6 = j4;
                                i42 = i2;
                                z3 = z;
                                i44 = i3;
                                i43 = i4;
                                function2 = function1;
                                j5 = jI;
                                modifier3 = modifier2;
                            }
                            lVar3 = lVar2;
                            i45 = i36;
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                            }
                            composerD.v(-490513024);
                            if (j5 != 16) {
                                text = j5;
                            } else if (z2Var.h() != 16) {
                                text = z2Var.h();
                            } else {
                                text = ((u) composerD.p(g2.I())).getText();
                            }
                            composerD.t();
                            long j12 = jA;
                            j7 = text;
                            int i52 = i8;
                            d0 d0Var4 = d0Var2;
                            long j13 = jA2;
                            k kVar4 = kVar2;
                            composer2 = composerD;
                            z2 z2VarM = z2.M(z2Var, 0L, j12, d0Var4, yVar2, (z) null, lVar3, (String) null, j13, (r3.a) null, (q) null, (e) null, 0L, kVar4, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                            composer2.v(5004770);
                            zA = composer2.A(j7);
                            objO = composer2.O();
                            if (zA || objO == Composer.a.a()) {
                                objO = new a(j7);
                                composer2.I(objO);
                            }
                            composer2.t();
                            int i53 = i45 << 6;
                            Modifier modifier5 = modifier3;
                            int i54 = i42;
                            boolean z5 = z3;
                            int i55 = i44;
                            int i56 = i43;
                            Function1<? super u2, Unit> function4 = function2;
                            o0.i0.q(str, modifier5, z2VarM, function4, i54, z5, i55, i56, (l0) objO, (i3) null, composer2, (i52 & 14) | ((i52 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i53) | (458752 & i53) | (3670016 & i53) | (i53 & 29360128), 512);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function3 = function4;
                            d0Var3 = d0Var4;
                            j8 = j13;
                            modifier4 = modifier5;
                            z4 = z5;
                            kVar3 = kVar4;
                            i46 = i41;
                            i47 = i56;
                            i48 = i55;
                            j9 = j12;
                            i49 = i54;
                            j10 = j6;
                            j11 = j5;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: hh0.a
                                public final Object invoke(Object obj, Object obj2) {
                                    return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i36 = i34 | 24576;
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= composerD.z(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & 65536;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j14 = jA;
                        j7 = text;
                        int i57 = i8;
                        d0 d0Var5 = d0Var2;
                        long j15 = jA2;
                        k kVar5 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM2 = z2.M(z2Var, 0L, j14, d0Var5, yVar2, (z) null, lVar3, (String) null, j15, (r3.a) null, (q) null, (e) null, 0L, kVar5, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i58 = i45 << 6;
                        Modifier modifier6 = modifier3;
                        int i59 = i42;
                        boolean z6 = z3;
                        int i510 = i44;
                        int i511 = i43;
                        Function1<? super u2, Unit> function5 = function2;
                        o0.i0.q(str, modifier6, z2VarM2, function5, i59, z6, i510, i511, (l0) objO, (i3) null, composer2, (i57 & 14) | ((i57 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i58) | (458752 & i58) | (3670016 & i58) | (i58 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function5;
                        d0Var3 = d0Var5;
                        j8 = j15;
                        modifier4 = modifier6;
                        z4 = z6;
                        kVar3 = kVar5;
                        i46 = i41;
                        i47 = i511;
                        i48 = i510;
                        j9 = j14;
                        i49 = i59;
                        j10 = j6;
                        j11 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j16 = jA;
                        j7 = text;
                        int i512 = i8;
                        d0 d0Var6 = d0Var2;
                        long j17 = jA2;
                        k kVar6 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM3 = z2.M(z2Var, 0L, j16, d0Var6, yVar2, (z) null, lVar3, (String) null, j17, (r3.a) null, (q) null, (e) null, 0L, kVar6, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i513 = i45 << 6;
                        Modifier modifier7 = modifier3;
                        int i514 = i42;
                        boolean z7 = z3;
                        int i515 = i44;
                        int i516 = i43;
                        Function1<? super u2, Unit> function6 = function2;
                        o0.i0.q(str, modifier7, z2VarM3, function6, i514, z7, i515, i516, (l0) objO, (i3) null, composer2, (i512 & 14) | ((i512 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i513) | (458752 & i513) | (3670016 & i513) | (i513 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function6;
                        d0Var3 = d0Var6;
                        j8 = j17;
                        modifier4 = modifier7;
                        z4 = z7;
                        kVar3 = kVar6;
                        i46 = i41;
                        i47 = i516;
                        i48 = i515;
                        j9 = j16;
                        i49 = i514;
                        j10 = j6;
                        j11 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= composerD.z(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & 65536;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j18 = jA;
                        j7 = text;
                        int i517 = i8;
                        d0 d0Var7 = d0Var2;
                        long j19 = jA2;
                        k kVar7 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM4 = z2.M(z2Var, 0L, j18, d0Var7, yVar2, (z) null, lVar3, (String) null, j19, (r3.a) null, (q) null, (e) null, 0L, kVar7, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i518 = i45 << 6;
                        Modifier modifier8 = modifier3;
                        int i519 = i42;
                        boolean z8 = z3;
                        int i5110 = i44;
                        int i5111 = i43;
                        Function1<? super u2, Unit> function7 = function2;
                        o0.i0.q(str, modifier8, z2VarM4, function7, i519, z8, i5110, i5111, (l0) objO, (i3) null, composer2, (i517 & 14) | ((i517 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i518) | (458752 & i518) | (3670016 & i518) | (i518 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function7;
                        d0Var3 = d0Var7;
                        j8 = j19;
                        modifier4 = modifier8;
                        z4 = z8;
                        kVar3 = kVar7;
                        i46 = i41;
                        i47 = i5111;
                        i48 = i5110;
                        j9 = j18;
                        i49 = i519;
                        j10 = j6;
                        j11 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j110 = jA;
                        j7 = text;
                        int i5112 = i8;
                        d0 d0Var8 = d0Var2;
                        long j111 = jA2;
                        k kVar8 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM5 = z2.M(z2Var, 0L, j110, d0Var8, yVar2, (z) null, lVar3, (String) null, j111, (r3.a) null, (q) null, (e) null, 0L, kVar8, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i5113 = i45 << 6;
                        Modifier modifier9 = modifier3;
                        int i5114 = i42;
                        boolean z9 = z3;
                        int i5115 = i44;
                        int i5116 = i43;
                        Function1<? super u2, Unit> function8 = function2;
                        o0.i0.q(str, modifier9, z2VarM5, function8, i5114, z9, i5115, i5116, (l0) objO, (i3) null, composer2, (i5112 & 14) | ((i5112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5113) | (458752 & i5113) | (3670016 & i5113) | (i5113 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function8;
                        d0Var3 = d0Var8;
                        j8 = j111;
                        modifier4 = modifier9;
                        z4 = z9;
                        kVar3 = kVar8;
                        i46 = i41;
                        i47 = i5116;
                        i48 = i5115;
                        j9 = j110;
                        i49 = i5114;
                        j10 = j6;
                        j11 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j112 = jA;
                    j7 = text;
                    int i5117 = i8;
                    d0 d0Var9 = d0Var2;
                    long j113 = jA2;
                    k kVar9 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM6 = z2.M(z2Var, 0L, j112, d0Var9, yVar2, (z) null, lVar3, (String) null, j113, (r3.a) null, (q) null, (e) null, 0L, kVar9, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i5118 = i45 << 6;
                    Modifier modifier10 = modifier3;
                    int i5119 = i42;
                    boolean z10 = z3;
                    int i51110 = i44;
                    int i51111 = i43;
                    Function1<? super u2, Unit> function9 = function2;
                    o0.i0.q(str, modifier10, z2VarM6, function9, i5119, z10, i51110, i51111, (l0) objO, (i3) null, composer2, (i5117 & 14) | ((i5117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5118) | (458752 & i5118) | (3670016 & i5118) | (i5118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function9;
                    d0Var3 = d0Var9;
                    j8 = j113;
                    modifier4 = modifier10;
                    z4 = z10;
                    kVar3 = kVar9;
                    i46 = i41;
                    i47 = i51111;
                    i48 = i51110;
                    j9 = j112;
                    i49 = i5119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j114 = jA;
                    j7 = text;
                    int i51112 = i8;
                    d0 d0Var10 = d0Var2;
                    long j115 = jA2;
                    k kVar10 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM7 = z2.M(z2Var, 0L, j114, d0Var10, yVar2, (z) null, lVar3, (String) null, j115, (r3.a) null, (q) null, (e) null, 0L, kVar10, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i51113 = i45 << 6;
                    Modifier modifier11 = modifier3;
                    int i51114 = i42;
                    boolean z11 = z3;
                    int i51115 = i44;
                    int i51116 = i43;
                    Function1<? super u2, Unit> function10 = function2;
                    o0.i0.q(str, modifier11, z2VarM7, function10, i51114, z11, i51115, i51116, (l0) objO, (i3) null, composer2, (i51112 & 14) | ((i51112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51113) | (458752 & i51113) | (3670016 & i51113) | (i51113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function10;
                    d0Var3 = d0Var10;
                    j8 = j115;
                    modifier4 = modifier11;
                    z4 = z11;
                    kVar3 = kVar10;
                    i46 = i41;
                    i47 = i51116;
                    i48 = i51115;
                    j9 = j114;
                    i49 = i51114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (composerD.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= composerD.z(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & 65536;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j116 = jA;
                        j7 = text;
                        int i51117 = i8;
                        d0 d0Var11 = d0Var2;
                        long j117 = jA2;
                        k kVar11 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM8 = z2.M(z2Var, 0L, j116, d0Var11, yVar2, (z) null, lVar3, (String) null, j117, (r3.a) null, (q) null, (e) null, 0L, kVar11, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i51118 = i45 << 6;
                        Modifier modifier12 = modifier3;
                        int i51119 = i42;
                        boolean z12 = z3;
                        int i511110 = i44;
                        int i511111 = i43;
                        Function1<? super u2, Unit> function11 = function2;
                        o0.i0.q(str, modifier12, z2VarM8, function11, i51119, z12, i511110, i511111, (l0) objO, (i3) null, composer2, (i51117 & 14) | ((i51117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51118) | (458752 & i51118) | (3670016 & i51118) | (i51118 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function11;
                        d0Var3 = d0Var11;
                        j8 = j117;
                        modifier4 = modifier12;
                        z4 = z12;
                        kVar3 = kVar11;
                        i46 = i41;
                        i47 = i511111;
                        i48 = i511110;
                        j9 = j116;
                        i49 = i51119;
                        j10 = j6;
                        j11 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j118 = jA;
                        j7 = text;
                        int i511112 = i8;
                        d0 d0Var12 = d0Var2;
                        long j119 = jA2;
                        k kVar12 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM9 = z2.M(z2Var, 0L, j118, d0Var12, yVar2, (z) null, lVar3, (String) null, j119, (r3.a) null, (q) null, (e) null, 0L, kVar12, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i511113 = i45 << 6;
                        Modifier modifier13 = modifier3;
                        int i511114 = i42;
                        boolean z13 = z3;
                        int i511115 = i44;
                        int i511116 = i43;
                        Function1<? super u2, Unit> function12 = function2;
                        o0.i0.q(str, modifier13, z2VarM9, function12, i511114, z13, i511115, i511116, (l0) objO, (i3) null, composer2, (i511112 & 14) | ((i511112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511113) | (458752 & i511113) | (3670016 & i511113) | (i511113 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function12;
                        d0Var3 = d0Var12;
                        j8 = j119;
                        modifier4 = modifier13;
                        z4 = z13;
                        kVar3 = kVar12;
                        i46 = i41;
                        i47 = i511116;
                        i48 = i511115;
                        j9 = j118;
                        i49 = i511114;
                        j10 = j6;
                        j11 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j1110 = jA;
                    j7 = text;
                    int i511117 = i8;
                    d0 d0Var13 = d0Var2;
                    long j1111 = jA2;
                    k kVar13 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM10 = z2.M(z2Var, 0L, j1110, d0Var13, yVar2, (z) null, lVar3, (String) null, j1111, (r3.a) null, (q) null, (e) null, 0L, kVar13, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i511118 = i45 << 6;
                    Modifier modifier14 = modifier3;
                    int i511119 = i42;
                    boolean z14 = z3;
                    int i5111110 = i44;
                    int i5111111 = i43;
                    Function1<? super u2, Unit> function13 = function2;
                    o0.i0.q(str, modifier14, z2VarM10, function13, i511119, z14, i5111110, i5111111, (l0) objO, (i3) null, composer2, (i511117 & 14) | ((i511117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511118) | (458752 & i511118) | (3670016 & i511118) | (i511118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function13;
                    d0Var3 = d0Var13;
                    j8 = j1111;
                    modifier4 = modifier14;
                    z4 = z14;
                    kVar3 = kVar13;
                    i46 = i41;
                    i47 = i5111111;
                    i48 = i5111110;
                    j9 = j1110;
                    i49 = i511119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j1112 = jA;
                    j7 = text;
                    int i5111112 = i8;
                    d0 d0Var14 = d0Var2;
                    long j1113 = jA2;
                    k kVar14 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM11 = z2.M(z2Var, 0L, j1112, d0Var14, yVar2, (z) null, lVar3, (String) null, j1113, (r3.a) null, (q) null, (e) null, 0L, kVar14, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i5111113 = i45 << 6;
                    Modifier modifier15 = modifier3;
                    int i5111114 = i42;
                    boolean z15 = z3;
                    int i5111115 = i44;
                    int i5111116 = i43;
                    Function1<? super u2, Unit> function14 = function2;
                    o0.i0.q(str, modifier15, z2VarM11, function14, i5111114, z15, i5111115, i5111116, (l0) objO, (i3) null, composer2, (i5111112 & 14) | ((i5111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111113) | (458752 & i5111113) | (3670016 & i5111113) | (i5111113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function14;
                    d0Var3 = d0Var14;
                    j8 = j1113;
                    modifier4 = modifier15;
                    z4 = z15;
                    kVar3 = kVar14;
                    i46 = i41;
                    i47 = i5111116;
                    i48 = i5111115;
                    j9 = j1112;
                    i49 = i5111114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j1114 = jA;
                    j7 = text;
                    int i5111117 = i8;
                    d0 d0Var15 = d0Var2;
                    long j1115 = jA2;
                    k kVar15 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM12 = z2.M(z2Var, 0L, j1114, d0Var15, yVar2, (z) null, lVar3, (String) null, j1115, (r3.a) null, (q) null, (e) null, 0L, kVar15, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i5111118 = i45 << 6;
                    Modifier modifier16 = modifier3;
                    int i5111119 = i42;
                    boolean z16 = z3;
                    int i51111110 = i44;
                    int i51111111 = i43;
                    Function1<? super u2, Unit> function15 = function2;
                    o0.i0.q(str, modifier16, z2VarM12, function15, i5111119, z16, i51111110, i51111111, (l0) objO, (i3) null, composer2, (i5111117 & 14) | ((i5111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111118) | (458752 & i5111118) | (3670016 & i5111118) | (i5111118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function15;
                    d0Var3 = d0Var15;
                    j8 = j1115;
                    modifier4 = modifier16;
                    z4 = z16;
                    kVar3 = kVar15;
                    i46 = i41;
                    i47 = i51111111;
                    i48 = i51111110;
                    j9 = j1114;
                    i49 = i5111119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j1116 = jA;
                    j7 = text;
                    int i51111112 = i8;
                    d0 d0Var16 = d0Var2;
                    long j1117 = jA2;
                    k kVar16 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM13 = z2.M(z2Var, 0L, j1116, d0Var16, yVar2, (z) null, lVar3, (String) null, j1117, (r3.a) null, (q) null, (e) null, 0L, kVar16, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i51111113 = i45 << 6;
                    Modifier modifier17 = modifier3;
                    int i51111114 = i42;
                    boolean z17 = z3;
                    int i51111115 = i44;
                    int i51111116 = i43;
                    Function1<? super u2, Unit> function16 = function2;
                    o0.i0.q(str, modifier17, z2VarM13, function16, i51111114, z17, i51111115, i51111116, (l0) objO, (i3) null, composer2, (i51111112 & 14) | ((i51111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111113) | (458752 & i51111113) | (3670016 & i51111113) | (i51111113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function16;
                    d0Var3 = d0Var16;
                    j8 = j1117;
                    modifier4 = modifier17;
                    z4 = z17;
                    kVar3 = kVar16;
                    i46 = i41;
                    i47 = i51111116;
                    i48 = i51111115;
                    j9 = j1116;
                    i49 = i51111114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= composerD.z(i4) ? 131072 : 65536;
            }
            i38 = i7 & 65536;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j1118 = jA;
                j7 = text;
                int i51111117 = i8;
                d0 d0Var17 = d0Var2;
                long j1119 = jA2;
                k kVar17 = kVar2;
                composer2 = composerD;
                z2 z2VarM14 = z2.M(z2Var, 0L, j1118, d0Var17, yVar2, (z) null, lVar3, (String) null, j1119, (r3.a) null, (q) null, (e) null, 0L, kVar17, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i51111118 = i45 << 6;
                Modifier modifier18 = modifier3;
                int i51111119 = i42;
                boolean z18 = z3;
                int i511111110 = i44;
                int i511111111 = i43;
                Function1<? super u2, Unit> function17 = function2;
                o0.i0.q(str, modifier18, z2VarM14, function17, i51111119, z18, i511111110, i511111111, (l0) objO, (i3) null, composer2, (i51111117 & 14) | ((i51111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111118) | (458752 & i51111118) | (3670016 & i51111118) | (i51111118 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function17;
                d0Var3 = d0Var17;
                j8 = j1119;
                modifier4 = modifier18;
                z4 = z18;
                kVar3 = kVar17;
                i46 = i41;
                i47 = i511111111;
                i48 = i511111110;
                j9 = j1118;
                i49 = i51111119;
                j10 = j6;
                j11 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j11110 = jA;
                j7 = text;
                int i511111112 = i8;
                d0 d0Var18 = d0Var2;
                long j11111 = jA2;
                k kVar18 = kVar2;
                composer2 = composerD;
                z2 z2VarM15 = z2.M(z2Var, 0L, j11110, d0Var18, yVar2, (z) null, lVar3, (String) null, j11111, (r3.a) null, (q) null, (e) null, 0L, kVar18, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i511111113 = i45 << 6;
                Modifier modifier19 = modifier3;
                int i511111114 = i42;
                boolean z19 = z3;
                int i511111115 = i44;
                int i511111116 = i43;
                Function1<? super u2, Unit> function18 = function2;
                o0.i0.q(str, modifier19, z2VarM15, function18, i511111114, z19, i511111115, i511111116, (l0) objO, (i3) null, composer2, (i511111112 & 14) | ((i511111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111113) | (458752 & i511111113) | (3670016 & i511111113) | (i511111113 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function18;
                d0Var3 = d0Var18;
                j8 = j11111;
                modifier4 = modifier19;
                z4 = z19;
                kVar3 = kVar18;
                i46 = i41;
                i47 = i511111116;
                i48 = i511111115;
                j9 = j11110;
                i49 = i511111114;
                j10 = j6;
                j11 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            i8 |= 3072;
            i10 = i50;
            jI = j;
        } else {
            i10 = i50;
            jI = j;
            if ((i5 & 3072) == 0) {
                if (composerD.A(jI)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
        }
        i12 = i7 & 16;
        if (i12 != 0) {
            i8 |= 24576;
            jA = j2;
        } else {
            jA = j2;
            if ((i5 & 24576) == 0) {
                if (composerD.A(jA)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
        }
        i14 = i7 & 32;
        if (i14 != 0) {
            i8 |= 196608;
            yVar2 = yVar;
        } else {
            yVar2 = yVar;
            if ((i5 & 196608) == 0) {
                if (composerD.changed(yVar2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        i16 = i7 & 64;
        if (i16 != 0) {
            i8 |= 1572864;
            d0Var2 = d0Var;
        } else {
            d0Var2 = d0Var;
            if ((i5 & 1572864) == 0) {
                if (composerD.changed(d0Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
        }
        i18 = i7 & 128;
        if (i18 != 0) {
            i8 |= 12582912;
            lVar2 = lVar;
        } else {
            lVar2 = lVar;
            if ((i5 & 12582912) == 0) {
                if (composerD.changed(lVar2)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i8 |= i19;
            }
        }
        i20 = i7 & 256;
        if (i20 != 0) {
            if ((i5 & 100663296) == 0) {
                if (composerD.A(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (composerD.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= composerD.z(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & 65536;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j11112 = jA;
                        j7 = text;
                        int i511111117 = i8;
                        d0 d0Var19 = d0Var2;
                        long j11113 = jA2;
                        k kVar19 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM16 = z2.M(z2Var, 0L, j11112, d0Var19, yVar2, (z) null, lVar3, (String) null, j11113, (r3.a) null, (q) null, (e) null, 0L, kVar19, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i511111118 = i45 << 6;
                        Modifier modifier110 = modifier3;
                        int i511111119 = i42;
                        boolean z110 = z3;
                        int i5111111110 = i44;
                        int i5111111111 = i43;
                        Function1<? super u2, Unit> function19 = function2;
                        o0.i0.q(str, modifier110, z2VarM16, function19, i511111119, z110, i5111111110, i5111111111, (l0) objO, (i3) null, composer2, (i511111117 & 14) | ((i511111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111118) | (458752 & i511111118) | (3670016 & i511111118) | (i511111118 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function19;
                        d0Var3 = d0Var19;
                        j8 = j11113;
                        modifier4 = modifier110;
                        z4 = z110;
                        kVar3 = kVar19;
                        i46 = i41;
                        i47 = i5111111111;
                        i48 = i5111111110;
                        j9 = j11112;
                        i49 = i511111119;
                        j10 = j6;
                        j11 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 != 0) {
                                kVar2 = null;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            i41 = iG;
                            modifier3 = modifier2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j6 = jA3;
                        }
                        lVar3 = lVar2;
                        i45 = i36;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        composerD.v(-490513024);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        long j11114 = jA;
                        j7 = text;
                        int i5111111112 = i8;
                        d0 d0Var110 = d0Var2;
                        long j11115 = jA2;
                        k kVar110 = kVar2;
                        composer2 = composerD;
                        z2 z2VarM17 = z2.M(z2Var, 0L, j11114, d0Var110, yVar2, (z) null, lVar3, (String) null, j11115, (r3.a) null, (q) null, (e) null, 0L, kVar110, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j7);
                        objO = composer2.O();
                        if (zA) {
                            objO = new a(j7);
                            composer2.I(objO);
                        } else {
                            objO = new a(j7);
                            composer2.I(objO);
                        }
                        composer2.t();
                        int i5111111113 = i45 << 6;
                        Modifier modifier111 = modifier3;
                        int i5111111114 = i42;
                        boolean z111 = z3;
                        int i5111111115 = i44;
                        int i5111111116 = i43;
                        Function1<? super u2, Unit> function110 = function2;
                        o0.i0.q(str, modifier111, z2VarM17, function110, i5111111114, z111, i5111111115, i5111111116, (l0) objO, (i3) null, composer2, (i5111111112 & 14) | ((i5111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111113) | (458752 & i5111111113) | (3670016 & i5111111113) | (i5111111113 & 29360128), 512);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function3 = function110;
                        d0Var3 = d0Var110;
                        j8 = j11115;
                        modifier4 = modifier111;
                        z4 = z111;
                        kVar3 = kVar110;
                        i46 = i41;
                        i47 = i5111111116;
                        i48 = i5111111115;
                        j9 = j11114;
                        i49 = i5111111114;
                        j10 = j6;
                        j11 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j11116 = jA;
                    j7 = text;
                    int i5111111117 = i8;
                    d0 d0Var111 = d0Var2;
                    long j11117 = jA2;
                    k kVar111 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM18 = z2.M(z2Var, 0L, j11116, d0Var111, yVar2, (z) null, lVar3, (String) null, j11117, (r3.a) null, (q) null, (e) null, 0L, kVar111, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i5111111118 = i45 << 6;
                    Modifier modifier112 = modifier3;
                    int i5111111119 = i42;
                    boolean z112 = z3;
                    int i51111111110 = i44;
                    int i51111111111 = i43;
                    Function1<? super u2, Unit> function111 = function2;
                    o0.i0.q(str, modifier112, z2VarM18, function111, i5111111119, z112, i51111111110, i51111111111, (l0) objO, (i3) null, composer2, (i5111111117 & 14) | ((i5111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111118) | (458752 & i5111111118) | (3670016 & i5111111118) | (i5111111118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function111;
                    d0Var3 = d0Var111;
                    j8 = j11117;
                    modifier4 = modifier112;
                    z4 = z112;
                    kVar3 = kVar111;
                    i46 = i41;
                    i47 = i51111111111;
                    i48 = i51111111110;
                    j9 = j11116;
                    i49 = i5111111119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j11118 = jA;
                    j7 = text;
                    int i51111111112 = i8;
                    d0 d0Var112 = d0Var2;
                    long j11119 = jA2;
                    k kVar112 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM19 = z2.M(z2Var, 0L, j11118, d0Var112, yVar2, (z) null, lVar3, (String) null, j11119, (r3.a) null, (q) null, (e) null, 0L, kVar112, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i51111111113 = i45 << 6;
                    Modifier modifier113 = modifier3;
                    int i51111111114 = i42;
                    boolean z113 = z3;
                    int i51111111115 = i44;
                    int i51111111116 = i43;
                    Function1<? super u2, Unit> function112 = function2;
                    o0.i0.q(str, modifier113, z2VarM19, function112, i51111111114, z113, i51111111115, i51111111116, (l0) objO, (i3) null, composer2, (i51111111112 & 14) | ((i51111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111113) | (458752 & i51111111113) | (3670016 & i51111111113) | (i51111111113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function112;
                    d0Var3 = d0Var112;
                    j8 = j11119;
                    modifier4 = modifier113;
                    z4 = z113;
                    kVar3 = kVar112;
                    i46 = i41;
                    i47 = i51111111116;
                    i48 = i51111111115;
                    j9 = j11118;
                    i49 = i51111111114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j111110 = jA;
                    j7 = text;
                    int i51111111117 = i8;
                    d0 d0Var113 = d0Var2;
                    long j111111 = jA2;
                    k kVar113 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM110 = z2.M(z2Var, 0L, j111110, d0Var113, yVar2, (z) null, lVar3, (String) null, j111111, (r3.a) null, (q) null, (e) null, 0L, kVar113, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i51111111118 = i45 << 6;
                    Modifier modifier114 = modifier3;
                    int i51111111119 = i42;
                    boolean z114 = z3;
                    int i511111111110 = i44;
                    int i511111111111 = i43;
                    Function1<? super u2, Unit> function113 = function2;
                    o0.i0.q(str, modifier114, z2VarM110, function113, i51111111119, z114, i511111111110, i511111111111, (l0) objO, (i3) null, composer2, (i51111111117 & 14) | ((i51111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111118) | (458752 & i51111111118) | (3670016 & i51111111118) | (i51111111118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function113;
                    d0Var3 = d0Var113;
                    j8 = j111111;
                    modifier4 = modifier114;
                    z4 = z114;
                    kVar3 = kVar113;
                    i46 = i41;
                    i47 = i511111111111;
                    i48 = i511111111110;
                    j9 = j111110;
                    i49 = i51111111119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j111112 = jA;
                    j7 = text;
                    int i511111111112 = i8;
                    d0 d0Var114 = d0Var2;
                    long j111113 = jA2;
                    k kVar114 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM111 = z2.M(z2Var, 0L, j111112, d0Var114, yVar2, (z) null, lVar3, (String) null, j111113, (r3.a) null, (q) null, (e) null, 0L, kVar114, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i511111111113 = i45 << 6;
                    Modifier modifier115 = modifier3;
                    int i511111111114 = i42;
                    boolean z115 = z3;
                    int i511111111115 = i44;
                    int i511111111116 = i43;
                    Function1<? super u2, Unit> function114 = function2;
                    o0.i0.q(str, modifier115, z2VarM111, function114, i511111111114, z115, i511111111115, i511111111116, (l0) objO, (i3) null, composer2, (i511111111112 & 14) | ((i511111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111113) | (458752 & i511111111113) | (3670016 & i511111111113) | (i511111111113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function114;
                    d0Var3 = d0Var114;
                    j8 = j111113;
                    modifier4 = modifier115;
                    z4 = z115;
                    kVar3 = kVar114;
                    i46 = i41;
                    i47 = i511111111116;
                    i48 = i511111111115;
                    j9 = j111112;
                    i49 = i511111111114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= composerD.z(i4) ? 131072 : 65536;
            }
            i38 = i7 & 65536;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j111114 = jA;
                j7 = text;
                int i511111111117 = i8;
                d0 d0Var115 = d0Var2;
                long j111115 = jA2;
                k kVar115 = kVar2;
                composer2 = composerD;
                z2 z2VarM112 = z2.M(z2Var, 0L, j111114, d0Var115, yVar2, (z) null, lVar3, (String) null, j111115, (r3.a) null, (q) null, (e) null, 0L, kVar115, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i511111111118 = i45 << 6;
                Modifier modifier116 = modifier3;
                int i511111111119 = i42;
                boolean z116 = z3;
                int i5111111111110 = i44;
                int i5111111111111 = i43;
                Function1<? super u2, Unit> function115 = function2;
                o0.i0.q(str, modifier116, z2VarM112, function115, i511111111119, z116, i5111111111110, i5111111111111, (l0) objO, (i3) null, composer2, (i511111111117 & 14) | ((i511111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111118) | (458752 & i511111111118) | (3670016 & i511111111118) | (i511111111118 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function115;
                d0Var3 = d0Var115;
                j8 = j111115;
                modifier4 = modifier116;
                z4 = z116;
                kVar3 = kVar115;
                i46 = i41;
                i47 = i5111111111111;
                i48 = i5111111111110;
                j9 = j111114;
                i49 = i511111111119;
                j10 = j6;
                j11 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j111116 = jA;
                j7 = text;
                int i5111111111112 = i8;
                d0 d0Var116 = d0Var2;
                long j111117 = jA2;
                k kVar116 = kVar2;
                composer2 = composerD;
                z2 z2VarM113 = z2.M(z2Var, 0L, j111116, d0Var116, yVar2, (z) null, lVar3, (String) null, j111117, (r3.a) null, (q) null, (e) null, 0L, kVar116, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i5111111111113 = i45 << 6;
                Modifier modifier117 = modifier3;
                int i5111111111114 = i42;
                boolean z117 = z3;
                int i5111111111115 = i44;
                int i5111111111116 = i43;
                Function1<? super u2, Unit> function116 = function2;
                o0.i0.q(str, modifier117, z2VarM113, function116, i5111111111114, z117, i5111111111115, i5111111111116, (l0) objO, (i3) null, composer2, (i5111111111112 & 14) | ((i5111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111113) | (458752 & i5111111111113) | (3670016 & i5111111111113) | (i5111111111113 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function116;
                d0Var3 = d0Var116;
                j8 = j111117;
                modifier4 = modifier117;
                z4 = z117;
                kVar3 = kVar116;
                i46 = i41;
                i47 = i5111111111116;
                i48 = i5111111111115;
                j9 = j111116;
                i49 = i5111111111114;
                j10 = j6;
                j11 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i22 = i7 & 512;
        if (i22 != 0) {
            if ((i5 & 805306368) == 0) {
                if (composerD.changed(kVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i8 |= i23;
            }
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= composerD.z(i4) ? 131072 : 65536;
                }
                i38 = i7 & 65536;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j111118 = jA;
                    j7 = text;
                    int i5111111111117 = i8;
                    d0 d0Var117 = d0Var2;
                    long j111119 = jA2;
                    k kVar117 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM114 = z2.M(z2Var, 0L, j111118, d0Var117, yVar2, (z) null, lVar3, (String) null, j111119, (r3.a) null, (q) null, (e) null, 0L, kVar117, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i5111111111118 = i45 << 6;
                    Modifier modifier118 = modifier3;
                    int i5111111111119 = i42;
                    boolean z118 = z3;
                    int i51111111111110 = i44;
                    int i51111111111111 = i43;
                    Function1<? super u2, Unit> function117 = function2;
                    o0.i0.q(str, modifier118, z2VarM114, function117, i5111111111119, z118, i51111111111110, i51111111111111, (l0) objO, (i3) null, composer2, (i5111111111117 & 14) | ((i5111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111118) | (458752 & i5111111111118) | (3670016 & i5111111111118) | (i5111111111118 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function117;
                    d0Var3 = d0Var117;
                    j8 = j111119;
                    modifier4 = modifier118;
                    z4 = z118;
                    kVar3 = kVar117;
                    i46 = i41;
                    i47 = i51111111111111;
                    i48 = i51111111111110;
                    j9 = j111118;
                    i49 = i5111111111119;
                    j10 = j6;
                    j11 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 != 0) {
                            kVar2 = null;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        i41 = iG;
                        modifier3 = modifier2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j6 = jA3;
                    }
                    lVar3 = lVar2;
                    i45 = i36;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    composerD.v(-490513024);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    long j1111110 = jA;
                    j7 = text;
                    int i51111111111112 = i8;
                    d0 d0Var118 = d0Var2;
                    long j1111111 = jA2;
                    k kVar118 = kVar2;
                    composer2 = composerD;
                    z2 z2VarM115 = z2.M(z2Var, 0L, j1111110, d0Var118, yVar2, (z) null, lVar3, (String) null, j1111111, (r3.a) null, (q) null, (e) null, 0L, kVar118, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j7);
                    objO = composer2.O();
                    if (zA) {
                        objO = new a(j7);
                        composer2.I(objO);
                    } else {
                        objO = new a(j7);
                        composer2.I(objO);
                    }
                    composer2.t();
                    int i51111111111113 = i45 << 6;
                    Modifier modifier119 = modifier3;
                    int i51111111111114 = i42;
                    boolean z119 = z3;
                    int i51111111111115 = i44;
                    int i51111111111116 = i43;
                    Function1<? super u2, Unit> function118 = function2;
                    o0.i0.q(str, modifier119, z2VarM115, function118, i51111111111114, z119, i51111111111115, i51111111111116, (l0) objO, (i3) null, composer2, (i51111111111112 & 14) | ((i51111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111113) | (458752 & i51111111111113) | (3670016 & i51111111111113) | (i51111111111113 & 29360128), 512);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function3 = function118;
                    d0Var3 = d0Var118;
                    j8 = j1111111;
                    modifier4 = modifier119;
                    z4 = z119;
                    kVar3 = kVar118;
                    i46 = i41;
                    i47 = i51111111111116;
                    i48 = i51111111111115;
                    j9 = j1111110;
                    i49 = i51111111111114;
                    j10 = j6;
                    j11 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= composerD.z(i4) ? 131072 : 65536;
            }
            i38 = i7 & 65536;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j1111112 = jA;
                j7 = text;
                int i51111111111117 = i8;
                d0 d0Var119 = d0Var2;
                long j1111113 = jA2;
                k kVar119 = kVar2;
                composer2 = composerD;
                z2 z2VarM116 = z2.M(z2Var, 0L, j1111112, d0Var119, yVar2, (z) null, lVar3, (String) null, j1111113, (r3.a) null, (q) null, (e) null, 0L, kVar119, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i51111111111118 = i45 << 6;
                Modifier modifier1110 = modifier3;
                int i51111111111119 = i42;
                boolean z1110 = z3;
                int i511111111111110 = i44;
                int i511111111111111 = i43;
                Function1<? super u2, Unit> function119 = function2;
                o0.i0.q(str, modifier1110, z2VarM116, function119, i51111111111119, z1110, i511111111111110, i511111111111111, (l0) objO, (i3) null, composer2, (i51111111111117 & 14) | ((i51111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111118) | (458752 & i51111111111118) | (3670016 & i51111111111118) | (i51111111111118 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function119;
                d0Var3 = d0Var119;
                j8 = j1111113;
                modifier4 = modifier1110;
                z4 = z1110;
                kVar3 = kVar119;
                i46 = i41;
                i47 = i511111111111111;
                i48 = i511111111111110;
                j9 = j1111112;
                i49 = i51111111111119;
                j10 = j6;
                j11 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j1111114 = jA;
                j7 = text;
                int i511111111111112 = i8;
                d0 d0Var1110 = d0Var2;
                long j1111115 = jA2;
                k kVar1110 = kVar2;
                composer2 = composerD;
                z2 z2VarM117 = z2.M(z2Var, 0L, j1111114, d0Var1110, yVar2, (z) null, lVar3, (String) null, j1111115, (r3.a) null, (q) null, (e) null, 0L, kVar1110, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i511111111111113 = i45 << 6;
                Modifier modifier1111 = modifier3;
                int i511111111111114 = i42;
                boolean z1111 = z3;
                int i511111111111115 = i44;
                int i511111111111116 = i43;
                Function1<? super u2, Unit> function1110 = function2;
                o0.i0.q(str, modifier1111, z2VarM117, function1110, i511111111111114, z1111, i511111111111115, i511111111111116, (l0) objO, (i3) null, composer2, (i511111111111112 & 14) | ((i511111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111111113) | (458752 & i511111111111113) | (3670016 & i511111111111113) | (i511111111111113 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function1110;
                d0Var3 = d0Var1110;
                j8 = j1111115;
                modifier4 = modifier1111;
                z4 = z1111;
                kVar3 = kVar1110;
                i46 = i41;
                i47 = i511111111111116;
                i48 = i511111111111115;
                j9 = j1111114;
                i49 = i511111111111114;
                j10 = j6;
                j11 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i6 & 6) == 0) {
            i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
        } else {
            i24 = i6;
        }
        i25 = i7 & 2048;
        if (i25 != 0) {
            i24 |= 48;
        } else if ((i6 & 48) != 0) {
            if (composerD.A(j4)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i24 |= i26;
        }
        i27 = i24;
        i28 = i7 & 4096;
        if (i28 != 0) {
            i30 = i27 | 384;
        } else {
            i29 = i27;
            if ((i6 & 384) != 0) {
                if (composerD.z(i2)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i29 |= i31;
            }
            i30 = i29;
        }
        i32 = i7 & 8192;
        if (i32 != 0) {
            i34 = i30 | 3072;
        } else {
            i33 = i30;
            if ((i6 & 3072) == 0) {
                i34 = i33 | (composerD.w(z) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        i35 = i7 & 16384;
        if (i35 != 0) {
            i36 = i34;
            if ((i6 & 24576) == 0) {
                i36 |= composerD.z(i3) ? 16384 : 8192;
            }
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= composerD.z(i4) ? 131072 : 65536;
            }
            i38 = i7 & 65536;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j1111116 = jA;
                j7 = text;
                int i511111111111117 = i8;
                d0 d0Var1111 = d0Var2;
                long j1111117 = jA2;
                k kVar1111 = kVar2;
                composer2 = composerD;
                z2 z2VarM118 = z2.M(z2Var, 0L, j1111116, d0Var1111, yVar2, (z) null, lVar3, (String) null, j1111117, (r3.a) null, (q) null, (e) null, 0L, kVar1111, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i511111111111118 = i45 << 6;
                Modifier modifier1112 = modifier3;
                int i511111111111119 = i42;
                boolean z1112 = z3;
                int i5111111111111110 = i44;
                int i5111111111111111 = i43;
                Function1<? super u2, Unit> function1111 = function2;
                o0.i0.q(str, modifier1112, z2VarM118, function1111, i511111111111119, z1112, i5111111111111110, i5111111111111111, (l0) objO, (i3) null, composer2, (i511111111111117 & 14) | ((i511111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111111118) | (458752 & i511111111111118) | (3670016 & i511111111111118) | (i511111111111118 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function1111;
                d0Var3 = d0Var1111;
                j8 = j1111117;
                modifier4 = modifier1112;
                z4 = z1112;
                kVar3 = kVar1111;
                i46 = i41;
                i47 = i5111111111111111;
                i48 = i5111111111111110;
                j9 = j1111116;
                i49 = i511111111111119;
                j10 = j6;
                j11 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 != 0) {
                        kVar2 = null;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    i41 = iG;
                    modifier3 = modifier2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j6 = jA3;
                }
                lVar3 = lVar2;
                i45 = i36;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                composerD.v(-490513024);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                long j1111118 = jA;
                j7 = text;
                int i5111111111111112 = i8;
                d0 d0Var1112 = d0Var2;
                long j1111119 = jA2;
                k kVar1112 = kVar2;
                composer2 = composerD;
                z2 z2VarM119 = z2.M(z2Var, 0L, j1111118, d0Var1112, yVar2, (z) null, lVar3, (String) null, j1111119, (r3.a) null, (q) null, (e) null, 0L, kVar1112, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j7);
                objO = composer2.O();
                if (zA) {
                    objO = new a(j7);
                    composer2.I(objO);
                } else {
                    objO = new a(j7);
                    composer2.I(objO);
                }
                composer2.t();
                int i5111111111111113 = i45 << 6;
                Modifier modifier1113 = modifier3;
                int i5111111111111114 = i42;
                boolean z1113 = z3;
                int i5111111111111115 = i44;
                int i5111111111111116 = i43;
                Function1<? super u2, Unit> function1112 = function2;
                o0.i0.q(str, modifier1113, z2VarM119, function1112, i5111111111111114, z1113, i5111111111111115, i5111111111111116, (l0) objO, (i3) null, composer2, (i5111111111111112 & 14) | ((i5111111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111111113) | (458752 & i5111111111111113) | (3670016 & i5111111111111113) | (i5111111111111113 & 29360128), 512);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function1112;
                d0Var3 = d0Var1112;
                j8 = j1111119;
                modifier4 = modifier1113;
                z4 = z1113;
                kVar3 = kVar1112;
                i46 = i41;
                i47 = i5111111111111116;
                i48 = i5111111111111115;
                j9 = j1111118;
                i49 = i5111111111111114;
                j10 = j6;
                j11 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 = i34 | 24576;
        i37 = i7 & 32768;
        if (i37 != 0) {
            i36 |= 196608;
        } else if ((i6 & 196608) == 0) {
            i36 |= composerD.z(i4) ? 131072 : 65536;
        }
        i38 = i7 & 65536;
        if (i38 != 0) {
            i36 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.R(function1)) {
                i39 = 1048576;
            } else {
                i39 = 524288;
            }
            i36 |= i39;
        }
        if ((i8 & 306783379) != 306783378) {
            composerD.S();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 != 0) {
                    kVar2 = null;
                } else {
                    kVar2 = kVar;
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                i41 = iG;
                modifier3 = modifier2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j6 = jA3;
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 != 0) {
                    kVar2 = null;
                } else {
                    kVar2 = kVar;
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                i41 = iG;
                modifier3 = modifier2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j6 = jA3;
            }
            lVar3 = lVar2;
            i45 = i36;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
            }
            composerD.v(-490513024);
            if (j5 != 16) {
                text = j5;
            } else if (z2Var.h() != 16) {
                text = z2Var.h();
            } else {
                text = ((u) composerD.p(g2.I())).getText();
            }
            composerD.t();
            long j11111110 = jA;
            j7 = text;
            int i5111111111111117 = i8;
            d0 d0Var1113 = d0Var2;
            long j11111111 = jA2;
            k kVar1113 = kVar2;
            composer2 = composerD;
            z2 z2VarM1110 = z2.M(z2Var, 0L, j11111110, d0Var1113, yVar2, (z) null, lVar3, (String) null, j11111111, (r3.a) null, (q) null, (e) null, 0L, kVar1113, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
            composer2.v(5004770);
            zA = composer2.A(j7);
            objO = composer2.O();
            if (zA) {
                objO = new a(j7);
                composer2.I(objO);
            } else {
                objO = new a(j7);
                composer2.I(objO);
            }
            composer2.t();
            int i5111111111111118 = i45 << 6;
            Modifier modifier1114 = modifier3;
            int i5111111111111119 = i42;
            boolean z1114 = z3;
            int i51111111111111110 = i44;
            int i51111111111111111 = i43;
            Function1<? super u2, Unit> function1113 = function2;
            o0.i0.q(str, modifier1114, z2VarM1110, function1113, i5111111111111119, z1114, i51111111111111110, i51111111111111111, (l0) objO, (i3) null, composer2, (i5111111111111117 & 14) | ((i5111111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111111118) | (458752 & i5111111111111118) | (3670016 & i5111111111111118) | (i5111111111111118 & 29360128), 512);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function3 = function1113;
            d0Var3 = d0Var1113;
            j8 = j11111111;
            modifier4 = modifier1114;
            z4 = z1114;
            kVar3 = kVar1113;
            i46 = i41;
            i47 = i51111111111111111;
            i48 = i51111111111111110;
            j9 = j11111110;
            i49 = i5111111111111119;
            j10 = j6;
            j11 = j5;
        } else {
            composerD.S();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 != 0) {
                    kVar2 = null;
                } else {
                    kVar2 = kVar;
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                i41 = iG;
                modifier3 = modifier2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j6 = jA3;
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 != 0) {
                    kVar2 = null;
                } else {
                    kVar2 = kVar;
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                i41 = iG;
                modifier3 = modifier2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j6 = jA3;
            }
            lVar3 = lVar2;
            i45 = i36;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
            }
            composerD.v(-490513024);
            if (j5 != 16) {
                text = j5;
            } else if (z2Var.h() != 16) {
                text = z2Var.h();
            } else {
                text = ((u) composerD.p(g2.I())).getText();
            }
            composerD.t();
            long j11111112 = jA;
            j7 = text;
            int i51111111111111112 = i8;
            d0 d0Var1114 = d0Var2;
            long j11111113 = jA2;
            k kVar1114 = kVar2;
            composer2 = composerD;
            z2 z2VarM1111 = z2.M(z2Var, 0L, j11111112, d0Var1114, yVar2, (z) null, lVar3, (String) null, j11111113, (r3.a) null, (q) null, (e) null, 0L, kVar1114, (v1) null, (g) null, i41, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
            composer2.v(5004770);
            zA = composer2.A(j7);
            objO = composer2.O();
            if (zA) {
                objO = new a(j7);
                composer2.I(objO);
            } else {
                objO = new a(j7);
                composer2.I(objO);
            }
            composer2.t();
            int i51111111111111113 = i45 << 6;
            Modifier modifier1115 = modifier3;
            int i51111111111111114 = i42;
            boolean z1115 = z3;
            int i51111111111111115 = i44;
            int i51111111111111116 = i43;
            Function1<? super u2, Unit> function1114 = function2;
            o0.i0.q(str, modifier1115, z2VarM1111, function1114, i51111111111111114, z1115, i51111111111111115, i51111111111111116, (l0) objO, (i3) null, composer2, (i51111111111111112 & 14) | ((i51111111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111111113) | (458752 & i51111111111111113) | (3670016 & i51111111111111113) | (i51111111111111113 & 29360128), 512);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function3 = function1114;
            d0Var3 = d0Var1114;
            j8 = j11111113;
            modifier4 = modifier1115;
            z4 = z1115;
            kVar3 = kVar1114;
            i46 = i41;
            i47 = i51111111111111116;
            i48 = i51111111111111115;
            j9 = j11111112;
            i49 = i51111111111111114;
            j10 = j6;
            j11 = j5;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hh0.a
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(str, z2Var, modifier4, j11, j9, yVar2, d0Var3, lVar3, j8, kVar3, i46, j10, i49, z4, i48, i47, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:108:0x014b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0163  */
    /* JADX WARN: Code duplicated, block: B:119:0x016d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0174  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x0182  */
    /* JADX WARN: Code duplicated, block: B:126:0x0185  */
    /* JADX WARN: Code duplicated, block: B:128:0x018a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x019c  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01da  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:167:0x0205  */
    /* JADX WARN: Code duplicated, block: B:169:0x020b  */
    /* JADX WARN: Code duplicated, block: B:170:0x020e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0216  */
    /* JADX WARN: Code duplicated, block: B:175:0x021b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0221  */
    /* JADX WARN: Code duplicated, block: B:179:0x0227  */
    /* JADX WARN: Code duplicated, block: B:180:0x022a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0232  */
    /* JADX WARN: Code duplicated, block: B:185:0x0237  */
    /* JADX WARN: Code duplicated, block: B:187:0x023d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0243  */
    /* JADX WARN: Code duplicated, block: B:190:0x0246  */
    /* JADX WARN: Code duplicated, block: B:194:0x0256  */
    /* JADX WARN: Code duplicated, block: B:200:0x0288  */
    /* JADX WARN: Code duplicated, block: B:202:0x028f  */
    /* JADX WARN: Code duplicated, block: B:209:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:212:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:214:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:217:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:219:0x02db  */
    /* JADX WARN: Code duplicated, block: B:221:0x02de  */
    /* JADX WARN: Code duplicated, block: B:222:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:224:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:225:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:228:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:232:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:234:0x0303  */
    /* JADX WARN: Code duplicated, block: B:235:0x030a  */
    /* JADX WARN: Code duplicated, block: B:237:0x030e  */
    /* JADX WARN: Code duplicated, block: B:238:0x0315  */
    /* JADX WARN: Code duplicated, block: B:241:0x031b  */
    /* JADX WARN: Code duplicated, block: B:242:0x031e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0322  */
    /* JADX WARN: Code duplicated, block: B:245:0x0326  */
    /* JADX WARN: Code duplicated, block: B:248:0x032b  */
    /* JADX WARN: Code duplicated, block: B:250:0x032f  */
    /* JADX WARN: Code duplicated, block: B:251:0x0334  */
    /* JADX WARN: Code duplicated, block: B:254:0x033a  */
    /* JADX WARN: Code duplicated, block: B:256:0x034e  */
    /* JADX WARN: Code duplicated, block: B:259:0x0379  */
    /* JADX WARN: Code duplicated, block: B:262:0x0387  */
    /* JADX WARN: Code duplicated, block: B:265:0x039b  */
    /* JADX WARN: Code duplicated, block: B:266:0x039e  */
    /* JADX WARN: Code duplicated, block: B:268:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:272:0x041b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0423  */
    /* JADX WARN: Code duplicated, block: B:277:0x048c  */
    /* JADX WARN: Code duplicated, block: B:281:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:86:0x010e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void e(final g3.e eVar, final z2 z2Var, Modifier modifier, long j, long j2, y yVar, d0 d0Var, l lVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Map<String, d2> map, Function1<? super u2, Unit> function1, Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        int i10;
        long jI;
        int i11;
        int i12;
        long jA;
        int i13;
        int i14;
        y yVar2;
        int i15;
        int i16;
        d0 d0Var2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        l lVar2;
        long jA2;
        int iG;
        long jA3;
        int iA;
        boolean z2;
        int i43;
        Map<String, d2> mapEmptyMap;
        Function1<? super u2, Unit> function2;
        long j5;
        Modifier modifier3;
        int i44;
        boolean z3;
        int i45;
        Map<String, d2> map2;
        int i46;
        int i47;
        long j6;
        final y yVar3;
        d0 d0Var3;
        int i48;
        long j7;
        k kVar2;
        Object objO;
        long text;
        long j8;
        final l lVar3;
        Composer composer2;
        boolean zA;
        Object objO2;
        final Function1<? super u2, Unit> function3;
        final Modifier modifier4;
        final int i49;
        final d0 d0Var4;
        final long j9;
        final int i50;
        final boolean z4;
        final k kVar3;
        final Map<String, d2> map3;
        final long j10;
        final int i51;
        final int i52;
        final long j11;
        final long j12;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(eVar, "text");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(679120460);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (composerD.changed(eVar) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i5 & 48) == 0) {
            i8 |= composerD.changed(z2Var) ? 32 : 16;
        }
        int i53 = i7 & 4;
        if (i53 == 0) {
            if ((i5 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                i8 |= 3072;
                i10 = i53;
                jI = j;
            } else {
                i10 = i53;
                jI = j;
                if ((i5 & 3072) == 0) {
                    if (composerD.A(jI)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                i8 |= 24576;
                jA = j2;
            } else {
                jA = j2;
                if ((i5 & 24576) == 0) {
                    if (composerD.A(jA)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                yVar2 = yVar;
            } else {
                yVar2 = yVar;
                if ((i5 & 196608) == 0) {
                    if (composerD.changed(yVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            i16 = i7 & 64;
            if (i16 != 0) {
                i8 |= 1572864;
                d0Var2 = d0Var;
            } else {
                d0Var2 = d0Var;
                if ((i5 & 1572864) == 0) {
                    if (composerD.changed(d0Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
            }
            i18 = i7 & 128;
            if (i18 != 0) {
                i8 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerD.changed(lVar)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i8 |= i19;
            }
            i20 = i7 & 256;
            if (i20 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (composerD.A(j3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    if ((i5 & 805306368) == 0) {
                        if (composerD.changed(kVar)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i8 |= i23;
                    }
                    if ((i6 & 6) == 0) {
                        i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                    } else {
                        i24 = i6;
                    }
                    i25 = i7 & 2048;
                    if (i25 != 0) {
                        i24 |= 48;
                    } else if ((i6 & 48) != 0) {
                        if (composerD.A(j4)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i24 |= i26;
                    }
                    i27 = i24;
                    i28 = i7 & 4096;
                    if (i28 != 0) {
                        i30 = i27 | 384;
                    } else {
                        i29 = i27;
                        if ((i6 & 384) != 0) {
                            if (composerD.z(i2)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i29 |= i31;
                        }
                        i30 = i29;
                    }
                    i32 = i7 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i6 & 3072) == 0) {
                            i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    i35 = i7 & 16384;
                    if (i35 != 0) {
                        i36 = i34;
                        if ((i6 & 24576) == 0) {
                            i36 |= composerD.z(i3) ? 16384 : 8192;
                        }
                        i37 = i7 & 32768;
                        if (i37 != 0) {
                            i36 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (composerD.z(i4)) {
                                i38 = 131072;
                            } else {
                                i38 = 65536;
                            }
                            i36 |= i38;
                        }
                        i39 = i7 & 65536;
                        if (i39 != 0) {
                            i36 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(map)) {
                                i40 = 1048576;
                            } else {
                                i40 = 524288;
                            }
                            i36 |= i40;
                        }
                        i41 = i7 & 131072;
                        if (i41 != 0) {
                            i36 |= 12582912;
                        } else if ((i6 & 12582912) == 0) {
                            if (composerD.R(function1)) {
                                i42 = 8388608;
                            } else {
                                i42 = 4194304;
                            }
                            i36 |= i42;
                        }
                        if ((i8 & 306783379) != 306783378 && (i36 & 4793491) == 4793490 && composerD.c()) {
                            composerD.r();
                            kVar3 = kVar;
                            j10 = j4;
                            i50 = i2;
                            z4 = z;
                            i51 = i3;
                            i52 = i4;
                            map3 = map;
                            function3 = function1;
                            composer2 = composerD;
                            j12 = jI;
                            d0Var4 = d0Var2;
                            modifier4 = modifier2;
                            i49 = i;
                            yVar3 = yVar2;
                            j11 = jA;
                            lVar3 = lVar;
                            j9 = j3;
                        } else {
                            composerD.S();
                            if ((i5 & 1) != 0 || composerD.s()) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.a;
                                }
                                if (i9 != 0) {
                                    jI = i0.b.i();
                                }
                                if (i12 != 0) {
                                    jA = v.b.a();
                                }
                                if (i14 != 0) {
                                    yVar2 = null;
                                }
                                if (i16 != 0) {
                                    d0Var2 = null;
                                }
                                if (i18 != 0) {
                                    lVar2 = null;
                                } else {
                                    lVar2 = lVar;
                                }
                                if (i20 != 0) {
                                    jA2 = v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                k kVar4 = i22 == 0 ? kVar : null;
                                if ((i7 & 1024) != 0) {
                                    iG = j.b.g();
                                    i36 &= -15;
                                } else {
                                    iG = i;
                                }
                                if (i25 != 0) {
                                    jA3 = v.b.a();
                                } else {
                                    jA3 = j4;
                                }
                                if (i28 != 0) {
                                    iA = r3.v.a.a();
                                } else {
                                    iA = i2;
                                }
                                if (i32 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = z;
                                }
                                if (i35 != 0) {
                                    i43 = Integer.MAX_VALUE;
                                } else {
                                    i43 = i3;
                                }
                                int i54 = i37 == 0 ? i4 : 1;
                                if (i39 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                k kVar5 = kVar4;
                                if (i41 != 0) {
                                    composerD.v(1849434622);
                                    objO = composerD.O();
                                    l lVar4 = lVar2;
                                    if (objO == Composer.a.a()) {
                                        objO = new Function1() { // from class: hh0.b
                                            public final Object invoke(Object obj) {
                                                return d.g((u2) obj);
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    composerD.t();
                                    lVar2 = lVar4;
                                    function2 = (Function1) objO;
                                } else {
                                    function2 = function1;
                                }
                                j5 = jI;
                                modifier3 = modifier2;
                                i44 = iA;
                                z3 = z2;
                                i45 = i36;
                                map2 = mapEmptyMap;
                                i46 = i54;
                                i47 = i43;
                                j6 = jA3;
                                yVar3 = yVar2;
                                d0Var3 = d0Var2;
                                i48 = iG;
                                j7 = jA2;
                                kVar2 = kVar5;
                            } else {
                                composerD.r();
                                if ((i7 & 1024) != 0) {
                                    i36 &= -15;
                                }
                                lVar2 = lVar;
                                kVar2 = kVar;
                                i48 = i;
                                j6 = j4;
                                i44 = i2;
                                z3 = z;
                                i47 = i3;
                                i46 = i4;
                                map2 = map;
                                function2 = function1;
                                j5 = jI;
                                modifier3 = modifier2;
                                i45 = i36;
                                yVar3 = yVar2;
                                d0Var3 = d0Var2;
                                j7 = j3;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                            }
                            composerD.v(-200238100);
                            if (j5 != 16) {
                                text = j5;
                            } else if (z2Var.h() != 16) {
                                text = z2Var.h();
                            } else {
                                text = ((u) composerD.p(g2.I())).getText();
                            }
                            composerD.t();
                            int i55 = i45;
                            int i56 = i8;
                            long j13 = jA;
                            j8 = text;
                            lVar3 = lVar2;
                            composer2 = composerD;
                            z2 z2VarM = z2.M(z2Var, 0L, j13, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                            composer2.v(5004770);
                            zA = composer2.A(j8);
                            objO2 = composer2.O();
                            if (zA || objO2 == Composer.a.a()) {
                                objO2 = new b(j8);
                                composer2.I(objO2);
                            }
                            composer2.t();
                            int i57 = i55 << 6;
                            Modifier modifier5 = modifier3;
                            int i58 = i44;
                            boolean z5 = z3;
                            int i59 = i47;
                            int i60 = i46;
                            Map<String, d2> map4 = map2;
                            Function1<? super u2, Unit> function4 = function2;
                            o0.i0.p(eVar, modifier5, z2VarM, function4, i58, z5, i59, i60, map4, (l0) objO2, (i3) null, composer2, (i56 & 14) | ((i56 >> 3) & 112) | ((i55 >> 12) & 7168) | (57344 & i57) | (458752 & i57) | (3670016 & i57) | (29360128 & i57) | (i57 & 234881024), 0, 1024);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            int i61 = i48;
                            function3 = function4;
                            modifier4 = modifier5;
                            i49 = i61;
                            d0Var4 = d0Var3;
                            j9 = j7;
                            i50 = i58;
                            z4 = z5;
                            kVar3 = kVar2;
                            map3 = map4;
                            j10 = j6;
                            i51 = i59;
                            i52 = i60;
                            j11 = j13;
                            j12 = j5;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: hh0.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i36 = i34 | 24576;
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerD.z(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & 65536;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(map)) {
                            i40 = 1048576;
                        } else {
                            i40 = 524288;
                        }
                        i36 |= i40;
                    }
                    i41 = i7 & 131072;
                    if (i41 != 0) {
                        i36 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.R(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar6 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar5 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar5;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar6;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar7 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar6 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar6;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar7;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i510 = i45;
                        int i511 = i8;
                        long j14 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM2 = z2.M(z2Var, 0L, j14, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i512 = i510 << 6;
                        Modifier modifier6 = modifier3;
                        int i513 = i44;
                        boolean z6 = z3;
                        int i514 = i47;
                        int i62 = i46;
                        Map<String, d2> map5 = map2;
                        Function1<? super u2, Unit> function5 = function2;
                        o0.i0.p(eVar, modifier6, z2VarM2, function5, i513, z6, i514, i62, map5, (l0) objO2, (i3) null, composer2, (i511 & 14) | ((i511 >> 3) & 112) | ((i510 >> 12) & 7168) | (57344 & i512) | (458752 & i512) | (3670016 & i512) | (29360128 & i512) | (i512 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i63 = i48;
                        function3 = function5;
                        modifier4 = modifier6;
                        i49 = i63;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i513;
                        z4 = z6;
                        kVar3 = kVar2;
                        map3 = map5;
                        j10 = j6;
                        i51 = i514;
                        i52 = i62;
                        j11 = j14;
                        j12 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar8 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar7 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar7;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar8;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar9 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar8 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar8;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar9;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i515 = i45;
                        int i516 = i8;
                        long j15 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM3 = z2.M(z2Var, 0L, j15, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i517 = i515 << 6;
                        Modifier modifier7 = modifier3;
                        int i518 = i44;
                        boolean z7 = z3;
                        int i519 = i47;
                        int i64 = i46;
                        Map<String, d2> map6 = map2;
                        Function1<? super u2, Unit> function6 = function2;
                        o0.i0.p(eVar, modifier7, z2VarM3, function6, i518, z7, i519, i64, map6, (l0) objO2, (i3) null, composer2, (i516 & 14) | ((i516 >> 3) & 112) | ((i515 >> 12) & 7168) | (57344 & i517) | (458752 & i517) | (3670016 & i517) | (29360128 & i517) | (i517 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i65 = i48;
                        function3 = function6;
                        modifier4 = modifier7;
                        i49 = i65;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i518;
                        z4 = z7;
                        kVar3 = kVar2;
                        map3 = map6;
                        j10 = j6;
                        i51 = i519;
                        i52 = i64;
                        j11 = j15;
                        j12 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerD.z(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & 65536;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(map)) {
                            i40 = 1048576;
                        } else {
                            i40 = 524288;
                        }
                        i36 |= i40;
                    }
                    i41 = i7 & 131072;
                    if (i41 != 0) {
                        i36 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.R(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar10 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar9 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar9;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar10;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar11 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar10 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar10;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar11;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i5110 = i45;
                        int i5111 = i8;
                        long j16 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM4 = z2.M(z2Var, 0L, j16, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i5112 = i5110 << 6;
                        Modifier modifier8 = modifier3;
                        int i5113 = i44;
                        boolean z8 = z3;
                        int i5114 = i47;
                        int i66 = i46;
                        Map<String, d2> map7 = map2;
                        Function1<? super u2, Unit> function7 = function2;
                        o0.i0.p(eVar, modifier8, z2VarM4, function7, i5113, z8, i5114, i66, map7, (l0) objO2, (i3) null, composer2, (i5111 & 14) | ((i5111 >> 3) & 112) | ((i5110 >> 12) & 7168) | (57344 & i5112) | (458752 & i5112) | (3670016 & i5112) | (29360128 & i5112) | (i5112 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i67 = i48;
                        function3 = function7;
                        modifier4 = modifier8;
                        i49 = i67;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i5113;
                        z4 = z8;
                        kVar3 = kVar2;
                        map3 = map7;
                        j10 = j6;
                        i51 = i5114;
                        i52 = i66;
                        j11 = j16;
                        j12 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar12 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar11 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar11;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar12;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar13 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar12 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar12;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar13;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i5115 = i45;
                        int i5116 = i8;
                        long j17 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM5 = z2.M(z2Var, 0L, j17, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i5117 = i5115 << 6;
                        Modifier modifier9 = modifier3;
                        int i5118 = i44;
                        boolean z9 = z3;
                        int i5119 = i47;
                        int i68 = i46;
                        Map<String, d2> map8 = map2;
                        Function1<? super u2, Unit> function8 = function2;
                        o0.i0.p(eVar, modifier9, z2VarM5, function8, i5118, z9, i5119, i68, map8, (l0) objO2, (i3) null, composer2, (i5116 & 14) | ((i5116 >> 3) & 112) | ((i5115 >> 12) & 7168) | (57344 & i5117) | (458752 & i5117) | (3670016 & i5117) | (29360128 & i5117) | (i5117 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i69 = i48;
                        function3 = function8;
                        modifier4 = modifier9;
                        i49 = i69;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i5118;
                        z4 = z9;
                        kVar3 = kVar2;
                        map3 = map8;
                        j10 = j6;
                        i51 = i5119;
                        i52 = i68;
                        j11 = j17;
                        j12 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar14 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar13 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar13;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar14;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar15 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar14 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar14;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar15;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51110 = i45;
                    int i51111 = i8;
                    long j18 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM6 = z2.M(z2Var, 0L, j18, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51112 = i51110 << 6;
                    Modifier modifier10 = modifier3;
                    int i51113 = i44;
                    boolean z10 = z3;
                    int i51114 = i47;
                    int i610 = i46;
                    Map<String, d2> map9 = map2;
                    Function1<? super u2, Unit> function9 = function2;
                    o0.i0.p(eVar, modifier10, z2VarM6, function9, i51113, z10, i51114, i610, map9, (l0) objO2, (i3) null, composer2, (i51111 & 14) | ((i51111 >> 3) & 112) | ((i51110 >> 12) & 7168) | (57344 & i51112) | (458752 & i51112) | (3670016 & i51112) | (29360128 & i51112) | (i51112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i611 = i48;
                    function3 = function9;
                    modifier4 = modifier10;
                    i49 = i611;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51113;
                    z4 = z10;
                    kVar3 = kVar2;
                    map3 = map9;
                    j10 = j6;
                    i51 = i51114;
                    i52 = i610;
                    j11 = j18;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar16 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar15 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar15;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar16;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar17 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar16 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar16;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar17;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51115 = i45;
                    int i51116 = i8;
                    long j19 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM7 = z2.M(z2Var, 0L, j19, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51117 = i51115 << 6;
                    Modifier modifier11 = modifier3;
                    int i51118 = i44;
                    boolean z11 = z3;
                    int i51119 = i47;
                    int i612 = i46;
                    Map<String, d2> map10 = map2;
                    Function1<? super u2, Unit> function10 = function2;
                    o0.i0.p(eVar, modifier11, z2VarM7, function10, i51118, z11, i51119, i612, map10, (l0) objO2, (i3) null, composer2, (i51116 & 14) | ((i51116 >> 3) & 112) | ((i51115 >> 12) & 7168) | (57344 & i51117) | (458752 & i51117) | (3670016 & i51117) | (29360128 & i51117) | (i51117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i613 = i48;
                    function3 = function10;
                    modifier4 = modifier11;
                    i49 = i613;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51118;
                    z4 = z11;
                    kVar3 = kVar2;
                    map3 = map10;
                    j10 = j6;
                    i51 = i51119;
                    i52 = i612;
                    j11 = j19;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (composerD.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerD.z(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & 65536;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(map)) {
                            i40 = 1048576;
                        } else {
                            i40 = 524288;
                        }
                        i36 |= i40;
                    }
                    i41 = i7 & 131072;
                    if (i41 != 0) {
                        i36 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.R(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar18 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar17 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar17;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar18;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar19 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar18 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar18;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar19;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i511110 = i45;
                        int i511111 = i8;
                        long j110 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM8 = z2.M(z2Var, 0L, j110, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i511112 = i511110 << 6;
                        Modifier modifier12 = modifier3;
                        int i511113 = i44;
                        boolean z12 = z3;
                        int i511114 = i47;
                        int i614 = i46;
                        Map<String, d2> map11 = map2;
                        Function1<? super u2, Unit> function11 = function2;
                        o0.i0.p(eVar, modifier12, z2VarM8, function11, i511113, z12, i511114, i614, map11, (l0) objO2, (i3) null, composer2, (i511111 & 14) | ((i511111 >> 3) & 112) | ((i511110 >> 12) & 7168) | (57344 & i511112) | (458752 & i511112) | (3670016 & i511112) | (29360128 & i511112) | (i511112 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i615 = i48;
                        function3 = function11;
                        modifier4 = modifier12;
                        i49 = i615;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i511113;
                        z4 = z12;
                        kVar3 = kVar2;
                        map3 = map11;
                        j10 = j6;
                        i51 = i511114;
                        i52 = i614;
                        j11 = j110;
                        j12 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar110 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar19 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar19;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar110;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar111 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar110 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar110;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar111;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i511115 = i45;
                        int i511116 = i8;
                        long j111 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM9 = z2.M(z2Var, 0L, j111, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i511117 = i511115 << 6;
                        Modifier modifier13 = modifier3;
                        int i511118 = i44;
                        boolean z13 = z3;
                        int i511119 = i47;
                        int i616 = i46;
                        Map<String, d2> map12 = map2;
                        Function1<? super u2, Unit> function12 = function2;
                        o0.i0.p(eVar, modifier13, z2VarM9, function12, i511118, z13, i511119, i616, map12, (l0) objO2, (i3) null, composer2, (i511116 & 14) | ((i511116 >> 3) & 112) | ((i511115 >> 12) & 7168) | (57344 & i511117) | (458752 & i511117) | (3670016 & i511117) | (29360128 & i511117) | (i511117 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i617 = i48;
                        function3 = function12;
                        modifier4 = modifier13;
                        i49 = i617;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i511118;
                        z4 = z13;
                        kVar3 = kVar2;
                        map3 = map12;
                        j10 = j6;
                        i51 = i511119;
                        i52 = i616;
                        j11 = j111;
                        j12 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar112 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar111 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar111;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar112;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar113 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar112 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar112;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar113;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i5111110 = i45;
                    int i5111111 = i8;
                    long j112 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM10 = z2.M(z2Var, 0L, j112, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i5111112 = i5111110 << 6;
                    Modifier modifier14 = modifier3;
                    int i5111113 = i44;
                    boolean z14 = z3;
                    int i5111114 = i47;
                    int i618 = i46;
                    Map<String, d2> map13 = map2;
                    Function1<? super u2, Unit> function13 = function2;
                    o0.i0.p(eVar, modifier14, z2VarM10, function13, i5111113, z14, i5111114, i618, map13, (l0) objO2, (i3) null, composer2, (i5111111 & 14) | ((i5111111 >> 3) & 112) | ((i5111110 >> 12) & 7168) | (57344 & i5111112) | (458752 & i5111112) | (3670016 & i5111112) | (29360128 & i5111112) | (i5111112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i619 = i48;
                    function3 = function13;
                    modifier4 = modifier14;
                    i49 = i619;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i5111113;
                    z4 = z14;
                    kVar3 = kVar2;
                    map3 = map13;
                    j10 = j6;
                    i51 = i5111114;
                    i52 = i618;
                    j11 = j112;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar114 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar113 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar113;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar115 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar114 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar114;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar115;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i5111115 = i45;
                    int i5111116 = i8;
                    long j113 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM11 = z2.M(z2Var, 0L, j113, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i5111117 = i5111115 << 6;
                    Modifier modifier15 = modifier3;
                    int i5111118 = i44;
                    boolean z15 = z3;
                    int i5111119 = i47;
                    int i6110 = i46;
                    Map<String, d2> map14 = map2;
                    Function1<? super u2, Unit> function14 = function2;
                    o0.i0.p(eVar, modifier15, z2VarM11, function14, i5111118, z15, i5111119, i6110, map14, (l0) objO2, (i3) null, composer2, (i5111116 & 14) | ((i5111116 >> 3) & 112) | ((i5111115 >> 12) & 7168) | (57344 & i5111117) | (458752 & i5111117) | (3670016 & i5111117) | (29360128 & i5111117) | (i5111117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i6111 = i48;
                    function3 = function14;
                    modifier4 = modifier15;
                    i49 = i6111;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i5111118;
                    z4 = z15;
                    kVar3 = kVar2;
                    map3 = map14;
                    j10 = j6;
                    i51 = i5111119;
                    i52 = i6110;
                    j11 = j113;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar116 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar115 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar115;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar116;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar117 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar116 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar116;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar117;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111110 = i45;
                    int i51111111 = i8;
                    long j114 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM12 = z2.M(z2Var, 0L, j114, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111112 = i51111110 << 6;
                    Modifier modifier16 = modifier3;
                    int i51111113 = i44;
                    boolean z16 = z3;
                    int i51111114 = i47;
                    int i6112 = i46;
                    Map<String, d2> map15 = map2;
                    Function1<? super u2, Unit> function15 = function2;
                    o0.i0.p(eVar, modifier16, z2VarM12, function15, i51111113, z16, i51111114, i6112, map15, (l0) objO2, (i3) null, composer2, (i51111111 & 14) | ((i51111111 >> 3) & 112) | ((i51111110 >> 12) & 7168) | (57344 & i51111112) | (458752 & i51111112) | (3670016 & i51111112) | (29360128 & i51111112) | (i51111112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i6113 = i48;
                    function3 = function15;
                    modifier4 = modifier16;
                    i49 = i6113;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111113;
                    z4 = z16;
                    kVar3 = kVar2;
                    map3 = map15;
                    j10 = j6;
                    i51 = i51111114;
                    i52 = i6112;
                    j11 = j114;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar118 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar117 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar117;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar119 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar118 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar118;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar119;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111115 = i45;
                    int i51111116 = i8;
                    long j115 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM13 = z2.M(z2Var, 0L, j115, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111117 = i51111115 << 6;
                    Modifier modifier17 = modifier3;
                    int i51111118 = i44;
                    boolean z17 = z3;
                    int i51111119 = i47;
                    int i6114 = i46;
                    Map<String, d2> map16 = map2;
                    Function1<? super u2, Unit> function16 = function2;
                    o0.i0.p(eVar, modifier17, z2VarM13, function16, i51111118, z17, i51111119, i6114, map16, (l0) objO2, (i3) null, composer2, (i51111116 & 14) | ((i51111116 >> 3) & 112) | ((i51111115 >> 12) & 7168) | (57344 & i51111117) | (458752 & i51111117) | (3670016 & i51111117) | (29360128 & i51111117) | (i51111117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i6115 = i48;
                    function3 = function16;
                    modifier4 = modifier17;
                    i49 = i6115;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111118;
                    z4 = z17;
                    kVar3 = kVar2;
                    map3 = map16;
                    j10 = j6;
                    i51 = i51111119;
                    i52 = i6114;
                    j11 = j115;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.z(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & 65536;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(map)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i36 |= i40;
            }
            i41 = i7 & 131072;
            if (i41 != 0) {
                i36 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1110 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar119 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar119;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1110;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1111 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar1110 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar1110;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1111;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i511111110 = i45;
                int i511111111 = i8;
                long j116 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM14 = z2.M(z2Var, 0L, j116, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i511111112 = i511111110 << 6;
                Modifier modifier18 = modifier3;
                int i511111113 = i44;
                boolean z18 = z3;
                int i511111114 = i47;
                int i6116 = i46;
                Map<String, d2> map17 = map2;
                Function1<? super u2, Unit> function17 = function2;
                o0.i0.p(eVar, modifier18, z2VarM14, function17, i511111113, z18, i511111114, i6116, map17, (l0) objO2, (i3) null, composer2, (i511111111 & 14) | ((i511111111 >> 3) & 112) | ((i511111110 >> 12) & 7168) | (57344 & i511111112) | (458752 & i511111112) | (3670016 & i511111112) | (29360128 & i511111112) | (i511111112 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6117 = i48;
                function3 = function17;
                modifier4 = modifier18;
                i49 = i6117;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i511111113;
                z4 = z18;
                kVar3 = kVar2;
                map3 = map17;
                j10 = j6;
                i51 = i511111114;
                i52 = i6116;
                j11 = j116;
                j12 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1112 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar1111 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar1111;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1112;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1113 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar1112 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar1112;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1113;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i511111115 = i45;
                int i511111116 = i8;
                long j117 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM15 = z2.M(z2Var, 0L, j117, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i511111117 = i511111115 << 6;
                Modifier modifier19 = modifier3;
                int i511111118 = i44;
                boolean z19 = z3;
                int i511111119 = i47;
                int i6118 = i46;
                Map<String, d2> map18 = map2;
                Function1<? super u2, Unit> function18 = function2;
                o0.i0.p(eVar, modifier19, z2VarM15, function18, i511111118, z19, i511111119, i6118, map18, (l0) objO2, (i3) null, composer2, (i511111116 & 14) | ((i511111116 >> 3) & 112) | ((i511111115 >> 12) & 7168) | (57344 & i511111117) | (458752 & i511111117) | (3670016 & i511111117) | (29360128 & i511111117) | (i511111117 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6119 = i48;
                function3 = function18;
                modifier4 = modifier19;
                i49 = i6119;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i511111118;
                z4 = z19;
                kVar3 = kVar2;
                map3 = map18;
                j10 = j6;
                i51 = i511111119;
                i52 = i6118;
                j11 = j117;
                j12 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            i8 |= 3072;
            i10 = i53;
            jI = j;
        } else {
            i10 = i53;
            jI = j;
            if ((i5 & 3072) == 0) {
                if (composerD.A(jI)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
        }
        i12 = i7 & 16;
        if (i12 != 0) {
            i8 |= 24576;
            jA = j2;
        } else {
            jA = j2;
            if ((i5 & 24576) == 0) {
                if (composerD.A(jA)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
        }
        i14 = i7 & 32;
        if (i14 != 0) {
            i8 |= 196608;
            yVar2 = yVar;
        } else {
            yVar2 = yVar;
            if ((i5 & 196608) == 0) {
                if (composerD.changed(yVar2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        i16 = i7 & 64;
        if (i16 != 0) {
            i8 |= 1572864;
            d0Var2 = d0Var;
        } else {
            d0Var2 = d0Var;
            if ((i5 & 1572864) == 0) {
                if (composerD.changed(d0Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
        }
        i18 = i7 & 128;
        if (i18 != 0) {
            i8 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (composerD.changed(lVar)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i8 |= i19;
        }
        i20 = i7 & 256;
        if (i20 != 0) {
            if ((i5 & 100663296) == 0) {
                if (composerD.A(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (composerD.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (composerD.A(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & 4096;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (composerD.z(i2)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i29 |= i31;
                    }
                    i30 = i29;
                }
                i32 = i7 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i6 & 3072) == 0) {
                        i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= composerD.z(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerD.z(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & 65536;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(map)) {
                            i40 = 1048576;
                        } else {
                            i40 = 524288;
                        }
                        i36 |= i40;
                    }
                    i41 = i7 & 131072;
                    if (i41 != 0) {
                        i36 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.R(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar1114 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar1113 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar1113;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar1114;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar1115 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar1114 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar1114;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar1115;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i5111111110 = i45;
                        int i5111111111 = i8;
                        long j118 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM16 = z2.M(z2Var, 0L, j118, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i5111111112 = i5111111110 << 6;
                        Modifier modifier110 = modifier3;
                        int i5111111113 = i44;
                        boolean z110 = z3;
                        int i5111111114 = i47;
                        int i61110 = i46;
                        Map<String, d2> map19 = map2;
                        Function1<? super u2, Unit> function19 = function2;
                        o0.i0.p(eVar, modifier110, z2VarM16, function19, i5111111113, z110, i5111111114, i61110, map19, (l0) objO2, (i3) null, composer2, (i5111111111 & 14) | ((i5111111111 >> 3) & 112) | ((i5111111110 >> 12) & 7168) | (57344 & i5111111112) | (458752 & i5111111112) | (3670016 & i5111111112) | (29360128 & i5111111112) | (i5111111112 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i61111 = i48;
                        function3 = function19;
                        modifier4 = modifier110;
                        i49 = i61111;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i5111111113;
                        z4 = z110;
                        kVar3 = kVar2;
                        map3 = map19;
                        j10 = j6;
                        i51 = i5111111114;
                        i52 = i61110;
                        j11 = j118;
                        j12 = j5;
                    } else {
                        composerD.S();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar1116 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar1115 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar1115;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar1116;
                        } else {
                            if (i10 != 0) {
                                modifier2 = Modifier.a;
                            }
                            if (i9 != 0) {
                                jI = i0.b.i();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                yVar2 = null;
                            }
                            if (i16 != 0) {
                                d0Var2 = null;
                            }
                            if (i18 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & 1024) != 0) {
                                iG = j.b.g();
                                i36 &= -15;
                            } else {
                                iG = i;
                            }
                            if (i25 != 0) {
                                jA3 = v.b.a();
                            } else {
                                jA3 = j4;
                            }
                            if (i28 != 0) {
                                iA = r3.v.a.a();
                            } else {
                                iA = i2;
                            }
                            if (i32 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i35 != 0) {
                                i43 = Integer.MAX_VALUE;
                            } else {
                                i43 = i3;
                            }
                            if (i37 == 0) {
                            }
                            if (i39 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            k kVar1117 = kVar4;
                            if (i41 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                l lVar1116 = lVar2;
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: hh0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((u2) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                lVar2 = lVar1116;
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            j5 = jI;
                            modifier3 = modifier2;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j6 = jA3;
                            yVar3 = yVar2;
                            d0Var3 = d0Var2;
                            i48 = iG;
                            j7 = jA2;
                            kVar2 = kVar1117;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        composerD.v(-200238100);
                        if (j5 != 16) {
                            text = j5;
                        } else if (z2Var.h() != 16) {
                            text = z2Var.h();
                        } else {
                            text = ((u) composerD.p(g2.I())).getText();
                        }
                        composerD.t();
                        int i5111111115 = i45;
                        int i5111111116 = i8;
                        long j119 = jA;
                        j8 = text;
                        lVar3 = lVar2;
                        composer2 = composerD;
                        z2 z2VarM17 = z2.M(z2Var, 0L, j119, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                        composer2.v(5004770);
                        zA = composer2.A(j8);
                        objO2 = composer2.O();
                        if (zA) {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        } else {
                            objO2 = new b(j8);
                            composer2.I(objO2);
                        }
                        composer2.t();
                        int i5111111117 = i5111111115 << 6;
                        Modifier modifier111 = modifier3;
                        int i5111111118 = i44;
                        boolean z111 = z3;
                        int i5111111119 = i47;
                        int i61112 = i46;
                        Map<String, d2> map110 = map2;
                        Function1<? super u2, Unit> function110 = function2;
                        o0.i0.p(eVar, modifier111, z2VarM17, function110, i5111111118, z111, i5111111119, i61112, map110, (l0) objO2, (i3) null, composer2, (i5111111116 & 14) | ((i5111111116 >> 3) & 112) | ((i5111111115 >> 12) & 7168) | (57344 & i5111111117) | (458752 & i5111111117) | (3670016 & i5111111117) | (29360128 & i5111111117) | (i5111111117 & 234881024), 0, 1024);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        int i61113 = i48;
                        function3 = function110;
                        modifier4 = modifier111;
                        i49 = i61113;
                        d0Var4 = d0Var3;
                        j9 = j7;
                        i50 = i5111111118;
                        z4 = z111;
                        kVar3 = kVar2;
                        map3 = map110;
                        j10 = j6;
                        i51 = i5111111119;
                        i52 = i61112;
                        j11 = j119;
                        j12 = j5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hh0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar1118 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar1117 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar1117;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar1118;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar1119 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar1118 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar1118;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar1119;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111111110 = i45;
                    int i51111111111 = i8;
                    long j1110 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM18 = z2.M(z2Var, 0L, j1110, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111111112 = i51111111110 << 6;
                    Modifier modifier112 = modifier3;
                    int i51111111113 = i44;
                    boolean z112 = z3;
                    int i51111111114 = i47;
                    int i61114 = i46;
                    Map<String, d2> map111 = map2;
                    Function1<? super u2, Unit> function111 = function2;
                    o0.i0.p(eVar, modifier112, z2VarM18, function111, i51111111113, z112, i51111111114, i61114, map111, (l0) objO2, (i3) null, composer2, (i51111111111 & 14) | ((i51111111111 >> 3) & 112) | ((i51111111110 >> 12) & 7168) | (57344 & i51111111112) | (458752 & i51111111112) | (3670016 & i51111111112) | (29360128 & i51111111112) | (i51111111112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i61115 = i48;
                    function3 = function111;
                    modifier4 = modifier112;
                    i49 = i61115;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111111113;
                    z4 = z112;
                    kVar3 = kVar2;
                    map3 = map111;
                    j10 = j6;
                    i51 = i51111111114;
                    i52 = i61114;
                    j11 = j1110;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11110 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar1119 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar1119;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11110;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11111 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11110 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11110;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11111;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111111115 = i45;
                    int i51111111116 = i8;
                    long j1111 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM19 = z2.M(z2Var, 0L, j1111, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111111117 = i51111111115 << 6;
                    Modifier modifier113 = modifier3;
                    int i51111111118 = i44;
                    boolean z113 = z3;
                    int i51111111119 = i47;
                    int i61116 = i46;
                    Map<String, d2> map112 = map2;
                    Function1<? super u2, Unit> function112 = function2;
                    o0.i0.p(eVar, modifier113, z2VarM19, function112, i51111111118, z113, i51111111119, i61116, map112, (l0) objO2, (i3) null, composer2, (i51111111116 & 14) | ((i51111111116 >> 3) & 112) | ((i51111111115 >> 12) & 7168) | (57344 & i51111111117) | (458752 & i51111111117) | (3670016 & i51111111117) | (29360128 & i51111111117) | (i51111111117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i61117 = i48;
                    function3 = function112;
                    modifier4 = modifier113;
                    i49 = i61117;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111111118;
                    z4 = z113;
                    kVar3 = kVar2;
                    map3 = map112;
                    j10 = j6;
                    i51 = i51111111119;
                    i52 = i61116;
                    j11 = j1111;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11112 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11111 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11111;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11112;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11113 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11112 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11112;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11113;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i511111111110 = i45;
                    int i511111111111 = i8;
                    long j1112 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM110 = z2.M(z2Var, 0L, j1112, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i511111111112 = i511111111110 << 6;
                    Modifier modifier114 = modifier3;
                    int i511111111113 = i44;
                    boolean z114 = z3;
                    int i511111111114 = i47;
                    int i61118 = i46;
                    Map<String, d2> map113 = map2;
                    Function1<? super u2, Unit> function113 = function2;
                    o0.i0.p(eVar, modifier114, z2VarM110, function113, i511111111113, z114, i511111111114, i61118, map113, (l0) objO2, (i3) null, composer2, (i511111111111 & 14) | ((i511111111111 >> 3) & 112) | ((i511111111110 >> 12) & 7168) | (57344 & i511111111112) | (458752 & i511111111112) | (3670016 & i511111111112) | (29360128 & i511111111112) | (i511111111112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i61119 = i48;
                    function3 = function113;
                    modifier4 = modifier114;
                    i49 = i61119;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i511111111113;
                    z4 = z114;
                    kVar3 = kVar2;
                    map3 = map113;
                    j10 = j6;
                    i51 = i511111111114;
                    i52 = i61118;
                    j11 = j1112;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11114 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11113 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11113;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11114;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar11115 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11114 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11114;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar11115;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i511111111115 = i45;
                    int i511111111116 = i8;
                    long j1113 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM111 = z2.M(z2Var, 0L, j1113, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i511111111117 = i511111111115 << 6;
                    Modifier modifier115 = modifier3;
                    int i511111111118 = i44;
                    boolean z115 = z3;
                    int i511111111119 = i47;
                    int i611110 = i46;
                    Map<String, d2> map114 = map2;
                    Function1<? super u2, Unit> function114 = function2;
                    o0.i0.p(eVar, modifier115, z2VarM111, function114, i511111111118, z115, i511111111119, i611110, map114, (l0) objO2, (i3) null, composer2, (i511111111116 & 14) | ((i511111111116 >> 3) & 112) | ((i511111111115 >> 12) & 7168) | (57344 & i511111111117) | (458752 & i511111111117) | (3670016 & i511111111117) | (29360128 & i511111111117) | (i511111111117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i611111 = i48;
                    function3 = function114;
                    modifier4 = modifier115;
                    i49 = i611111;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i511111111118;
                    z4 = z115;
                    kVar3 = kVar2;
                    map3 = map114;
                    j10 = j6;
                    i51 = i511111111119;
                    i52 = i611110;
                    j11 = j1113;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.z(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & 65536;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(map)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i36 |= i40;
            }
            i41 = i7 & 131072;
            if (i41 != 0) {
                i36 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar11116 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar11115 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar11115;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar11116;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar11117 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar11116 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar11116;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar11117;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i5111111111110 = i45;
                int i5111111111111 = i8;
                long j1114 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM112 = z2.M(z2Var, 0L, j1114, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i5111111111112 = i5111111111110 << 6;
                Modifier modifier116 = modifier3;
                int i5111111111113 = i44;
                boolean z116 = z3;
                int i5111111111114 = i47;
                int i611112 = i46;
                Map<String, d2> map115 = map2;
                Function1<? super u2, Unit> function115 = function2;
                o0.i0.p(eVar, modifier116, z2VarM112, function115, i5111111111113, z116, i5111111111114, i611112, map115, (l0) objO2, (i3) null, composer2, (i5111111111111 & 14) | ((i5111111111111 >> 3) & 112) | ((i5111111111110 >> 12) & 7168) | (57344 & i5111111111112) | (458752 & i5111111111112) | (3670016 & i5111111111112) | (29360128 & i5111111111112) | (i5111111111112 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i611113 = i48;
                function3 = function115;
                modifier4 = modifier116;
                i49 = i611113;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i5111111111113;
                z4 = z116;
                kVar3 = kVar2;
                map3 = map115;
                j10 = j6;
                i51 = i5111111111114;
                i52 = i611112;
                j11 = j1114;
                j12 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar11118 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar11117 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar11117;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar11118;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar11119 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar11118 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar11118;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar11119;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i5111111111115 = i45;
                int i5111111111116 = i8;
                long j1115 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM113 = z2.M(z2Var, 0L, j1115, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i5111111111117 = i5111111111115 << 6;
                Modifier modifier117 = modifier3;
                int i5111111111118 = i44;
                boolean z117 = z3;
                int i5111111111119 = i47;
                int i611114 = i46;
                Map<String, d2> map116 = map2;
                Function1<? super u2, Unit> function116 = function2;
                o0.i0.p(eVar, modifier117, z2VarM113, function116, i5111111111118, z117, i5111111111119, i611114, map116, (l0) objO2, (i3) null, composer2, (i5111111111116 & 14) | ((i5111111111116 >> 3) & 112) | ((i5111111111115 >> 12) & 7168) | (57344 & i5111111111117) | (458752 & i5111111111117) | (3670016 & i5111111111117) | (29360128 & i5111111111117) | (i5111111111117 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i611115 = i48;
                function3 = function116;
                modifier4 = modifier117;
                i49 = i611115;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i5111111111118;
                z4 = z117;
                kVar3 = kVar2;
                map3 = map116;
                j10 = j6;
                i51 = i5111111111119;
                i52 = i611114;
                j11 = j1115;
                j12 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i22 = i7 & 512;
        if (i22 != 0) {
            if ((i5 & 805306368) == 0) {
                if (composerD.changed(kVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i8 |= i23;
            }
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (composerD.A(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & 4096;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (composerD.z(i2)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i29 |= i31;
                }
                i30 = i29;
            }
            i32 = i7 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i6 & 3072) == 0) {
                    i34 = i33 | (composerD.w(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= composerD.z(i3) ? 16384 : 8192;
                }
                i37 = i7 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.z(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & 65536;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(map)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i36 |= i40;
                }
                i41 = i7 & 131072;
                if (i41 != 0) {
                    i36 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar111110 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar11119 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar11119;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar111110;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar111111 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar111110 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar111110;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar111111;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111111111110 = i45;
                    int i51111111111111 = i8;
                    long j1116 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM114 = z2.M(z2Var, 0L, j1116, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111111111112 = i51111111111110 << 6;
                    Modifier modifier118 = modifier3;
                    int i51111111111113 = i44;
                    boolean z118 = z3;
                    int i51111111111114 = i47;
                    int i611116 = i46;
                    Map<String, d2> map117 = map2;
                    Function1<? super u2, Unit> function117 = function2;
                    o0.i0.p(eVar, modifier118, z2VarM114, function117, i51111111111113, z118, i51111111111114, i611116, map117, (l0) objO2, (i3) null, composer2, (i51111111111111 & 14) | ((i51111111111111 >> 3) & 112) | ((i51111111111110 >> 12) & 7168) | (57344 & i51111111111112) | (458752 & i51111111111112) | (3670016 & i51111111111112) | (29360128 & i51111111111112) | (i51111111111112 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i611117 = i48;
                    function3 = function117;
                    modifier4 = modifier118;
                    i49 = i611117;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111111111113;
                    z4 = z118;
                    kVar3 = kVar2;
                    map3 = map117;
                    j10 = j6;
                    i51 = i51111111111114;
                    i52 = i611116;
                    j11 = j1116;
                    j12 = j5;
                } else {
                    composerD.S();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar111112 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar111111 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar111111;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar111112;
                    } else {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i9 != 0) {
                            jI = i0.b.i();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            yVar2 = null;
                        }
                        if (i16 != 0) {
                            d0Var2 = null;
                        }
                        if (i18 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & 1024) != 0) {
                            iG = j.b.g();
                            i36 &= -15;
                        } else {
                            iG = i;
                        }
                        if (i25 != 0) {
                            jA3 = v.b.a();
                        } else {
                            jA3 = j4;
                        }
                        if (i28 != 0) {
                            iA = r3.v.a.a();
                        } else {
                            iA = i2;
                        }
                        if (i32 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i35 != 0) {
                            i43 = Integer.MAX_VALUE;
                        } else {
                            i43 = i3;
                        }
                        if (i37 == 0) {
                        }
                        if (i39 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        k kVar111113 = kVar4;
                        if (i41 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            l lVar111112 = lVar2;
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hh0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((u2) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            lVar2 = lVar111112;
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        j5 = jI;
                        modifier3 = modifier2;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j6 = jA3;
                        yVar3 = yVar2;
                        d0Var3 = d0Var2;
                        i48 = iG;
                        j7 = jA2;
                        kVar2 = kVar111113;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    composerD.v(-200238100);
                    if (j5 != 16) {
                        text = j5;
                    } else if (z2Var.h() != 16) {
                        text = z2Var.h();
                    } else {
                        text = ((u) composerD.p(g2.I())).getText();
                    }
                    composerD.t();
                    int i51111111111115 = i45;
                    int i51111111111116 = i8;
                    long j1117 = jA;
                    j8 = text;
                    lVar3 = lVar2;
                    composer2 = composerD;
                    z2 z2VarM115 = z2.M(z2Var, 0L, j1117, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                    composer2.v(5004770);
                    zA = composer2.A(j8);
                    objO2 = composer2.O();
                    if (zA) {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    } else {
                        objO2 = new b(j8);
                        composer2.I(objO2);
                    }
                    composer2.t();
                    int i51111111111117 = i51111111111115 << 6;
                    Modifier modifier119 = modifier3;
                    int i51111111111118 = i44;
                    boolean z119 = z3;
                    int i51111111111119 = i47;
                    int i611118 = i46;
                    Map<String, d2> map118 = map2;
                    Function1<? super u2, Unit> function118 = function2;
                    o0.i0.p(eVar, modifier119, z2VarM115, function118, i51111111111118, z119, i51111111111119, i611118, map118, (l0) objO2, (i3) null, composer2, (i51111111111116 & 14) | ((i51111111111116 >> 3) & 112) | ((i51111111111115 >> 12) & 7168) | (57344 & i51111111111117) | (458752 & i51111111111117) | (3670016 & i51111111111117) | (29360128 & i51111111111117) | (i51111111111117 & 234881024), 0, 1024);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    int i611119 = i48;
                    function3 = function118;
                    modifier4 = modifier119;
                    i49 = i611119;
                    d0Var4 = d0Var3;
                    j9 = j7;
                    i50 = i51111111111118;
                    z4 = z119;
                    kVar3 = kVar2;
                    map3 = map118;
                    j10 = j6;
                    i51 = i51111111111119;
                    i52 = i611118;
                    j11 = j1117;
                    j12 = j5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hh0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.z(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & 65536;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(map)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i36 |= i40;
            }
            i41 = i7 & 131072;
            if (i41 != 0) {
                i36 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111114 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111113 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111113;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111114;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111115 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111114 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111114;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111115;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i511111111111110 = i45;
                int i511111111111111 = i8;
                long j1118 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM116 = z2.M(z2Var, 0L, j1118, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i511111111111112 = i511111111111110 << 6;
                Modifier modifier1110 = modifier3;
                int i511111111111113 = i44;
                boolean z1110 = z3;
                int i511111111111114 = i47;
                int i6111110 = i46;
                Map<String, d2> map119 = map2;
                Function1<? super u2, Unit> function119 = function2;
                o0.i0.p(eVar, modifier1110, z2VarM116, function119, i511111111111113, z1110, i511111111111114, i6111110, map119, (l0) objO2, (i3) null, composer2, (i511111111111111 & 14) | ((i511111111111111 >> 3) & 112) | ((i511111111111110 >> 12) & 7168) | (57344 & i511111111111112) | (458752 & i511111111111112) | (3670016 & i511111111111112) | (29360128 & i511111111111112) | (i511111111111112 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6111111 = i48;
                function3 = function119;
                modifier4 = modifier1110;
                i49 = i6111111;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i511111111111113;
                z4 = z1110;
                kVar3 = kVar2;
                map3 = map119;
                j10 = j6;
                i51 = i511111111111114;
                i52 = i6111110;
                j11 = j1118;
                j12 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111116 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111115 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111115;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111116;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111117 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111116 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111116;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111117;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i511111111111115 = i45;
                int i511111111111116 = i8;
                long j1119 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM117 = z2.M(z2Var, 0L, j1119, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i511111111111117 = i511111111111115 << 6;
                Modifier modifier1111 = modifier3;
                int i511111111111118 = i44;
                boolean z1111 = z3;
                int i511111111111119 = i47;
                int i6111112 = i46;
                Map<String, d2> map1110 = map2;
                Function1<? super u2, Unit> function1110 = function2;
                o0.i0.p(eVar, modifier1111, z2VarM117, function1110, i511111111111118, z1111, i511111111111119, i6111112, map1110, (l0) objO2, (i3) null, composer2, (i511111111111116 & 14) | ((i511111111111116 >> 3) & 112) | ((i511111111111115 >> 12) & 7168) | (57344 & i511111111111117) | (458752 & i511111111111117) | (3670016 & i511111111111117) | (29360128 & i511111111111117) | (i511111111111117 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6111113 = i48;
                function3 = function1110;
                modifier4 = modifier1111;
                i49 = i6111113;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i511111111111118;
                z4 = z1111;
                kVar3 = kVar2;
                map3 = map1110;
                j10 = j6;
                i51 = i511111111111119;
                i52 = i6111112;
                j11 = j1119;
                j12 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i6 & 6) == 0) {
            i24 = i6 | (((i7 & 1024) == 0 || !composerD.z(i)) ? 2 : 4);
        } else {
            i24 = i6;
        }
        i25 = i7 & 2048;
        if (i25 != 0) {
            i24 |= 48;
        } else if ((i6 & 48) != 0) {
            if (composerD.A(j4)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i24 |= i26;
        }
        i27 = i24;
        i28 = i7 & 4096;
        if (i28 != 0) {
            i30 = i27 | 384;
        } else {
            i29 = i27;
            if ((i6 & 384) != 0) {
                if (composerD.z(i2)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i29 |= i31;
            }
            i30 = i29;
        }
        i32 = i7 & 8192;
        if (i32 != 0) {
            i34 = i30 | 3072;
        } else {
            i33 = i30;
            if ((i6 & 3072) == 0) {
                i34 = i33 | (composerD.w(z) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        i35 = i7 & 16384;
        if (i35 != 0) {
            i36 = i34;
            if ((i6 & 24576) == 0) {
                i36 |= composerD.z(i3) ? 16384 : 8192;
            }
            i37 = i7 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.z(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & 65536;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(map)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i36 |= i40;
            }
            i41 = i7 & 131072;
            if (i41 != 0) {
                i36 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111118 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111117 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111117;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111118;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar111119 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111118 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111118;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar111119;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i5111111111111110 = i45;
                int i5111111111111111 = i8;
                long j11110 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM118 = z2.M(z2Var, 0L, j11110, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i5111111111111112 = i5111111111111110 << 6;
                Modifier modifier1112 = modifier3;
                int i5111111111111113 = i44;
                boolean z1112 = z3;
                int i5111111111111114 = i47;
                int i6111114 = i46;
                Map<String, d2> map1111 = map2;
                Function1<? super u2, Unit> function1111 = function2;
                o0.i0.p(eVar, modifier1112, z2VarM118, function1111, i5111111111111113, z1112, i5111111111111114, i6111114, map1111, (l0) objO2, (i3) null, composer2, (i5111111111111111 & 14) | ((i5111111111111111 >> 3) & 112) | ((i5111111111111110 >> 12) & 7168) | (57344 & i5111111111111112) | (458752 & i5111111111111112) | (3670016 & i5111111111111112) | (29360128 & i5111111111111112) | (i5111111111111112 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6111115 = i48;
                function3 = function1111;
                modifier4 = modifier1112;
                i49 = i6111115;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i5111111111111113;
                z4 = z1112;
                kVar3 = kVar2;
                map3 = map1111;
                j10 = j6;
                i51 = i5111111111111114;
                i52 = i6111114;
                j11 = j11110;
                j12 = j5;
            } else {
                composerD.S();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1111110 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar111119 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar111119;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1111110;
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i9 != 0) {
                        jI = i0.b.i();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        yVar2 = null;
                    }
                    if (i16 != 0) {
                        d0Var2 = null;
                    }
                    if (i18 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & 1024) != 0) {
                        iG = j.b.g();
                        i36 &= -15;
                    } else {
                        iG = i;
                    }
                    if (i25 != 0) {
                        jA3 = v.b.a();
                    } else {
                        jA3 = j4;
                    }
                    if (i28 != 0) {
                        iA = r3.v.a.a();
                    } else {
                        iA = i2;
                    }
                    if (i32 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i35 != 0) {
                        i43 = Integer.MAX_VALUE;
                    } else {
                        i43 = i3;
                    }
                    if (i37 == 0) {
                    }
                    if (i39 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    k kVar1111111 = kVar4;
                    if (i41 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        l lVar1111110 = lVar2;
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hh0.b
                                public final Object invoke(Object obj) {
                                    return d.g((u2) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        lVar2 = lVar1111110;
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    j5 = jI;
                    modifier3 = modifier2;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j6 = jA3;
                    yVar3 = yVar2;
                    d0Var3 = d0Var2;
                    i48 = iG;
                    j7 = jA2;
                    kVar2 = kVar1111111;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                composerD.v(-200238100);
                if (j5 != 16) {
                    text = j5;
                } else if (z2Var.h() != 16) {
                    text = z2Var.h();
                } else {
                    text = ((u) composerD.p(g2.I())).getText();
                }
                composerD.t();
                int i5111111111111115 = i45;
                int i5111111111111116 = i8;
                long j11111 = jA;
                j8 = text;
                lVar3 = lVar2;
                composer2 = composerD;
                z2 z2VarM119 = z2.M(z2Var, 0L, j11111, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
                composer2.v(5004770);
                zA = composer2.A(j8);
                objO2 = composer2.O();
                if (zA) {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                } else {
                    objO2 = new b(j8);
                    composer2.I(objO2);
                }
                composer2.t();
                int i5111111111111117 = i5111111111111115 << 6;
                Modifier modifier1113 = modifier3;
                int i5111111111111118 = i44;
                boolean z1113 = z3;
                int i5111111111111119 = i47;
                int i6111116 = i46;
                Map<String, d2> map1112 = map2;
                Function1<? super u2, Unit> function1112 = function2;
                o0.i0.p(eVar, modifier1113, z2VarM119, function1112, i5111111111111118, z1113, i5111111111111119, i6111116, map1112, (l0) objO2, (i3) null, composer2, (i5111111111111116 & 14) | ((i5111111111111116 >> 3) & 112) | ((i5111111111111115 >> 12) & 7168) | (57344 & i5111111111111117) | (458752 & i5111111111111117) | (3670016 & i5111111111111117) | (29360128 & i5111111111111117) | (i5111111111111117 & 234881024), 0, 1024);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                int i6111117 = i48;
                function3 = function1112;
                modifier4 = modifier1113;
                i49 = i6111117;
                d0Var4 = d0Var3;
                j9 = j7;
                i50 = i5111111111111118;
                z4 = z1113;
                kVar3 = kVar2;
                map3 = map1112;
                j10 = j6;
                i51 = i5111111111111119;
                i52 = i6111116;
                j11 = j11111;
                j12 = j5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hh0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 = i34 | 24576;
        i37 = i7 & 32768;
        if (i37 != 0) {
            i36 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.z(i4)) {
                i38 = 131072;
            } else {
                i38 = 65536;
            }
            i36 |= i38;
        }
        i39 = i7 & 65536;
        if (i39 != 0) {
            i36 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.R(map)) {
                i40 = 1048576;
            } else {
                i40 = 524288;
            }
            i36 |= i40;
        }
        i41 = i7 & 131072;
        if (i41 != 0) {
            i36 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.R(function1)) {
                i42 = 8388608;
            } else {
                i42 = 4194304;
            }
            i36 |= i42;
        }
        if ((i8 & 306783379) != 306783378) {
            composerD.S();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i43 = Integer.MAX_VALUE;
                } else {
                    i43 = i3;
                }
                if (i37 == 0) {
                }
                if (i39 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                k kVar1111112 = kVar4;
                if (i41 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    l lVar1111111 = lVar2;
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hh0.b
                            public final Object invoke(Object obj) {
                                return d.g((u2) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    lVar2 = lVar1111111;
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                modifier3 = modifier2;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j6 = jA3;
                yVar3 = yVar2;
                d0Var3 = d0Var2;
                i48 = iG;
                j7 = jA2;
                kVar2 = kVar1111112;
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i43 = Integer.MAX_VALUE;
                } else {
                    i43 = i3;
                }
                if (i37 == 0) {
                }
                if (i39 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                k kVar1111113 = kVar4;
                if (i41 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    l lVar1111112 = lVar2;
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hh0.b
                            public final Object invoke(Object obj) {
                                return d.g((u2) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    lVar2 = lVar1111112;
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                modifier3 = modifier2;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j6 = jA3;
                yVar3 = yVar2;
                d0Var3 = d0Var2;
                i48 = iG;
                j7 = jA2;
                kVar2 = kVar1111113;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
            }
            composerD.v(-200238100);
            if (j5 != 16) {
                text = j5;
            } else if (z2Var.h() != 16) {
                text = z2Var.h();
            } else {
                text = ((u) composerD.p(g2.I())).getText();
            }
            composerD.t();
            int i51111111111111110 = i45;
            int i51111111111111111 = i8;
            long j11112 = jA;
            j8 = text;
            lVar3 = lVar2;
            composer2 = composerD;
            z2 z2VarM1110 = z2.M(z2Var, 0L, j11112, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
            composer2.v(5004770);
            zA = composer2.A(j8);
            objO2 = composer2.O();
            if (zA) {
                objO2 = new b(j8);
                composer2.I(objO2);
            } else {
                objO2 = new b(j8);
                composer2.I(objO2);
            }
            composer2.t();
            int i51111111111111112 = i51111111111111110 << 6;
            Modifier modifier1114 = modifier3;
            int i51111111111111113 = i44;
            boolean z1114 = z3;
            int i51111111111111114 = i47;
            int i6111118 = i46;
            Map<String, d2> map1113 = map2;
            Function1<? super u2, Unit> function1113 = function2;
            o0.i0.p(eVar, modifier1114, z2VarM1110, function1113, i51111111111111113, z1114, i51111111111111114, i6111118, map1113, (l0) objO2, (i3) null, composer2, (i51111111111111111 & 14) | ((i51111111111111111 >> 3) & 112) | ((i51111111111111110 >> 12) & 7168) | (57344 & i51111111111111112) | (458752 & i51111111111111112) | (3670016 & i51111111111111112) | (29360128 & i51111111111111112) | (i51111111111111112 & 234881024), 0, 1024);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            int i6111119 = i48;
            function3 = function1113;
            modifier4 = modifier1114;
            i49 = i6111119;
            d0Var4 = d0Var3;
            j9 = j7;
            i50 = i51111111111111113;
            z4 = z1114;
            kVar3 = kVar2;
            map3 = map1113;
            j10 = j6;
            i51 = i51111111111111114;
            i52 = i6111118;
            j11 = j11112;
            j12 = j5;
        } else {
            composerD.S();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i43 = Integer.MAX_VALUE;
                } else {
                    i43 = i3;
                }
                if (i37 == 0) {
                }
                if (i39 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                k kVar1111114 = kVar4;
                if (i41 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    l lVar1111113 = lVar2;
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hh0.b
                            public final Object invoke(Object obj) {
                                return d.g((u2) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    lVar2 = lVar1111113;
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                modifier3 = modifier2;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j6 = jA3;
                yVar3 = yVar2;
                d0Var3 = d0Var2;
                i48 = iG;
                j7 = jA2;
                kVar2 = kVar1111114;
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i9 != 0) {
                    jI = i0.b.i();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    yVar2 = null;
                }
                if (i16 != 0) {
                    d0Var2 = null;
                }
                if (i18 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & 1024) != 0) {
                    iG = j.b.g();
                    i36 &= -15;
                } else {
                    iG = i;
                }
                if (i25 != 0) {
                    jA3 = v.b.a();
                } else {
                    jA3 = j4;
                }
                if (i28 != 0) {
                    iA = r3.v.a.a();
                } else {
                    iA = i2;
                }
                if (i32 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i35 != 0) {
                    i43 = Integer.MAX_VALUE;
                } else {
                    i43 = i3;
                }
                if (i37 == 0) {
                }
                if (i39 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                k kVar1111115 = kVar4;
                if (i41 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    l lVar1111114 = lVar2;
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hh0.b
                            public final Object invoke(Object obj) {
                                return d.g((u2) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    lVar2 = lVar1111114;
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                j5 = jI;
                modifier3 = modifier2;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j6 = jA3;
                yVar3 = yVar2;
                d0Var3 = d0Var2;
                i48 = iG;
                j7 = jA2;
                kVar2 = kVar1111115;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
            }
            composerD.v(-200238100);
            if (j5 != 16) {
                text = j5;
            } else if (z2Var.h() != 16) {
                text = z2Var.h();
            } else {
                text = ((u) composerD.p(g2.I())).getText();
            }
            composerD.t();
            int i51111111111111115 = i45;
            int i51111111111111116 = i8;
            long j11113 = jA;
            j8 = text;
            lVar3 = lVar2;
            composer2 = composerD;
            z2 z2VarM1111 = z2.M(z2Var, 0L, j11113, d0Var3, yVar3, (z) null, lVar3, (String) null, j7, (r3.a) null, (q) null, (e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j6, (s) null, (h) null, 0, 0, (g3.i0) null, (r3.u) null, 16609105, (Object) null);
            composer2.v(5004770);
            zA = composer2.A(j8);
            objO2 = composer2.O();
            if (zA) {
                objO2 = new b(j8);
                composer2.I(objO2);
            } else {
                objO2 = new b(j8);
                composer2.I(objO2);
            }
            composer2.t();
            int i51111111111111117 = i51111111111111115 << 6;
            Modifier modifier1115 = modifier3;
            int i51111111111111118 = i44;
            boolean z1115 = z3;
            int i51111111111111119 = i47;
            int i61111110 = i46;
            Map<String, d2> map1114 = map2;
            Function1<? super u2, Unit> function1114 = function2;
            o0.i0.p(eVar, modifier1115, z2VarM1111, function1114, i51111111111111118, z1115, i51111111111111119, i61111110, map1114, (l0) objO2, (i3) null, composer2, (i51111111111111116 & 14) | ((i51111111111111116 >> 3) & 112) | ((i51111111111111115 >> 12) & 7168) | (57344 & i51111111111111117) | (458752 & i51111111111111117) | (3670016 & i51111111111111117) | (29360128 & i51111111111111117) | (i51111111111111117 & 234881024), 0, 1024);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            int i61111111 = i48;
            function3 = function1114;
            modifier4 = modifier1115;
            i49 = i61111111;
            d0Var4 = d0Var3;
            j9 = j7;
            i50 = i51111111111111118;
            z4 = z1115;
            kVar3 = kVar2;
            map3 = map1114;
            j10 = j6;
            i51 = i51111111111111119;
            i52 = i61111110;
            j11 = j11113;
            j12 = j5;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hh0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(eVar, z2Var, modifier4, j12, j11, yVar3, d0Var4, lVar3, j9, kVar3, i49, j10, i50, z4, i51, i52, map3, function3, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, z2 z2Var, Modifier modifier, long j, long j2, y yVar, d0 d0Var, l lVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Function1 function1, int i5, int i6, int i7, Composer composer, int i8) {
        d(str, z2Var, modifier, j, j2, yVar, d0Var, lVar, j3, kVar, i, j4, i2, z, i3, i4, function1, composer, k2.a(i5 | 1), k2.a(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(g3.e eVar, z2 z2Var, Modifier modifier, long j, long j2, y yVar, d0 d0Var, l lVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Map map, Function1 function1, int i5, int i6, int i7, Composer composer, int i8) {
        e(eVar, z2Var, modifier, j, j2, yVar, d0Var, lVar, j3, kVar, i, j4, i2, z, i3, i4, map, function1, composer, k2.a(i5 | 1), k2.a(i6), i7);
        return Unit.INSTANCE;
    }
}
