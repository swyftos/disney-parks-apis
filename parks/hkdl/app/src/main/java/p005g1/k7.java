package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.w0;
import com.baidu.location.LocationConst;
import e2.k;
import i2.d;
import j1.p0;
import j2.q;
import j2.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p004d3.j;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import u2.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lj2/d;", "imageVector", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "tint", "", "e", "(Lj2/d;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Li2/d;", "painter", "d", "(Li2/d;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;Li2/d;)Landroidx/compose/ui/Modifier;", "Le2/k;", "", "j", "(J)Z", "a", "Landroidx/compose/ui/Modifier;", "DefaultIconSizeModifier", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Icon.kt\nandroidx/compose/material3/IconKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n75#2:221\n75#2:222\n75#2:229\n1282#3,6:223\n1282#3,6:230\n1282#3,6:236\n1282#3,6:242\n57#4:248\n61#4:251\n60#5:249\n70#5:252\n22#6:250\n1#7:253\n*S KotlinDebug\n*F\n+ 1 Icon.kt\nandroidx/compose/material3/IconKt\n*L\n69#1:221\n105#1:222\n142#1:229\n107#1:223,6\n145#1:230,6\n148#1:236,6\n196#1:242,6\n216#1:248\n216#1:251\n216#1:249\n216#1:252\n216#1:250\n*E\n"})
public final class k7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Modifier f13768a = g3.r(Modifier.INSTANCE, p0.f18027a.d());

    /* JADX WARN: Code duplicated, block: B:102:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0185  */
    /* JADX WARN: Code duplicated, block: B:110:0x0190  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public static final void d(final d dVar, final String str, Modifier modifier, long j6, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        long j7;
        boolean z6;
        final Modifier modifier3;
        final long j8;
        d3 d3VarF;
        Modifier modifier4;
        long value;
        Modifier modifier5;
        boolean z7;
        Object objO;
        long j9;
        Modifier modifierF;
        boolean z8;
        Object objO2;
        int i9;
        Composer composerD = composer.D(-2142239481);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(dVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(str) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i6 & 3072) == 0) {
                j7 = j6;
                if ((i7 & 8) == 0 || !composerD.A(j7)) {
                    i9 = 1024;
                } else {
                    i9 = 2048;
                }
                i8 |= i9;
            } else {
                j7 = j6;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 8) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i8 &= -7169;
                    } else {
                        value = j7;
                    }
                    modifier5 = modifier4;
                } else {
                    composerD.r();
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    long j10 = j7;
                    modifier5 = modifier2;
                    value = j10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-2142239481, i8, -1, "androidx.compose.material3.Icon (Icon.kt:142)");
                }
                z7 = (((i8 & 7168) ^ 3072) <= 2048 && composerD.A(value)) || (i8 & 3072) == 2048;
                objO = composerD.O();
                if (!z7 || objO == Composer.INSTANCE.a()) {
                    if (i0.r(value, i0.INSTANCE.i())) {
                        j9 = value;
                        objO = null;
                    } else {
                        j9 = value;
                        objO = j0.Companion.b(j0.INSTANCE, j9, 0, 2, null);
                    }
                    composerD.I(objO);
                } else {
                    j9 = value;
                }
                j0 j0Var = (j0) objO;
                if (str != null) {
                    composerD.v(-536990979);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8 || objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function1() { // from class: g1.h7
                            public final Object invoke(Object obj) {
                                return k7.g(str, (f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    modifierF = u.f(companion, false, (Function1) objO2, 1, null);
                    composerD.t();
                } else {
                    composerD.v(-536832197);
                    composerD.t();
                    modifierF = Modifier.INSTANCE;
                }
                p.b(androidx.compose.ui.draw.d.b(i(w0.f(modifier5), dVar), dVar, false, null, h.INSTANCE.e(), 0.0f, j0Var, 22, null).then(modifierF), composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                j8 = j9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                j8 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.i7
                    public final Object invoke(Object obj, Object obj2) {
                        return k7.h(dVar, str, modifier3, j8, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        if ((i6 & 3072) == 0) {
            j7 = j6;
            if ((i7 & 8) == 0) {
                i9 = 1024;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        } else {
            j7 = j6;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 8) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i8 &= -7169;
                } else {
                    value = j7;
                }
                modifier5 = modifier4;
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 8) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i8 &= -7169;
                } else {
                    value = j7;
                }
                modifier5 = modifier4;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2142239481, i8, -1, "androidx.compose.material3.Icon (Icon.kt:142)");
            }
            if (((i8 & 7168) ^ 3072) <= 2048) {
            }
            objO = composerD.O();
            if (z7) {
                if (i0.r(value, i0.INSTANCE.i())) {
                    j9 = value;
                    objO = null;
                } else {
                    j9 = value;
                    objO = j0.Companion.b(j0.INSTANCE, j9, 0, 2, null);
                }
                composerD.I(objO);
            } else {
                if (i0.r(value, i0.INSTANCE.i())) {
                    j9 = value;
                    objO = null;
                } else {
                    j9 = value;
                    objO = j0.Companion.b(j0.INSTANCE, j9, 0, 2, null);
                }
                composerD.I(objO);
            }
            j0 j0Var2 = (j0) objO;
            if (str != null) {
                composerD.v(-536990979);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = new Function1() { // from class: g1.h7
                        public final Object invoke(Object obj) {
                            return k7.g(str, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.h7
                        public final Object invoke(Object obj) {
                            return k7.g(str, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                modifierF = u.f(companion2, false, (Function1) objO2, 1, null);
                composerD.t();
            } else {
                composerD.v(-536832197);
                composerD.t();
                modifierF = Modifier.INSTANCE;
            }
            p.b(androidx.compose.ui.draw.d.b(i(w0.f(modifier5), dVar), dVar, false, null, h.INSTANCE.e(), 0.0f, j0Var2, 22, null).then(modifierF), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
            j8 = j9;
        } else {
            composerD.r();
            modifier3 = modifier2;
            j8 = j7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.i7
                public final Object invoke(Object obj, Object obj2) {
                    return k7.h(dVar, str, modifier3, j8, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void e(final j2.d dVar, final String str, Modifier modifier, long j6, Composer composer, final int i6, final int i7) {
        int i8;
        String str2;
        final Modifier modifier2;
        final long j7;
        boolean z6;
        d3 d3VarF;
        Modifier modifier3;
        Modifier modifier4;
        long value;
        Composer composerD = composer.D(-126890956);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(dVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i6 & 48) == 0) {
                i8 |= composerD.changed(str2) ? 32 : 16;
            }
        }
        int i9 = i7 & 4;
        if (i9 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    j7 = j6;
                    int i10 = composerD.A(j7) ? 2048 : 1024;
                    i8 |= i10;
                } else {
                    j7 = j6;
                }
                i8 |= i10;
            } else {
                j7 = j6;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        modifier4 = modifier3;
                        value = ((i0) composerD.p(n2.a())).getValue();
                    } else {
                        modifier4 = modifier3;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126890956, i8, -1, "androidx.compose.material3.Icon (Icon.kt:69)");
                    }
                    d(r.g(dVar, composerD, i8 & 14), str2, modifier4, value, composerD, q.f18630n | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier4;
                    j7 = value;
                } else {
                    composerD.r();
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    modifier4 = modifier2;
                }
                value = j7;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126890956, i8, -1, "androidx.compose.material3.Icon (Icon.kt:69)");
                }
                d(r.g(dVar, composerD, i8 & 14), str2, modifier4, value, composerD, q.f18630n | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier4;
                j7 = value;
            } else {
                composerD.r();
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.j7
                    public final Object invoke(Object obj, Object obj2) {
                        return k7.f(dVar, str, modifier2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                j7 = j6;
                if (composerD.A(j7)) {
                }
                i8 |= i10;
            } else {
                j7 = j6;
            }
            i8 |= i10;
        } else {
            j7 = j6;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    modifier4 = modifier3;
                    value = ((i0) composerD.p(n2.a())).getValue();
                } else {
                    modifier4 = modifier3;
                    value = j7;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    modifier4 = modifier3;
                    value = ((i0) composerD.p(n2.a())).getValue();
                } else {
                    modifier4 = modifier3;
                    value = j7;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-126890956, i8, -1, "androidx.compose.material3.Icon (Icon.kt:69)");
            }
            d(r.g(dVar, composerD, i8 & 14), str2, modifier4, value, composerD, q.f18630n | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier4;
            j7 = value;
        } else {
            composerD.r();
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.j7
                public final Object invoke(Object obj, Object obj2) {
                    return k7.f(dVar, str, modifier2, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(j2.d dVar, String str, Modifier modifier, long j6, int i6, int i7, Composer composer, int i8) {
        e(dVar, str, modifier, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, f0 f0Var) {
        d0.d0(f0Var, str);
        d0.m0(f0Var, j.INSTANCE.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d dVar, String str, Modifier modifier, long j6, int i6, int i7, Composer composer, int i8) {
        d(dVar, str, modifier, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final Modifier i(Modifier modifier, d dVar) {
        return modifier.then((k.f(dVar.getIntrinsicSize(), k.INSTANCE.a()) || j(dVar.getIntrinsicSize())) ? f13768a : Modifier.INSTANCE);
    }

    private static final boolean j(long j6) {
        return Float.isInfinite(Float.intBitsToFloat((int) (j6 >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (j6 & 4294967295L)));
    }
}
