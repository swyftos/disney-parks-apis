package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.window.b;
import androidx.compose.ui.window.r;
import com.baidu.location.LocationConst;
import e0.m;
import h1.DropdownMenuPositionProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.o1;
import s1.v;
import u3.h;
import u3.j;
import u3.p;
import z.a1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u009a\u0001\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0083\u0001\u0010'\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0007¢\u0006\u0004\b'\u0010(\"\u001a\u0010-\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Lu3/j;", "offset", "Landroidx/compose/foundation/v2;", "scrollState", "Landroidx/compose/ui/window/r;", "properties", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lu3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/v2;Landroidx/compose/ui/window/r;Landroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Lg1/b8;", "colors", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Le0/m;", "interactionSource", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLg1/b8;Landroidx/compose/foundation/layout/r2;Le0/m;Landroidx/compose/runtime/Composer;II)V", "a", "Landroidx/compose/ui/window/r;", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/r;", "DefaultMenuProperties", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,195:1\n113#2:196\n188#2:197\n113#2:220\n188#2:221\n113#2:225\n188#2:226\n53#3,3:198\n53#3,3:222\n53#3,3:227\n1282#4,6:201\n1282#4,6:207\n1282#4,6:214\n75#5:213\n*S KotlinDebug\n*F\n+ 1 AndroidMenu.android.kt\nandroidx/compose/material3/AndroidMenu_androidKt\n*L\n178#1:196\n177#1:197\n119#1:220\n119#1:221\n155#1:225\n155#1:226\n177#1:198,3\n119#1:222,3\n155#1:227,3\n56#1:201,6\n60#1:207,6\n63#1:214,6\n61#1:213\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f14301a = new r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f14302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f14303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o1<f2> f14304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v2 f14305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1 f14306e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f14307f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f14308g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f14309h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ BorderStroke f14310i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f14311j;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, a1<Boolean> a1Var, o1<f2> o1Var, v2 v2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f14302a = modifier;
            this.f14303b = a1Var;
            this.f14304c = o1Var;
            this.f14305d = v2Var;
            this.f14306e = x1Var;
            this.f14307f = j6;
            this.f14308g = f6;
            this.f14309h = f7;
            this.f14310i = borderStroke;
            this.f14311j = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-917492520, i6, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
            }
            f8.d(this.f14302a, this.f14303b, this.f14304c, this.f14305d, this.f14306e, this.f14307f, this.f14308g, this.f14309h, this.f14310i, this.f14311j, composer, (a1.f24045d << 3) | 384);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void d(final boolean z6, final Function0<Unit> function0, Modifier modifier, long j6, v2 v2Var, r rVar, x1 x1Var, long j7, float f6, float f7, BorderStroke borderStroke, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        Function0<Unit> function1;
        int i10;
        Modifier modifier2;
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
        boolean z7;
        Composer composer2;
        final v2 v2Var2;
        final float f8;
        final long j8;
        final Modifier modifier3;
        final x1 x1Var3;
        final long j9;
        final float f9;
        final BorderStroke borderStroke2;
        final r rVar3;
        d3 d3VarF;
        Modifier modifier4;
        v2 v2VarD;
        x1 x1VarE;
        long jA;
        float f10;
        float fD;
        BorderStroke borderStroke3;
        float f11;
        v2 v2Var3;
        x1 x1Var4;
        float f12;
        long j10;
        Modifier modifier5;
        Object objO;
        Composer.Companion companion;
        a1 a1Var;
        Object objO2;
        final o1 o1Var;
        u3.d dVar;
        boolean z8;
        boolean zChanged;
        Object objO3;
        int i26;
        int i27;
        Composer composerD = composer.D(1725609375);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i9 |= composerD.R(function1) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i6 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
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
                        if (composerD.A(jB)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 24576) != 0) {
                    i9 |= ((i8 & 16) == 0 || !composerD.changed(v2Var)) ? 8192 : 16384;
                }
                i15 = i8 & 32;
                if (i15 != 0) {
                    i9 |= 196608;
                    rVar2 = rVar;
                } else {
                    rVar2 = rVar;
                    if ((i6 & 196608) == 0) {
                        if (composerD.changed(rVar2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i9 |= i16;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    x1Var2 = x1Var;
                    if ((i8 & 64) == 0 || !composerD.changed(x1Var2)) {
                        i27 = 524288;
                    } else {
                        i27 = 1048576;
                    }
                    i9 |= i27;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i8 & 128) == 0 || !composerD.A(j7)) {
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
                    if (composerD.x(f6)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i9 |= i18;
                }
                i19 = i8 & 512;
                if (i19 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.x(f7)) {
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
                        if (composerD.changed(borderStroke)) {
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
                        if (composerD.R(function3)) {
                            i24 = i13;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i9 & 306783379) == 306783378 || (i25 & 19) != 18) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i12 != 0) {
                                float f13 = 0;
                                jB = j.b((((long) Float.floatToRawIntBits(h.h(f13))) << i13) | (((long) Float.floatToRawIntBits(h.h(f13))) & 4294967295L));
                            }
                            if ((i8 & 16) != 0) {
                                v2VarD = k2.d(0, composerD, 0, 1);
                                i9 &= -57345;
                            } else {
                                v2VarD = v2Var;
                            }
                            if (i15 != 0) {
                                rVar2 = f14301a;
                            }
                            if ((i8 & 64) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -3670017;
                            } else {
                                x1VarE = x1Var2;
                            }
                            if ((i8 & 128) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -29360129;
                            } else {
                                jA = j7;
                            }
                            if (i17 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i19 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i21 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            f11 = f10;
                            v2Var3 = v2VarD;
                            x1Var4 = x1VarE;
                            f12 = fD;
                            j10 = jA;
                            modifier5 = modifier4;
                        } else {
                            composerD.r();
                            if ((i8 & 16) != 0) {
                                i9 &= -57345;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                            }
                            if ((i8 & 128) != 0) {
                                i9 &= -29360129;
                            }
                            v2Var3 = v2Var;
                            j10 = j7;
                            f11 = f6;
                            f12 = f7;
                            borderStroke3 = borderStroke;
                            modifier5 = modifier2;
                            x1Var4 = x1Var2;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = new a1(Boolean.FALSE);
                            composerD.I(objO);
                        }
                        a1Var = (a1) objO;
                        a1Var.h(Boolean.valueOf(z6));
                        if (!((Boolean) a1Var.a()).booleanValue() || ((Boolean) a1Var.b()).booleanValue()) {
                            composerD.v(1165905588);
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO2);
                            }
                            o1Var = (o1) objO2;
                            dVar = (u3.d) composerD.p(g1.f());
                            if ((i9 & 7168) == 2048) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            zChanged = z8 | composerD.changed(dVar);
                            objO3 = composerD.O();
                            if (zChanged || objO3 == companion.a()) {
                                objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.g(o1Var, (p) obj, (p) obj2);
                                    }
                                }, 4, null);
                                composerD.I(objO3);
                            }
                            b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(1166965571);
                            composerD.t();
                            composer2 = composerD;
                        }
                        if (d.P()) {
                            d.X();
                        }
                        j8 = jB;
                        modifier3 = modifier5;
                        v2Var2 = v2Var3;
                        x1Var3 = x1Var4;
                        j9 = j10;
                        f9 = f11;
                        f8 = f12;
                        borderStroke2 = borderStroke3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        v2Var2 = v2Var;
                        f8 = f7;
                        j8 = jB;
                        modifier3 = modifier2;
                        x1Var3 = x1Var2;
                        j9 = j7;
                        f9 = f6;
                        borderStroke2 = borderStroke;
                    }
                    rVar3 = rVar2;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.n
                            public final Object invoke(Object obj, Object obj2) {
                                return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i21 = i8 & 1024;
                if (i21 != 0) {
                    i22 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.changed(borderStroke)) {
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
                    if (composerD.R(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f14 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f14))) << i13) | (((long) Float.floatToRawIntBits(h.h(f14))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f15 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f15))) << i13) | (((long) Float.floatToRawIntBits(h.h(f15))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = new a1(Boolean.FALSE);
                        composerD.I(objO);
                    }
                    a1Var = (a1) objO;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (d.P()) {
                        d.X();
                    }
                    j8 = jB;
                    modifier3 = modifier5;
                    v2Var2 = v2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    v2Var2 = v2Var;
                    f8 = f7;
                    j8 = jB;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            modifier2 = modifier;
            i12 = i8 & 8;
            if (i12 != 0) {
                i9 |= 3072;
                jB = j6;
                i13 = 32;
            } else {
                jB = j6;
                i13 = 32;
                if ((i6 & 3072) == 0) {
                    if (composerD.A(jB)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 24576) != 0) {
                i9 |= ((i8 & 16) == 0 || !composerD.changed(v2Var)) ? 8192 : 16384;
            }
            i15 = i8 & 32;
            if (i15 != 0) {
                i9 |= 196608;
                rVar2 = rVar;
            } else {
                rVar2 = rVar;
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(rVar2)) {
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
                if (composerD.x(f6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            i19 = i8 & 512;
            if (i19 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.x(f7)) {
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
                    if (composerD.changed(borderStroke)) {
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
                    if (composerD.R(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f16 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f16))) << i13) | (((long) Float.floatToRawIntBits(h.h(f16))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f17 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f17))) << i13) | (((long) Float.floatToRawIntBits(h.h(f17))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = new a1(Boolean.FALSE);
                        composerD.I(objO);
                    }
                    a1Var = (a1) objO;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (d.P()) {
                        d.X();
                    }
                    j8 = jB;
                    modifier3 = modifier5;
                    v2Var2 = v2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    v2Var2 = v2Var;
                    f8 = f7;
                    j8 = jB;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i21 = i8 & 1024;
            if (i21 != 0) {
                i22 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(borderStroke)) {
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
                if (composerD.R(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f18 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f18))) << i13) | (((long) Float.floatToRawIntBits(h.h(f18))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f19 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f19))) << i13) | (((long) Float.floatToRawIntBits(h.h(f19))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new a1(Boolean.FALSE);
                    composerD.I(objO);
                }
                a1Var = (a1) objO;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (d.P()) {
                    d.X();
                }
                j8 = jB;
                modifier3 = modifier5;
                v2Var2 = v2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                composer2 = composerD;
                composer2.r();
                v2Var2 = v2Var;
                f8 = f7;
                j8 = jB;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function1 = function0;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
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
                    if (composerD.A(jB)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 24576) != 0) {
                i9 |= ((i8 & 16) == 0 || !composerD.changed(v2Var)) ? 8192 : 16384;
            }
            i15 = i8 & 32;
            if (i15 != 0) {
                i9 |= 196608;
                rVar2 = rVar;
            } else {
                rVar2 = rVar;
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(rVar2)) {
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
                if (composerD.x(f6)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i9 |= i18;
            }
            i19 = i8 & 512;
            if (i19 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.x(f7)) {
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
                    if (composerD.changed(borderStroke)) {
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
                    if (composerD.R(function3)) {
                        i24 = i13;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerD.g(z7, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f110 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f110))) << i13) | (((long) Float.floatToRawIntBits(h.h(f110))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            float f111 = 0;
                            jB = j.b((((long) Float.floatToRawIntBits(h.h(f111))) << i13) | (((long) Float.floatToRawIntBits(h.h(f111))) & 4294967295L));
                        }
                        if ((i8 & 16) != 0) {
                            v2VarD = k2.d(0, composerD, 0, 1);
                            i9 &= -57345;
                        } else {
                            v2VarD = v2Var;
                        }
                        if (i15 != 0) {
                            rVar2 = f14301a;
                        }
                        if ((i8 & 64) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -3670017;
                        } else {
                            x1VarE = x1Var2;
                        }
                        if ((i8 & 128) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -29360129;
                        } else {
                            jA = j7;
                        }
                        if (i17 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i19 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i21 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        f11 = f10;
                        v2Var3 = v2VarD;
                        x1Var4 = x1VarE;
                        f12 = fD;
                        j10 = jA;
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = new a1(Boolean.FALSE);
                        composerD.I(objO);
                    }
                    a1Var = (a1) objO;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(1165905588);
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (o1) objO2;
                        dVar = (u3.d) composerD.p(g1.f());
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = z8 | composerD.changed(dVar);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.g(o1Var, (p) obj, (p) obj2);
                                }
                            }, 4, null);
                            composerD.I(objO3);
                        }
                        b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (d.P()) {
                        d.X();
                    }
                    j8 = jB;
                    modifier3 = modifier5;
                    v2Var2 = v2Var3;
                    x1Var3 = x1Var4;
                    j9 = j10;
                    f9 = f11;
                    f8 = f12;
                    borderStroke2 = borderStroke3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    v2Var2 = v2Var;
                    f8 = f7;
                    j8 = jB;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    j9 = j7;
                    f9 = f6;
                    borderStroke2 = borderStroke;
                }
                rVar3 = rVar2;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.n
                        public final Object invoke(Object obj, Object obj2) {
                            return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i21 = i8 & 1024;
            if (i21 != 0) {
                i22 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.changed(borderStroke)) {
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
                if (composerD.R(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f112 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f112))) << i13) | (((long) Float.floatToRawIntBits(h.h(f112))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f113 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f113))) << i13) | (((long) Float.floatToRawIntBits(h.h(f113))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new a1(Boolean.FALSE);
                    composerD.I(objO);
                }
                a1Var = (a1) objO;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (d.P()) {
                    d.X();
                }
                j8 = jB;
                modifier3 = modifier5;
                v2Var2 = v2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                composer2 = composerD;
                composer2.r();
                v2Var2 = v2Var;
                f8 = f7;
                j8 = jB;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        modifier2 = modifier;
        i12 = i8 & 8;
        if (i12 != 0) {
            i9 |= 3072;
            jB = j6;
            i13 = 32;
        } else {
            jB = j6;
            i13 = 32;
            if ((i6 & 3072) == 0) {
                if (composerD.A(jB)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i9 |= i14;
            }
        }
        if ((i6 & 24576) != 0) {
            i9 |= ((i8 & 16) == 0 || !composerD.changed(v2Var)) ? 8192 : 16384;
        }
        i15 = i8 & 32;
        if (i15 != 0) {
            i9 |= 196608;
            rVar2 = rVar;
        } else {
            rVar2 = rVar;
            if ((i6 & 196608) == 0) {
                if (composerD.changed(rVar2)) {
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
            if (composerD.x(f6)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i9 |= i18;
        }
        i19 = i8 & 512;
        if (i19 != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.x(f7)) {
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
                if (composerD.changed(borderStroke)) {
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
                if (composerD.R(function3)) {
                    i24 = i13;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerD.g(z7, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f114 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f114))) << i13) | (((long) Float.floatToRawIntBits(h.h(f114))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        float f115 = 0;
                        jB = j.b((((long) Float.floatToRawIntBits(h.h(f115))) << i13) | (((long) Float.floatToRawIntBits(h.h(f115))) & 4294967295L));
                    }
                    if ((i8 & 16) != 0) {
                        v2VarD = k2.d(0, composerD, 0, 1);
                        i9 &= -57345;
                    } else {
                        v2VarD = v2Var;
                    }
                    if (i15 != 0) {
                        rVar2 = f14301a;
                    }
                    if ((i8 & 64) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -3670017;
                    } else {
                        x1VarE = x1Var2;
                    }
                    if ((i8 & 128) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -29360129;
                    } else {
                        jA = j7;
                    }
                    if (i17 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i19 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i21 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    f11 = f10;
                    v2Var3 = v2VarD;
                    x1Var4 = x1VarE;
                    f12 = fD;
                    j10 = jA;
                    modifier5 = modifier4;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new a1(Boolean.FALSE);
                    composerD.I(objO);
                }
                a1Var = (a1) objO;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(1165905588);
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (o1) objO2;
                    dVar = (u3.d) composerD.p(g1.f());
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = z8 | composerD.changed(dVar);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                            public final Object invoke(Object obj, Object obj2) {
                                return o.g(o1Var, (p) obj, (p) obj2);
                            }
                        }, 4, null);
                        composerD.I(objO3);
                    }
                    b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (d.P()) {
                    d.X();
                }
                j8 = jB;
                modifier3 = modifier5;
                v2Var2 = v2Var3;
                x1Var3 = x1Var4;
                j9 = j10;
                f9 = f11;
                f8 = f12;
                borderStroke2 = borderStroke3;
            } else {
                composer2 = composerD;
                composer2.r();
                v2Var2 = v2Var;
                f8 = f7;
                j8 = jB;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                j9 = j7;
                f9 = f6;
                borderStroke2 = borderStroke;
            }
            rVar3 = rVar2;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.n
                    public final Object invoke(Object obj, Object obj2) {
                        return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        i21 = i8 & 1024;
        if (i21 != 0) {
            i22 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (composerD.changed(borderStroke)) {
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
            if (composerD.R(function3)) {
                i24 = i13;
            } else {
                i24 = 16;
            }
            i22 |= i24;
        }
        i25 = i22;
        if ((i9 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (composerD.g(z7, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    float f116 = 0;
                    jB = j.b((((long) Float.floatToRawIntBits(h.h(f116))) << i13) | (((long) Float.floatToRawIntBits(h.h(f116))) & 4294967295L));
                }
                if ((i8 & 16) != 0) {
                    v2VarD = k2.d(0, composerD, 0, 1);
                    i9 &= -57345;
                } else {
                    v2VarD = v2Var;
                }
                if (i15 != 0) {
                    rVar2 = f14301a;
                }
                if ((i8 & 64) != 0) {
                    x1VarE = a8.f12634a.e(composerD, 6);
                    i9 &= -3670017;
                } else {
                    x1VarE = x1Var2;
                }
                if ((i8 & 128) != 0) {
                    jA = a8.f12634a.a(composerD, 6);
                    i9 &= -29360129;
                } else {
                    jA = j7;
                }
                if (i17 != 0) {
                    f10 = a8.f12634a.f();
                } else {
                    f10 = f6;
                }
                if (i19 != 0) {
                    fD = a8.f12634a.d();
                } else {
                    fD = f7;
                }
                if (i21 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                f11 = f10;
                v2Var3 = v2VarD;
                x1Var4 = x1VarE;
                f12 = fD;
                j10 = jA;
                modifier5 = modifier4;
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    float f117 = 0;
                    jB = j.b((((long) Float.floatToRawIntBits(h.h(f117))) << i13) | (((long) Float.floatToRawIntBits(h.h(f117))) & 4294967295L));
                }
                if ((i8 & 16) != 0) {
                    v2VarD = k2.d(0, composerD, 0, 1);
                    i9 &= -57345;
                } else {
                    v2VarD = v2Var;
                }
                if (i15 != 0) {
                    rVar2 = f14301a;
                }
                if ((i8 & 64) != 0) {
                    x1VarE = a8.f12634a.e(composerD, 6);
                    i9 &= -3670017;
                } else {
                    x1VarE = x1Var2;
                }
                if ((i8 & 128) != 0) {
                    jA = a8.f12634a.a(composerD, 6);
                    i9 &= -29360129;
                } else {
                    jA = j7;
                }
                if (i17 != 0) {
                    f10 = a8.f12634a.f();
                } else {
                    f10 = f6;
                }
                if (i19 != 0) {
                    fD = a8.f12634a.d();
                } else {
                    fD = f7;
                }
                if (i21 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                f11 = f10;
                v2Var3 = v2VarD;
                x1Var4 = x1VarE;
                f12 = fD;
                j10 = jA;
                modifier5 = modifier4;
            }
            composerD.J();
            if (d.P()) {
                d.Y(1725609375, i9, i25, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)");
            }
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new a1(Boolean.FALSE);
                composerD.I(objO);
            }
            a1Var = (a1) objO;
            a1Var.h(Boolean.valueOf(z6));
            if (((Boolean) a1Var.a()).booleanValue()) {
                composerD.v(1165905588);
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (o1) objO2;
                dVar = (u3.d) composerD.p(g1.f());
                if ((i9 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = z8 | composerD.changed(dVar);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(o1Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(o1Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    composerD.I(objO3);
                }
                b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                composer2 = composerD;
                composer2.t();
            } else {
                composerD.v(1165905588);
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (o1) objO2;
                dVar = (u3.d) composerD.p(g1.f());
                if ((i9 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = z8 | composerD.changed(dVar);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(o1Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new DropdownMenuPositionProvider(jB, dVar, 0, new Function2() { // from class: g1.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.g(o1Var, (p) obj, (p) obj2);
                        }
                    }, 4, null);
                    composerD.I(objO3);
                }
                b.a((DropdownMenuPositionProvider) objO3, function1, rVar2, v.e(-917492520, true, new a(modifier5, a1Var, o1Var, v2Var3, x1Var4, j10, f11, f12, borderStroke3, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072 | ((i9 >> 9) & 896), 0);
                composer2 = composerD;
                composer2.t();
            }
            if (d.P()) {
                d.X();
            }
            j8 = jB;
            modifier3 = modifier5;
            v2Var2 = v2Var3;
            x1Var3 = x1Var4;
            j9 = j10;
            f9 = f11;
            f8 = f12;
            borderStroke2 = borderStroke3;
        } else {
            composer2 = composerD;
            composer2.r();
            v2Var2 = v2Var;
            f8 = f7;
            j8 = jB;
            modifier3 = modifier2;
            x1Var3 = x1Var2;
            j9 = j7;
            f9 = f6;
            borderStroke2 = borderStroke;
        }
        rVar3 = rVar2;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.n
                public final Object invoke(Object obj, Object obj2) {
                    return o.h(z6, function0, modifier3, j8, v2Var2, rVar3, x1Var3, j9, f9, f8, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void e(final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, boolean z6, b8 b8Var, r2 r2Var, m mVar, Composer composer, final int i6, final int i7) {
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i8;
        Function0<Unit> function1;
        Modifier modifier2;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i10;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i12;
        int i13;
        boolean z7;
        int i14;
        b8 b8VarG;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z8;
        Composer composer2;
        final m mVar2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final boolean z9;
        final b8 b8Var2;
        final r2 r2Var2;
        d3 d3VarF;
        int i20;
        r2 r2VarC;
        m mVar3;
        r2 r2Var3;
        Composer composerD = composer.D(-532959117);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i6 & 6) == 0) {
                i8 = (composerD.R(function5) ? 4 : 2) | i6;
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
                i8 |= composerD.R(function1) ? 32 : 16;
            }
        }
        int i21 = i7 & 4;
        if (i21 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function3;
                    if (composerD.R(function6)) {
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
                        if (composerD.R(function7)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 32;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            z7 = z6;
                            if (composerD.w(z7)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        if ((1572864 & i6) == 0) {
                            if ((i7 & 64) == 0) {
                                b8VarG = b8Var;
                                int i22 = composerD.changed(b8VarG) ? 1048576 : 524288;
                                i8 |= i22;
                            } else {
                                b8VarG = b8Var;
                            }
                            i8 |= i22;
                        } else {
                            b8VarG = b8Var;
                        }
                        i15 = i7 & 128;
                        if (i15 != 0) {
                            if ((i6 & 12582912) == 0) {
                                if (composerD.changed(r2Var)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i8 |= i16;
                            }
                            i17 = i7 & 256;
                            if (i17 != 0) {
                                if ((i6 & 100663296) == 0) {
                                    if (composerD.changed(mVar)) {
                                        i18 = 67108864;
                                    } else {
                                        i18 = 33554432;
                                    }
                                    i8 |= i18;
                                }
                                i19 = i8;
                                if ((i8 & 38347923) != 38347922) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (composerD.g(z8, i19 & 1)) {
                                    composerD.S();
                                    if ((i6 & 1) != 0 || composerD.s()) {
                                        if (i21 != 0) {
                                            modifier2 = Modifier.INSTANCE;
                                        }
                                        if (i9 != 0) {
                                            function6 = null;
                                        }
                                        if (i11 != 0) {
                                            function7 = null;
                                        }
                                        if (i13 != 0) {
                                            z7 = true;
                                        }
                                        if ((i7 & 64) != 0) {
                                            i20 = i19 & (-3670017);
                                            b8VarG = a8.f12634a.g(composerD, 6);
                                        } else {
                                            i20 = i19;
                                        }
                                        if (i15 != 0) {
                                            r2VarC = a8.f12634a.c();
                                        } else {
                                            r2VarC = r2Var;
                                        }
                                        if (i17 != 0) {
                                            mVar3 = null;
                                        } else {
                                            mVar3 = mVar;
                                        }
                                        r2Var3 = r2VarC;
                                    } else {
                                        composerD.r();
                                        if ((i7 & 64) != 0) {
                                            i20 = i19 & (-3670017);
                                            r2Var3 = r2Var;
                                            mVar3 = mVar;
                                        } else {
                                            r2Var3 = r2Var;
                                            mVar3 = mVar;
                                            i20 = i19;
                                        }
                                    }
                                    Function2<? super Composer, ? super Integer, Unit> function10 = function7;
                                    boolean z10 = z7;
                                    b8 b8Var3 = b8VarG;
                                    Modifier modifier4 = modifier2;
                                    Function2<? super Composer, ? super Integer, Unit> function11 = function6;
                                    composerD.J();
                                    if (d.P()) {
                                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                    }
                                    composer2 = composerD;
                                    f8.i(function5, function1, modifier4, function11, function10, z10, b8Var3, r2Var3, mVar3, composer2, i20 & 268435454);
                                    if (d.P()) {
                                        d.X();
                                    }
                                    modifier3 = modifier4;
                                    function8 = function11;
                                    function9 = function10;
                                    z9 = z10;
                                    b8Var2 = b8Var3;
                                    r2Var2 = r2Var3;
                                    mVar2 = mVar3;
                                } else {
                                    composer2 = composerD;
                                    composer2.r();
                                    mVar2 = mVar;
                                    modifier3 = modifier2;
                                    function8 = function6;
                                    function9 = function7;
                                    z9 = z7;
                                    b8Var2 = b8VarG;
                                    r2Var2 = r2Var;
                                }
                                d3VarF = composer2.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new Function2() { // from class: g1.l
                                        public final Object invoke(Object obj, Object obj2) {
                                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i8 |= 100663296;
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function12 = function7;
                                boolean z11 = z7;
                                b8 b8Var4 = b8VarG;
                                Modifier modifier5 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function13 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier5, function13, function12, z11, b8Var4, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier5;
                                function8 = function13;
                                function9 = function12;
                                z9 = z11;
                                b8Var2 = b8Var4;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 12582912;
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function14 = function7;
                                boolean z12 = z7;
                                b8 b8Var5 = b8VarG;
                                Modifier modifier6 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function15 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier6, function15, function14, z12, b8Var5, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier6;
                                function8 = function15;
                                function9 = function14;
                                z9 = z12;
                                b8Var2 = b8Var5;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function16 = function7;
                            boolean z13 = z7;
                            b8 b8Var6 = b8VarG;
                            Modifier modifier7 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function17 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier7, function17, function16, z13, b8Var6, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier7;
                            function8 = function17;
                            function9 = function16;
                            z9 = z13;
                            b8Var2 = b8Var6;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    z7 = z6;
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            b8VarG = b8Var;
                            if (composerD.changed(b8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            b8VarG = b8Var;
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.changed(r2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function18 = function7;
                                boolean z14 = z7;
                                b8 b8Var7 = b8VarG;
                                Modifier modifier8 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function19 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier8, function19, function18, z14, b8Var7, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier8;
                                function8 = function19;
                                function9 = function18;
                                z9 = z14;
                                b8Var2 = b8Var7;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function110 = function7;
                            boolean z15 = z7;
                            b8 b8Var8 = b8VarG;
                            Modifier modifier9 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function111 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier9, function111, function110, z15, b8Var8, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier9;
                            function8 = function111;
                            function9 = function110;
                            z9 = z15;
                            b8Var2 = b8Var8;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function112 = function7;
                            boolean z16 = z7;
                            b8 b8Var9 = b8VarG;
                            Modifier modifier10 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function113 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier10, function113, function112, z16, b8Var9, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier10;
                            function8 = function113;
                            function9 = function112;
                            z9 = z16;
                            b8Var2 = b8Var9;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function114 = function7;
                        boolean z17 = z7;
                        b8 b8Var10 = b8VarG;
                        Modifier modifier11 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function115 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11, function115, function114, z17, b8Var10, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11;
                        function8 = function115;
                        function9 = function114;
                        z9 = z17;
                        b8Var2 = b8Var10;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function7 = function4;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            b8VarG = b8Var;
                            if (composerD.changed(b8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            b8VarG = b8Var;
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.changed(r2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function116 = function7;
                                boolean z18 = z7;
                                b8 b8Var11 = b8VarG;
                                Modifier modifier12 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function117 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier12, function117, function116, z18, b8Var11, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier12;
                                function8 = function117;
                                function9 = function116;
                                z9 = z18;
                                b8Var2 = b8Var11;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function118 = function7;
                            boolean z19 = z7;
                            b8 b8Var12 = b8VarG;
                            Modifier modifier13 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function119 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier13, function119, function118, z19, b8Var12, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier13;
                            function8 = function119;
                            function9 = function118;
                            z9 = z19;
                            b8Var2 = b8Var12;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function1110 = function7;
                            boolean z110 = z7;
                            b8 b8Var13 = b8VarG;
                            Modifier modifier14 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function1111 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier14, function1111, function1110, z110, b8Var13, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier14;
                            function8 = function1111;
                            function9 = function1110;
                            z9 = z110;
                            b8Var2 = b8Var13;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1112 = function7;
                        boolean z111 = z7;
                        b8 b8Var14 = b8VarG;
                        Modifier modifier15 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1113 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier15, function1113, function1112, z111, b8Var14, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier15;
                        function8 = function1113;
                        function9 = function1112;
                        z9 = z111;
                        b8Var2 = b8Var14;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z7 = z6;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function1114 = function7;
                            boolean z112 = z7;
                            b8 b8Var15 = b8VarG;
                            Modifier modifier16 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function1115 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier16, function1115, function1114, z112, b8Var15, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier16;
                            function8 = function1115;
                            function9 = function1114;
                            z9 = z112;
                            b8Var2 = b8Var15;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1116 = function7;
                        boolean z113 = z7;
                        b8 b8Var16 = b8VarG;
                        Modifier modifier17 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1117 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier17, function1117, function1116, z113, b8Var16, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier17;
                        function8 = function1117;
                        function9 = function1116;
                        z9 = z113;
                        b8Var2 = b8Var16;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1118 = function7;
                        boolean z114 = z7;
                        b8 b8Var17 = b8VarG;
                        Modifier modifier18 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1119 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier18, function1119, function1118, z114, b8Var17, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier18;
                        function8 = function1119;
                        function9 = function1118;
                        z9 = z114;
                        b8Var2 = b8Var17;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11110 = function7;
                    boolean z115 = z7;
                    b8 b8Var18 = b8VarG;
                    Modifier modifier19 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function11111 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier19, function11111, function11110, z115, b8Var18, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier19;
                    function8 = function11111;
                    function9 = function11110;
                    z9 = z115;
                    b8Var2 = b8Var18;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.R(function7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            b8VarG = b8Var;
                            if (composerD.changed(b8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            b8VarG = b8Var;
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.changed(r2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function11112 = function7;
                                boolean z116 = z7;
                                b8 b8Var19 = b8VarG;
                                Modifier modifier110 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function11113 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier110, function11113, function11112, z116, b8Var19, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier110;
                                function8 = function11113;
                                function9 = function11112;
                                z9 = z116;
                                b8Var2 = b8Var19;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11114 = function7;
                            boolean z117 = z7;
                            b8 b8Var110 = b8VarG;
                            Modifier modifier111 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function11115 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier111, function11115, function11114, z117, b8Var110, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier111;
                            function8 = function11115;
                            function9 = function11114;
                            z9 = z117;
                            b8Var2 = b8Var110;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11116 = function7;
                            boolean z118 = z7;
                            b8 b8Var111 = b8VarG;
                            Modifier modifier112 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function11117 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier112, function11117, function11116, z118, b8Var111, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier112;
                            function8 = function11117;
                            function9 = function11116;
                            z9 = z118;
                            b8Var2 = b8Var111;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function11118 = function7;
                        boolean z119 = z7;
                        b8 b8Var112 = b8VarG;
                        Modifier modifier113 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function11119 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier113, function11119, function11118, z119, b8Var112, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier113;
                        function8 = function11119;
                        function9 = function11118;
                        z9 = z119;
                        b8Var2 = b8Var112;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z7 = z6;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function111110 = function7;
                            boolean z1110 = z7;
                            b8 b8Var113 = b8VarG;
                            Modifier modifier114 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function111111 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier114, function111111, function111110, z1110, b8Var113, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier114;
                            function8 = function111111;
                            function9 = function111110;
                            z9 = z1110;
                            b8Var2 = b8Var113;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111112 = function7;
                        boolean z1111 = z7;
                        b8 b8Var114 = b8VarG;
                        Modifier modifier115 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111113 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier115, function111113, function111112, z1111, b8Var114, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier115;
                        function8 = function111113;
                        function9 = function111112;
                        z9 = z1111;
                        b8Var2 = b8Var114;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111114 = function7;
                        boolean z1112 = z7;
                        b8 b8Var115 = b8VarG;
                        Modifier modifier116 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111115 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier116, function111115, function111114, z1112, b8Var115, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier116;
                        function8 = function111115;
                        function9 = function111114;
                        z9 = z1112;
                        b8Var2 = b8Var115;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111116 = function7;
                    boolean z1113 = z7;
                    b8 b8Var116 = b8VarG;
                    Modifier modifier117 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function111117 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier117, function111117, function111116, z1113, b8Var116, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier117;
                    function8 = function111117;
                    function9 = function111116;
                    z9 = z1113;
                    b8Var2 = b8Var116;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function7 = function4;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function111118 = function7;
                            boolean z1114 = z7;
                            b8 b8Var117 = b8VarG;
                            Modifier modifier118 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function111119 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier118, function111119, function111118, z1114, b8Var117, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier118;
                            function8 = function111119;
                            function9 = function111118;
                            z9 = z1114;
                            b8Var2 = b8Var117;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111110 = function7;
                        boolean z1115 = z7;
                        b8 b8Var118 = b8VarG;
                        Modifier modifier119 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier119, function1111111, function1111110, z1115, b8Var118, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier119;
                        function8 = function1111111;
                        function9 = function1111110;
                        z9 = z1115;
                        b8Var2 = b8Var118;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111112 = function7;
                        boolean z1116 = z7;
                        b8 b8Var119 = b8VarG;
                        Modifier modifier1110 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111113 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier1110, function1111113, function1111112, z1116, b8Var119, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier1110;
                        function8 = function1111113;
                        function9 = function1111112;
                        z9 = z1116;
                        b8Var2 = b8Var119;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111114 = function7;
                    boolean z1117 = z7;
                    b8 b8Var1110 = b8VarG;
                    Modifier modifier1111 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function1111115 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1111, function1111115, function1111114, z1117, b8Var1110, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1111;
                    function8 = function1111115;
                    function9 = function1111114;
                    z9 = z1117;
                    b8Var2 = b8Var1110;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z7 = z6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    b8VarG = b8Var;
                    if (composerD.changed(b8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i8 |= i22;
            } else {
                b8VarG = b8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111116 = function7;
                        boolean z1118 = z7;
                        b8 b8Var1111 = b8VarG;
                        Modifier modifier1112 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111117 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier1112, function1111117, function1111116, z1118, b8Var1111, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier1112;
                        function8 = function1111117;
                        function9 = function1111116;
                        z9 = z1118;
                        b8Var2 = b8Var1111;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111118 = function7;
                    boolean z1119 = z7;
                    b8 b8Var1112 = b8VarG;
                    Modifier modifier1113 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function1111119 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1113, function1111119, function1111118, z1119, b8Var1112, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1113;
                    function8 = function1111119;
                    function9 = function1111118;
                    z9 = z1119;
                    b8Var2 = b8Var1112;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11111110 = function7;
                    boolean z11110 = z7;
                    b8 b8Var1113 = b8VarG;
                    Modifier modifier1114 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1114, function11111111, function11111110, z11110, b8Var1113, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1114;
                    function8 = function11111111;
                    function9 = function11111110;
                    z9 = z11110;
                    b8Var2 = b8Var1113;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function11111112 = function7;
                boolean z11111 = z7;
                b8 b8Var1114 = b8VarG;
                Modifier modifier1115 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function11111113 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier1115, function11111113, function11111112, z11111, b8Var1114, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier1115;
                function8 = function11111113;
                function9 = function11111112;
                z9 = z11111;
                b8Var2 = b8Var1114;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                function6 = function3;
                if (composerD.R(function6)) {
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
                    if (composerD.R(function7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            b8VarG = b8Var;
                            if (composerD.changed(b8VarG)) {
                            }
                            i8 |= i22;
                        } else {
                            b8VarG = b8Var;
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.changed(r2Var)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i8 |= i18;
                            }
                            i19 = i8;
                            if ((i8 & 38347923) != 38347922) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i19 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                } else {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        function6 = null;
                                    }
                                    if (i11 != 0) {
                                        function7 = null;
                                    }
                                    if (i13 != 0) {
                                        z7 = true;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i20 = i19 & (-3670017);
                                        b8VarG = a8.f12634a.g(composerD, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        r2VarC = a8.f12634a.c();
                                    } else {
                                        r2VarC = r2Var;
                                    }
                                    if (i17 != 0) {
                                        mVar3 = null;
                                    } else {
                                        mVar3 = mVar;
                                    }
                                    r2Var3 = r2VarC;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function11111114 = function7;
                                boolean z11112 = z7;
                                b8 b8Var1115 = b8VarG;
                                Modifier modifier1116 = modifier2;
                                Function2<? super Composer, ? super Integer, Unit> function11111115 = function6;
                                composerD.J();
                                if (d.P()) {
                                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                                }
                                composer2 = composerD;
                                f8.i(function5, function1, modifier1116, function11111115, function11111114, z11112, b8Var1115, r2Var3, mVar3, composer2, i20 & 268435454);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier1116;
                                function8 = function11111115;
                                function9 = function11111114;
                                z9 = z11112;
                                b8Var2 = b8Var1115;
                                r2Var2 = r2Var3;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                function8 = function6;
                                function9 = function7;
                                z9 = z7;
                                b8Var2 = b8VarG;
                                r2Var2 = r2Var;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.l
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11111116 = function7;
                            boolean z11113 = z7;
                            b8 b8Var1116 = b8VarG;
                            Modifier modifier1117 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function11111117 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier1117, function11111117, function11111116, z11113, b8Var1116, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier1117;
                            function8 = function11111117;
                            function9 = function11111116;
                            z9 = z11113;
                            b8Var2 = b8Var1116;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11111118 = function7;
                            boolean z11114 = z7;
                            b8 b8Var1117 = b8VarG;
                            Modifier modifier1118 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function11111119 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier1118, function11111119, function11111118, z11114, b8Var1117, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier1118;
                            function8 = function11111119;
                            function9 = function11111118;
                            z9 = z11114;
                            b8Var2 = b8Var1117;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111111110 = function7;
                        boolean z11115 = z7;
                        b8 b8Var1118 = b8VarG;
                        Modifier modifier1119 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier1119, function111111111, function111111110, z11115, b8Var1118, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier1119;
                        function8 = function111111111;
                        function9 = function111111110;
                        z9 = z11115;
                        b8Var2 = b8Var1118;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z7 = z6;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function111111112 = function7;
                            boolean z11116 = z7;
                            b8 b8Var1119 = b8VarG;
                            Modifier modifier11110 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function111111113 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier11110, function111111113, function111111112, z11116, b8Var1119, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier11110;
                            function8 = function111111113;
                            function9 = function111111112;
                            z9 = z11116;
                            b8Var2 = b8Var1119;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111111114 = function7;
                        boolean z11117 = z7;
                        b8 b8Var11110 = b8VarG;
                        Modifier modifier11111 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111111115 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11111, function111111115, function111111114, z11117, b8Var11110, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11111;
                        function8 = function111111115;
                        function9 = function111111114;
                        z9 = z11117;
                        b8Var2 = b8Var11110;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111111116 = function7;
                        boolean z11118 = z7;
                        b8 b8Var11111 = b8VarG;
                        Modifier modifier11112 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111111117 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11112, function111111117, function111111116, z11118, b8Var11111, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11112;
                        function8 = function111111117;
                        function9 = function111111116;
                        z9 = z11118;
                        b8Var2 = b8Var11111;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111111118 = function7;
                    boolean z11119 = z7;
                    b8 b8Var11112 = b8VarG;
                    Modifier modifier11113 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function111111119 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier11113, function111111119, function111111118, z11119, b8Var11112, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier11113;
                    function8 = function111111119;
                    function9 = function111111118;
                    z9 = z11119;
                    b8Var2 = b8Var11112;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function7 = function4;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function1111111110 = function7;
                            boolean z111110 = z7;
                            b8 b8Var11113 = b8VarG;
                            Modifier modifier11114 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier11114, function1111111111, function1111111110, z111110, b8Var11113, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier11114;
                            function8 = function1111111111;
                            function9 = function1111111110;
                            z9 = z111110;
                            b8Var2 = b8Var11113;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111111112 = function7;
                        boolean z111111 = z7;
                        b8 b8Var11114 = b8VarG;
                        Modifier modifier11115 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111113 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11115, function1111111113, function1111111112, z111111, b8Var11114, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11115;
                        function8 = function1111111113;
                        function9 = function1111111112;
                        z9 = z111111;
                        b8Var2 = b8Var11114;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111111114 = function7;
                        boolean z111112 = z7;
                        b8 b8Var11115 = b8VarG;
                        Modifier modifier11116 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111115 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11116, function1111111115, function1111111114, z111112, b8Var11115, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11116;
                        function8 = function1111111115;
                        function9 = function1111111114;
                        z9 = z111112;
                        b8Var2 = b8Var11115;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111111116 = function7;
                    boolean z111113 = z7;
                    b8 b8Var11116 = b8VarG;
                    Modifier modifier11117 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111117 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier11117, function1111111117, function1111111116, z111113, b8Var11116, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier11117;
                    function8 = function1111111117;
                    function9 = function1111111116;
                    z9 = z111113;
                    b8Var2 = b8Var11116;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z7 = z6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    b8VarG = b8Var;
                    if (composerD.changed(b8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i8 |= i22;
            } else {
                b8VarG = b8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111111118 = function7;
                        boolean z111114 = z7;
                        b8 b8Var11117 = b8VarG;
                        Modifier modifier11118 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111119 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier11118, function1111111119, function1111111118, z111114, b8Var11117, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier11118;
                        function8 = function1111111119;
                        function9 = function1111111118;
                        z9 = z111114;
                        b8Var2 = b8Var11117;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11111111110 = function7;
                    boolean z111115 = z7;
                    b8 b8Var11118 = b8VarG;
                    Modifier modifier11119 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier11119, function11111111111, function11111111110, z111115, b8Var11118, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier11119;
                    function8 = function11111111111;
                    function9 = function11111111110;
                    z9 = z111115;
                    b8Var2 = b8Var11118;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11111111112 = function7;
                    boolean z111116 = z7;
                    b8 b8Var11119 = b8VarG;
                    Modifier modifier111110 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111113 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier111110, function11111111113, function11111111112, z111116, b8Var11119, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier111110;
                    function8 = function11111111113;
                    function9 = function11111111112;
                    z9 = z111116;
                    b8Var2 = b8Var11119;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function11111111114 = function7;
                boolean z111117 = z7;
                b8 b8Var111110 = b8VarG;
                Modifier modifier111111 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function11111111115 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier111111, function11111111115, function11111111114, z111117, b8Var111110, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier111111;
                function8 = function11111111115;
                function9 = function11111111114;
                z9 = z111117;
                b8Var2 = b8Var111110;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.R(function7)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        b8VarG = b8Var;
                        if (composerD.changed(b8VarG)) {
                        }
                        i8 |= i22;
                    } else {
                        b8VarG = b8Var;
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.changed(r2Var)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((i8 & 38347923) != 38347922) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    function6 = null;
                                }
                                if (i11 != 0) {
                                    function7 = null;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 64) != 0) {
                                    i20 = i19 & (-3670017);
                                    b8VarG = a8.f12634a.g(composerD, 6);
                                } else {
                                    i20 = i19;
                                }
                                if (i15 != 0) {
                                    r2VarC = a8.f12634a.c();
                                } else {
                                    r2VarC = r2Var;
                                }
                                if (i17 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                r2Var3 = r2VarC;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11111111116 = function7;
                            boolean z111118 = z7;
                            b8 b8Var111111 = b8VarG;
                            Modifier modifier111112 = modifier2;
                            Function2<? super Composer, ? super Integer, Unit> function11111111117 = function6;
                            composerD.J();
                            if (d.P()) {
                                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                            }
                            composer2 = composerD;
                            f8.i(function5, function1, modifier111112, function11111111117, function11111111116, z111118, b8Var111111, r2Var3, mVar3, composer2, i20 & 268435454);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier111112;
                            function8 = function11111111117;
                            function9 = function11111111116;
                            z9 = z111118;
                            b8Var2 = b8Var111111;
                            r2Var2 = r2Var3;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            function8 = function6;
                            function9 = function7;
                            z9 = z7;
                            b8Var2 = b8VarG;
                            r2Var2 = r2Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.l
                                public final Object invoke(Object obj, Object obj2) {
                                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function11111111118 = function7;
                        boolean z111119 = z7;
                        b8 b8Var111112 = b8VarG;
                        Modifier modifier111113 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111119 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier111113, function11111111119, function11111111118, z111119, b8Var111112, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier111113;
                        function8 = function11111111119;
                        function9 = function11111111118;
                        z9 = z111119;
                        b8Var2 = b8Var111112;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111111111110 = function7;
                        boolean z1111110 = z7;
                        b8 b8Var111113 = b8VarG;
                        Modifier modifier111114 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier111114, function111111111111, function111111111110, z1111110, b8Var111113, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier111114;
                        function8 = function111111111111;
                        function9 = function111111111110;
                        z9 = z1111110;
                        b8Var2 = b8Var111113;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111111111112 = function7;
                    boolean z1111111 = z7;
                    b8 b8Var111114 = b8VarG;
                    Modifier modifier111115 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function111111111113 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier111115, function111111111113, function111111111112, z1111111, b8Var111114, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier111115;
                    function8 = function111111111113;
                    function9 = function111111111112;
                    z9 = z1111111;
                    b8Var2 = b8Var111114;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z7 = z6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    b8VarG = b8Var;
                    if (composerD.changed(b8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i8 |= i22;
            } else {
                b8VarG = b8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111111111114 = function7;
                        boolean z1111112 = z7;
                        b8 b8Var111115 = b8VarG;
                        Modifier modifier111116 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111115 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier111116, function111111111115, function111111111114, z1111112, b8Var111115, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier111116;
                        function8 = function111111111115;
                        function9 = function111111111114;
                        z9 = z1111112;
                        b8Var2 = b8Var111115;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111111111116 = function7;
                    boolean z1111113 = z7;
                    b8 b8Var111116 = b8VarG;
                    Modifier modifier111117 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function111111111117 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier111117, function111111111117, function111111111116, z1111113, b8Var111116, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier111117;
                    function8 = function111111111117;
                    function9 = function111111111116;
                    z9 = z1111113;
                    b8Var2 = b8Var111116;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111111111118 = function7;
                    boolean z1111114 = z7;
                    b8 b8Var111117 = b8VarG;
                    Modifier modifier111118 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function111111111119 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier111118, function111111111119, function111111111118, z1111114, b8Var111117, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier111118;
                    function8 = function111111111119;
                    function9 = function111111111118;
                    z9 = z1111114;
                    b8Var2 = b8Var111117;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function1111111111110 = function7;
                boolean z1111115 = z7;
                b8 b8Var111118 = b8VarG;
                Modifier modifier111119 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function1111111111111 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier111119, function1111111111111, function1111111111110, z1111115, b8Var111118, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier111119;
                function8 = function1111111111111;
                function9 = function1111111111110;
                z9 = z1111115;
                b8Var2 = b8Var111118;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function7 = function4;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    b8VarG = b8Var;
                    if (composerD.changed(b8VarG)) {
                    }
                    i8 |= i22;
                } else {
                    b8VarG = b8Var;
                }
                i8 |= i22;
            } else {
                b8VarG = b8Var;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.changed(r2Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((i8 & 38347923) != 38347922) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function6 = null;
                            }
                            if (i11 != 0) {
                                function7 = null;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 64) != 0) {
                                i20 = i19 & (-3670017);
                                b8VarG = a8.f12634a.g(composerD, 6);
                            } else {
                                i20 = i19;
                            }
                            if (i15 != 0) {
                                r2VarC = a8.f12634a.c();
                            } else {
                                r2VarC = r2Var;
                            }
                            if (i17 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            r2Var3 = r2VarC;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111111111112 = function7;
                        boolean z1111116 = z7;
                        b8 b8Var111119 = b8VarG;
                        Modifier modifier1111110 = modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111113 = function6;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                        }
                        composer2 = composerD;
                        f8.i(function5, function1, modifier1111110, function1111111111113, function1111111111112, z1111116, b8Var111119, r2Var3, mVar3, composer2, i20 & 268435454);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier1111110;
                        function8 = function1111111111113;
                        function9 = function1111111111112;
                        z9 = z1111116;
                        b8Var2 = b8Var111119;
                        r2Var2 = r2Var3;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        function8 = function6;
                        function9 = function7;
                        z9 = z7;
                        b8Var2 = b8VarG;
                        r2Var2 = r2Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.l
                            public final Object invoke(Object obj, Object obj2) {
                                return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111111111114 = function7;
                    boolean z1111117 = z7;
                    b8 b8Var1111110 = b8VarG;
                    Modifier modifier1111111 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111115 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1111111, function1111111111115, function1111111111114, z1111117, b8Var1111110, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1111111;
                    function8 = function1111111111115;
                    function9 = function1111111111114;
                    z9 = z1111117;
                    b8Var2 = b8Var1111110;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111111111116 = function7;
                    boolean z1111118 = z7;
                    b8 b8Var1111111 = b8VarG;
                    Modifier modifier1111112 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111117 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1111112, function1111111111117, function1111111111116, z1111118, b8Var1111111, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1111112;
                    function8 = function1111111111117;
                    function9 = function1111111111116;
                    z9 = z1111118;
                    b8Var2 = b8Var1111111;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function1111111111118 = function7;
                boolean z1111119 = z7;
                b8 b8Var1111112 = b8VarG;
                Modifier modifier1111113 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function1111111111119 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier1111113, function1111111111119, function1111111111118, z1111119, b8Var1111112, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier1111113;
                function8 = function1111111111119;
                function9 = function1111111111118;
                z9 = z1111119;
                b8Var2 = b8Var1111112;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z7 = z6;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                b8VarG = b8Var;
                if (composerD.changed(b8VarG)) {
                }
                i8 |= i22;
            } else {
                b8VarG = b8Var;
            }
            i8 |= i22;
        } else {
            b8VarG = b8Var;
        }
        i15 = i7 & 128;
        if (i15 != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerD.changed(r2Var)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((i8 & 38347923) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function6 = null;
                        }
                        if (i11 != 0) {
                            function7 = null;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 64) != 0) {
                            i20 = i19 & (-3670017);
                            b8VarG = a8.f12634a.g(composerD, 6);
                        } else {
                            i20 = i19;
                        }
                        if (i15 != 0) {
                            r2VarC = a8.f12634a.c();
                        } else {
                            r2VarC = r2Var;
                        }
                        if (i17 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        r2Var3 = r2VarC;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11111111111110 = function7;
                    boolean z11111110 = z7;
                    b8 b8Var1111113 = b8VarG;
                    Modifier modifier1111114 = modifier2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111 = function6;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                    }
                    composer2 = composerD;
                    f8.i(function5, function1, modifier1111114, function11111111111111, function11111111111110, z11111110, b8Var1111113, r2Var3, mVar3, composer2, i20 & 268435454);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier1111114;
                    function8 = function11111111111111;
                    function9 = function11111111111110;
                    z9 = z11111110;
                    b8Var2 = b8Var1111113;
                    r2Var2 = r2Var3;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    function8 = function6;
                    function9 = function7;
                    z9 = z7;
                    b8Var2 = b8VarG;
                    r2Var2 = r2Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function11111111111112 = function7;
                boolean z11111111 = z7;
                b8 b8Var1111114 = b8VarG;
                Modifier modifier1111115 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111113 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier1111115, function11111111111113, function11111111111112, z11111111, b8Var1111114, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier1111115;
                function8 = function11111111111113;
                function9 = function11111111111112;
                z9 = z11111111;
                b8Var2 = b8Var1111114;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        i17 = i7 & 256;
        if (i17 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.changed(mVar)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((i8 & 38347923) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function6 = null;
                    }
                    if (i11 != 0) {
                        function7 = null;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 64) != 0) {
                        i20 = i19 & (-3670017);
                        b8VarG = a8.f12634a.g(composerD, 6);
                    } else {
                        i20 = i19;
                    }
                    if (i15 != 0) {
                        r2VarC = a8.f12634a.c();
                    } else {
                        r2VarC = r2Var;
                    }
                    if (i17 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    r2Var3 = r2VarC;
                }
                Function2<? super Composer, ? super Integer, Unit> function11111111111114 = function7;
                boolean z11111112 = z7;
                b8 b8Var1111115 = b8VarG;
                Modifier modifier1111116 = modifier2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111115 = function6;
                composerD.J();
                if (d.P()) {
                    d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
                }
                composer2 = composerD;
                f8.i(function5, function1, modifier1111116, function11111111111115, function11111111111114, z11111112, b8Var1111115, r2Var3, mVar3, composer2, i20 & 268435454);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier1111116;
                function8 = function11111111111115;
                function9 = function11111111111114;
                z9 = z11111112;
                b8Var2 = b8Var1111115;
                r2Var2 = r2Var3;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                function8 = function6;
                function9 = function7;
                z9 = z7;
                b8Var2 = b8VarG;
                r2Var2 = r2Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        i19 = i8;
        if ((i8 & 38347923) != 38347922) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i19 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function6 = null;
                }
                if (i11 != 0) {
                    function7 = null;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if ((i7 & 64) != 0) {
                    i20 = i19 & (-3670017);
                    b8VarG = a8.f12634a.g(composerD, 6);
                } else {
                    i20 = i19;
                }
                if (i15 != 0) {
                    r2VarC = a8.f12634a.c();
                } else {
                    r2VarC = r2Var;
                }
                if (i17 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                r2Var3 = r2VarC;
            } else {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function6 = null;
                }
                if (i11 != 0) {
                    function7 = null;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if ((i7 & 64) != 0) {
                    i20 = i19 & (-3670017);
                    b8VarG = a8.f12634a.g(composerD, 6);
                } else {
                    i20 = i19;
                }
                if (i15 != 0) {
                    r2VarC = a8.f12634a.c();
                } else {
                    r2VarC = r2Var;
                }
                if (i17 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                r2Var3 = r2VarC;
            }
            Function2<? super Composer, ? super Integer, Unit> function11111111111116 = function7;
            boolean z11111113 = z7;
            b8 b8Var1111116 = b8VarG;
            Modifier modifier1111117 = modifier2;
            Function2<? super Composer, ? super Integer, Unit> function11111111111117 = function6;
            composerD.J();
            if (d.P()) {
                d.Y(-532959117, i20, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)");
            }
            composer2 = composerD;
            f8.i(function5, function1, modifier1111117, function11111111111117, function11111111111116, z11111113, b8Var1111116, r2Var3, mVar3, composer2, i20 & 268435454);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier1111117;
            function8 = function11111111111117;
            function9 = function11111111111116;
            z9 = z11111113;
            b8Var2 = b8Var1111116;
            r2Var2 = r2Var3;
            mVar2 = mVar3;
        } else {
            composer2 = composerD;
            composer2.r();
            mVar2 = mVar;
            modifier3 = modifier2;
            function8 = function6;
            function9 = function7;
            z9 = z7;
            b8Var2 = b8VarG;
            r2Var2 = r2Var;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.l
                public final Object invoke(Object obj, Object obj2) {
                    return o.f(function2, function0, modifier3, function8, function9, z9, b8Var2, r2Var2, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, Function0 function0, Modifier modifier, Function2 function3, Function2 function4, boolean z6, b8 b8Var, r2 r2Var, m mVar, int i6, int i7, Composer composer, int i8) {
        e(function2, function0, modifier, function3, function4, z6, b8Var, r2Var, mVar, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(o1 o1Var, p pVar, p pVar2) {
        o1Var.setValue(f2.b(f8.l(pVar, pVar2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(boolean z6, Function0 function0, Modifier modifier, long j6, v2 v2Var, r rVar, x1 x1Var, long j7, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, int i7, int i8, Composer composer, int i9) {
        d(z6, function0, modifier, j6, v2Var, rVar, x1Var, j7, f6, f7, borderStroke, function3, composer, p008k1.k2.a(i6 | 1), p008k1.k2.a(i7), i8);
        return Unit.INSTANCE;
    }
}
