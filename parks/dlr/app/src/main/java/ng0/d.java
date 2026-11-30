package ng0;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.v1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import j2.g;
import j3.b3;
import j3.g3;
import j3.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w;
import n1.w3;
import n3.a0;
import n3.e0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.d2;
import p0.i3;
import p001qg0.u;
import ro0.w2;
import u3.h;
import u3.j;
import u3.k;
import u3.q;
import u3.s;
import x3.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aË\u0001\u0010!\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dH\u0001¢\u0006\u0004\b!\u0010\"\u001aß\u0001\u0010'\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020%0$2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/v;", "fontSize", "Ln3/z;", "fontStyle", "Ln3/e0;", "fontWeight", "Ln3/m;", "fontFamily", "letterSpacing", "Lu3/k;", "textDecoration", "Lu3/j;", "textAlign", "lineHeight", "Lu3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Lj3/b3;", "", "onTextLayout", "d", "(Ljava/lang/String;Lj3/g3;Landroidx/compose/ui/e;JJLn3/z;Ln3/e0;Ln3/m;JLu3/k;IJIZIILkotlin/jvm/functions/Function1;Ln1/m;III)V", "Lj3/e;", "", "Lp0/d2;", "inlineContent", "e", "(Lj3/e;Lj3/g3;Landroidx/compose/ui/e;JJLn3/z;Ln3/e0;Ln3/m;JLu3/k;IJIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Ln1/m;III)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextWrapper.kt\ncom/mikepenz/markdown/compose/elements/material/TextWrapperKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,124:1\n635#2:125\n635#2:126\n635#2:140\n635#2:141\n75#3:127\n75#3:142\n1247#4,6:128\n1247#4,6:134\n1247#4,6:143\n*S KotlinDebug\n*F\n+ 1 TextWrapper.kt\ncom/mikepenz/markdown/compose/elements/material/TextWrapperKt\n*L\n42#1:125\n44#1:126\n94#1:140\n96#1:141\n47#1:127\n99#1:142\n68#1:128,6\n91#1:134,6\n121#1:143,6\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements l0 {
        final /* synthetic */ long a;

        a(long j) {
            this.a = j;
        }

        public final long a() {
            return this.a;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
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
    public static final void d(@NotNull final String str, @NotNull final g3 g3Var, @Nullable e eVar, long j, long j2, @Nullable z zVar, @Nullable e0 e0Var, @Nullable m mVar, long j3, @Nullable k kVar, int i, long j4, int i2, boolean z, int i3, int i4, @Nullable Function1<? super b3, Unit> function1, @Nullable n1.m mVar2, final int i5, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        int i10;
        long j5;
        int i11;
        int i12;
        long jA;
        int i13;
        int i14;
        final z zVar2;
        int i15;
        int i16;
        e0 e0Var2;
        int i17;
        int i18;
        m mVar3;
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
        Function1<? super b3, Unit> function2;
        long j6;
        int i41;
        e eVar3;
        int i42;
        boolean z3;
        int i43;
        int i44;
        long j7;
        final m mVar4;
        int i45;
        long jH;
        long j8;
        n1.m mVar5;
        boolean zX;
        Object objN;
        final Function1<? super b3, Unit> function3;
        final e0 e0Var3;
        final long j9;
        final e eVar4;
        final boolean z4;
        final k kVar3;
        final int i46;
        final int i47;
        final int i48;
        final long j10;
        final int i49;
        final long j11;
        final long j12;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(str, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar2.A(-1931234560);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (mVarA.changed(str) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i5 & 48) == 0) {
            i8 |= mVarA.changed(g3Var) ? 32 : 16;
        }
        int i50 = i7 & 4;
        if (i50 == 0) {
            if ((i5 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                i8 |= 3072;
                i10 = i50;
                j5 = j;
            } else {
                i10 = i50;
                j5 = j;
                if ((i5 & 3072) == 0) {
                    if (mVarA.x(j5)) {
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
                    if (mVarA.x(jA)) {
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
                zVar2 = zVar;
            } else {
                zVar2 = zVar;
                if ((i5 & 196608) == 0) {
                    if (mVarA.changed(zVar2)) {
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
                e0Var2 = e0Var;
            } else {
                e0Var2 = e0Var;
                if ((i5 & 1572864) == 0) {
                    if (mVarA.changed(e0Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
            }
            i18 = i7 & Gestures.TYPE_LONG_PRESS;
            if (i18 != 0) {
                i8 |= 12582912;
                mVar3 = mVar;
            } else {
                mVar3 = mVar;
                if ((i5 & 12582912) == 0) {
                    if (mVarA.changed(mVar3)) {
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
                    if (mVarA.x(j3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    if ((i5 & 805306368) == 0) {
                        if (mVarA.changed(kVar)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i8 |= i23;
                    }
                    if ((i6 & 6) == 0) {
                        i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                    } else {
                        i24 = i6;
                    }
                    i25 = i7 & 2048;
                    if (i25 != 0) {
                        i24 |= 48;
                    } else if ((i6 & 48) != 0) {
                        if (mVarA.x(j4)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i24 |= i26;
                    }
                    i27 = i24;
                    i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                    if (i28 != 0) {
                        i30 = i27 | 384;
                    } else {
                        i29 = i27;
                        if ((i6 & 384) != 0) {
                            if (mVarA.w(i2)) {
                                i31 = 256;
                            } else {
                                i31 = Gestures.TYPE_LONG_PRESS;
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
                            i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    i35 = i7 & 16384;
                    if (i35 != 0) {
                        i36 = i34;
                        if ((i6 & 24576) == 0) {
                            i36 |= mVarA.w(i3) ? 16384 : 8192;
                        }
                        i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                        if (i37 != 0) {
                            i36 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            i36 |= mVarA.w(i4) ? 131072 : 65536;
                        }
                        i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                        if (i38 != 0) {
                            i36 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function1)) {
                                i39 = 1048576;
                            } else {
                                i39 = 524288;
                            }
                            i36 |= i39;
                        }
                        if ((i8 & 306783379) != 306783378 && (i36 & 599187) == 599186 && mVarA.b()) {
                            mVarA.n();
                            mVar4 = mVar3;
                            j12 = j5;
                            i46 = i;
                            i49 = i2;
                            z4 = z;
                            i48 = i3;
                            i47 = i4;
                            function3 = function1;
                            mVar5 = mVarA;
                            j10 = jA;
                            e0Var3 = e0Var2;
                            eVar4 = eVar2;
                            j9 = j3;
                            kVar3 = kVar;
                            j11 = j4;
                        } else {
                            mVarA.Q();
                            if ((i5 & 1) != 0 || mVarA.p()) {
                                if (i10 != 0) {
                                    eVar2 = e.a;
                                }
                                if (i9 != 0) {
                                    j5 = i0.b.j();
                                }
                                if (i12 != 0) {
                                    jA = v.b.a();
                                }
                                if (i14 != 0) {
                                    zVar2 = null;
                                }
                                if (i16 != 0) {
                                    e0Var2 = null;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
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
                                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                    iA = u3.v.a.a();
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
                                j6 = j5;
                                i41 = iG;
                                eVar3 = eVar2;
                                i42 = iA;
                                z3 = z2;
                                i43 = i51;
                                i44 = i40;
                                j7 = jA3;
                            } else {
                                mVarA.n();
                                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                                    i36 &= -15;
                                }
                                jA2 = j3;
                                kVar2 = kVar;
                                i41 = i;
                                j7 = j4;
                                i42 = i2;
                                z3 = z;
                                i44 = i3;
                                i43 = i4;
                                function2 = function1;
                                j6 = j5;
                                eVar3 = eVar2;
                            }
                            mVar4 = mVar3;
                            i45 = i36;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                            }
                            mVarA.s(-490513024);
                            if (j6 != 16) {
                                jH = j6;
                            } else if (g3Var.h() != 16) {
                                jH = g3Var.h();
                            } else {
                                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                            }
                            mVarA.q();
                            long j13 = jA;
                            j8 = jH;
                            int i52 = i8;
                            e0 e0Var4 = e0Var2;
                            long j14 = jA2;
                            k kVar4 = kVar2;
                            mVar5 = mVarA;
                            g3 g3VarM = g3.M(g3Var, 0L, j13, e0Var4, zVar2, (a0) null, mVar4, (String) null, j14, (u3.a) null, (q) null, (q3.e) null, 0L, kVar4, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                            mVar5.s(5004770);
                            zX = mVar5.x(j8);
                            objN = mVar5.N();
                            if (zX || objN == n1.m.a.a()) {
                                objN = new a(j8);
                                mVar5.G(objN);
                            }
                            mVar5.q();
                            int i53 = i45 << 6;
                            e eVar5 = eVar3;
                            int i54 = i42;
                            boolean z5 = z3;
                            int i55 = i44;
                            int i56 = i43;
                            Function1<? super b3, Unit> function4 = function2;
                            p0.i0.q(str, eVar5, g3VarM, function4, i54, z5, i55, i56, (l0) objN, (i3) null, mVar5, (i52 & 14) | ((i52 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i53) | (458752 & i53) | (3670016 & i53) | (i53 & 29360128), 512);
                            if (w.P()) {
                                w.X();
                            }
                            function3 = function4;
                            e0Var3 = e0Var4;
                            j9 = j14;
                            eVar4 = eVar5;
                            z4 = z5;
                            kVar3 = kVar4;
                            i46 = i41;
                            i47 = i56;
                            i48 = i55;
                            j10 = j13;
                            i49 = i54;
                            j11 = j7;
                            j12 = j6;
                        }
                        w3VarC = mVar5.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: ng0.a
                                public final Object invoke(Object obj, Object obj2) {
                                    return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i36 = i34 | 24576;
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= mVarA.w(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j15 = jA;
                        j8 = jH;
                        int i57 = i8;
                        e0 e0Var5 = e0Var2;
                        long j16 = jA2;
                        k kVar5 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM2 = g3.M(g3Var, 0L, j15, e0Var5, zVar2, (a0) null, mVar4, (String) null, j16, (u3.a) null, (q) null, (q3.e) null, 0L, kVar5, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i58 = i45 << 6;
                        e eVar6 = eVar3;
                        int i59 = i42;
                        boolean z6 = z3;
                        int i510 = i44;
                        int i511 = i43;
                        Function1<? super b3, Unit> function5 = function2;
                        p0.i0.q(str, eVar6, g3VarM2, function5, i59, z6, i510, i511, (l0) objN, (i3) null, mVar5, (i57 & 14) | ((i57 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i58) | (458752 & i58) | (3670016 & i58) | (i58 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function5;
                        e0Var3 = e0Var5;
                        j9 = j16;
                        eVar4 = eVar6;
                        z4 = z6;
                        kVar3 = kVar5;
                        i46 = i41;
                        i47 = i511;
                        i48 = i510;
                        j10 = j15;
                        i49 = i59;
                        j11 = j7;
                        j12 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j17 = jA;
                        j8 = jH;
                        int i512 = i8;
                        e0 e0Var6 = e0Var2;
                        long j18 = jA2;
                        k kVar6 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM3 = g3.M(g3Var, 0L, j17, e0Var6, zVar2, (a0) null, mVar4, (String) null, j18, (u3.a) null, (q) null, (q3.e) null, 0L, kVar6, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i513 = i45 << 6;
                        e eVar7 = eVar3;
                        int i514 = i42;
                        boolean z7 = z3;
                        int i515 = i44;
                        int i516 = i43;
                        Function1<? super b3, Unit> function6 = function2;
                        p0.i0.q(str, eVar7, g3VarM3, function6, i514, z7, i515, i516, (l0) objN, (i3) null, mVar5, (i512 & 14) | ((i512 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i513) | (458752 & i513) | (3670016 & i513) | (i513 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function6;
                        e0Var3 = e0Var6;
                        j9 = j18;
                        eVar4 = eVar7;
                        z4 = z7;
                        kVar3 = kVar6;
                        i46 = i41;
                        i47 = i516;
                        i48 = i515;
                        j10 = j17;
                        i49 = i514;
                        j11 = j7;
                        j12 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= mVarA.w(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j19 = jA;
                        j8 = jH;
                        int i517 = i8;
                        e0 e0Var7 = e0Var2;
                        long j110 = jA2;
                        k kVar7 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM4 = g3.M(g3Var, 0L, j19, e0Var7, zVar2, (a0) null, mVar4, (String) null, j110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar7, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i518 = i45 << 6;
                        e eVar8 = eVar3;
                        int i519 = i42;
                        boolean z8 = z3;
                        int i5110 = i44;
                        int i5111 = i43;
                        Function1<? super b3, Unit> function7 = function2;
                        p0.i0.q(str, eVar8, g3VarM4, function7, i519, z8, i5110, i5111, (l0) objN, (i3) null, mVar5, (i517 & 14) | ((i517 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i518) | (458752 & i518) | (3670016 & i518) | (i518 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function7;
                        e0Var3 = e0Var7;
                        j9 = j110;
                        eVar4 = eVar8;
                        z4 = z8;
                        kVar3 = kVar7;
                        i46 = i41;
                        i47 = i5111;
                        i48 = i5110;
                        j10 = j19;
                        i49 = i519;
                        j11 = j7;
                        j12 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j111 = jA;
                        j8 = jH;
                        int i5112 = i8;
                        e0 e0Var8 = e0Var2;
                        long j112 = jA2;
                        k kVar8 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM5 = g3.M(g3Var, 0L, j111, e0Var8, zVar2, (a0) null, mVar4, (String) null, j112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar8, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i5113 = i45 << 6;
                        e eVar9 = eVar3;
                        int i5114 = i42;
                        boolean z9 = z3;
                        int i5115 = i44;
                        int i5116 = i43;
                        Function1<? super b3, Unit> function8 = function2;
                        p0.i0.q(str, eVar9, g3VarM5, function8, i5114, z9, i5115, i5116, (l0) objN, (i3) null, mVar5, (i5112 & 14) | ((i5112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5113) | (458752 & i5113) | (3670016 & i5113) | (i5113 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function8;
                        e0Var3 = e0Var8;
                        j9 = j112;
                        eVar4 = eVar9;
                        z4 = z9;
                        kVar3 = kVar8;
                        i46 = i41;
                        i47 = i5116;
                        i48 = i5115;
                        j10 = j111;
                        i49 = i5114;
                        j11 = j7;
                        j12 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j113 = jA;
                    j8 = jH;
                    int i5117 = i8;
                    e0 e0Var9 = e0Var2;
                    long j114 = jA2;
                    k kVar9 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM6 = g3.M(g3Var, 0L, j113, e0Var9, zVar2, (a0) null, mVar4, (String) null, j114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar9, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i5118 = i45 << 6;
                    e eVar10 = eVar3;
                    int i5119 = i42;
                    boolean z10 = z3;
                    int i51110 = i44;
                    int i51111 = i43;
                    Function1<? super b3, Unit> function9 = function2;
                    p0.i0.q(str, eVar10, g3VarM6, function9, i5119, z10, i51110, i51111, (l0) objN, (i3) null, mVar5, (i5117 & 14) | ((i5117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5118) | (458752 & i5118) | (3670016 & i5118) | (i5118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function9;
                    e0Var3 = e0Var9;
                    j9 = j114;
                    eVar4 = eVar10;
                    z4 = z10;
                    kVar3 = kVar9;
                    i46 = i41;
                    i47 = i51111;
                    i48 = i51110;
                    j10 = j113;
                    i49 = i5119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j115 = jA;
                    j8 = jH;
                    int i51112 = i8;
                    e0 e0Var10 = e0Var2;
                    long j116 = jA2;
                    k kVar10 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM7 = g3.M(g3Var, 0L, j115, e0Var10, zVar2, (a0) null, mVar4, (String) null, j116, (u3.a) null, (q) null, (q3.e) null, 0L, kVar10, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i51113 = i45 << 6;
                    e eVar11 = eVar3;
                    int i51114 = i42;
                    boolean z11 = z3;
                    int i51115 = i44;
                    int i51116 = i43;
                    Function1<? super b3, Unit> function10 = function2;
                    p0.i0.q(str, eVar11, g3VarM7, function10, i51114, z11, i51115, i51116, (l0) objN, (i3) null, mVar5, (i51112 & 14) | ((i51112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51113) | (458752 & i51113) | (3670016 & i51113) | (i51113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function10;
                    e0Var3 = e0Var10;
                    j9 = j116;
                    eVar4 = eVar11;
                    z4 = z11;
                    kVar3 = kVar10;
                    i46 = i41;
                    i47 = i51116;
                    i48 = i51115;
                    j10 = j115;
                    i49 = i51114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (mVarA.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= mVarA.w(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j117 = jA;
                        j8 = jH;
                        int i51117 = i8;
                        e0 e0Var11 = e0Var2;
                        long j118 = jA2;
                        k kVar11 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM8 = g3.M(g3Var, 0L, j117, e0Var11, zVar2, (a0) null, mVar4, (String) null, j118, (u3.a) null, (q) null, (q3.e) null, 0L, kVar11, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i51118 = i45 << 6;
                        e eVar12 = eVar3;
                        int i51119 = i42;
                        boolean z12 = z3;
                        int i511110 = i44;
                        int i511111 = i43;
                        Function1<? super b3, Unit> function11 = function2;
                        p0.i0.q(str, eVar12, g3VarM8, function11, i51119, z12, i511110, i511111, (l0) objN, (i3) null, mVar5, (i51117 & 14) | ((i51117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51118) | (458752 & i51118) | (3670016 & i51118) | (i51118 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function11;
                        e0Var3 = e0Var11;
                        j9 = j118;
                        eVar4 = eVar12;
                        z4 = z12;
                        kVar3 = kVar11;
                        i46 = i41;
                        i47 = i511111;
                        i48 = i511110;
                        j10 = j117;
                        i49 = i51119;
                        j11 = j7;
                        j12 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j119 = jA;
                        j8 = jH;
                        int i511112 = i8;
                        e0 e0Var12 = e0Var2;
                        long j1110 = jA2;
                        k kVar12 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM9 = g3.M(g3Var, 0L, j119, e0Var12, zVar2, (a0) null, mVar4, (String) null, j1110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar12, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i511113 = i45 << 6;
                        e eVar13 = eVar3;
                        int i511114 = i42;
                        boolean z13 = z3;
                        int i511115 = i44;
                        int i511116 = i43;
                        Function1<? super b3, Unit> function12 = function2;
                        p0.i0.q(str, eVar13, g3VarM9, function12, i511114, z13, i511115, i511116, (l0) objN, (i3) null, mVar5, (i511112 & 14) | ((i511112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511113) | (458752 & i511113) | (3670016 & i511113) | (i511113 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function12;
                        e0Var3 = e0Var12;
                        j9 = j1110;
                        eVar4 = eVar13;
                        z4 = z13;
                        kVar3 = kVar12;
                        i46 = i41;
                        i47 = i511116;
                        i48 = i511115;
                        j10 = j119;
                        i49 = i511114;
                        j11 = j7;
                        j12 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j1111 = jA;
                    j8 = jH;
                    int i511117 = i8;
                    e0 e0Var13 = e0Var2;
                    long j1112 = jA2;
                    k kVar13 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM10 = g3.M(g3Var, 0L, j1111, e0Var13, zVar2, (a0) null, mVar4, (String) null, j1112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar13, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i511118 = i45 << 6;
                    e eVar14 = eVar3;
                    int i511119 = i42;
                    boolean z14 = z3;
                    int i5111110 = i44;
                    int i5111111 = i43;
                    Function1<? super b3, Unit> function13 = function2;
                    p0.i0.q(str, eVar14, g3VarM10, function13, i511119, z14, i5111110, i5111111, (l0) objN, (i3) null, mVar5, (i511117 & 14) | ((i511117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511118) | (458752 & i511118) | (3670016 & i511118) | (i511118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function13;
                    e0Var3 = e0Var13;
                    j9 = j1112;
                    eVar4 = eVar14;
                    z4 = z14;
                    kVar3 = kVar13;
                    i46 = i41;
                    i47 = i5111111;
                    i48 = i5111110;
                    j10 = j1111;
                    i49 = i511119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j1113 = jA;
                    j8 = jH;
                    int i5111112 = i8;
                    e0 e0Var14 = e0Var2;
                    long j1114 = jA2;
                    k kVar14 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM11 = g3.M(g3Var, 0L, j1113, e0Var14, zVar2, (a0) null, mVar4, (String) null, j1114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar14, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i5111113 = i45 << 6;
                    e eVar15 = eVar3;
                    int i5111114 = i42;
                    boolean z15 = z3;
                    int i5111115 = i44;
                    int i5111116 = i43;
                    Function1<? super b3, Unit> function14 = function2;
                    p0.i0.q(str, eVar15, g3VarM11, function14, i5111114, z15, i5111115, i5111116, (l0) objN, (i3) null, mVar5, (i5111112 & 14) | ((i5111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111113) | (458752 & i5111113) | (3670016 & i5111113) | (i5111113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function14;
                    e0Var3 = e0Var14;
                    j9 = j1114;
                    eVar4 = eVar15;
                    z4 = z15;
                    kVar3 = kVar14;
                    i46 = i41;
                    i47 = i5111116;
                    i48 = i5111115;
                    j10 = j1113;
                    i49 = i5111114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j1115 = jA;
                    j8 = jH;
                    int i5111117 = i8;
                    e0 e0Var15 = e0Var2;
                    long j1116 = jA2;
                    k kVar15 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM12 = g3.M(g3Var, 0L, j1115, e0Var15, zVar2, (a0) null, mVar4, (String) null, j1116, (u3.a) null, (q) null, (q3.e) null, 0L, kVar15, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i5111118 = i45 << 6;
                    e eVar16 = eVar3;
                    int i5111119 = i42;
                    boolean z16 = z3;
                    int i51111110 = i44;
                    int i51111111 = i43;
                    Function1<? super b3, Unit> function15 = function2;
                    p0.i0.q(str, eVar16, g3VarM12, function15, i5111119, z16, i51111110, i51111111, (l0) objN, (i3) null, mVar5, (i5111117 & 14) | ((i5111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111118) | (458752 & i5111118) | (3670016 & i5111118) | (i5111118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function15;
                    e0Var3 = e0Var15;
                    j9 = j1116;
                    eVar4 = eVar16;
                    z4 = z16;
                    kVar3 = kVar15;
                    i46 = i41;
                    i47 = i51111111;
                    i48 = i51111110;
                    j10 = j1115;
                    i49 = i5111119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j1117 = jA;
                    j8 = jH;
                    int i51111112 = i8;
                    e0 e0Var16 = e0Var2;
                    long j1118 = jA2;
                    k kVar16 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM13 = g3.M(g3Var, 0L, j1117, e0Var16, zVar2, (a0) null, mVar4, (String) null, j1118, (u3.a) null, (q) null, (q3.e) null, 0L, kVar16, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i51111113 = i45 << 6;
                    e eVar17 = eVar3;
                    int i51111114 = i42;
                    boolean z17 = z3;
                    int i51111115 = i44;
                    int i51111116 = i43;
                    Function1<? super b3, Unit> function16 = function2;
                    p0.i0.q(str, eVar17, g3VarM13, function16, i51111114, z17, i51111115, i51111116, (l0) objN, (i3) null, mVar5, (i51111112 & 14) | ((i51111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111113) | (458752 & i51111113) | (3670016 & i51111113) | (i51111113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function16;
                    e0Var3 = e0Var16;
                    j9 = j1118;
                    eVar4 = eVar17;
                    z4 = z17;
                    kVar3 = kVar16;
                    i46 = i41;
                    i47 = i51111116;
                    i48 = i51111115;
                    j10 = j1117;
                    i49 = i51111114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= mVarA.w(i4) ? 131072 : 65536;
            }
            i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j1119 = jA;
                j8 = jH;
                int i51111117 = i8;
                e0 e0Var17 = e0Var2;
                long j11110 = jA2;
                k kVar17 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM14 = g3.M(g3Var, 0L, j1119, e0Var17, zVar2, (a0) null, mVar4, (String) null, j11110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar17, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i51111118 = i45 << 6;
                e eVar18 = eVar3;
                int i51111119 = i42;
                boolean z18 = z3;
                int i511111110 = i44;
                int i511111111 = i43;
                Function1<? super b3, Unit> function17 = function2;
                p0.i0.q(str, eVar18, g3VarM14, function17, i51111119, z18, i511111110, i511111111, (l0) objN, (i3) null, mVar5, (i51111117 & 14) | ((i51111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111118) | (458752 & i51111118) | (3670016 & i51111118) | (i51111118 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function17;
                e0Var3 = e0Var17;
                j9 = j11110;
                eVar4 = eVar18;
                z4 = z18;
                kVar3 = kVar17;
                i46 = i41;
                i47 = i511111111;
                i48 = i511111110;
                j10 = j1119;
                i49 = i51111119;
                j11 = j7;
                j12 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j11111 = jA;
                j8 = jH;
                int i511111112 = i8;
                e0 e0Var18 = e0Var2;
                long j11112 = jA2;
                k kVar18 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM15 = g3.M(g3Var, 0L, j11111, e0Var18, zVar2, (a0) null, mVar4, (String) null, j11112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar18, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i511111113 = i45 << 6;
                e eVar19 = eVar3;
                int i511111114 = i42;
                boolean z19 = z3;
                int i511111115 = i44;
                int i511111116 = i43;
                Function1<? super b3, Unit> function18 = function2;
                p0.i0.q(str, eVar19, g3VarM15, function18, i511111114, z19, i511111115, i511111116, (l0) objN, (i3) null, mVar5, (i511111112 & 14) | ((i511111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111113) | (458752 & i511111113) | (3670016 & i511111113) | (i511111113 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function18;
                e0Var3 = e0Var18;
                j9 = j11112;
                eVar4 = eVar19;
                z4 = z19;
                kVar3 = kVar18;
                i46 = i41;
                i47 = i511111116;
                i48 = i511111115;
                j10 = j11111;
                i49 = i511111114;
                j11 = j7;
                j12 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            i8 |= 3072;
            i10 = i50;
            j5 = j;
        } else {
            i10 = i50;
            j5 = j;
            if ((i5 & 3072) == 0) {
                if (mVarA.x(j5)) {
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
                if (mVarA.x(jA)) {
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
            zVar2 = zVar;
        } else {
            zVar2 = zVar;
            if ((i5 & 196608) == 0) {
                if (mVarA.changed(zVar2)) {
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
            e0Var2 = e0Var;
        } else {
            e0Var2 = e0Var;
            if ((i5 & 1572864) == 0) {
                if (mVarA.changed(e0Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
        }
        i18 = i7 & Gestures.TYPE_LONG_PRESS;
        if (i18 != 0) {
            i8 |= 12582912;
            mVar3 = mVar;
        } else {
            mVar3 = mVar;
            if ((i5 & 12582912) == 0) {
                if (mVarA.changed(mVar3)) {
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
                if (mVarA.x(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (mVarA.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i36 |= mVarA.w(i4) ? 131072 : 65536;
                    }
                    i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i38 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i39 = 1048576;
                        } else {
                            i39 = 524288;
                        }
                        i36 |= i39;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j11113 = jA;
                        j8 = jH;
                        int i511111117 = i8;
                        e0 e0Var19 = e0Var2;
                        long j11114 = jA2;
                        k kVar19 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM16 = g3.M(g3Var, 0L, j11113, e0Var19, zVar2, (a0) null, mVar4, (String) null, j11114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar19, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i511111118 = i45 << 6;
                        e eVar110 = eVar3;
                        int i511111119 = i42;
                        boolean z110 = z3;
                        int i5111111110 = i44;
                        int i5111111111 = i43;
                        Function1<? super b3, Unit> function19 = function2;
                        p0.i0.q(str, eVar110, g3VarM16, function19, i511111119, z110, i5111111110, i5111111111, (l0) objN, (i3) null, mVar5, (i511111117 & 14) | ((i511111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111118) | (458752 & i511111118) | (3670016 & i511111118) | (i511111118 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function19;
                        e0Var3 = e0Var19;
                        j9 = j11114;
                        eVar4 = eVar110;
                        z4 = z110;
                        kVar3 = kVar19;
                        i46 = i41;
                        i47 = i5111111111;
                        i48 = i5111111110;
                        j10 = j11113;
                        i49 = i511111119;
                        j11 = j7;
                        j12 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        } else {
                            if (i10 != 0) {
                                eVar2 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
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
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                            j6 = j5;
                            i41 = iG;
                            eVar3 = eVar2;
                            i42 = iA;
                            z3 = z2;
                            i43 = i51;
                            i44 = i40;
                            j7 = jA3;
                        }
                        mVar4 = mVar3;
                        i45 = i36;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                        }
                        mVarA.s(-490513024);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        long j11115 = jA;
                        j8 = jH;
                        int i5111111112 = i8;
                        e0 e0Var110 = e0Var2;
                        long j11116 = jA2;
                        k kVar110 = kVar2;
                        mVar5 = mVarA;
                        g3 g3VarM17 = g3.M(g3Var, 0L, j11115, e0Var110, zVar2, (a0) null, mVar4, (String) null, j11116, (u3.a) null, (q) null, (q3.e) null, 0L, kVar110, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j8);
                        objN = mVar5.N();
                        if (zX) {
                            objN = new a(j8);
                            mVar5.G(objN);
                        } else {
                            objN = new a(j8);
                            mVar5.G(objN);
                        }
                        mVar5.q();
                        int i5111111113 = i45 << 6;
                        e eVar111 = eVar3;
                        int i5111111114 = i42;
                        boolean z111 = z3;
                        int i5111111115 = i44;
                        int i5111111116 = i43;
                        Function1<? super b3, Unit> function110 = function2;
                        p0.i0.q(str, eVar111, g3VarM17, function110, i5111111114, z111, i5111111115, i5111111116, (l0) objN, (i3) null, mVar5, (i5111111112 & 14) | ((i5111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111113) | (458752 & i5111111113) | (3670016 & i5111111113) | (i5111111113 & 29360128), 512);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function110;
                        e0Var3 = e0Var110;
                        j9 = j11116;
                        eVar4 = eVar111;
                        z4 = z111;
                        kVar3 = kVar110;
                        i46 = i41;
                        i47 = i5111111116;
                        i48 = i5111111115;
                        j10 = j11115;
                        i49 = i5111111114;
                        j11 = j7;
                        j12 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.a
                            public final Object invoke(Object obj, Object obj2) {
                                return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j11117 = jA;
                    j8 = jH;
                    int i5111111117 = i8;
                    e0 e0Var111 = e0Var2;
                    long j11118 = jA2;
                    k kVar111 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM18 = g3.M(g3Var, 0L, j11117, e0Var111, zVar2, (a0) null, mVar4, (String) null, j11118, (u3.a) null, (q) null, (q3.e) null, 0L, kVar111, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i5111111118 = i45 << 6;
                    e eVar112 = eVar3;
                    int i5111111119 = i42;
                    boolean z112 = z3;
                    int i51111111110 = i44;
                    int i51111111111 = i43;
                    Function1<? super b3, Unit> function111 = function2;
                    p0.i0.q(str, eVar112, g3VarM18, function111, i5111111119, z112, i51111111110, i51111111111, (l0) objN, (i3) null, mVar5, (i5111111117 & 14) | ((i5111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111118) | (458752 & i5111111118) | (3670016 & i5111111118) | (i5111111118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function111;
                    e0Var3 = e0Var111;
                    j9 = j11118;
                    eVar4 = eVar112;
                    z4 = z112;
                    kVar3 = kVar111;
                    i46 = i41;
                    i47 = i51111111111;
                    i48 = i51111111110;
                    j10 = j11117;
                    i49 = i5111111119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j11119 = jA;
                    j8 = jH;
                    int i51111111112 = i8;
                    e0 e0Var112 = e0Var2;
                    long j111110 = jA2;
                    k kVar112 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM19 = g3.M(g3Var, 0L, j11119, e0Var112, zVar2, (a0) null, mVar4, (String) null, j111110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar112, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i51111111113 = i45 << 6;
                    e eVar113 = eVar3;
                    int i51111111114 = i42;
                    boolean z113 = z3;
                    int i51111111115 = i44;
                    int i51111111116 = i43;
                    Function1<? super b3, Unit> function112 = function2;
                    p0.i0.q(str, eVar113, g3VarM19, function112, i51111111114, z113, i51111111115, i51111111116, (l0) objN, (i3) null, mVar5, (i51111111112 & 14) | ((i51111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111113) | (458752 & i51111111113) | (3670016 & i51111111113) | (i51111111113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function112;
                    e0Var3 = e0Var112;
                    j9 = j111110;
                    eVar4 = eVar113;
                    z4 = z113;
                    kVar3 = kVar112;
                    i46 = i41;
                    i47 = i51111111116;
                    i48 = i51111111115;
                    j10 = j11119;
                    i49 = i51111111114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j111111 = jA;
                    j8 = jH;
                    int i51111111117 = i8;
                    e0 e0Var113 = e0Var2;
                    long j111112 = jA2;
                    k kVar113 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM110 = g3.M(g3Var, 0L, j111111, e0Var113, zVar2, (a0) null, mVar4, (String) null, j111112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar113, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i51111111118 = i45 << 6;
                    e eVar114 = eVar3;
                    int i51111111119 = i42;
                    boolean z114 = z3;
                    int i511111111110 = i44;
                    int i511111111111 = i43;
                    Function1<? super b3, Unit> function113 = function2;
                    p0.i0.q(str, eVar114, g3VarM110, function113, i51111111119, z114, i511111111110, i511111111111, (l0) objN, (i3) null, mVar5, (i51111111117 & 14) | ((i51111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111118) | (458752 & i51111111118) | (3670016 & i51111111118) | (i51111111118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function113;
                    e0Var3 = e0Var113;
                    j9 = j111112;
                    eVar4 = eVar114;
                    z4 = z114;
                    kVar3 = kVar113;
                    i46 = i41;
                    i47 = i511111111111;
                    i48 = i511111111110;
                    j10 = j111111;
                    i49 = i51111111119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j111113 = jA;
                    j8 = jH;
                    int i511111111112 = i8;
                    e0 e0Var114 = e0Var2;
                    long j111114 = jA2;
                    k kVar114 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM111 = g3.M(g3Var, 0L, j111113, e0Var114, zVar2, (a0) null, mVar4, (String) null, j111114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar114, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i511111111113 = i45 << 6;
                    e eVar115 = eVar3;
                    int i511111111114 = i42;
                    boolean z115 = z3;
                    int i511111111115 = i44;
                    int i511111111116 = i43;
                    Function1<? super b3, Unit> function114 = function2;
                    p0.i0.q(str, eVar115, g3VarM111, function114, i511111111114, z115, i511111111115, i511111111116, (l0) objN, (i3) null, mVar5, (i511111111112 & 14) | ((i511111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111113) | (458752 & i511111111113) | (3670016 & i511111111113) | (i511111111113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function114;
                    e0Var3 = e0Var114;
                    j9 = j111114;
                    eVar4 = eVar115;
                    z4 = z115;
                    kVar3 = kVar114;
                    i46 = i41;
                    i47 = i511111111116;
                    i48 = i511111111115;
                    j10 = j111113;
                    i49 = i511111111114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= mVarA.w(i4) ? 131072 : 65536;
            }
            i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j111115 = jA;
                j8 = jH;
                int i511111111117 = i8;
                e0 e0Var115 = e0Var2;
                long j111116 = jA2;
                k kVar115 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM112 = g3.M(g3Var, 0L, j111115, e0Var115, zVar2, (a0) null, mVar4, (String) null, j111116, (u3.a) null, (q) null, (q3.e) null, 0L, kVar115, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i511111111118 = i45 << 6;
                e eVar116 = eVar3;
                int i511111111119 = i42;
                boolean z116 = z3;
                int i5111111111110 = i44;
                int i5111111111111 = i43;
                Function1<? super b3, Unit> function115 = function2;
                p0.i0.q(str, eVar116, g3VarM112, function115, i511111111119, z116, i5111111111110, i5111111111111, (l0) objN, (i3) null, mVar5, (i511111111117 & 14) | ((i511111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111118) | (458752 & i511111111118) | (3670016 & i511111111118) | (i511111111118 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function115;
                e0Var3 = e0Var115;
                j9 = j111116;
                eVar4 = eVar116;
                z4 = z116;
                kVar3 = kVar115;
                i46 = i41;
                i47 = i5111111111111;
                i48 = i5111111111110;
                j10 = j111115;
                i49 = i511111111119;
                j11 = j7;
                j12 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j111117 = jA;
                j8 = jH;
                int i5111111111112 = i8;
                e0 e0Var116 = e0Var2;
                long j111118 = jA2;
                k kVar116 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM113 = g3.M(g3Var, 0L, j111117, e0Var116, zVar2, (a0) null, mVar4, (String) null, j111118, (u3.a) null, (q) null, (q3.e) null, 0L, kVar116, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i5111111111113 = i45 << 6;
                e eVar117 = eVar3;
                int i5111111111114 = i42;
                boolean z117 = z3;
                int i5111111111115 = i44;
                int i5111111111116 = i43;
                Function1<? super b3, Unit> function116 = function2;
                p0.i0.q(str, eVar117, g3VarM113, function116, i5111111111114, z117, i5111111111115, i5111111111116, (l0) objN, (i3) null, mVar5, (i5111111111112 & 14) | ((i5111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111113) | (458752 & i5111111111113) | (3670016 & i5111111111113) | (i5111111111113 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function116;
                e0Var3 = e0Var116;
                j9 = j111118;
                eVar4 = eVar117;
                z4 = z117;
                kVar3 = kVar116;
                i46 = i41;
                i47 = i5111111111116;
                i48 = i5111111111115;
                j10 = j111117;
                i49 = i5111111111114;
                j11 = j7;
                j12 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i22 = i7 & 512;
        if (i22 != 0) {
            if ((i5 & 805306368) == 0) {
                if (mVarA.changed(kVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i8 |= i23;
            }
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i36 |= mVarA.w(i4) ? 131072 : 65536;
                }
                i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i38 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i39 = 1048576;
                    } else {
                        i39 = 524288;
                    }
                    i36 |= i39;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j111119 = jA;
                    j8 = jH;
                    int i5111111111117 = i8;
                    e0 e0Var117 = e0Var2;
                    long j1111110 = jA2;
                    k kVar117 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM114 = g3.M(g3Var, 0L, j111119, e0Var117, zVar2, (a0) null, mVar4, (String) null, j1111110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar117, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i5111111111118 = i45 << 6;
                    e eVar118 = eVar3;
                    int i5111111111119 = i42;
                    boolean z118 = z3;
                    int i51111111111110 = i44;
                    int i51111111111111 = i43;
                    Function1<? super b3, Unit> function117 = function2;
                    p0.i0.q(str, eVar118, g3VarM114, function117, i5111111111119, z118, i51111111111110, i51111111111111, (l0) objN, (i3) null, mVar5, (i5111111111117 & 14) | ((i5111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111118) | (458752 & i5111111111118) | (3670016 & i5111111111118) | (i5111111111118 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function117;
                    e0Var3 = e0Var117;
                    j9 = j1111110;
                    eVar4 = eVar118;
                    z4 = z118;
                    kVar3 = kVar117;
                    i46 = i41;
                    i47 = i51111111111111;
                    i48 = i51111111111110;
                    j10 = j111119;
                    i49 = i5111111111119;
                    j11 = j7;
                    j12 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    } else {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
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
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                        j6 = j5;
                        i41 = iG;
                        eVar3 = eVar2;
                        i42 = iA;
                        z3 = z2;
                        i43 = i51;
                        i44 = i40;
                        j7 = jA3;
                    }
                    mVar4 = mVar3;
                    i45 = i36;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                    }
                    mVarA.s(-490513024);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    long j1111111 = jA;
                    j8 = jH;
                    int i51111111111112 = i8;
                    e0 e0Var118 = e0Var2;
                    long j1111112 = jA2;
                    k kVar118 = kVar2;
                    mVar5 = mVarA;
                    g3 g3VarM115 = g3.M(g3Var, 0L, j1111111, e0Var118, zVar2, (a0) null, mVar4, (String) null, j1111112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar118, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j8);
                    objN = mVar5.N();
                    if (zX) {
                        objN = new a(j8);
                        mVar5.G(objN);
                    } else {
                        objN = new a(j8);
                        mVar5.G(objN);
                    }
                    mVar5.q();
                    int i51111111111113 = i45 << 6;
                    e eVar119 = eVar3;
                    int i51111111111114 = i42;
                    boolean z119 = z3;
                    int i51111111111115 = i44;
                    int i51111111111116 = i43;
                    Function1<? super b3, Unit> function118 = function2;
                    p0.i0.q(str, eVar119, g3VarM115, function118, i51111111111114, z119, i51111111111115, i51111111111116, (l0) objN, (i3) null, mVar5, (i51111111111112 & 14) | ((i51111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111113) | (458752 & i51111111111113) | (3670016 & i51111111111113) | (i51111111111113 & 29360128), 512);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function118;
                    e0Var3 = e0Var118;
                    j9 = j1111112;
                    eVar4 = eVar119;
                    z4 = z119;
                    kVar3 = kVar118;
                    i46 = i41;
                    i47 = i51111111111116;
                    i48 = i51111111111115;
                    j10 = j1111111;
                    i49 = i51111111111114;
                    j11 = j7;
                    j12 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= mVarA.w(i4) ? 131072 : 65536;
            }
            i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j1111113 = jA;
                j8 = jH;
                int i51111111111117 = i8;
                e0 e0Var119 = e0Var2;
                long j1111114 = jA2;
                k kVar119 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM116 = g3.M(g3Var, 0L, j1111113, e0Var119, zVar2, (a0) null, mVar4, (String) null, j1111114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar119, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i51111111111118 = i45 << 6;
                e eVar1110 = eVar3;
                int i51111111111119 = i42;
                boolean z1110 = z3;
                int i511111111111110 = i44;
                int i511111111111111 = i43;
                Function1<? super b3, Unit> function119 = function2;
                p0.i0.q(str, eVar1110, g3VarM116, function119, i51111111111119, z1110, i511111111111110, i511111111111111, (l0) objN, (i3) null, mVar5, (i51111111111117 & 14) | ((i51111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111118) | (458752 & i51111111111118) | (3670016 & i51111111111118) | (i51111111111118 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function119;
                e0Var3 = e0Var119;
                j9 = j1111114;
                eVar4 = eVar1110;
                z4 = z1110;
                kVar3 = kVar119;
                i46 = i41;
                i47 = i511111111111111;
                i48 = i511111111111110;
                j10 = j1111113;
                i49 = i51111111111119;
                j11 = j7;
                j12 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j1111115 = jA;
                j8 = jH;
                int i511111111111112 = i8;
                e0 e0Var1110 = e0Var2;
                long j1111116 = jA2;
                k kVar1110 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM117 = g3.M(g3Var, 0L, j1111115, e0Var1110, zVar2, (a0) null, mVar4, (String) null, j1111116, (u3.a) null, (q) null, (q3.e) null, 0L, kVar1110, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i511111111111113 = i45 << 6;
                e eVar1111 = eVar3;
                int i511111111111114 = i42;
                boolean z1111 = z3;
                int i511111111111115 = i44;
                int i511111111111116 = i43;
                Function1<? super b3, Unit> function1110 = function2;
                p0.i0.q(str, eVar1111, g3VarM117, function1110, i511111111111114, z1111, i511111111111115, i511111111111116, (l0) objN, (i3) null, mVar5, (i511111111111112 & 14) | ((i511111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111111113) | (458752 & i511111111111113) | (3670016 & i511111111111113) | (i511111111111113 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function1110;
                e0Var3 = e0Var1110;
                j9 = j1111116;
                eVar4 = eVar1111;
                z4 = z1111;
                kVar3 = kVar1110;
                i46 = i41;
                i47 = i511111111111116;
                i48 = i511111111111115;
                j10 = j1111115;
                i49 = i511111111111114;
                j11 = j7;
                j12 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i6 & 6) == 0) {
            i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
        } else {
            i24 = i6;
        }
        i25 = i7 & 2048;
        if (i25 != 0) {
            i24 |= 48;
        } else if ((i6 & 48) != 0) {
            if (mVarA.x(j4)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i24 |= i26;
        }
        i27 = i24;
        i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
        if (i28 != 0) {
            i30 = i27 | 384;
        } else {
            i29 = i27;
            if ((i6 & 384) != 0) {
                if (mVarA.w(i2)) {
                    i31 = 256;
                } else {
                    i31 = Gestures.TYPE_LONG_PRESS;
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
                i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        i35 = i7 & 16384;
        if (i35 != 0) {
            i36 = i34;
            if ((i6 & 24576) == 0) {
                i36 |= mVarA.w(i3) ? 16384 : 8192;
            }
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i36 |= mVarA.w(i4) ? 131072 : 65536;
            }
            i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i38 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i36 |= i39;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j1111117 = jA;
                j8 = jH;
                int i511111111111117 = i8;
                e0 e0Var1111 = e0Var2;
                long j1111118 = jA2;
                k kVar1111 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM118 = g3.M(g3Var, 0L, j1111117, e0Var1111, zVar2, (a0) null, mVar4, (String) null, j1111118, (u3.a) null, (q) null, (q3.e) null, 0L, kVar1111, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i511111111111118 = i45 << 6;
                e eVar1112 = eVar3;
                int i511111111111119 = i42;
                boolean z1112 = z3;
                int i5111111111111110 = i44;
                int i5111111111111111 = i43;
                Function1<? super b3, Unit> function1111 = function2;
                p0.i0.q(str, eVar1112, g3VarM118, function1111, i511111111111119, z1112, i5111111111111110, i5111111111111111, (l0) objN, (i3) null, mVar5, (i511111111111117 & 14) | ((i511111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i511111111111118) | (458752 & i511111111111118) | (3670016 & i511111111111118) | (i511111111111118 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function1111;
                e0Var3 = e0Var1111;
                j9 = j1111118;
                eVar4 = eVar1112;
                z4 = z1112;
                kVar3 = kVar1111;
                i46 = i41;
                i47 = i5111111111111111;
                i48 = i5111111111111110;
                j10 = j1111117;
                i49 = i511111111111119;
                j11 = j7;
                j12 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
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
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                    j6 = j5;
                    i41 = iG;
                    eVar3 = eVar2;
                    i42 = iA;
                    z3 = z2;
                    i43 = i51;
                    i44 = i40;
                    j7 = jA3;
                }
                mVar4 = mVar3;
                i45 = i36;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
                }
                mVarA.s(-490513024);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                long j1111119 = jA;
                j8 = jH;
                int i5111111111111112 = i8;
                e0 e0Var1112 = e0Var2;
                long j11111110 = jA2;
                k kVar1112 = kVar2;
                mVar5 = mVarA;
                g3 g3VarM119 = g3.M(g3Var, 0L, j1111119, e0Var1112, zVar2, (a0) null, mVar4, (String) null, j11111110, (u3.a) null, (q) null, (q3.e) null, 0L, kVar1112, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j8);
                objN = mVar5.N();
                if (zX) {
                    objN = new a(j8);
                    mVar5.G(objN);
                } else {
                    objN = new a(j8);
                    mVar5.G(objN);
                }
                mVar5.q();
                int i5111111111111113 = i45 << 6;
                e eVar1113 = eVar3;
                int i5111111111111114 = i42;
                boolean z1113 = z3;
                int i5111111111111115 = i44;
                int i5111111111111116 = i43;
                Function1<? super b3, Unit> function1112 = function2;
                p0.i0.q(str, eVar1113, g3VarM119, function1112, i5111111111111114, z1113, i5111111111111115, i5111111111111116, (l0) objN, (i3) null, mVar5, (i5111111111111112 & 14) | ((i5111111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111111113) | (458752 & i5111111111111113) | (3670016 & i5111111111111113) | (i5111111111111113 & 29360128), 512);
                if (w.P()) {
                    w.X();
                }
                function3 = function1112;
                e0Var3 = e0Var1112;
                j9 = j11111110;
                eVar4 = eVar1113;
                z4 = z1113;
                kVar3 = kVar1112;
                i46 = i41;
                i47 = i5111111111111116;
                i48 = i5111111111111115;
                j10 = j1111119;
                i49 = i5111111111111114;
                j11 = j7;
                j12 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.a
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 = i34 | 24576;
        i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i37 != 0) {
            i36 |= 196608;
        } else if ((i6 & 196608) == 0) {
            i36 |= mVarA.w(i4) ? 131072 : 65536;
        }
        i38 = i7 & Streams.DEFAULT_BUFFER_SIZE;
        if (i38 != 0) {
            i36 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.P(function1)) {
                i39 = 1048576;
            } else {
                i39 = 524288;
            }
            i36 |= i39;
        }
        if ((i8 & 306783379) != 306783378) {
            mVarA.Q();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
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
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                j6 = j5;
                i41 = iG;
                eVar3 = eVar2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j7 = jA3;
            } else {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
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
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                j6 = j5;
                i41 = iG;
                eVar3 = eVar2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j7 = jA3;
            }
            mVar4 = mVar3;
            i45 = i36;
            mVarA.H();
            if (w.P()) {
                w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
            }
            mVarA.s(-490513024);
            if (j6 != 16) {
                jH = j6;
            } else if (g3Var.h() != 16) {
                jH = g3Var.h();
            } else {
                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            }
            mVarA.q();
            long j11111111 = jA;
            j8 = jH;
            int i5111111111111117 = i8;
            e0 e0Var1113 = e0Var2;
            long j11111112 = jA2;
            k kVar1113 = kVar2;
            mVar5 = mVarA;
            g3 g3VarM1110 = g3.M(g3Var, 0L, j11111111, e0Var1113, zVar2, (a0) null, mVar4, (String) null, j11111112, (u3.a) null, (q) null, (q3.e) null, 0L, kVar1113, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
            mVar5.s(5004770);
            zX = mVar5.x(j8);
            objN = mVar5.N();
            if (zX) {
                objN = new a(j8);
                mVar5.G(objN);
            } else {
                objN = new a(j8);
                mVar5.G(objN);
            }
            mVar5.q();
            int i5111111111111118 = i45 << 6;
            e eVar1114 = eVar3;
            int i5111111111111119 = i42;
            boolean z1114 = z3;
            int i51111111111111110 = i44;
            int i51111111111111111 = i43;
            Function1<? super b3, Unit> function1113 = function2;
            p0.i0.q(str, eVar1114, g3VarM1110, function1113, i5111111111111119, z1114, i51111111111111110, i51111111111111111, (l0) objN, (i3) null, mVar5, (i5111111111111117 & 14) | ((i5111111111111117 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i5111111111111118) | (458752 & i5111111111111118) | (3670016 & i5111111111111118) | (i5111111111111118 & 29360128), 512);
            if (w.P()) {
                w.X();
            }
            function3 = function1113;
            e0Var3 = e0Var1113;
            j9 = j11111112;
            eVar4 = eVar1114;
            z4 = z1114;
            kVar3 = kVar1113;
            i46 = i41;
            i47 = i51111111111111111;
            i48 = i51111111111111110;
            j10 = j11111111;
            i49 = i5111111111111119;
            j11 = j7;
            j12 = j6;
        } else {
            mVarA.Q();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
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
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                j6 = j5;
                i41 = iG;
                eVar3 = eVar2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j7 = jA3;
            } else {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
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
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                j6 = j5;
                i41 = iG;
                eVar3 = eVar2;
                i42 = iA;
                z3 = z2;
                i43 = i51;
                i44 = i40;
                j7 = jA3;
            }
            mVar4 = mVar3;
            i45 = i36;
            mVarA.H();
            if (w.P()) {
                w.Y(-1931234560, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:39)");
            }
            mVarA.s(-490513024);
            if (j6 != 16) {
                jH = j6;
            } else if (g3Var.h() != 16) {
                jH = g3Var.h();
            } else {
                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            }
            mVarA.q();
            long j11111113 = jA;
            j8 = jH;
            int i51111111111111112 = i8;
            e0 e0Var1114 = e0Var2;
            long j11111114 = jA2;
            k kVar1114 = kVar2;
            mVar5 = mVarA;
            g3 g3VarM1111 = g3.M(g3Var, 0L, j11111113, e0Var1114, zVar2, (a0) null, mVar4, (String) null, j11111114, (u3.a) null, (q) null, (q3.e) null, 0L, kVar1114, (v1) null, (g) null, i41, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
            mVar5.s(5004770);
            zX = mVar5.x(j8);
            objN = mVar5.N();
            if (zX) {
                objN = new a(j8);
                mVar5.G(objN);
            } else {
                objN = new a(j8);
                mVar5.G(objN);
            }
            mVar5.q();
            int i51111111111111113 = i45 << 6;
            e eVar1115 = eVar3;
            int i51111111111111114 = i42;
            boolean z1115 = z3;
            int i51111111111111115 = i44;
            int i51111111111111116 = i43;
            Function1<? super b3, Unit> function1114 = function2;
            p0.i0.q(str, eVar1115, g3VarM1111, function1114, i51111111111111114, z1115, i51111111111111115, i51111111111111116, (l0) objN, (i3) null, mVar5, (i51111111111111112 & 14) | ((i51111111111111112 >> 3) & 112) | ((i45 >> 9) & 7168) | (57344 & i51111111111111113) | (458752 & i51111111111111113) | (3670016 & i51111111111111113) | (i51111111111111113 & 29360128), 512);
            if (w.P()) {
                w.X();
            }
            function3 = function1114;
            e0Var3 = e0Var1114;
            j9 = j11111114;
            eVar4 = eVar1115;
            z4 = z1115;
            kVar3 = kVar1114;
            i46 = i41;
            i47 = i51111111111111116;
            i48 = i51111111111111115;
            j10 = j11111113;
            i49 = i51111111111111114;
            j11 = j7;
            j12 = j6;
        }
        w3VarC = mVar5.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ng0.a
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(str, g3Var, eVar4, j12, j10, zVar2, e0Var3, mVar4, j9, kVar3, i46, j11, i49, z4, i48, i47, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final void e(@NotNull final j3.e eVar, @NotNull final g3 g3Var, @Nullable e eVar2, long j, long j2, @Nullable z zVar, @Nullable e0 e0Var, @Nullable m mVar, long j3, @Nullable k kVar, int i, long j4, int i2, boolean z, int i3, int i4, @Nullable Map<String, d2> map, @Nullable Function1<? super b3, Unit> function1, @Nullable n1.m mVar2, final int i5, final int i6, final int i7) {
        int i8;
        e eVar3;
        int i9;
        int i10;
        long j5;
        int i11;
        int i12;
        long jA;
        int i13;
        int i14;
        z zVar2;
        int i15;
        int i16;
        e0 e0Var2;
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
        m mVar3;
        long jA2;
        int iG;
        long jA3;
        int iA;
        boolean z2;
        int i43;
        Map<String, d2> mapEmptyMap;
        Function1<? super b3, Unit> function2;
        long j6;
        e eVar4;
        int i44;
        boolean z3;
        int i45;
        Map<String, d2> map2;
        int i46;
        int i47;
        long j7;
        final z zVar3;
        e0 e0Var3;
        int i48;
        long j8;
        k kVar2;
        Object objN;
        long jH;
        long j9;
        final m mVar4;
        n1.m mVar5;
        boolean zX;
        Object objN2;
        final Function1<? super b3, Unit> function3;
        final e eVar5;
        final int i49;
        final e0 e0Var4;
        final long j10;
        final int i50;
        final boolean z4;
        final k kVar3;
        final Map<String, d2> map3;
        final long j11;
        final int i51;
        final int i52;
        final long j12;
        final long j13;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(eVar, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar2.A(679120460);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i5 & 48) == 0) {
            i8 |= mVarA.changed(g3Var) ? 32 : 16;
        }
        int i53 = i7 & 4;
        if (i53 == 0) {
            if ((i5 & 384) == 0) {
                eVar3 = eVar2;
                i8 |= mVarA.changed(eVar3) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                i8 |= 3072;
                i10 = i53;
                j5 = j;
            } else {
                i10 = i53;
                j5 = j;
                if ((i5 & 3072) == 0) {
                    if (mVarA.x(j5)) {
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
                    if (mVarA.x(jA)) {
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
                zVar2 = zVar;
            } else {
                zVar2 = zVar;
                if ((i5 & 196608) == 0) {
                    if (mVarA.changed(zVar2)) {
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
                e0Var2 = e0Var;
            } else {
                e0Var2 = e0Var;
                if ((i5 & 1572864) == 0) {
                    if (mVarA.changed(e0Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
            }
            i18 = i7 & Gestures.TYPE_LONG_PRESS;
            if (i18 != 0) {
                i8 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (mVarA.changed(mVar)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i8 |= i19;
            }
            i20 = i7 & 256;
            if (i20 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (mVarA.x(j3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                i22 = i7 & 512;
                if (i22 != 0) {
                    if ((i5 & 805306368) == 0) {
                        if (mVarA.changed(kVar)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i8 |= i23;
                    }
                    if ((i6 & 6) == 0) {
                        i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                    } else {
                        i24 = i6;
                    }
                    i25 = i7 & 2048;
                    if (i25 != 0) {
                        i24 |= 48;
                    } else if ((i6 & 48) != 0) {
                        if (mVarA.x(j4)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i24 |= i26;
                    }
                    i27 = i24;
                    i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                    if (i28 != 0) {
                        i30 = i27 | 384;
                    } else {
                        i29 = i27;
                        if ((i6 & 384) != 0) {
                            if (mVarA.w(i2)) {
                                i31 = 256;
                            } else {
                                i31 = Gestures.TYPE_LONG_PRESS;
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
                            i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    i35 = i7 & 16384;
                    if (i35 != 0) {
                        i36 = i34;
                        if ((i6 & 24576) == 0) {
                            i36 |= mVarA.w(i3) ? 16384 : 8192;
                        }
                        i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                        if (i37 != 0) {
                            i36 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (mVarA.w(i4)) {
                                i38 = 131072;
                            } else {
                                i38 = 65536;
                            }
                            i36 |= i38;
                        }
                        i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                        if (i39 != 0) {
                            i36 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA.P(map)) {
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
                            if (mVarA.P(function1)) {
                                i42 = 8388608;
                            } else {
                                i42 = 4194304;
                            }
                            i36 |= i42;
                        }
                        if ((i8 & 306783379) != 306783378 && (i36 & 4793491) == 4793490 && mVarA.b()) {
                            mVarA.n();
                            kVar3 = kVar;
                            j11 = j4;
                            i50 = i2;
                            z4 = z;
                            i51 = i3;
                            i52 = i4;
                            map3 = map;
                            function3 = function1;
                            mVar5 = mVarA;
                            j13 = j5;
                            e0Var4 = e0Var2;
                            eVar5 = eVar3;
                            i49 = i;
                            zVar3 = zVar2;
                            j12 = jA;
                            mVar4 = mVar;
                            j10 = j3;
                        } else {
                            mVarA.Q();
                            if ((i5 & 1) != 0 || mVarA.p()) {
                                if (i10 != 0) {
                                    eVar3 = e.a;
                                }
                                if (i9 != 0) {
                                    j5 = i0.b.j();
                                }
                                if (i12 != 0) {
                                    jA = v.b.a();
                                }
                                if (i14 != 0) {
                                    zVar2 = null;
                                }
                                if (i16 != 0) {
                                    e0Var2 = null;
                                }
                                if (i18 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                if (i20 != 0) {
                                    jA2 = v.b.a();
                                } else {
                                    jA2 = j3;
                                }
                                k kVar4 = i22 == 0 ? kVar : null;
                                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                    iA = u3.v.a.a();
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
                                    mVarA.s(1849434622);
                                    objN = mVarA.N();
                                    m mVar6 = mVar3;
                                    if (objN == n1.m.a.a()) {
                                        objN = new Function1() { // from class: ng0.b
                                            public final Object invoke(Object obj) {
                                                return d.g((b3) obj);
                                            }
                                        };
                                        mVarA.G(objN);
                                    }
                                    mVarA.q();
                                    mVar3 = mVar6;
                                    function2 = (Function1) objN;
                                } else {
                                    function2 = function1;
                                }
                                j6 = j5;
                                eVar4 = eVar3;
                                i44 = iA;
                                z3 = z2;
                                i45 = i36;
                                map2 = mapEmptyMap;
                                i46 = i54;
                                i47 = i43;
                                j7 = jA3;
                                zVar3 = zVar2;
                                e0Var3 = e0Var2;
                                i48 = iG;
                                j8 = jA2;
                                kVar2 = kVar5;
                            } else {
                                mVarA.n();
                                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                                    i36 &= -15;
                                }
                                mVar3 = mVar;
                                kVar2 = kVar;
                                i48 = i;
                                j7 = j4;
                                i44 = i2;
                                z3 = z;
                                i47 = i3;
                                i46 = i4;
                                map2 = map;
                                function2 = function1;
                                j6 = j5;
                                eVar4 = eVar3;
                                i45 = i36;
                                zVar3 = zVar2;
                                e0Var3 = e0Var2;
                                j8 = j3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                            }
                            mVarA.s(-200238100);
                            if (j6 != 16) {
                                jH = j6;
                            } else if (g3Var.h() != 16) {
                                jH = g3Var.h();
                            } else {
                                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                            }
                            mVarA.q();
                            int i55 = i45;
                            int i56 = i8;
                            long j14 = jA;
                            j9 = jH;
                            mVar4 = mVar3;
                            mVar5 = mVarA;
                            g3 g3VarM = g3.M(g3Var, 0L, j14, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                            mVar5.s(5004770);
                            zX = mVar5.x(j9);
                            objN2 = mVar5.N();
                            if (zX || objN2 == n1.m.a.a()) {
                                objN2 = new b(j9);
                                mVar5.G(objN2);
                            }
                            mVar5.q();
                            int i57 = i55 << 6;
                            e eVar6 = eVar4;
                            int i58 = i44;
                            boolean z5 = z3;
                            int i59 = i47;
                            int i60 = i46;
                            Map<String, d2> map4 = map2;
                            Function1<? super b3, Unit> function4 = function2;
                            p0.i0.p(eVar, eVar6, g3VarM, function4, i58, z5, i59, i60, map4, (l0) objN2, (i3) null, mVar5, (i56 & 14) | ((i56 >> 3) & 112) | ((i55 >> 12) & 7168) | (57344 & i57) | (458752 & i57) | (3670016 & i57) | (29360128 & i57) | (i57 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                            if (w.P()) {
                                w.X();
                            }
                            int i61 = i48;
                            function3 = function4;
                            eVar5 = eVar6;
                            i49 = i61;
                            e0Var4 = e0Var3;
                            j10 = j8;
                            i50 = i58;
                            z4 = z5;
                            kVar3 = kVar2;
                            map3 = map4;
                            j11 = j7;
                            i51 = i59;
                            i52 = i60;
                            j12 = j14;
                            j13 = j6;
                        }
                        w3VarC = mVar5.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: ng0.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i36 = i34 | 24576;
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA.w(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(map)) {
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
                        if (mVarA.P(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar7 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar7;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar6;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar8 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar8;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar7;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i510 = i45;
                        int i511 = i8;
                        long j15 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM2 = g3.M(g3Var, 0L, j15, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i512 = i510 << 6;
                        e eVar7 = eVar4;
                        int i513 = i44;
                        boolean z6 = z3;
                        int i514 = i47;
                        int i62 = i46;
                        Map<String, d2> map5 = map2;
                        Function1<? super b3, Unit> function5 = function2;
                        p0.i0.p(eVar, eVar7, g3VarM2, function5, i513, z6, i514, i62, map5, (l0) objN2, (i3) null, mVar5, (i511 & 14) | ((i511 >> 3) & 112) | ((i510 >> 12) & 7168) | (57344 & i512) | (458752 & i512) | (3670016 & i512) | (29360128 & i512) | (i512 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i63 = i48;
                        function3 = function5;
                        eVar5 = eVar7;
                        i49 = i63;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i513;
                        z4 = z6;
                        kVar3 = kVar2;
                        map3 = map5;
                        j11 = j7;
                        i51 = i514;
                        i52 = i62;
                        j12 = j15;
                        j13 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar9 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar9;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar8;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar10 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar10;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar9;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i515 = i45;
                        int i516 = i8;
                        long j16 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM3 = g3.M(g3Var, 0L, j16, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i517 = i515 << 6;
                        e eVar8 = eVar4;
                        int i518 = i44;
                        boolean z7 = z3;
                        int i519 = i47;
                        int i64 = i46;
                        Map<String, d2> map6 = map2;
                        Function1<? super b3, Unit> function6 = function2;
                        p0.i0.p(eVar, eVar8, g3VarM3, function6, i518, z7, i519, i64, map6, (l0) objN2, (i3) null, mVar5, (i516 & 14) | ((i516 >> 3) & 112) | ((i515 >> 12) & 7168) | (57344 & i517) | (458752 & i517) | (3670016 & i517) | (29360128 & i517) | (i517 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i65 = i48;
                        function3 = function6;
                        eVar5 = eVar8;
                        i49 = i65;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i518;
                        z4 = z7;
                        kVar3 = kVar2;
                        map3 = map6;
                        j11 = j7;
                        i51 = i519;
                        i52 = i64;
                        j12 = j16;
                        j13 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA.w(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(map)) {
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
                        if (mVarA.P(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar11 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar11;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar10;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar12 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar12;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar11;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i5110 = i45;
                        int i5111 = i8;
                        long j17 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM4 = g3.M(g3Var, 0L, j17, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i5112 = i5110 << 6;
                        e eVar9 = eVar4;
                        int i5113 = i44;
                        boolean z8 = z3;
                        int i5114 = i47;
                        int i66 = i46;
                        Map<String, d2> map7 = map2;
                        Function1<? super b3, Unit> function7 = function2;
                        p0.i0.p(eVar, eVar9, g3VarM4, function7, i5113, z8, i5114, i66, map7, (l0) objN2, (i3) null, mVar5, (i5111 & 14) | ((i5111 >> 3) & 112) | ((i5110 >> 12) & 7168) | (57344 & i5112) | (458752 & i5112) | (3670016 & i5112) | (29360128 & i5112) | (i5112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i67 = i48;
                        function3 = function7;
                        eVar5 = eVar9;
                        i49 = i67;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i5113;
                        z4 = z8;
                        kVar3 = kVar2;
                        map3 = map7;
                        j11 = j7;
                        i51 = i5114;
                        i52 = i66;
                        j12 = j17;
                        j13 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar13 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar13;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar12;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar14 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar14;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar13;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i5115 = i45;
                        int i5116 = i8;
                        long j18 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM5 = g3.M(g3Var, 0L, j18, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i5117 = i5115 << 6;
                        e eVar10 = eVar4;
                        int i5118 = i44;
                        boolean z9 = z3;
                        int i5119 = i47;
                        int i68 = i46;
                        Map<String, d2> map8 = map2;
                        Function1<? super b3, Unit> function8 = function2;
                        p0.i0.p(eVar, eVar10, g3VarM5, function8, i5118, z9, i5119, i68, map8, (l0) objN2, (i3) null, mVar5, (i5116 & 14) | ((i5116 >> 3) & 112) | ((i5115 >> 12) & 7168) | (57344 & i5117) | (458752 & i5117) | (3670016 & i5117) | (29360128 & i5117) | (i5117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i69 = i48;
                        function3 = function8;
                        eVar5 = eVar10;
                        i49 = i69;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i5118;
                        z4 = z9;
                        kVar3 = kVar2;
                        map3 = map8;
                        j11 = j7;
                        i51 = i5119;
                        i52 = i68;
                        j12 = j18;
                        j13 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar15 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar15;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar14;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar16 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar16;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar15;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51110 = i45;
                    int i51111 = i8;
                    long j19 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM6 = g3.M(g3Var, 0L, j19, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51112 = i51110 << 6;
                    e eVar11 = eVar4;
                    int i51113 = i44;
                    boolean z10 = z3;
                    int i51114 = i47;
                    int i610 = i46;
                    Map<String, d2> map9 = map2;
                    Function1<? super b3, Unit> function9 = function2;
                    p0.i0.p(eVar, eVar11, g3VarM6, function9, i51113, z10, i51114, i610, map9, (l0) objN2, (i3) null, mVar5, (i51111 & 14) | ((i51111 >> 3) & 112) | ((i51110 >> 12) & 7168) | (57344 & i51112) | (458752 & i51112) | (3670016 & i51112) | (29360128 & i51112) | (i51112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i611 = i48;
                    function3 = function9;
                    eVar5 = eVar11;
                    i49 = i611;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51113;
                    z4 = z10;
                    kVar3 = kVar2;
                    map3 = map9;
                    j11 = j7;
                    i51 = i51114;
                    i52 = i610;
                    j12 = j19;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar17 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar17;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar16;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar18 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar18;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar17;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51115 = i45;
                    int i51116 = i8;
                    long j110 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM7 = g3.M(g3Var, 0L, j110, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51117 = i51115 << 6;
                    e eVar12 = eVar4;
                    int i51118 = i44;
                    boolean z11 = z3;
                    int i51119 = i47;
                    int i612 = i46;
                    Map<String, d2> map10 = map2;
                    Function1<? super b3, Unit> function10 = function2;
                    p0.i0.p(eVar, eVar12, g3VarM7, function10, i51118, z11, i51119, i612, map10, (l0) objN2, (i3) null, mVar5, (i51116 & 14) | ((i51116 >> 3) & 112) | ((i51115 >> 12) & 7168) | (57344 & i51117) | (458752 & i51117) | (3670016 & i51117) | (29360128 & i51117) | (i51117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i613 = i48;
                    function3 = function10;
                    eVar5 = eVar12;
                    i49 = i613;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51118;
                    z4 = z11;
                    kVar3 = kVar2;
                    map3 = map10;
                    j11 = j7;
                    i51 = i51119;
                    i52 = i612;
                    j12 = j110;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (mVarA.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA.w(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(map)) {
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
                        if (mVarA.P(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar19 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar19;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar18;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar110 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar110;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar19;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i511110 = i45;
                        int i511111 = i8;
                        long j111 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM8 = g3.M(g3Var, 0L, j111, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i511112 = i511110 << 6;
                        e eVar13 = eVar4;
                        int i511113 = i44;
                        boolean z12 = z3;
                        int i511114 = i47;
                        int i614 = i46;
                        Map<String, d2> map11 = map2;
                        Function1<? super b3, Unit> function11 = function2;
                        p0.i0.p(eVar, eVar13, g3VarM8, function11, i511113, z12, i511114, i614, map11, (l0) objN2, (i3) null, mVar5, (i511111 & 14) | ((i511111 >> 3) & 112) | ((i511110 >> 12) & 7168) | (57344 & i511112) | (458752 & i511112) | (3670016 & i511112) | (29360128 & i511112) | (i511112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i615 = i48;
                        function3 = function11;
                        eVar5 = eVar13;
                        i49 = i615;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i511113;
                        z4 = z12;
                        kVar3 = kVar2;
                        map3 = map11;
                        j11 = j7;
                        i51 = i511114;
                        i52 = i614;
                        j12 = j111;
                        j13 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar111 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar111;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar110;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar112 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar112;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar111;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i511115 = i45;
                        int i511116 = i8;
                        long j112 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM9 = g3.M(g3Var, 0L, j112, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i511117 = i511115 << 6;
                        e eVar14 = eVar4;
                        int i511118 = i44;
                        boolean z13 = z3;
                        int i511119 = i47;
                        int i616 = i46;
                        Map<String, d2> map12 = map2;
                        Function1<? super b3, Unit> function12 = function2;
                        p0.i0.p(eVar, eVar14, g3VarM9, function12, i511118, z13, i511119, i616, map12, (l0) objN2, (i3) null, mVar5, (i511116 & 14) | ((i511116 >> 3) & 112) | ((i511115 >> 12) & 7168) | (57344 & i511117) | (458752 & i511117) | (3670016 & i511117) | (29360128 & i511117) | (i511117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i617 = i48;
                        function3 = function12;
                        eVar5 = eVar14;
                        i49 = i617;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i511118;
                        z4 = z13;
                        kVar3 = kVar2;
                        map3 = map12;
                        j11 = j7;
                        i51 = i511119;
                        i52 = i616;
                        j12 = j112;
                        j13 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar113 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar113;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar112;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar114 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar114;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar113;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i5111110 = i45;
                    int i5111111 = i8;
                    long j113 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM10 = g3.M(g3Var, 0L, j113, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i5111112 = i5111110 << 6;
                    e eVar15 = eVar4;
                    int i5111113 = i44;
                    boolean z14 = z3;
                    int i5111114 = i47;
                    int i618 = i46;
                    Map<String, d2> map13 = map2;
                    Function1<? super b3, Unit> function13 = function2;
                    p0.i0.p(eVar, eVar15, g3VarM10, function13, i5111113, z14, i5111114, i618, map13, (l0) objN2, (i3) null, mVar5, (i5111111 & 14) | ((i5111111 >> 3) & 112) | ((i5111110 >> 12) & 7168) | (57344 & i5111112) | (458752 & i5111112) | (3670016 & i5111112) | (29360128 & i5111112) | (i5111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i619 = i48;
                    function3 = function13;
                    eVar5 = eVar15;
                    i49 = i619;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i5111113;
                    z4 = z14;
                    kVar3 = kVar2;
                    map3 = map13;
                    j11 = j7;
                    i51 = i5111114;
                    i52 = i618;
                    j12 = j113;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar115 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar115;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar114;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar116 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar116;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar115;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i5111115 = i45;
                    int i5111116 = i8;
                    long j114 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM11 = g3.M(g3Var, 0L, j114, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i5111117 = i5111115 << 6;
                    e eVar16 = eVar4;
                    int i5111118 = i44;
                    boolean z15 = z3;
                    int i5111119 = i47;
                    int i6110 = i46;
                    Map<String, d2> map14 = map2;
                    Function1<? super b3, Unit> function14 = function2;
                    p0.i0.p(eVar, eVar16, g3VarM11, function14, i5111118, z15, i5111119, i6110, map14, (l0) objN2, (i3) null, mVar5, (i5111116 & 14) | ((i5111116 >> 3) & 112) | ((i5111115 >> 12) & 7168) | (57344 & i5111117) | (458752 & i5111117) | (3670016 & i5111117) | (29360128 & i5111117) | (i5111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i6111 = i48;
                    function3 = function14;
                    eVar5 = eVar16;
                    i49 = i6111;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i5111118;
                    z4 = z15;
                    kVar3 = kVar2;
                    map3 = map14;
                    j11 = j7;
                    i51 = i5111119;
                    i52 = i6110;
                    j12 = j114;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar117 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar117;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar116;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar118 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar118;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar117;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111110 = i45;
                    int i51111111 = i8;
                    long j115 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM12 = g3.M(g3Var, 0L, j115, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111112 = i51111110 << 6;
                    e eVar17 = eVar4;
                    int i51111113 = i44;
                    boolean z16 = z3;
                    int i51111114 = i47;
                    int i6112 = i46;
                    Map<String, d2> map15 = map2;
                    Function1<? super b3, Unit> function15 = function2;
                    p0.i0.p(eVar, eVar17, g3VarM12, function15, i51111113, z16, i51111114, i6112, map15, (l0) objN2, (i3) null, mVar5, (i51111111 & 14) | ((i51111111 >> 3) & 112) | ((i51111110 >> 12) & 7168) | (57344 & i51111112) | (458752 & i51111112) | (3670016 & i51111112) | (29360128 & i51111112) | (i51111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i6113 = i48;
                    function3 = function15;
                    eVar5 = eVar17;
                    i49 = i6113;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111113;
                    z4 = z16;
                    kVar3 = kVar2;
                    map3 = map15;
                    j11 = j7;
                    i51 = i51111114;
                    i52 = i6112;
                    j12 = j115;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar119 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar119;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar118;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar1110 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar1110;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar119;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111115 = i45;
                    int i51111116 = i8;
                    long j116 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM13 = g3.M(g3Var, 0L, j116, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111117 = i51111115 << 6;
                    e eVar18 = eVar4;
                    int i51111118 = i44;
                    boolean z17 = z3;
                    int i51111119 = i47;
                    int i6114 = i46;
                    Map<String, d2> map16 = map2;
                    Function1<? super b3, Unit> function16 = function2;
                    p0.i0.p(eVar, eVar18, g3VarM13, function16, i51111118, z17, i51111119, i6114, map16, (l0) objN2, (i3) null, mVar5, (i51111116 & 14) | ((i51111116 >> 3) & 112) | ((i51111115 >> 12) & 7168) | (57344 & i51111117) | (458752 & i51111117) | (3670016 & i51111117) | (29360128 & i51111117) | (i51111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i6115 = i48;
                    function3 = function16;
                    eVar5 = eVar18;
                    i49 = i6115;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111118;
                    z4 = z17;
                    kVar3 = kVar2;
                    map3 = map16;
                    j11 = j7;
                    i51 = i51111119;
                    i52 = i6114;
                    j12 = j116;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.w(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(map)) {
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
                if (mVarA.P(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1111 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1111;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1110;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1112 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1112;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1111;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i511111110 = i45;
                int i511111111 = i8;
                long j117 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM14 = g3.M(g3Var, 0L, j117, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i511111112 = i511111110 << 6;
                e eVar19 = eVar4;
                int i511111113 = i44;
                boolean z18 = z3;
                int i511111114 = i47;
                int i6116 = i46;
                Map<String, d2> map17 = map2;
                Function1<? super b3, Unit> function17 = function2;
                p0.i0.p(eVar, eVar19, g3VarM14, function17, i511111113, z18, i511111114, i6116, map17, (l0) objN2, (i3) null, mVar5, (i511111111 & 14) | ((i511111111 >> 3) & 112) | ((i511111110 >> 12) & 7168) | (57344 & i511111112) | (458752 & i511111112) | (3670016 & i511111112) | (29360128 & i511111112) | (i511111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6117 = i48;
                function3 = function17;
                eVar5 = eVar19;
                i49 = i6117;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i511111113;
                z4 = z18;
                kVar3 = kVar2;
                map3 = map17;
                j11 = j7;
                i51 = i511111114;
                i52 = i6116;
                j12 = j117;
                j13 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1113 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1113;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1112;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1114 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1114;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1113;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i511111115 = i45;
                int i511111116 = i8;
                long j118 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM15 = g3.M(g3Var, 0L, j118, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i511111117 = i511111115 << 6;
                e eVar110 = eVar4;
                int i511111118 = i44;
                boolean z19 = z3;
                int i511111119 = i47;
                int i6118 = i46;
                Map<String, d2> map18 = map2;
                Function1<? super b3, Unit> function18 = function2;
                p0.i0.p(eVar, eVar110, g3VarM15, function18, i511111118, z19, i511111119, i6118, map18, (l0) objN2, (i3) null, mVar5, (i511111116 & 14) | ((i511111116 >> 3) & 112) | ((i511111115 >> 12) & 7168) | (57344 & i511111117) | (458752 & i511111117) | (3670016 & i511111117) | (29360128 & i511111117) | (i511111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6119 = i48;
                function3 = function18;
                eVar5 = eVar110;
                i49 = i6119;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i511111118;
                z4 = z19;
                kVar3 = kVar2;
                map3 = map18;
                j11 = j7;
                i51 = i511111119;
                i52 = i6118;
                j12 = j118;
                j13 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar3 = eVar2;
        i9 = i7 & 8;
        if (i9 != 0) {
            i8 |= 3072;
            i10 = i53;
            j5 = j;
        } else {
            i10 = i53;
            j5 = j;
            if ((i5 & 3072) == 0) {
                if (mVarA.x(j5)) {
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
                if (mVarA.x(jA)) {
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
            zVar2 = zVar;
        } else {
            zVar2 = zVar;
            if ((i5 & 196608) == 0) {
                if (mVarA.changed(zVar2)) {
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
            e0Var2 = e0Var;
        } else {
            e0Var2 = e0Var;
            if ((i5 & 1572864) == 0) {
                if (mVarA.changed(e0Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
        }
        i18 = i7 & Gestures.TYPE_LONG_PRESS;
        if (i18 != 0) {
            i8 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (mVarA.changed(mVar)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i8 |= i19;
        }
        i20 = i7 & 256;
        if (i20 != 0) {
            if ((i5 & 100663296) == 0) {
                if (mVarA.x(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            i22 = i7 & 512;
            if (i22 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (mVarA.changed(kVar)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i8 |= i23;
                }
                if ((i6 & 6) == 0) {
                    i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
                } else {
                    i24 = i6;
                }
                i25 = i7 & 2048;
                if (i25 != 0) {
                    i24 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (mVarA.x(j4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                if (i28 != 0) {
                    i30 = i27 | 384;
                } else {
                    i29 = i27;
                    if ((i6 & 384) != 0) {
                        if (mVarA.w(i2)) {
                            i31 = 256;
                        } else {
                            i31 = Gestures.TYPE_LONG_PRESS;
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
                        i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i7 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i6 & 24576) == 0) {
                        i36 |= mVarA.w(i3) ? 16384 : 8192;
                    }
                    i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA.w(i4)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                    if (i39 != 0) {
                        i36 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.P(map)) {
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
                        if (mVarA.P(function1)) {
                            i42 = 8388608;
                        } else {
                            i42 = 4194304;
                        }
                        i36 |= i42;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar1115 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar1115;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar1114;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar1116 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar1116;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar1115;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i5111111110 = i45;
                        int i5111111111 = i8;
                        long j119 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM16 = g3.M(g3Var, 0L, j119, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i5111111112 = i5111111110 << 6;
                        e eVar111 = eVar4;
                        int i5111111113 = i44;
                        boolean z110 = z3;
                        int i5111111114 = i47;
                        int i61110 = i46;
                        Map<String, d2> map19 = map2;
                        Function1<? super b3, Unit> function19 = function2;
                        p0.i0.p(eVar, eVar111, g3VarM16, function19, i5111111113, z110, i5111111114, i61110, map19, (l0) objN2, (i3) null, mVar5, (i5111111111 & 14) | ((i5111111111 >> 3) & 112) | ((i5111111110 >> 12) & 7168) | (57344 & i5111111112) | (458752 & i5111111112) | (3670016 & i5111111112) | (29360128 & i5111111112) | (i5111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i61111 = i48;
                        function3 = function19;
                        eVar5 = eVar111;
                        i49 = i61111;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i5111111113;
                        z4 = z110;
                        kVar3 = kVar2;
                        map3 = map19;
                        j11 = j7;
                        i51 = i5111111114;
                        i52 = i61110;
                        j12 = j119;
                        j13 = j6;
                    } else {
                        mVarA.Q();
                        if ((i5 & 1) != 0) {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar1117 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar1117;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar1116;
                        } else {
                            if (i10 != 0) {
                                eVar3 = e.a;
                            }
                            if (i9 != 0) {
                                j5 = i0.b.j();
                            }
                            if (i12 != 0) {
                                jA = v.b.a();
                            }
                            if (i14 != 0) {
                                zVar2 = null;
                            }
                            if (i16 != 0) {
                                e0Var2 = null;
                            }
                            if (i18 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if (i20 != 0) {
                                jA2 = v.b.a();
                            } else {
                                jA2 = j3;
                            }
                            if (i22 == 0) {
                            }
                            if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                                iA = u3.v.a.a();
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
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                m mVar1118 = mVar3;
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: ng0.b
                                        public final Object invoke(Object obj) {
                                            return d.g((b3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar3 = mVar1118;
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            j6 = j5;
                            eVar4 = eVar3;
                            i44 = iA;
                            z3 = z2;
                            i45 = i36;
                            map2 = mapEmptyMap;
                            i46 = i54;
                            i47 = i43;
                            j7 = jA3;
                            zVar3 = zVar2;
                            e0Var3 = e0Var2;
                            i48 = iG;
                            j8 = jA2;
                            kVar2 = kVar1117;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                        }
                        mVarA.s(-200238100);
                        if (j6 != 16) {
                            jH = j6;
                        } else if (g3Var.h() != 16) {
                            jH = g3Var.h();
                        } else {
                            jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                        }
                        mVarA.q();
                        int i5111111115 = i45;
                        int i5111111116 = i8;
                        long j1110 = jA;
                        j9 = jH;
                        mVar4 = mVar3;
                        mVar5 = mVarA;
                        g3 g3VarM17 = g3.M(g3Var, 0L, j1110, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                        mVar5.s(5004770);
                        zX = mVar5.x(j9);
                        objN2 = mVar5.N();
                        if (zX) {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        } else {
                            objN2 = new b(j9);
                            mVar5.G(objN2);
                        }
                        mVar5.q();
                        int i5111111117 = i5111111115 << 6;
                        e eVar112 = eVar4;
                        int i5111111118 = i44;
                        boolean z111 = z3;
                        int i5111111119 = i47;
                        int i61112 = i46;
                        Map<String, d2> map110 = map2;
                        Function1<? super b3, Unit> function110 = function2;
                        p0.i0.p(eVar, eVar112, g3VarM17, function110, i5111111118, z111, i5111111119, i61112, map110, (l0) objN2, (i3) null, mVar5, (i5111111116 & 14) | ((i5111111116 >> 3) & 112) | ((i5111111115 >> 12) & 7168) | (57344 & i5111111117) | (458752 & i5111111117) | (3670016 & i5111111117) | (29360128 & i5111111117) | (i5111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                        if (w.P()) {
                            w.X();
                        }
                        int i61113 = i48;
                        function3 = function110;
                        eVar5 = eVar112;
                        i49 = i61113;
                        e0Var4 = e0Var3;
                        j10 = j8;
                        i50 = i5111111118;
                        z4 = z111;
                        kVar3 = kVar2;
                        map3 = map110;
                        j11 = j7;
                        i51 = i5111111119;
                        i52 = i61112;
                        j12 = j1110;
                        j13 = j6;
                    }
                    w3VarC = mVar5.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: ng0.c
                            public final Object invoke(Object obj, Object obj2) {
                                return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 = i34 | 24576;
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar1119 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar1119;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar1118;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11110 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11110;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar1119;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111111110 = i45;
                    int i51111111111 = i8;
                    long j1111 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM18 = g3.M(g3Var, 0L, j1111, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111111112 = i51111111110 << 6;
                    e eVar113 = eVar4;
                    int i51111111113 = i44;
                    boolean z112 = z3;
                    int i51111111114 = i47;
                    int i61114 = i46;
                    Map<String, d2> map111 = map2;
                    Function1<? super b3, Unit> function111 = function2;
                    p0.i0.p(eVar, eVar113, g3VarM18, function111, i51111111113, z112, i51111111114, i61114, map111, (l0) objN2, (i3) null, mVar5, (i51111111111 & 14) | ((i51111111111 >> 3) & 112) | ((i51111111110 >> 12) & 7168) | (57344 & i51111111112) | (458752 & i51111111112) | (3670016 & i51111111112) | (29360128 & i51111111112) | (i51111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i61115 = i48;
                    function3 = function111;
                    eVar5 = eVar113;
                    i49 = i61115;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111111113;
                    z4 = z112;
                    kVar3 = kVar2;
                    map3 = map111;
                    j11 = j7;
                    i51 = i51111111114;
                    i52 = i61114;
                    j12 = j1111;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11111 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11111;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11110;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11112 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11112;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11111;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111111115 = i45;
                    int i51111111116 = i8;
                    long j1112 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM19 = g3.M(g3Var, 0L, j1112, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111111117 = i51111111115 << 6;
                    e eVar114 = eVar4;
                    int i51111111118 = i44;
                    boolean z113 = z3;
                    int i51111111119 = i47;
                    int i61116 = i46;
                    Map<String, d2> map112 = map2;
                    Function1<? super b3, Unit> function112 = function2;
                    p0.i0.p(eVar, eVar114, g3VarM19, function112, i51111111118, z113, i51111111119, i61116, map112, (l0) objN2, (i3) null, mVar5, (i51111111116 & 14) | ((i51111111116 >> 3) & 112) | ((i51111111115 >> 12) & 7168) | (57344 & i51111111117) | (458752 & i51111111117) | (3670016 & i51111111117) | (29360128 & i51111111117) | (i51111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i61117 = i48;
                    function3 = function112;
                    eVar5 = eVar114;
                    i49 = i61117;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111111118;
                    z4 = z113;
                    kVar3 = kVar2;
                    map3 = map112;
                    j11 = j7;
                    i51 = i51111111119;
                    i52 = i61116;
                    j12 = j1112;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11113 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11113;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11112;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11114 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11114;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11113;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i511111111110 = i45;
                    int i511111111111 = i8;
                    long j1113 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM110 = g3.M(g3Var, 0L, j1113, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i511111111112 = i511111111110 << 6;
                    e eVar115 = eVar4;
                    int i511111111113 = i44;
                    boolean z114 = z3;
                    int i511111111114 = i47;
                    int i61118 = i46;
                    Map<String, d2> map113 = map2;
                    Function1<? super b3, Unit> function113 = function2;
                    p0.i0.p(eVar, eVar115, g3VarM110, function113, i511111111113, z114, i511111111114, i61118, map113, (l0) objN2, (i3) null, mVar5, (i511111111111 & 14) | ((i511111111111 >> 3) & 112) | ((i511111111110 >> 12) & 7168) | (57344 & i511111111112) | (458752 & i511111111112) | (3670016 & i511111111112) | (29360128 & i511111111112) | (i511111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i61119 = i48;
                    function3 = function113;
                    eVar5 = eVar115;
                    i49 = i61119;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i511111111113;
                    z4 = z114;
                    kVar3 = kVar2;
                    map3 = map113;
                    j11 = j7;
                    i51 = i511111111114;
                    i52 = i61118;
                    j12 = j1113;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11115 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11115;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11114;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar11116 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar11116;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar11115;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i511111111115 = i45;
                    int i511111111116 = i8;
                    long j1114 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM111 = g3.M(g3Var, 0L, j1114, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i511111111117 = i511111111115 << 6;
                    e eVar116 = eVar4;
                    int i511111111118 = i44;
                    boolean z115 = z3;
                    int i511111111119 = i47;
                    int i611110 = i46;
                    Map<String, d2> map114 = map2;
                    Function1<? super b3, Unit> function114 = function2;
                    p0.i0.p(eVar, eVar116, g3VarM111, function114, i511111111118, z115, i511111111119, i611110, map114, (l0) objN2, (i3) null, mVar5, (i511111111116 & 14) | ((i511111111116 >> 3) & 112) | ((i511111111115 >> 12) & 7168) | (57344 & i511111111117) | (458752 & i511111111117) | (3670016 & i511111111117) | (29360128 & i511111111117) | (i511111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i611111 = i48;
                    function3 = function114;
                    eVar5 = eVar116;
                    i49 = i611111;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i511111111118;
                    z4 = z115;
                    kVar3 = kVar2;
                    map3 = map114;
                    j11 = j7;
                    i51 = i511111111119;
                    i52 = i611110;
                    j12 = j1114;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.w(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(map)) {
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
                if (mVarA.P(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar11117 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar11117;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar11116;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar11118 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar11118;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar11117;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i5111111111110 = i45;
                int i5111111111111 = i8;
                long j1115 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM112 = g3.M(g3Var, 0L, j1115, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i5111111111112 = i5111111111110 << 6;
                e eVar117 = eVar4;
                int i5111111111113 = i44;
                boolean z116 = z3;
                int i5111111111114 = i47;
                int i611112 = i46;
                Map<String, d2> map115 = map2;
                Function1<? super b3, Unit> function115 = function2;
                p0.i0.p(eVar, eVar117, g3VarM112, function115, i5111111111113, z116, i5111111111114, i611112, map115, (l0) objN2, (i3) null, mVar5, (i5111111111111 & 14) | ((i5111111111111 >> 3) & 112) | ((i5111111111110 >> 12) & 7168) | (57344 & i5111111111112) | (458752 & i5111111111112) | (3670016 & i5111111111112) | (29360128 & i5111111111112) | (i5111111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i611113 = i48;
                function3 = function115;
                eVar5 = eVar117;
                i49 = i611113;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i5111111111113;
                z4 = z116;
                kVar3 = kVar2;
                map3 = map115;
                j11 = j7;
                i51 = i5111111111114;
                i52 = i611112;
                j12 = j1115;
                j13 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar11119 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar11119;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar11118;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111110 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111110;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar11119;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i5111111111115 = i45;
                int i5111111111116 = i8;
                long j1116 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM113 = g3.M(g3Var, 0L, j1116, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i5111111111117 = i5111111111115 << 6;
                e eVar118 = eVar4;
                int i5111111111118 = i44;
                boolean z117 = z3;
                int i5111111111119 = i47;
                int i611114 = i46;
                Map<String, d2> map116 = map2;
                Function1<? super b3, Unit> function116 = function2;
                p0.i0.p(eVar, eVar118, g3VarM113, function116, i5111111111118, z117, i5111111111119, i611114, map116, (l0) objN2, (i3) null, mVar5, (i5111111111116 & 14) | ((i5111111111116 >> 3) & 112) | ((i5111111111115 >> 12) & 7168) | (57344 & i5111111111117) | (458752 & i5111111111117) | (3670016 & i5111111111117) | (29360128 & i5111111111117) | (i5111111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i611115 = i48;
                function3 = function116;
                eVar5 = eVar118;
                i49 = i611115;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i5111111111118;
                z4 = z117;
                kVar3 = kVar2;
                map3 = map116;
                j11 = j7;
                i51 = i5111111111119;
                i52 = i611114;
                j12 = j1116;
                j13 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i22 = i7 & 512;
        if (i22 != 0) {
            if ((i5 & 805306368) == 0) {
                if (mVarA.changed(kVar)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i8 |= i23;
            }
            if ((i6 & 6) == 0) {
                i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
            } else {
                i24 = i6;
            }
            i25 = i7 & 2048;
            if (i25 != 0) {
                i24 |= 48;
            } else if ((i6 & 48) != 0) {
                if (mVarA.x(j4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
            if (i28 != 0) {
                i30 = i27 | 384;
            } else {
                i29 = i27;
                if ((i6 & 384) != 0) {
                    if (mVarA.w(i2)) {
                        i31 = 256;
                    } else {
                        i31 = Gestures.TYPE_LONG_PRESS;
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
                    i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i7 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i6 & 24576) == 0) {
                    i36 |= mVarA.w(i3) ? 16384 : 8192;
                }
                i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.w(i4)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i36 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.P(map)) {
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
                    if (mVarA.P(function1)) {
                        i42 = 8388608;
                    } else {
                        i42 = 4194304;
                    }
                    i36 |= i42;
                }
                if ((i8 & 306783379) != 306783378) {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar111111 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar111111;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar111110;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar111112 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar111112;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar111111;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111111111110 = i45;
                    int i51111111111111 = i8;
                    long j1117 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM114 = g3.M(g3Var, 0L, j1117, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111111111112 = i51111111111110 << 6;
                    e eVar119 = eVar4;
                    int i51111111111113 = i44;
                    boolean z118 = z3;
                    int i51111111111114 = i47;
                    int i611116 = i46;
                    Map<String, d2> map117 = map2;
                    Function1<? super b3, Unit> function117 = function2;
                    p0.i0.p(eVar, eVar119, g3VarM114, function117, i51111111111113, z118, i51111111111114, i611116, map117, (l0) objN2, (i3) null, mVar5, (i51111111111111 & 14) | ((i51111111111111 >> 3) & 112) | ((i51111111111110 >> 12) & 7168) | (57344 & i51111111111112) | (458752 & i51111111111112) | (3670016 & i51111111111112) | (29360128 & i51111111111112) | (i51111111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i611117 = i48;
                    function3 = function117;
                    eVar5 = eVar119;
                    i49 = i611117;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111111111113;
                    z4 = z118;
                    kVar3 = kVar2;
                    map3 = map117;
                    j11 = j7;
                    i51 = i51111111111114;
                    i52 = i611116;
                    j12 = j1117;
                    j13 = j6;
                } else {
                    mVarA.Q();
                    if ((i5 & 1) != 0) {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar111113 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar111113;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar111112;
                    } else {
                        if (i10 != 0) {
                            eVar3 = e.a;
                        }
                        if (i9 != 0) {
                            j5 = i0.b.j();
                        }
                        if (i12 != 0) {
                            jA = v.b.a();
                        }
                        if (i14 != 0) {
                            zVar2 = null;
                        }
                        if (i16 != 0) {
                            e0Var2 = null;
                        }
                        if (i18 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if (i20 != 0) {
                            jA2 = v.b.a();
                        } else {
                            jA2 = j3;
                        }
                        if (i22 == 0) {
                        }
                        if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                            iA = u3.v.a.a();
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
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            m mVar111114 = mVar3;
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: ng0.b
                                    public final Object invoke(Object obj) {
                                        return d.g((b3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar3 = mVar111114;
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        j6 = j5;
                        eVar4 = eVar3;
                        i44 = iA;
                        z3 = z2;
                        i45 = i36;
                        map2 = mapEmptyMap;
                        i46 = i54;
                        i47 = i43;
                        j7 = jA3;
                        zVar3 = zVar2;
                        e0Var3 = e0Var2;
                        i48 = iG;
                        j8 = jA2;
                        kVar2 = kVar111113;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                    }
                    mVarA.s(-200238100);
                    if (j6 != 16) {
                        jH = j6;
                    } else if (g3Var.h() != 16) {
                        jH = g3Var.h();
                    } else {
                        jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    }
                    mVarA.q();
                    int i51111111111115 = i45;
                    int i51111111111116 = i8;
                    long j1118 = jA;
                    j9 = jH;
                    mVar4 = mVar3;
                    mVar5 = mVarA;
                    g3 g3VarM115 = g3.M(g3Var, 0L, j1118, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                    mVar5.s(5004770);
                    zX = mVar5.x(j9);
                    objN2 = mVar5.N();
                    if (zX) {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    } else {
                        objN2 = new b(j9);
                        mVar5.G(objN2);
                    }
                    mVar5.q();
                    int i51111111111117 = i51111111111115 << 6;
                    e eVar1110 = eVar4;
                    int i51111111111118 = i44;
                    boolean z119 = z3;
                    int i51111111111119 = i47;
                    int i611118 = i46;
                    Map<String, d2> map118 = map2;
                    Function1<? super b3, Unit> function118 = function2;
                    p0.i0.p(eVar, eVar1110, g3VarM115, function118, i51111111111118, z119, i51111111111119, i611118, map118, (l0) objN2, (i3) null, mVar5, (i51111111111116 & 14) | ((i51111111111116 >> 3) & 112) | ((i51111111111115 >> 12) & 7168) | (57344 & i51111111111117) | (458752 & i51111111111117) | (3670016 & i51111111111117) | (29360128 & i51111111111117) | (i51111111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                    if (w.P()) {
                        w.X();
                    }
                    int i611119 = i48;
                    function3 = function118;
                    eVar5 = eVar1110;
                    i49 = i611119;
                    e0Var4 = e0Var3;
                    j10 = j8;
                    i50 = i51111111111118;
                    z4 = z119;
                    kVar3 = kVar2;
                    map3 = map118;
                    j11 = j7;
                    i51 = i51111111111119;
                    i52 = i611118;
                    j12 = j1118;
                    j13 = j6;
                }
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: ng0.c
                        public final Object invoke(Object obj, Object obj2) {
                            return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 = i34 | 24576;
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.w(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(map)) {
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
                if (mVarA.P(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111115 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111115;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111114;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111116 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111116;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111115;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i511111111111110 = i45;
                int i511111111111111 = i8;
                long j1119 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM116 = g3.M(g3Var, 0L, j1119, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i511111111111112 = i511111111111110 << 6;
                e eVar1111 = eVar4;
                int i511111111111113 = i44;
                boolean z1110 = z3;
                int i511111111111114 = i47;
                int i6111110 = i46;
                Map<String, d2> map119 = map2;
                Function1<? super b3, Unit> function119 = function2;
                p0.i0.p(eVar, eVar1111, g3VarM116, function119, i511111111111113, z1110, i511111111111114, i6111110, map119, (l0) objN2, (i3) null, mVar5, (i511111111111111 & 14) | ((i511111111111111 >> 3) & 112) | ((i511111111111110 >> 12) & 7168) | (57344 & i511111111111112) | (458752 & i511111111111112) | (3670016 & i511111111111112) | (29360128 & i511111111111112) | (i511111111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6111111 = i48;
                function3 = function119;
                eVar5 = eVar1111;
                i49 = i6111111;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i511111111111113;
                z4 = z1110;
                kVar3 = kVar2;
                map3 = map119;
                j11 = j7;
                i51 = i511111111111114;
                i52 = i6111110;
                j12 = j1119;
                j13 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111117 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111117;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111116;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111118 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111118;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111117;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i511111111111115 = i45;
                int i511111111111116 = i8;
                long j11110 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM117 = g3.M(g3Var, 0L, j11110, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i511111111111117 = i511111111111115 << 6;
                e eVar1112 = eVar4;
                int i511111111111118 = i44;
                boolean z1111 = z3;
                int i511111111111119 = i47;
                int i6111112 = i46;
                Map<String, d2> map1110 = map2;
                Function1<? super b3, Unit> function1110 = function2;
                p0.i0.p(eVar, eVar1112, g3VarM117, function1110, i511111111111118, z1111, i511111111111119, i6111112, map1110, (l0) objN2, (i3) null, mVar5, (i511111111111116 & 14) | ((i511111111111116 >> 3) & 112) | ((i511111111111115 >> 12) & 7168) | (57344 & i511111111111117) | (458752 & i511111111111117) | (3670016 & i511111111111117) | (29360128 & i511111111111117) | (i511111111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6111113 = i48;
                function3 = function1110;
                eVar5 = eVar1112;
                i49 = i6111113;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i511111111111118;
                z4 = z1111;
                kVar3 = kVar2;
                map3 = map1110;
                j11 = j7;
                i51 = i511111111111119;
                i52 = i6111112;
                j12 = j11110;
                j13 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i6 & 6) == 0) {
            i24 = i6 | (((i7 & Defaults.RESPONSE_BODY_LIMIT) == 0 || !mVarA.w(i)) ? 2 : 4);
        } else {
            i24 = i6;
        }
        i25 = i7 & 2048;
        if (i25 != 0) {
            i24 |= 48;
        } else if ((i6 & 48) != 0) {
            if (mVarA.x(j4)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i24 |= i26;
        }
        i27 = i24;
        i28 = i7 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
        if (i28 != 0) {
            i30 = i27 | 384;
        } else {
            i29 = i27;
            if ((i6 & 384) != 0) {
                if (mVarA.w(i2)) {
                    i31 = 256;
                } else {
                    i31 = Gestures.TYPE_LONG_PRESS;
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
                i34 = i33 | (mVarA.t(z) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        i35 = i7 & 16384;
        if (i35 != 0) {
            i36 = i34;
            if ((i6 & 24576) == 0) {
                i36 |= mVarA.w(i3) ? 16384 : 8192;
            }
            i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.w(i4)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i36 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.P(map)) {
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
                if (mVarA.P(function1)) {
                    i42 = 8388608;
                } else {
                    i42 = 4194304;
                }
                i36 |= i42;
            }
            if ((i8 & 306783379) != 306783378) {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar111119 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar111119;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111118;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1111110 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1111110;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar111119;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i5111111111111110 = i45;
                int i5111111111111111 = i8;
                long j11111 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM118 = g3.M(g3Var, 0L, j11111, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i5111111111111112 = i5111111111111110 << 6;
                e eVar1113 = eVar4;
                int i5111111111111113 = i44;
                boolean z1112 = z3;
                int i5111111111111114 = i47;
                int i6111114 = i46;
                Map<String, d2> map1111 = map2;
                Function1<? super b3, Unit> function1111 = function2;
                p0.i0.p(eVar, eVar1113, g3VarM118, function1111, i5111111111111113, z1112, i5111111111111114, i6111114, map1111, (l0) objN2, (i3) null, mVar5, (i5111111111111111 & 14) | ((i5111111111111111 >> 3) & 112) | ((i5111111111111110 >> 12) & 7168) | (57344 & i5111111111111112) | (458752 & i5111111111111112) | (3670016 & i5111111111111112) | (29360128 & i5111111111111112) | (i5111111111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6111115 = i48;
                function3 = function1111;
                eVar5 = eVar1113;
                i49 = i6111115;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i5111111111111113;
                z4 = z1112;
                kVar3 = kVar2;
                map3 = map1111;
                j11 = j7;
                i51 = i5111111111111114;
                i52 = i6111114;
                j12 = j11111;
                j13 = j6;
            } else {
                mVarA.Q();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1111111 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1111111;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1111110;
                } else {
                    if (i10 != 0) {
                        eVar3 = e.a;
                    }
                    if (i9 != 0) {
                        j5 = i0.b.j();
                    }
                    if (i12 != 0) {
                        jA = v.b.a();
                    }
                    if (i14 != 0) {
                        zVar2 = null;
                    }
                    if (i16 != 0) {
                        e0Var2 = null;
                    }
                    if (i18 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if (i20 != 0) {
                        jA2 = v.b.a();
                    } else {
                        jA2 = j3;
                    }
                    if (i22 == 0) {
                    }
                    if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                        iA = u3.v.a.a();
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
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        m mVar1111112 = mVar3;
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: ng0.b
                                public final Object invoke(Object obj) {
                                    return d.g((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar3 = mVar1111112;
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    j6 = j5;
                    eVar4 = eVar3;
                    i44 = iA;
                    z3 = z2;
                    i45 = i36;
                    map2 = mapEmptyMap;
                    i46 = i54;
                    i47 = i43;
                    j7 = jA3;
                    zVar3 = zVar2;
                    e0Var3 = e0Var2;
                    i48 = iG;
                    j8 = jA2;
                    kVar2 = kVar1111111;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
                }
                mVarA.s(-200238100);
                if (j6 != 16) {
                    jH = j6;
                } else if (g3Var.h() != 16) {
                    jH = g3Var.h();
                } else {
                    jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                }
                mVarA.q();
                int i5111111111111115 = i45;
                int i5111111111111116 = i8;
                long j11112 = jA;
                j9 = jH;
                mVar4 = mVar3;
                mVar5 = mVarA;
                g3 g3VarM119 = g3.M(g3Var, 0L, j11112, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
                mVar5.s(5004770);
                zX = mVar5.x(j9);
                objN2 = mVar5.N();
                if (zX) {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                } else {
                    objN2 = new b(j9);
                    mVar5.G(objN2);
                }
                mVar5.q();
                int i5111111111111117 = i5111111111111115 << 6;
                e eVar1114 = eVar4;
                int i5111111111111118 = i44;
                boolean z1113 = z3;
                int i5111111111111119 = i47;
                int i6111116 = i46;
                Map<String, d2> map1112 = map2;
                Function1<? super b3, Unit> function1112 = function2;
                p0.i0.p(eVar, eVar1114, g3VarM119, function1112, i5111111111111118, z1113, i5111111111111119, i6111116, map1112, (l0) objN2, (i3) null, mVar5, (i5111111111111116 & 14) | ((i5111111111111116 >> 3) & 112) | ((i5111111111111115 >> 12) & 7168) | (57344 & i5111111111111117) | (458752 & i5111111111111117) | (3670016 & i5111111111111117) | (29360128 & i5111111111111117) | (i5111111111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
                if (w.P()) {
                    w.X();
                }
                int i6111117 = i48;
                function3 = function1112;
                eVar5 = eVar1114;
                i49 = i6111117;
                e0Var4 = e0Var3;
                j10 = j8;
                i50 = i5111111111111118;
                z4 = z1113;
                kVar3 = kVar2;
                map3 = map1112;
                j11 = j7;
                i51 = i5111111111111119;
                i52 = i6111116;
                j12 = j11112;
                j13 = j6;
            }
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: ng0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 = i34 | 24576;
        i37 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i37 != 0) {
            i36 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.w(i4)) {
                i38 = 131072;
            } else {
                i38 = 65536;
            }
            i36 |= i38;
        }
        i39 = i7 & Streams.DEFAULT_BUFFER_SIZE;
        if (i39 != 0) {
            i36 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.P(map)) {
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
            if (mVarA.P(function1)) {
                i42 = 8388608;
            } else {
                i42 = 4194304;
            }
            i36 |= i42;
        }
        if ((i8 & 306783379) != 306783378) {
            mVarA.Q();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    eVar3 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    m mVar1111113 = mVar3;
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: ng0.b
                            public final Object invoke(Object obj) {
                                return d.g((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar3 = mVar1111113;
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                j6 = j5;
                eVar4 = eVar3;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j7 = jA3;
                zVar3 = zVar2;
                e0Var3 = e0Var2;
                i48 = iG;
                j8 = jA2;
                kVar2 = kVar1111112;
            } else {
                if (i10 != 0) {
                    eVar3 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    m mVar1111114 = mVar3;
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: ng0.b
                            public final Object invoke(Object obj) {
                                return d.g((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar3 = mVar1111114;
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                j6 = j5;
                eVar4 = eVar3;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j7 = jA3;
                zVar3 = zVar2;
                e0Var3 = e0Var2;
                i48 = iG;
                j8 = jA2;
                kVar2 = kVar1111113;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
            }
            mVarA.s(-200238100);
            if (j6 != 16) {
                jH = j6;
            } else if (g3Var.h() != 16) {
                jH = g3Var.h();
            } else {
                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            }
            mVarA.q();
            int i51111111111111110 = i45;
            int i51111111111111111 = i8;
            long j11113 = jA;
            j9 = jH;
            mVar4 = mVar3;
            mVar5 = mVarA;
            g3 g3VarM1110 = g3.M(g3Var, 0L, j11113, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
            mVar5.s(5004770);
            zX = mVar5.x(j9);
            objN2 = mVar5.N();
            if (zX) {
                objN2 = new b(j9);
                mVar5.G(objN2);
            } else {
                objN2 = new b(j9);
                mVar5.G(objN2);
            }
            mVar5.q();
            int i51111111111111112 = i51111111111111110 << 6;
            e eVar1115 = eVar4;
            int i51111111111111113 = i44;
            boolean z1114 = z3;
            int i51111111111111114 = i47;
            int i6111118 = i46;
            Map<String, d2> map1113 = map2;
            Function1<? super b3, Unit> function1113 = function2;
            p0.i0.p(eVar, eVar1115, g3VarM1110, function1113, i51111111111111113, z1114, i51111111111111114, i6111118, map1113, (l0) objN2, (i3) null, mVar5, (i51111111111111111 & 14) | ((i51111111111111111 >> 3) & 112) | ((i51111111111111110 >> 12) & 7168) | (57344 & i51111111111111112) | (458752 & i51111111111111112) | (3670016 & i51111111111111112) | (29360128 & i51111111111111112) | (i51111111111111112 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
            if (w.P()) {
                w.X();
            }
            int i6111119 = i48;
            function3 = function1113;
            eVar5 = eVar1115;
            i49 = i6111119;
            e0Var4 = e0Var3;
            j10 = j8;
            i50 = i51111111111111113;
            z4 = z1114;
            kVar3 = kVar2;
            map3 = map1113;
            j11 = j7;
            i51 = i51111111111111114;
            i52 = i6111118;
            j12 = j11113;
            j13 = j6;
        } else {
            mVarA.Q();
            if ((i5 & 1) != 0) {
                if (i10 != 0) {
                    eVar3 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    m mVar1111115 = mVar3;
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: ng0.b
                            public final Object invoke(Object obj) {
                                return d.g((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar3 = mVar1111115;
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                j6 = j5;
                eVar4 = eVar3;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j7 = jA3;
                zVar3 = zVar2;
                e0Var3 = e0Var2;
                i48 = iG;
                j8 = jA2;
                kVar2 = kVar1111114;
            } else {
                if (i10 != 0) {
                    eVar3 = e.a;
                }
                if (i9 != 0) {
                    j5 = i0.b.j();
                }
                if (i12 != 0) {
                    jA = v.b.a();
                }
                if (i14 != 0) {
                    zVar2 = null;
                }
                if (i16 != 0) {
                    e0Var2 = null;
                }
                if (i18 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if (i20 != 0) {
                    jA2 = v.b.a();
                } else {
                    jA2 = j3;
                }
                if (i22 == 0) {
                }
                if ((i7 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    iA = u3.v.a.a();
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
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    m mVar1111116 = mVar3;
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: ng0.b
                            public final Object invoke(Object obj) {
                                return d.g((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar3 = mVar1111116;
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                j6 = j5;
                eVar4 = eVar3;
                i44 = iA;
                z3 = z2;
                i45 = i36;
                map2 = mapEmptyMap;
                i46 = i54;
                i47 = i43;
                j7 = jA3;
                zVar3 = zVar2;
                e0Var3 = e0Var2;
                i48 = iG;
                j8 = jA2;
                kVar2 = kVar1111115;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(679120460, i8, i45, "com.mikepenz.markdown.compose.elements.material.MarkdownBasicText (TextWrapper.kt:91)");
            }
            mVarA.s(-200238100);
            if (j6 != 16) {
                jH = j6;
            } else if (g3Var.h() != 16) {
                jH = g3Var.h();
            } else {
                jH = ((u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            }
            mVarA.q();
            int i51111111111111115 = i45;
            int i51111111111111116 = i8;
            long j11114 = jA;
            j9 = jH;
            mVar4 = mVar3;
            mVar5 = mVarA;
            g3 g3VarM1111 = g3.M(g3Var, 0L, j11114, e0Var3, zVar3, (a0) null, mVar4, (String) null, j8, (u3.a) null, (q) null, (q3.e) null, 0L, kVar2, (v1) null, (g) null, i48, 0, j7, (s) null, (h) null, 0, 0, (o0) null, (u3.u) null, 16609105, (Object) null);
            mVar5.s(5004770);
            zX = mVar5.x(j9);
            objN2 = mVar5.N();
            if (zX) {
                objN2 = new b(j9);
                mVar5.G(objN2);
            } else {
                objN2 = new b(j9);
                mVar5.G(objN2);
            }
            mVar5.q();
            int i51111111111111117 = i51111111111111115 << 6;
            e eVar1116 = eVar4;
            int i51111111111111118 = i44;
            boolean z1115 = z3;
            int i51111111111111119 = i47;
            int i61111110 = i46;
            Map<String, d2> map1114 = map2;
            Function1<? super b3, Unit> function1114 = function2;
            p0.i0.p(eVar, eVar1116, g3VarM1111, function1114, i51111111111111118, z1115, i51111111111111119, i61111110, map1114, (l0) objN2, (i3) null, mVar5, (i51111111111111116 & 14) | ((i51111111111111116 >> 3) & 112) | ((i51111111111111115 >> 12) & 7168) | (57344 & i51111111111111117) | (458752 & i51111111111111117) | (3670016 & i51111111111111117) | (29360128 & i51111111111111117) | (i51111111111111117 & 234881024), 0, Defaults.RESPONSE_BODY_LIMIT);
            if (w.P()) {
                w.X();
            }
            int i61111111 = i48;
            function3 = function1114;
            eVar5 = eVar1116;
            i49 = i61111111;
            e0Var4 = e0Var3;
            j10 = j8;
            i50 = i51111111111111118;
            z4 = z1115;
            kVar3 = kVar2;
            map3 = map1114;
            j11 = j7;
            i51 = i51111111111111119;
            i52 = i61111110;
            j12 = j11114;
            j13 = j6;
        }
        w3VarC = mVar5.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ng0.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.h(eVar, g3Var, eVar5, j13, j12, zVar3, e0Var4, mVar4, j10, kVar3, i49, j11, i50, z4, i51, i52, map3, function3, i5, i6, i7, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, g3 g3Var, e eVar, long j, long j2, z zVar, e0 e0Var, m mVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Function1 function1, int i5, int i6, int i7, n1.m mVar2, int i8) {
        d(str, g3Var, eVar, j, j2, zVar, e0Var, mVar, j3, kVar, i, j4, i2, z, i3, i4, function1, mVar2, n1.b3.a(i5 | 1), n1.b3.a(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(j3.e eVar, g3 g3Var, e eVar2, long j, long j2, z zVar, e0 e0Var, m mVar, long j3, k kVar, int i, long j4, int i2, boolean z, int i3, int i4, Map map, Function1 function1, int i5, int i6, int i7, n1.m mVar2, int i8) {
        e(eVar, g3Var, eVar2, j, j2, zVar, e0Var, mVar, j3, kVar, i, j4, i2, z, i3, i4, map, function1, mVar2, n1.b3.a(i5 | 1), n1.b3.a(i6), i7);
        return Unit.INSTANCE;
    }
}
