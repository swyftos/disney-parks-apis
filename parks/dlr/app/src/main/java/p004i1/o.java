package p004i1;

import a0.a1;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.w2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.window.b;
import androidx.compose.ui.window.r;
import j1.DropdownMenuPositionProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import v1.v;
import x3.d;
import x3.h;
import x3.j;
import x3.p;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u009a\u0001\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0083\u0001\u0010'\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0007¢\u0006\u0004\b'\u0010(\"\u001a\u0010-\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/e;", "modifier", "Lx3/j;", "offset", "Landroidx/compose/foundation/w2;", "scrollState", "Landroidx/compose/ui/window/r;", "properties", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lx3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;JLandroidx/compose/foundation/w2;Landroidx/compose/ui/window/r;Landroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Li1/g8;", "colors", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lf0/m;", "interactionSource", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLi1/g8;Landroidx/compose/foundation/layout/s2;Lf0/m;Ln1/m;II)V", "a", "Landroidx/compose/ui/window/r;", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/r;", "DefaultMenuProperties", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,195:1\n113#2:196\n188#2:197\n113#2:220\n188#2:221\n113#2:225\n188#2:226\n53#3,3:198\n53#3,3:222\n53#3,3:227\n1282#4,6:201\n1282#4,6:207\n1282#4,6:214\n75#5:213\n*S KotlinDebug\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n*L\n178#1:196\n177#1:197\n119#1:220\n119#1:221\n155#1:225\n155#1:226\n177#1:198,3\n119#1:222,3\n155#1:227,3\n56#1:201,6\n60#1:207,6\n63#1:214,6\n61#1:213\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final r f14373a = new r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f14374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f14375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2<f2> f14376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w2 f14377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1 f14378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f14379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f14380g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f14381h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ BorderStroke f14382i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f14383j;

        /* JADX WARN: Multi-variable type inference failed */
        a(e eVar, a1<Boolean> a1Var, b2<f2> b2Var, w2 w2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f14374a = eVar;
            this.f14375b = a1Var;
            this.f14376c = b2Var;
            this.f14377d = w2Var;
            this.f14378e = x1Var;
            this.f14379f = j6;
            this.f14380g = f6;
            this.f14381h = f7;
            this.f14382i = borderStroke;
            this.f14383j = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-917492520, i6, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
            }
            k8.d(this.f14374a, this.f14375b, this.f14376c, this.f14377d, this.f14378e, this.f14379f, this.f14380g, this.f14381h, this.f14382i, this.f14383j, mVar, (a1.f10d << 3) | 384);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x014b  */
    /* JADX WARN: Code duplicated, block: B:115:0x014e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0153  */
    /* JADX WARN: Code duplicated, block: B:120:0x015d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0162  */
    /* JADX WARN: Code duplicated, block: B:124:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0171  */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186  */
    /* JADX WARN: Code duplicated, block: B:136:0x018f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0198  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:161:0x0202  */
    /* JADX WARN: Code duplicated, block: B:162:0x020a  */
    /* JADX WARN: Code duplicated, block: B:164:0x020f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0217  */
    /* JADX WARN: Code duplicated, block: B:168:0x0220  */
    /* JADX WARN: Code duplicated, block: B:171:0x0225  */
    /* JADX WARN: Code duplicated, block: B:172:0x0230  */
    /* JADX WARN: Code duplicated, block: B:174:0x0234  */
    /* JADX WARN: Code duplicated, block: B:175:0x023b  */
    /* JADX WARN: Code duplicated, block: B:177:0x023f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0246  */
    /* JADX WARN: Code duplicated, block: B:180:0x024a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0259  */
    /* JADX WARN: Code duplicated, block: B:185:0x0265  */
    /* JADX WARN: Code duplicated, block: B:188:0x0279  */
    /* JADX WARN: Code duplicated, block: B:191:0x0298  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:210:0x035b  */
    /* JADX WARN: Code duplicated, block: B:213:0x036f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0387  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    public static final void d(final boolean z5, @NotNull final Function0<Unit> function0, @Nullable e eVar, long j6, @Nullable w2 w2Var, @Nullable r rVar, @Nullable x1 x1Var, long j7, float f6, float f7, @Nullable BorderStroke borderStroke, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7, final int i8) {
        int i9;
        Function0<Unit> function1;
        int i10;
        e eVar2;
        int i11;
        int i12;
        long jB;
        int i13;
        int i14;
        int i15;
        r rVar2;
        int i16;
        x1 x1Var2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z6;
        m mVar2;
        final w2 w2Var2;
        final float f8;
        final long j8;
        final e eVar3;
        final x1 x1Var3;
        final long j9;
        final float f9;
        final BorderStroke borderStroke2;
        final r rVar3;
        w3 w3VarC;
        e eVar4;
        w2 w2VarD;
        x1 x1VarE;
        long jA;
        float f10;
        float fD;
        BorderStroke borderStroke3;
        float f11;
        w2 w2Var3;
        x1 x1Var4;
        float f12;
        long j10;
        e eVar5;
        Object objN;
        m.Companion companion;
        a1 a1Var;
        Object objN2;
        final b2 b2Var;
        d dVar;
        boolean z7;
        boolean zChanged;
        Object objN3;
        int i26;
        int i27;
        m mVarA = mVar.A(1725609375);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i9 |= mVarA.P(function1) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i6 & 384) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 8;
                if (i12 != 0) {
                    i9 |= 3072;
                    jB = j6;
                    i13 = 32;
                } else {
                    jB = j6;
                    i13 = 32;
                    if ((i6 & 3072) == 0) {
                        if (mVarA.x(jB)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 24576) != 0) {
                    i9 |= ((i8 & 16) == 0 || !mVarA.changed(w2Var)) ? 8192 : 16384;
                }
                i15 = i8 & 32;
                if (i15 != 0) {
                    i9 |= 196608;
                    rVar2 = rVar;
                } else {
                    rVar2 = rVar;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.changed(rVar2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i9 |= i16;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    x1Var2 = x1Var;
                    if ((i8 & 64) == 0 || !mVarA.changed(x1Var2)) {
                        i27 = 524288;
                    } else {
                        i27 = 1048576;
                    }
                    i9 |= i27;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i8 & 128) == 0 || !mVarA.x(j7)) {
                        i26 = 4194304;
                    } else {
                        i26 = 8388608;
                    }
                    i9 |= i26;
                }
                i17 = i8 & 256;
                if (i17 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f6)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i9 |= i18;
                }
                i19 = i8 & 512;
                if (i19 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.u(f7)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 1024;
                    if (i21 != 0) {
                        i22 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i7 | i23;
                    } else {
                        i22 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (mVarA.P(function3)) {
                            i24 = i13;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i9 & 306783379) == 306783378 || (i25 & 19) != 18) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i10 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i12 != 0) {
                                float f13 = 0;
                                jB = j.b((((long) Float.floatToRawIntBits(h.h(f13))) << i13) | (((long) Float.floatToRawIntBits(h.h(f13))) & 4294967295L));
                            }
                            if ((i8 & 16) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -57345;
                            } else {
                                w2VarD = w2Var;
                            }
                            if (i15 != 0) {
                                rVar2 = f14373a;
                            }
                            if ((i8 & 64) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -3670017;
                            } else {
                                x1VarE = x1Var2;
                            }
                            if ((i8 & 128) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -29360129;
                            } else {
                                jA = j7;
                            }
                            if (i17 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i19 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i21 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            f11 = f10;
                            w2Var3 = w2VarD;
                            x1Var4 = x1VarE;
                            f12 = fD;
                            j10 = jA;
                            eVar5 = eVar4;
                        } else {
                            mVarA.n();
                            if ((i8 & 16) != 0) {
                                i9 &= -57345;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                            }
                            w2Var3 = w2Var;
                            j10 = j7;
                            f11 = f6;
                            f12 = f7;
                            borderStroke3 = borderStroke;
                            eVar5 = eVar2;
                            x1Var4 = x1Var2;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = new a1(Boolean.FALSE);
                            mVarA.G(objN);
                        }
                        a1Var = (a1) objN;
                        a1Var.h(Boolean.valueOf(z5));
                        if (!((Boolean) a1Var.a()).booleanValue() || ((Boolean) a1Var.b()).booleanValue()) {
                            mVarA.s(1165905588);
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN2);
                            }
                            b2Var = (b2) objN2;
                            dVar = (d) mVarA.l(g1.f());
                            if ((i9 & 7168) == 2048) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            zChanged = z7 | mVarA.changed(dVar);
                            objN3 = mVarA.N();
                            if (zChanged || objN3 == companion.a()) {
                                objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.g(b2Var, (p) obj, (p) obj2);
                                    }
                                }, 4, null);
                                mVarA.G(objN3);
                            }
                            b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(1166965571);
                            mVarA.q();
                            mVar2 = mVarA;
                        }
                        if (w.P()) {
                            w.X();
                        }
                        j8 = jB;
                        eVar3 = eVar5;
                        w2Var2 = w2Var3;
                        x1Var3 = x1Var4;
                        j9 = j10;
                        f9 = f11;
                        f8 = f12;
                        borderStroke2 = borderStroke3;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        w2Var2 = w2Var;
                        f8 = f7;
                        j8 = jB;
                        eVar3 = eVar2;
                        x1Var3 = x1Var2;
                        j9 = j7;
                        f9 = f6;
                        borderStroke2 = borderStroke;
                    }
                    rVar3 = rVar2;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.n
                            public final Object invoke(Object obj, Object obj2) {
                                return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i21 = i8 & 1024;
                if (i21 != 0) {
                    i22 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i7 | i23;
                } else {
                    i22 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (mVarA.P(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f14 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f14))) << i13) | (((long) Float.floatToRawIntBits(h.h(f14))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f15 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f15))) << i13) | (((long) Float.floatToRawIntBits(h.h(f15))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new a1(Boolean.FALSE);
                        mVarA.G(objN);
                    }
                    a1Var = (a1) objN;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    j8 = jB;
                    eVar3 = eVar5;
                    w2Var2 = w2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    w2Var2 = w2Var;
                    f8 = f7;
                    j8 = jB;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            eVar2 = eVar;
            i12 = i8 & 8;
            if (i12 != 0) {
                i9 |= 3072;
                jB = j6;
                i13 = 32;
            } else {
                jB = j6;
                i13 = 32;
                if ((i6 & 3072) == 0) {
                    if (mVarA.x(jB)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 24576) != 0) {
                i9 |= ((i8 & 16) == 0 || !mVarA.changed(w2Var)) ? 8192 : 16384;
            }
            i15 = i8 & 32;
            if (i15 != 0) {
                i9 |= 196608;
                rVar2 = rVar;
            } else {
                rVar2 = rVar;
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(rVar2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i9 |= i16;
                }
            }
            if ((i6 & 1572864) == 0) {
                x1Var2 = x1Var;
                if ((i8 & 64) == 0) {
                    i27 = 524288;
                } else {
                    i27 = 524288;
                }
                i9 |= i27;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i26 = 4194304;
                } else {
                    i26 = 4194304;
                }
                i9 |= i26;
            }
            i17 = i8 & 256;
            if (i17 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.u(f6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            i19 = i8 & 512;
            if (i19 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.u(f7)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 1024;
                if (i21 != 0) {
                    i22 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i7 | i23;
                } else {
                    i22 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (mVarA.P(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f16 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f16))) << i13) | (((long) Float.floatToRawIntBits(h.h(f16))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f17 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f17))) << i13) | (((long) Float.floatToRawIntBits(h.h(f17))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new a1(Boolean.FALSE);
                        mVarA.G(objN);
                    }
                    a1Var = (a1) objN;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    j8 = jB;
                    eVar3 = eVar5;
                    w2Var2 = w2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    w2Var2 = w2Var;
                    f8 = f7;
                    j8 = jB;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i21 = i8 & 1024;
            if (i21 != 0) {
                i22 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i7 | i23;
            } else {
                i22 = i7;
            }
            if ((i8 & 2048) != 0) {
                i22 |= 48;
            } else if ((i7 & 48) != 0) {
                if (mVarA.P(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f18 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f18))) << i13) | (((long) Float.floatToRawIntBits(h.h(f18))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f19 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f19))) << i13) | (((long) Float.floatToRawIntBits(h.h(f19))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new a1(Boolean.FALSE);
                    mVarA.G(objN);
                }
                a1Var = (a1) objN;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                j8 = jB;
                eVar3 = eVar5;
                w2Var2 = w2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                w2Var2 = w2Var;
                f8 = f7;
                j8 = jB;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function1 = function0;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            i12 = i8 & 8;
            if (i12 != 0) {
                i9 |= 3072;
                jB = j6;
                i13 = 32;
            } else {
                jB = j6;
                i13 = 32;
                if ((i6 & 3072) == 0) {
                    if (mVarA.x(jB)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 24576) != 0) {
                i9 |= ((i8 & 16) == 0 || !mVarA.changed(w2Var)) ? 8192 : 16384;
            }
            i15 = i8 & 32;
            if (i15 != 0) {
                i9 |= 196608;
                rVar2 = rVar;
            } else {
                rVar2 = rVar;
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(rVar2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i9 |= i16;
                }
            }
            if ((i6 & 1572864) == 0) {
                x1Var2 = x1Var;
                if ((i8 & 64) == 0) {
                    i27 = 524288;
                } else {
                    i27 = 524288;
                }
                i9 |= i27;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i26 = 4194304;
                } else {
                    i26 = 4194304;
                }
                i9 |= i26;
            }
            i17 = i8 & 256;
            if (i17 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.u(f6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            i19 = i8 & 512;
            if (i19 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.u(f7)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 1024;
                if (i21 != 0) {
                    i22 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i7 | i23;
                } else {
                    i22 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (mVarA.P(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (mVarA.e(z6, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f110 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f110))) << i13) | (((long) Float.floatToRawIntBits(h.h(f110))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            float f111 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f111))) << i13) | (((long) Float.floatToRawIntBits(h.h(f111))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -57345;
                        } else {
                            w2VarD = w2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14373a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        w2Var3 = w2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new a1(Boolean.FALSE);
                        mVarA.G(objN);
                    }
                    a1Var = (a1) objN;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(1165905588);
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN2);
                        }
                        b2Var = (b2) objN2;
                        dVar = (d) mVarA.l(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | mVarA.changed(dVar);
                        objN3 = mVarA.N();
                        if (zChanged) {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(b2Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            mVarA.G(objN3);
                        }
                        b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    j8 = jB;
                    eVar3 = eVar5;
                    w2Var2 = w2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    w2Var2 = w2Var;
                    f8 = f7;
                    j8 = jB;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i21 = i8 & 1024;
            if (i21 != 0) {
                i22 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i7 | i23;
            } else {
                i22 = i7;
            }
            if ((i8 & 2048) != 0) {
                i22 |= 48;
            } else if ((i7 & 48) != 0) {
                if (mVarA.P(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f112 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f112))) << i13) | (((long) Float.floatToRawIntBits(h.h(f112))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f113 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f113))) << i13) | (((long) Float.floatToRawIntBits(h.h(f113))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new a1(Boolean.FALSE);
                    mVarA.G(objN);
                }
                a1Var = (a1) objN;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                j8 = jB;
                eVar3 = eVar5;
                w2Var2 = w2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                w2Var2 = w2Var;
                f8 = f7;
                j8 = jB;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        eVar2 = eVar;
        i12 = i8 & 8;
        if (i12 != 0) {
            i9 |= 3072;
            jB = j6;
            i13 = 32;
        } else {
            jB = j6;
            i13 = 32;
            if ((i6 & 3072) == 0) {
                if (mVarA.x(jB)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i9 |= i14;
            }
        }
        if ((i6 & 24576) != 0) {
            i9 |= ((i8 & 16) == 0 || !mVarA.changed(w2Var)) ? 8192 : 16384;
        }
        i15 = i8 & 32;
        if (i15 != 0) {
            i9 |= 196608;
            rVar2 = rVar;
        } else {
            rVar2 = rVar;
            if ((i6 & 196608) == 0) {
                if (mVarA.changed(rVar2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i9 |= i16;
            }
        }
        if ((i6 & 1572864) == 0) {
            x1Var2 = x1Var;
            if ((i8 & 64) == 0) {
                i27 = 524288;
            } else {
                i27 = 524288;
            }
            i9 |= i27;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 12582912) != 0) {
            if ((i8 & 128) == 0) {
                i26 = 4194304;
            } else {
                i26 = 4194304;
            }
            i9 |= i26;
        }
        i17 = i8 & 256;
        if (i17 != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.u(f6)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i9 |= i18;
        }
        i19 = i8 & 512;
        if (i19 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.u(f7)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i9 |= i20;
            }
            i21 = i8 & 1024;
            if (i21 != 0) {
                i22 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i7 | i23;
            } else {
                i22 = i7;
            }
            if ((i8 & 2048) != 0) {
                i22 |= 48;
            } else if ((i7 & 48) != 0) {
                if (mVarA.P(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (mVarA.e(z6, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f114 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f114))) << i13) | (((long) Float.floatToRawIntBits(h.h(f114))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        float f115 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f115))) << i13) | (((long) Float.floatToRawIntBits(h.h(f115))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -57345;
                    } else {
                        w2VarD = w2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14373a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    w2Var3 = w2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new a1(Boolean.FALSE);
                    mVarA.G(objN);
                }
                a1Var = (a1) objN;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(1165905588);
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN2);
                    }
                    b2Var = (b2) objN2;
                    dVar = (d) mVarA.l(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | mVarA.changed(dVar);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(b2Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        mVarA.G(objN3);
                    }
                    b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                j8 = jB;
                eVar3 = eVar5;
                w2Var2 = w2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                w2Var2 = w2Var;
                f8 = f7;
                j8 = jB;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        i21 = i8 & 1024;
        if (i21 != 0) {
            i22 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.changed(borderStroke)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i7 | i23;
        } else {
            i22 = i7;
        }
        if ((i8 & 2048) != 0) {
            i22 |= 48;
        } else if ((i7 & 48) != 0) {
            if (mVarA.P(function3)) {
                i24 = i13;
            } else {
                i24 = 16;
            }
            i22 |= i24;
        }
        i25 = i22;
        if ((i9 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (mVarA.e(z6, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    float f116 = 0;
                    jB = j.b((((long) Float.floatToRawIntBits(h.h(f116))) << i13) | (((long) Float.floatToRawIntBits(h.h(f116))) & 4294967295L));
                }
                if ((i8 & 16) != 0) {
                    w2VarD = l2.d(0, mVarA, 0, 1);
                    i9 &= -57345;
                } else {
                    w2VarD = w2Var;
                }
                if (i15 != 0) {
                    rVar2 = f14373a;
                }
                if ((i8 & 64) != 0) {
                    x1VarE = f8.f13232a.e(mVarA, 6);
                    i9 &= -3670017;
                } else {
                    x1VarE = x1Var2;
                }
                if ((i8 & 128) != 0) {
                    jA = f8.f13232a.a(mVarA, 6);
                    i9 &= -29360129;
                } else {
                    jA = j7;
                }
                if (i17 != 0) {
                    f10 = f8.f13232a.f();
                } else {
                    f10 = f6;
                }
                if (i19 != 0) {
                    fD = f8.f13232a.d();
                } else {
                    fD = f7;
                }
                if (i21 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                f11 = f10;
                w2Var3 = w2VarD;
                x1Var4 = x1VarE;
                f12 = fD;
                j10 = jA;
                eVar5 = eVar4;
            } else {
                if (i10 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    float f117 = 0;
                    jB = j.b((((long) Float.floatToRawIntBits(h.h(f117))) << i13) | (((long) Float.floatToRawIntBits(h.h(f117))) & 4294967295L));
                }
                if ((i8 & 16) != 0) {
                    w2VarD = l2.d(0, mVarA, 0, 1);
                    i9 &= -57345;
                } else {
                    w2VarD = w2Var;
                }
                if (i15 != 0) {
                    rVar2 = f14373a;
                }
                if ((i8 & 64) != 0) {
                    x1VarE = f8.f13232a.e(mVarA, 6);
                    i9 &= -3670017;
                } else {
                    x1VarE = x1Var2;
                }
                if ((i8 & 128) != 0) {
                    jA = f8.f13232a.a(mVarA, 6);
                    i9 &= -29360129;
                } else {
                    jA = j7;
                }
                if (i17 != 0) {
                    f10 = f8.f13232a.f();
                } else {
                    f10 = f6;
                }
                if (i19 != 0) {
                    fD = f8.f13232a.d();
                } else {
                    fD = f7;
                }
                if (i21 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                f11 = f10;
                w2Var3 = w2VarD;
                x1Var4 = x1VarE;
                f12 = fD;
                j10 = jA;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
            }
            objN = mVarA.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new a1(Boolean.FALSE);
                mVarA.G(objN);
            }
            a1Var = (a1) objN;
            a1Var.h(Boolean.valueOf(z5));
            if (((Boolean) a1Var.a()).booleanValue()) {
                mVarA.s(1165905588);
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                dVar = (d) mVarA.l(g1.f());
                if ((i9 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged = z7 | mVarA.changed(dVar);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(b2Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(b2Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    mVarA.G(objN3);
                }
                b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                mVar2 = mVarA;
                mVar2.q();
            } else {
                mVarA.s(1165905588);
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    mVarA.G(objN2);
                }
                b2Var = (b2) objN2;
                dVar = (d) mVarA.l(g1.f());
                if ((i9 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged = z7 | mVarA.changed(dVar);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(b2Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: i1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(b2Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    mVarA.G(objN3);
                }
                b.a((DropdownMenuPositionProvider) objN3, function1, rVar2, v.e(-917492520, true, new a(eVar5, a1Var, b2Var, w2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), mVarA, 54), mVarA, (i9 & 112) | 3072 | ((i9 >> 9) & 896), 0);
                mVar2 = mVarA;
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            j8 = jB;
            eVar3 = eVar5;
            w2Var2 = w2Var3;
            x1Var3 = x1Var4;
            j9 = j10;
            f9 = f11;
            f8 = f12;
            borderStroke2 = borderStroke3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            w2Var2 = w2Var;
            f8 = f7;
            j8 = jB;
            eVar3 = eVar2;
            x1Var3 = x1Var2;
            j9 = j7;
            f9 = f6;
            borderStroke2 = borderStroke;
        }
        rVar3 = rVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.n
                public final Object invoke(Object obj, Object obj2) {
                    return o.h(z5, function0, eVar3, j8, w2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0121  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:116:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x015d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0163  */
    /* JADX WARN: Code duplicated, block: B:122:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x0169  */
    /* JADX WARN: Code duplicated, block: B:127:0x016f  */
    /* JADX WARN: Code duplicated, block: B:128:0x017a  */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x0189  */
    /* JADX WARN: Code duplicated, block: B:135:0x018e  */
    /* JADX WARN: Code duplicated, block: B:138:0x019a  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x010c  */
    public static final void e(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @NotNull final Function0<Unit> function0, @Nullable e eVar, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable Function2<? super m, ? super Integer, Unit> function4, boolean z5, @Nullable g8 g8Var, @Nullable s2 s2Var, @Nullable f0.m mVar, @Nullable m mVar2, final int i6, final int i7) {
        Function2<? super m, ? super Integer, Unit> function5;
        int i8;
        Function0<Unit> function1;
        e eVar2;
        int i9;
        Function2<? super m, ? super Integer, Unit> function6;
        int i10;
        int i11;
        Function2<? super m, ? super Integer, Unit> function7;
        int i12;
        int i13;
        boolean z6;
        int i14;
        g8 g8VarG;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z7;
        m mVar3;
        final f0.m mVar4;
        final e eVar3;
        final Function2<? super m, ? super Integer, Unit> function8;
        final Function2<? super m, ? super Integer, Unit> function9;
        final boolean z8;
        final g8 g8Var2;
        final s2 s2Var2;
        w3 w3VarC;
        int i20;
        s2 s2VarC;
        f0.m mVar5;
        s2 s2Var3;
        m mVarA = mVar2.A(-532959117);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.P(function5) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i8 |= mVarA.P(function1) ? 32 : 16;
            }
        }
        int i21 = i7 & 4;
        if (i21 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function3;
                    if (mVarA.P(function6)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (mVarA.P(function7)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 32;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            z6 = z5;
                            if (mVarA.t(z6)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        if ((1572864 & i6) == 0) {
                            if ((i7 & 64) == 0) {
                                g8VarG = g8Var;
                                int i22 = mVarA.changed(g8VarG) ? 1048576 : 524288;
                                i8 |= i22;
                            } else {
                                g8VarG = g8Var;
                            }
                            i8 |= i22;
                        } else {
                            g8VarG = g8Var;
                        }
                        i15 = i7 & 128;
                        if (i15 != 0) {
                            if ((i6 & 12582912) == 0) {
                                if (mVarA.changed(s2Var)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i8 |= i16;
                            }
                            i17 = i7 & 256;
                            if (i17 != 0) {
                                if ((i6 & 100663296) == 0) {
                                    if (mVarA.changed(mVar)) {
                                        i18 = 67108864;
                                    } else {
                                        i18 = 33554432;
                                    }
                                    i8 |= i18;
                                }
                                i19 = i8;
                                if ((i8 & 38347923) != 38347922) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (mVarA.e(z7, i19 & 1)) {
                                    mVarA.Q();
                                    if ((i6 & 1) != 0 || mVarA.p()) {
                                        if (i21 != 0) {
                                            eVar2 = e.INSTANCE;
                                        }
                                        if (i9 != 0) {
                                            function6 = null;
                                        }
                                        if (i11 != 0) {
                                            function7 = null;
                                        }
                                        if (i13 != 0) {
                                            z6 = true;
                                        }
                                        if ((i7 & 64) != 0) {
                                            i20 = i19 & (-3670017);
                                            g8VarG = f8.f13232a.g(mVarA, 6);
                                        } else {
                                            i20 = i19;
                                        }
                                        if (i15 != 0) {
                                            s2VarC = f8.f13232a.c();
                                        } else {
                                            s2VarC = s2Var;
                                        }
                                        if (i17 != 0) {
                                            mVar5 = null;
                                        } else {
                                            mVar5 = mVar;
                                        }
                                        s2Var3 = s2VarC;
                                    } else {
                                        mVarA.n();
                                        if ((i7 & 64) != 0) {
                                            i20 = i19 & (-3670017);
                                            s2Var3 = s2Var;
                                            mVar5 = mVar;
                                        } else {
                                            s2Var3 = s2Var;
                                            mVar5 = mVar;
                                            i20 = i19;
                                        }
                                    }
                                    Function2<? super m, ? super Integer, Unit> function10 = function7;
                                    boolean z9 = z6;
                                    g8 g8Var3 = g8VarG;
                                    e eVar4 = eVar2;
                                    Function2<? super m, ? super Integer, Unit> function11 = function6;
                                    mVarA.H();
                                    if (w.P()) {
                                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                    }
                                    mVar3 = mVarA;
                                    k8.i(function5, function1, eVar4, function11, function10, z9, g8Var3, s2Var3, mVar5, mVar3, i20 & 268435454);
                                    if (w.P()) {
                                        w.X();
                                    }
                                    eVar3 = eVar4;
                                    function8 = function11;
                                    function9 = function10;
                                    z8 = z9;
                                    g8Var2 = g8Var3;
                                    s2Var2 = s2Var3;
                                    mVar4 = mVar5;
                                } else {
                                    mVar3 = mVarA;
                                    mVar3.n();
                                    mVar4 = mVar;
                                    eVar3 = eVar2;
                                    function8 = function6;
                                    function9 = function7;
                                    z8 = z6;
                                    g8Var2 = g8VarG;
                                    s2Var2 = s2Var;
                                }
                                w3VarC = mVar3.C();
                                if (w3VarC != null) {
                                    w3VarC.a(new Function2() { // from class: i1.l
                                        public final Object invoke(Object obj, Object obj2) {
                                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i8 |= 100663296;
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function12 = function7;
                                boolean z10 = z6;
                                g8 g8Var4 = g8VarG;
                                e eVar5 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function13 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar5, function13, function12, z10, g8Var4, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                function8 = function13;
                                function9 = function12;
                                z8 = z10;
                                g8Var2 = g8Var4;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 12582912;
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function14 = function7;
                                boolean z11 = z6;
                                g8 g8Var5 = g8VarG;
                                e eVar6 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function15 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar6, function15, function14, z11, g8Var5, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar6;
                                function8 = function15;
                                function9 = function14;
                                z8 = z11;
                                g8Var2 = g8Var5;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function16 = function7;
                            boolean z12 = z6;
                            g8 g8Var6 = g8VarG;
                            e eVar7 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function17 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar7, function17, function16, z12, g8Var6, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar7;
                            function8 = function17;
                            function9 = function16;
                            z8 = z12;
                            g8Var2 = g8Var6;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    z6 = z5;
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            g8VarG = g8Var;
                            if (mVarA.changed(g8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            g8VarG = g8Var;
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.changed(s2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function18 = function7;
                                boolean z13 = z6;
                                g8 g8Var7 = g8VarG;
                                e eVar8 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function19 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar8, function19, function18, z13, g8Var7, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar8;
                                function8 = function19;
                                function9 = function18;
                                z8 = z13;
                                g8Var2 = g8Var7;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function110 = function7;
                            boolean z14 = z6;
                            g8 g8Var8 = g8VarG;
                            e eVar9 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function111 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar9, function111, function110, z14, g8Var8, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar9;
                            function8 = function111;
                            function9 = function110;
                            z8 = z14;
                            g8Var2 = g8Var8;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function112 = function7;
                            boolean z15 = z6;
                            g8 g8Var9 = g8VarG;
                            e eVar10 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function113 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar10, function113, function112, z15, g8Var9, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar10;
                            function8 = function113;
                            function9 = function112;
                            z8 = z15;
                            g8Var2 = g8Var9;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function114 = function7;
                        boolean z16 = z6;
                        g8 g8Var10 = g8VarG;
                        e eVar11 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function115 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11, function115, function114, z16, g8Var10, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11;
                        function8 = function115;
                        function9 = function114;
                        z8 = z16;
                        g8Var2 = g8Var10;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function7 = function4;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            g8VarG = g8Var;
                            if (mVarA.changed(g8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            g8VarG = g8Var;
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.changed(s2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function116 = function7;
                                boolean z17 = z6;
                                g8 g8Var11 = g8VarG;
                                e eVar12 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function117 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar12, function117, function116, z17, g8Var11, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar12;
                                function8 = function117;
                                function9 = function116;
                                z8 = z17;
                                g8Var2 = g8Var11;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function118 = function7;
                            boolean z18 = z6;
                            g8 g8Var12 = g8VarG;
                            e eVar13 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function119 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar13, function119, function118, z18, g8Var12, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar13;
                            function8 = function119;
                            function9 = function118;
                            z8 = z18;
                            g8Var2 = g8Var12;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function1110 = function7;
                            boolean z19 = z6;
                            g8 g8Var13 = g8VarG;
                            e eVar14 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function1111 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar14, function1111, function1110, z19, g8Var13, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar14;
                            function8 = function1111;
                            function9 = function1110;
                            z8 = z19;
                            g8Var2 = g8Var13;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1112 = function7;
                        boolean z110 = z6;
                        g8 g8Var14 = g8VarG;
                        e eVar15 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1113 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar15, function1113, function1112, z110, g8Var14, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar15;
                        function8 = function1113;
                        function9 = function1112;
                        z8 = z110;
                        g8Var2 = g8Var14;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z6 = z5;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function1114 = function7;
                            boolean z111 = z6;
                            g8 g8Var15 = g8VarG;
                            e eVar16 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function1115 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar16, function1115, function1114, z111, g8Var15, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar16;
                            function8 = function1115;
                            function9 = function1114;
                            z8 = z111;
                            g8Var2 = g8Var15;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1116 = function7;
                        boolean z112 = z6;
                        g8 g8Var16 = g8VarG;
                        e eVar17 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1117 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar17, function1117, function1116, z112, g8Var16, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar17;
                        function8 = function1117;
                        function9 = function1116;
                        z8 = z112;
                        g8Var2 = g8Var16;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1118 = function7;
                        boolean z113 = z6;
                        g8 g8Var17 = g8VarG;
                        e eVar18 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1119 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar18, function1119, function1118, z113, g8Var17, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar18;
                        function8 = function1119;
                        function9 = function1118;
                        z8 = z113;
                        g8Var2 = g8Var17;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function11110 = function7;
                    boolean z114 = z6;
                    g8 g8Var18 = g8VarG;
                    e eVar19 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function11111 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar19, function11111, function11110, z114, g8Var18, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar19;
                    function8 = function11111;
                    function9 = function11110;
                    z8 = z114;
                    g8Var2 = g8Var18;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function6 = function3;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            g8VarG = g8Var;
                            if (mVarA.changed(g8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            g8VarG = g8Var;
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.changed(s2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function11112 = function7;
                                boolean z115 = z6;
                                g8 g8Var19 = g8VarG;
                                e eVar110 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function11113 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar110, function11113, function11112, z115, g8Var19, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar110;
                                function8 = function11113;
                                function9 = function11112;
                                z8 = z115;
                                g8Var2 = g8Var19;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function11114 = function7;
                            boolean z116 = z6;
                            g8 g8Var110 = g8VarG;
                            e eVar111 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function11115 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar111, function11115, function11114, z116, g8Var110, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar111;
                            function8 = function11115;
                            function9 = function11114;
                            z8 = z116;
                            g8Var2 = g8Var110;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function11116 = function7;
                            boolean z117 = z6;
                            g8 g8Var111 = g8VarG;
                            e eVar112 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function11117 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar112, function11117, function11116, z117, g8Var111, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar112;
                            function8 = function11117;
                            function9 = function11116;
                            z8 = z117;
                            g8Var2 = g8Var111;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function11118 = function7;
                        boolean z118 = z6;
                        g8 g8Var112 = g8VarG;
                        e eVar113 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function11119 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar113, function11119, function11118, z118, g8Var112, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar113;
                        function8 = function11119;
                        function9 = function11118;
                        z8 = z118;
                        g8Var2 = g8Var112;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z6 = z5;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function111110 = function7;
                            boolean z119 = z6;
                            g8 g8Var113 = g8VarG;
                            e eVar114 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function111111 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar114, function111111, function111110, z119, g8Var113, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar114;
                            function8 = function111111;
                            function9 = function111110;
                            z8 = z119;
                            g8Var2 = g8Var113;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111112 = function7;
                        boolean z1110 = z6;
                        g8 g8Var114 = g8VarG;
                        e eVar115 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111113 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar115, function111113, function111112, z1110, g8Var114, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar115;
                        function8 = function111113;
                        function9 = function111112;
                        z8 = z1110;
                        g8Var2 = g8Var114;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111114 = function7;
                        boolean z1111 = z6;
                        g8 g8Var115 = g8VarG;
                        e eVar116 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111115 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar116, function111115, function111114, z1111, g8Var115, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar116;
                        function8 = function111115;
                        function9 = function111114;
                        z8 = z1111;
                        g8Var2 = g8Var115;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function111116 = function7;
                    boolean z1112 = z6;
                    g8 g8Var116 = g8VarG;
                    e eVar117 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function111117 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar117, function111117, function111116, z1112, g8Var116, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar117;
                    function8 = function111117;
                    function9 = function111116;
                    z8 = z1112;
                    g8Var2 = g8Var116;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function7 = function4;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function111118 = function7;
                            boolean z1113 = z6;
                            g8 g8Var117 = g8VarG;
                            e eVar118 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function111119 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar118, function111119, function111118, z1113, g8Var117, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar118;
                            function8 = function111119;
                            function9 = function111118;
                            z8 = z1113;
                            g8Var2 = g8Var117;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111110 = function7;
                        boolean z1114 = z6;
                        g8 g8Var118 = g8VarG;
                        e eVar119 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111111 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar119, function1111111, function1111110, z1114, g8Var118, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar119;
                        function8 = function1111111;
                        function9 = function1111110;
                        z8 = z1114;
                        g8Var2 = g8Var118;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111112 = function7;
                        boolean z1115 = z6;
                        g8 g8Var119 = g8VarG;
                        e eVar1110 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111113 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar1110, function1111113, function1111112, z1115, g8Var119, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar1110;
                        function8 = function1111113;
                        function9 = function1111112;
                        z8 = z1115;
                        g8Var2 = g8Var119;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function1111114 = function7;
                    boolean z1116 = z6;
                    g8 g8Var1110 = g8VarG;
                    e eVar1111 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function1111115 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1111, function1111115, function1111114, z1116, g8Var1110, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1111;
                    function8 = function1111115;
                    function9 = function1111114;
                    z8 = z1116;
                    g8Var2 = g8Var1110;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z6 = z5;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    g8VarG = g8Var;
                    if (mVarA.changed(g8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i8 |= i22;
            } else {
                g8VarG = g8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111116 = function7;
                        boolean z1117 = z6;
                        g8 g8Var1111 = g8VarG;
                        e eVar1112 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111117 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar1112, function1111117, function1111116, z1117, g8Var1111, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar1112;
                        function8 = function1111117;
                        function9 = function1111116;
                        z8 = z1117;
                        g8Var2 = g8Var1111;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function1111118 = function7;
                    boolean z1118 = z6;
                    g8 g8Var1112 = g8VarG;
                    e eVar1113 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function1111119 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1113, function1111119, function1111118, z1118, g8Var1112, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1113;
                    function8 = function1111119;
                    function9 = function1111118;
                    z8 = z1118;
                    g8Var2 = g8Var1112;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function11111110 = function7;
                    boolean z1119 = z6;
                    g8 g8Var1113 = g8VarG;
                    e eVar1114 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function11111111 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1114, function11111111, function11111110, z1119, g8Var1113, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1114;
                    function8 = function11111111;
                    function9 = function11111110;
                    z8 = z1119;
                    g8Var2 = g8Var1113;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function11111112 = function7;
                boolean z11110 = z6;
                g8 g8Var1114 = g8VarG;
                e eVar1115 = eVar2;
                Function2<? super m, ? super Integer, Unit> function11111113 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar1115, function11111113, function11111112, z11110, g8Var1114, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar1115;
                function8 = function11111113;
                function9 = function11111112;
                z8 = z11110;
                g8Var2 = g8Var1114;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                function6 = function3;
                if (mVarA.P(function6)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            g8VarG = g8Var;
                            if (mVarA.changed(g8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            g8VarG = g8Var;
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.changed(s2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (mVarA.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i19 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                } else {
                                    if (i21 != 0) {
                                        eVar2 = e.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        g8VarG = f8.f13232a.g(mVarA, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        s2VarC = f8.f13232a.c();
                                    } else {
                                        s2VarC = s2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar5 = null;
                                    } else {
                                        mVar5 = mVar;
                                    }
                                    s2Var3 = s2VarC;
                                }
                                Function2<? super m, ? super Integer, Unit> function11111114 = function7;
                                boolean z11111 = z6;
                                g8 g8Var1115 = g8VarG;
                                e eVar1116 = eVar2;
                                Function2<? super m, ? super Integer, Unit> function11111115 = function6;
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                mVar3 = mVarA;
                                k8.i(function5, function1, eVar1116, function11111115, function11111114, z11111, g8Var1115, s2Var3, mVar5, mVar3, i20 & 268435454);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar1116;
                                function8 = function11111115;
                                function9 = function11111114;
                                z8 = z11111;
                                g8Var2 = g8Var1115;
                                s2Var2 = s2Var3;
                                mVar4 = mVar5;
                            } else {
                                mVar3 = mVarA;
                                mVar3.n();
                                mVar4 = mVar;
                                eVar3 = eVar2;
                                function8 = function6;
                                function9 = function7;
                                z8 = z6;
                                g8Var2 = g8VarG;
                                s2Var2 = s2Var;
                            }
                            w3VarC = mVar3.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function11111116 = function7;
                            boolean z11112 = z6;
                            g8 g8Var1116 = g8VarG;
                            e eVar1117 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function11111117 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar1117, function11111117, function11111116, z11112, g8Var1116, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar1117;
                            function8 = function11111117;
                            function9 = function11111116;
                            z8 = z11112;
                            g8Var2 = g8Var1116;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function11111118 = function7;
                            boolean z11113 = z6;
                            g8 g8Var1117 = g8VarG;
                            e eVar1118 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function11111119 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar1118, function11111119, function11111118, z11113, g8Var1117, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar1118;
                            function8 = function11111119;
                            function9 = function11111118;
                            z8 = z11113;
                            g8Var2 = g8Var1117;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111111110 = function7;
                        boolean z11114 = z6;
                        g8 g8Var1118 = g8VarG;
                        e eVar1119 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111111111 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar1119, function111111111, function111111110, z11114, g8Var1118, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar1119;
                        function8 = function111111111;
                        function9 = function111111110;
                        z8 = z11114;
                        g8Var2 = g8Var1118;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z6 = z5;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function111111112 = function7;
                            boolean z11115 = z6;
                            g8 g8Var1119 = g8VarG;
                            e eVar11110 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function111111113 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar11110, function111111113, function111111112, z11115, g8Var1119, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar11110;
                            function8 = function111111113;
                            function9 = function111111112;
                            z8 = z11115;
                            g8Var2 = g8Var1119;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111111114 = function7;
                        boolean z11116 = z6;
                        g8 g8Var11110 = g8VarG;
                        e eVar11111 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111111115 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11111, function111111115, function111111114, z11116, g8Var11110, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11111;
                        function8 = function111111115;
                        function9 = function111111114;
                        z8 = z11116;
                        g8Var2 = g8Var11110;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111111116 = function7;
                        boolean z11117 = z6;
                        g8 g8Var11111 = g8VarG;
                        e eVar11112 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111111117 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11112, function111111117, function111111116, z11117, g8Var11111, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11112;
                        function8 = function111111117;
                        function9 = function111111116;
                        z8 = z11117;
                        g8Var2 = g8Var11111;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function111111118 = function7;
                    boolean z11118 = z6;
                    g8 g8Var11112 = g8VarG;
                    e eVar11113 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function111111119 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar11113, function111111119, function111111118, z11118, g8Var11112, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar11113;
                    function8 = function111111119;
                    function9 = function111111118;
                    z8 = z11118;
                    g8Var2 = g8Var11112;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function7 = function4;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function1111111110 = function7;
                            boolean z11119 = z6;
                            g8 g8Var11113 = g8VarG;
                            e eVar11114 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function1111111111 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar11114, function1111111111, function1111111110, z11119, g8Var11113, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar11114;
                            function8 = function1111111111;
                            function9 = function1111111110;
                            z8 = z11119;
                            g8Var2 = g8Var11113;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111111112 = function7;
                        boolean z111110 = z6;
                        g8 g8Var11114 = g8VarG;
                        e eVar11115 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111111113 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11115, function1111111113, function1111111112, z111110, g8Var11114, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11115;
                        function8 = function1111111113;
                        function9 = function1111111112;
                        z8 = z111110;
                        g8Var2 = g8Var11114;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111111114 = function7;
                        boolean z111111 = z6;
                        g8 g8Var11115 = g8VarG;
                        e eVar11116 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111111115 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11116, function1111111115, function1111111114, z111111, g8Var11115, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11116;
                        function8 = function1111111115;
                        function9 = function1111111114;
                        z8 = z111111;
                        g8Var2 = g8Var11115;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function1111111116 = function7;
                    boolean z111112 = z6;
                    g8 g8Var11116 = g8VarG;
                    e eVar11117 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function1111111117 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar11117, function1111111117, function1111111116, z111112, g8Var11116, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar11117;
                    function8 = function1111111117;
                    function9 = function1111111116;
                    z8 = z111112;
                    g8Var2 = g8Var11116;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z6 = z5;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    g8VarG = g8Var;
                    if (mVarA.changed(g8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i8 |= i22;
            } else {
                g8VarG = g8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111111118 = function7;
                        boolean z111113 = z6;
                        g8 g8Var11117 = g8VarG;
                        e eVar11118 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111111119 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar11118, function1111111119, function1111111118, z111113, g8Var11117, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar11118;
                        function8 = function1111111119;
                        function9 = function1111111118;
                        z8 = z111113;
                        g8Var2 = g8Var11117;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function11111111110 = function7;
                    boolean z111114 = z6;
                    g8 g8Var11118 = g8VarG;
                    e eVar11119 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function11111111111 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar11119, function11111111111, function11111111110, z111114, g8Var11118, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar11119;
                    function8 = function11111111111;
                    function9 = function11111111110;
                    z8 = z111114;
                    g8Var2 = g8Var11118;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function11111111112 = function7;
                    boolean z111115 = z6;
                    g8 g8Var11119 = g8VarG;
                    e eVar111110 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function11111111113 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar111110, function11111111113, function11111111112, z111115, g8Var11119, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar111110;
                    function8 = function11111111113;
                    function9 = function11111111112;
                    z8 = z111115;
                    g8Var2 = g8Var11119;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function11111111114 = function7;
                boolean z111116 = z6;
                g8 g8Var111110 = g8VarG;
                e eVar111111 = eVar2;
                Function2<? super m, ? super Integer, Unit> function11111111115 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar111111, function11111111115, function11111111114, z111116, g8Var111110, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar111111;
                function8 = function11111111115;
                function9 = function11111111114;
                z8 = z111116;
                g8Var2 = g8Var111110;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function6 = function3;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                function7 = function4;
                if (mVarA.P(function7)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        g8VarG = g8Var;
                        if (mVarA.changed(g8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        g8VarG = g8Var;
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            } else {
                                if (i21 != 0) {
                                    eVar2 = e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    g8VarG = f8.f13232a.g(mVarA, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    s2VarC = f8.f13232a.c();
                                } else {
                                    s2VarC = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                s2Var3 = s2VarC;
                            }
                            Function2<? super m, ? super Integer, Unit> function11111111116 = function7;
                            boolean z111117 = z6;
                            g8 g8Var111111 = g8VarG;
                            e eVar111112 = eVar2;
                            Function2<? super m, ? super Integer, Unit> function11111111117 = function6;
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            mVar3 = mVarA;
                            k8.i(function5, function1, eVar111112, function11111111117, function11111111116, z111117, g8Var111111, s2Var3, mVar5, mVar3, i20 & 268435454);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar111112;
                            function8 = function11111111117;
                            function9 = function11111111116;
                            z8 = z111117;
                            g8Var2 = g8Var111111;
                            s2Var2 = s2Var3;
                            mVar4 = mVar5;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            function8 = function6;
                            function9 = function7;
                            z8 = z6;
                            g8Var2 = g8VarG;
                            s2Var2 = s2Var;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function11111111118 = function7;
                        boolean z111118 = z6;
                        g8 g8Var111112 = g8VarG;
                        e eVar111113 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function11111111119 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar111113, function11111111119, function11111111118, z111118, g8Var111112, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar111113;
                        function8 = function11111111119;
                        function9 = function11111111118;
                        z8 = z111118;
                        g8Var2 = g8Var111112;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111111111110 = function7;
                        boolean z111119 = z6;
                        g8 g8Var111113 = g8VarG;
                        e eVar111114 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111111111111 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar111114, function111111111111, function111111111110, z111119, g8Var111113, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar111114;
                        function8 = function111111111111;
                        function9 = function111111111110;
                        z8 = z111119;
                        g8Var2 = g8Var111113;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function111111111112 = function7;
                    boolean z1111110 = z6;
                    g8 g8Var111114 = g8VarG;
                    e eVar111115 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function111111111113 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar111115, function111111111113, function111111111112, z1111110, g8Var111114, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar111115;
                    function8 = function111111111113;
                    function9 = function111111111112;
                    z8 = z1111110;
                    g8Var2 = g8Var111114;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z6 = z5;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    g8VarG = g8Var;
                    if (mVarA.changed(g8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i8 |= i22;
            } else {
                g8VarG = g8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function111111111114 = function7;
                        boolean z1111111 = z6;
                        g8 g8Var111115 = g8VarG;
                        e eVar111116 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function111111111115 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar111116, function111111111115, function111111111114, z1111111, g8Var111115, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar111116;
                        function8 = function111111111115;
                        function9 = function111111111114;
                        z8 = z1111111;
                        g8Var2 = g8Var111115;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function111111111116 = function7;
                    boolean z1111112 = z6;
                    g8 g8Var111116 = g8VarG;
                    e eVar111117 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function111111111117 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar111117, function111111111117, function111111111116, z1111112, g8Var111116, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar111117;
                    function8 = function111111111117;
                    function9 = function111111111116;
                    z8 = z1111112;
                    g8Var2 = g8Var111116;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function111111111118 = function7;
                    boolean z1111113 = z6;
                    g8 g8Var111117 = g8VarG;
                    e eVar111118 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function111111111119 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar111118, function111111111119, function111111111118, z1111113, g8Var111117, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar111118;
                    function8 = function111111111119;
                    function9 = function111111111118;
                    z8 = z1111113;
                    g8Var2 = g8Var111117;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function1111111111110 = function7;
                boolean z1111114 = z6;
                g8 g8Var111118 = g8VarG;
                e eVar111119 = eVar2;
                Function2<? super m, ? super Integer, Unit> function1111111111111 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar111119, function1111111111111, function1111111111110, z1111114, g8Var111118, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar111119;
                function8 = function1111111111111;
                function9 = function1111111111110;
                z8 = z1111114;
                g8Var2 = g8Var111118;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function7 = function4;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    g8VarG = g8Var;
                    if (mVarA.changed(g8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    g8VarG = g8Var;
                }
                i8 |= i22;
            } else {
                g8VarG = g8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        } else {
                            if (i21 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                g8VarG = f8.f13232a.g(mVarA, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                s2VarC = f8.f13232a.c();
                            } else {
                                s2VarC = s2Var;
                            }
                            if (i17 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            s2Var3 = s2VarC;
                        }
                        Function2<? super m, ? super Integer, Unit> function1111111111112 = function7;
                        boolean z1111115 = z6;
                        g8 g8Var111119 = g8VarG;
                        e eVar1111110 = eVar2;
                        Function2<? super m, ? super Integer, Unit> function1111111111113 = function6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        mVar3 = mVarA;
                        k8.i(function5, function1, eVar1111110, function1111111111113, function1111111111112, z1111115, g8Var111119, s2Var3, mVar5, mVar3, i20 & 268435454);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar1111110;
                        function8 = function1111111111113;
                        function9 = function1111111111112;
                        z8 = z1111115;
                        g8Var2 = g8Var111119;
                        s2Var2 = s2Var3;
                        mVar4 = mVar5;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        function8 = function6;
                        function9 = function7;
                        z8 = z6;
                        g8Var2 = g8VarG;
                        s2Var2 = s2Var;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function1111111111114 = function7;
                    boolean z1111116 = z6;
                    g8 g8Var1111110 = g8VarG;
                    e eVar1111111 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function1111111111115 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1111111, function1111111111115, function1111111111114, z1111116, g8Var1111110, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1111111;
                    function8 = function1111111111115;
                    function9 = function1111111111114;
                    z8 = z1111116;
                    g8Var2 = g8Var1111110;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function1111111111116 = function7;
                    boolean z1111117 = z6;
                    g8 g8Var1111111 = g8VarG;
                    e eVar1111112 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function1111111111117 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1111112, function1111111111117, function1111111111116, z1111117, g8Var1111111, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1111112;
                    function8 = function1111111111117;
                    function9 = function1111111111116;
                    z8 = z1111117;
                    g8Var2 = g8Var1111111;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function1111111111118 = function7;
                boolean z1111118 = z6;
                g8 g8Var1111112 = g8VarG;
                e eVar1111113 = eVar2;
                Function2<? super m, ? super Integer, Unit> function1111111111119 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar1111113, function1111111111119, function1111111111118, z1111118, g8Var1111112, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar1111113;
                function8 = function1111111111119;
                function9 = function1111111111118;
                z8 = z1111118;
                g8Var2 = g8Var1111112;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z6 = z5;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                g8VarG = g8Var;
                if (mVarA.changed(g8VarG)) {
                }
                i8 |= i22;
            } else {
                g8VarG = g8Var;
            }
            i8 |= i22;
        } else {
            g8VarG = g8Var;
        }
        i15 = i7 & 128;
        if (i15 != 0) {
            if ((i6 & 12582912) == 0) {
                if (mVarA.changed(s2Var)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    } else {
                        if (i21 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            g8VarG = f8.f13232a.g(mVarA, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            s2VarC = f8.f13232a.c();
                        } else {
                            s2VarC = s2Var;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        s2Var3 = s2VarC;
                    }
                    Function2<? super m, ? super Integer, Unit> function11111111111110 = function7;
                    boolean z1111119 = z6;
                    g8 g8Var1111113 = g8VarG;
                    e eVar1111114 = eVar2;
                    Function2<? super m, ? super Integer, Unit> function11111111111111 = function6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    mVar3 = mVarA;
                    k8.i(function5, function1, eVar1111114, function11111111111111, function11111111111110, z1111119, g8Var1111113, s2Var3, mVar5, mVar3, i20 & 268435454);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar1111114;
                    function8 = function11111111111111;
                    function9 = function11111111111110;
                    z8 = z1111119;
                    g8Var2 = g8Var1111113;
                    s2Var2 = s2Var3;
                    mVar4 = mVar5;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    function8 = function6;
                    function9 = function7;
                    z8 = z6;
                    g8Var2 = g8VarG;
                    s2Var2 = s2Var;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function11111111111112 = function7;
                boolean z11111110 = z6;
                g8 g8Var1111114 = g8VarG;
                e eVar1111115 = eVar2;
                Function2<? super m, ? super Integer, Unit> function11111111111113 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar1111115, function11111111111113, function11111111111112, z11111110, g8Var1111114, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar1111115;
                function8 = function11111111111113;
                function9 = function11111111111112;
                z8 = z11111110;
                g8Var2 = g8Var1111114;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        i17 = i7 & 256;
        if (i17 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.changed(mVar)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                } else {
                    if (i21 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        g8VarG = f8.f13232a.g(mVarA, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        s2VarC = f8.f13232a.c();
                    } else {
                        s2VarC = s2Var;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    s2Var3 = s2VarC;
                }
                Function2<? super m, ? super Integer, Unit> function11111111111114 = function7;
                boolean z11111111 = z6;
                g8 g8Var1111115 = g8VarG;
                e eVar1111116 = eVar2;
                Function2<? super m, ? super Integer, Unit> function11111111111115 = function6;
                mVarA.H();
                if (w.P()) {
                    w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                mVar3 = mVarA;
                k8.i(function5, function1, eVar1111116, function11111111111115, function11111111111114, z11111111, g8Var1111115, s2Var3, mVar5, mVar3, i20 & 268435454);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar1111116;
                function8 = function11111111111115;
                function9 = function11111111111114;
                z8 = z11111111;
                g8Var2 = g8Var1111115;
                s2Var2 = s2Var3;
                mVar4 = mVar5;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                function8 = function6;
                function9 = function7;
                z8 = z6;
                g8Var2 = g8VarG;
                s2Var2 = s2Var;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i19 = i8;
        if ((i8 & 38347923) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i19 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i21 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function6 = null;
                }
                if (i11 != 0) {
                    function7 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((i7 & 64) != 0) {
                    i20 = i19 & (-3670017);
                    g8VarG = f8.f13232a.g(mVarA, 6);
                } else {
                    i20 = i19;
                }
                if (i15 != 0) {
                    s2VarC = f8.f13232a.c();
                } else {
                    s2VarC = s2Var;
                }
                if (i17 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                s2Var3 = s2VarC;
            } else {
                if (i21 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function6 = null;
                }
                if (i11 != 0) {
                    function7 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((i7 & 64) != 0) {
                    i20 = i19 & (-3670017);
                    g8VarG = f8.f13232a.g(mVarA, 6);
                } else {
                    i20 = i19;
                }
                if (i15 != 0) {
                    s2VarC = f8.f13232a.c();
                } else {
                    s2VarC = s2Var;
                }
                if (i17 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                s2Var3 = s2VarC;
            }
            Function2<? super m, ? super Integer, Unit> function11111111111116 = function7;
            boolean z11111112 = z6;
            g8 g8Var1111116 = g8VarG;
            e eVar1111117 = eVar2;
            Function2<? super m, ? super Integer, Unit> function11111111111117 = function6;
            mVarA.H();
            if (w.P()) {
                w.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
            }
            mVar3 = mVarA;
            k8.i(function5, function1, eVar1111117, function11111111111117, function11111111111116, z11111112, g8Var1111116, s2Var3, mVar5, mVar3, i20 & 268435454);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar1111117;
            function8 = function11111111111117;
            function9 = function11111111111116;
            z8 = z11111112;
            g8Var2 = g8Var1111116;
            s2Var2 = s2Var3;
            mVar4 = mVar5;
        } else {
            mVar3 = mVarA;
            mVar3.n();
            mVar4 = mVar;
            eVar3 = eVar2;
            function8 = function6;
            function9 = function7;
            z8 = z6;
            g8Var2 = g8VarG;
            s2Var2 = s2Var;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.l
                public final Object invoke(Object obj, Object obj2) {
                    return o.f(function2, function0, eVar3, function8, function9, z8, g8Var2, s2Var2, mVar4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, Function0 function0, e eVar, Function2 function3, Function2 function4, boolean z5, g8 g8Var, s2 s2Var, f0.m mVar, int i6, int i7, m mVar2, int i8) {
        e(function2, function0, eVar, function3, function4, z5, g8Var, s2Var, mVar, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(b2 b2Var, p pVar, p pVar2) {
        b2Var.setValue(f2.b(k8.l(pVar, pVar2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(boolean z5, Function0 function0, e eVar, long j6, w2 w2Var, r rVar, x1 x1Var, long j7, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, int i7, int i8, m mVar, int i9) {
        d(z5, function0, eVar, j6, w2Var, rVar, x1Var, j7, f6, f7, borderStroke, function3, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }
}
