package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import i2.BitmapPainter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.q3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/z0;", "bitmap", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "f", "(Landroidx/compose/ui/graphics/z0;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/Composer;II)V", "Li2/d;", "painter", "c", "(Li2/d;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,276:1\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n122#3,6:295\n129#3,4:310\n133#3:320\n135#3:323\n316#4,9:301\n325#4,2:321\n4360#5,6:314\n*S KotlinDebug\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n*L\n158#1:277,6\n251#1:283,6\n272#1:289,6\n261#1:295,6\n261#1:310,4\n261#1:320\n261#1:323\n261#1:301,9\n261#1:321,2\n261#1:314,6\n*E\n"})
public final class d1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements u2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2924a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(androidx.compose.ui.layout.v.a aVar) {
            return Unit.INSTANCE;
        }

        @Override // u2.d0
        public final u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
            return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j6), u3.b.m(j6), null, new Function1() { // from class: androidx.compose.foundation.c1
                public final Object invoke(Object obj) {
                    return d1.a.d((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x017b  */
    /* JADX WARN: Code duplicated, block: B:117:0x019e  */
    /* JADX WARN: Code duplicated, block: B:120:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0202  */
    /* JADX WARN: Code duplicated, block: B:135:0x0210  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void c(final i2.d dVar, final String str, Modifier modifier, y1.e eVar, u2.h hVar, float f6, androidx.compose.ui.graphics.j0 j0Var, Composer composer, final int i6, final int i7) {
        i2.d dVar2;
        int i8;
        Modifier modifier2;
        int i9;
        y1.e eVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        float f7;
        int i14;
        int i15;
        androidx.compose.ui.graphics.j0 j0Var2;
        int i16;
        boolean z6;
        final androidx.compose.ui.graphics.j0 j0Var3;
        final y1.e eVar3;
        final u2.h hVar2;
        final Modifier modifier3;
        final float f8;
        d3 d3VarF;
        y1.e eVarE;
        int i17;
        u2.h hVarE;
        androidx.compose.ui.graphics.j0 j0Var4;
        int i18;
        Modifier modifierF;
        Object objO;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        boolean z7;
        Object objO2;
        Composer composerD = composer.D(1142754848);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            if ((i6 & 6) == 0) {
                i8 = (composerD.R(dVar2) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(str) ? 32 : 16;
        }
        int i19 = i7 & 4;
        if (i19 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (composerD.changed(eVar2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(hVar)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 32;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            f7 = f6;
                            if (composerD.x(f7)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        i15 = i7 & 64;
                        if (i15 != 0) {
                            i8 |= 1572864;
                            j0Var2 = j0Var;
                        } else {
                            j0Var2 = j0Var;
                            if ((i6 & 1572864) == 0) {
                                if (composerD.changed(j0Var2)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i8 |= i16;
                            }
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i19 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                eVarE = y1.e.INSTANCE.e();
                            } else {
                                eVarE = eVar2;
                            }
                            if (i11 != 0) {
                                hVarE = u2.h.INSTANCE.e();
                                i17 = i13;
                            } else {
                                i17 = i13;
                                hVarE = hVar;
                            }
                            if (i17 != 0) {
                                f7 = 1.0f;
                            }
                            if (i15 != 0) {
                                j0Var4 = null;
                            } else {
                                j0Var4 = j0Var2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                            }
                            if (str != null) {
                                composerD.v(1899234820);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                objO2 = composerD.O();
                                if (z7 || objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                        public final Object invoke(Object obj) {
                                            return d1.d(str, (p004d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                i18 = 0;
                                modifierF = p004d3.u.f(companion, false, (Function1) objO2, 1, null);
                                composerD.t();
                            } else {
                                i18 = 0;
                                composerD.v(1899393602);
                                composerD.t();
                                modifierF = Modifier.INSTANCE;
                            }
                            Modifier modifierB = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = a.f2924a;
                                composerD.I(objO);
                            }
                            u2.d0 d0Var = (u2.d0) objO;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierB);
                            p008k1.c0 c0VarI = composerD.i();
                            w2.g.Companion companion2 = w2.g.INSTANCE;
                            function0A = companion2.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0Var, companion2.e());
                            q3.b(composerA, c0VarI, companion2.g());
                            q3.b(composerA, modifierE, companion2.f());
                            function2B = companion2.b();
                            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            eVar3 = eVarE;
                            hVar2 = hVarE;
                            j0Var3 = j0Var4;
                        } else {
                            composerD.r();
                            j0Var3 = j0Var2;
                            eVar3 = eVar2;
                            hVar2 = hVar;
                        }
                        modifier3 = modifier2;
                        f8 = f7;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                                public final Object invoke(Object obj, Object obj2) {
                                    return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    f7 = f6;
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                        j0Var2 = j0Var;
                    } else {
                        j0Var2 = j0Var;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i19 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = y1.e.INSTANCE.e();
                        } else {
                            eVarE = eVar2;
                        }
                        if (i11 != 0) {
                            hVarE = u2.h.INSTANCE.e();
                            i17 = i13;
                        } else {
                            i17 = i13;
                            hVarE = hVar;
                        }
                        if (i17 != 0) {
                            f7 = 1.0f;
                        }
                        if (i15 != 0) {
                            j0Var4 = null;
                        } else {
                            j0Var4 = j0Var2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            composerD.v(1899234820);
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            i18 = 0;
                            modifierF = p004d3.u.f(companion3, false, (Function1) objO2, 1, null);
                            composerD.t();
                        } else {
                            i18 = 0;
                            composerD.v(1899393602);
                            composerD.t();
                            modifierF = Modifier.INSTANCE;
                        }
                        Modifier modifierB2 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = a.f2924a;
                            composerD.I(objO);
                        }
                        u2.d0 d0Var2 = (u2.d0) objO;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierB2);
                        p008k1.c0 c0VarI2 = composerD.i();
                        w2.g.Companion companion4 = w2.g.INSTANCE;
                        function0A = companion4.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0Var2, companion4.e());
                        q3.b(composerA, c0VarI2, companion4.g());
                        q3.b(composerA, modifierE2, companion4.f());
                        function2B = companion4.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        eVar3 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        composerD.r();
                        j0Var3 = j0Var2;
                        eVar3 = eVar2;
                        hVar2 = hVar;
                    }
                    modifier3 = modifier2;
                    f8 = f7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (composerD.x(f7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                        j0Var2 = j0Var;
                    } else {
                        j0Var2 = j0Var;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i19 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = y1.e.INSTANCE.e();
                        } else {
                            eVarE = eVar2;
                        }
                        if (i11 != 0) {
                            hVarE = u2.h.INSTANCE.e();
                            i17 = i13;
                        } else {
                            i17 = i13;
                            hVarE = hVar;
                        }
                        if (i17 != 0) {
                            f7 = 1.0f;
                        }
                        if (i15 != 0) {
                            j0Var4 = null;
                        } else {
                            j0Var4 = j0Var2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            composerD.v(1899234820);
                            Modifier.Companion companion5 = Modifier.INSTANCE;
                            if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            i18 = 0;
                            modifierF = p004d3.u.f(companion5, false, (Function1) objO2, 1, null);
                            composerD.t();
                        } else {
                            i18 = 0;
                            composerD.v(1899393602);
                            composerD.t();
                            modifierF = Modifier.INSTANCE;
                        }
                        Modifier modifierB3 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = a.f2924a;
                            composerD.I(objO);
                        }
                        u2.d0 d0Var3 = (u2.d0) objO;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierB3);
                        p008k1.c0 c0VarI3 = composerD.i();
                        w2.g.Companion companion6 = w2.g.INSTANCE;
                        function0A = companion6.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0Var3, companion6.e());
                        q3.b(composerA, c0VarI3, companion6.g());
                        q3.b(composerA, modifierE3, companion6.f());
                        function2B = companion6.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        eVar3 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        composerD.r();
                        j0Var3 = j0Var2;
                        eVar3 = eVar2;
                        hVar2 = hVar;
                    }
                    modifier3 = modifier2;
                    f8 = f7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion7, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB4 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var4 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierB4);
                    p008k1.c0 c0VarI4 = composerD.i();
                    w2.g.Companion companion8 = w2.g.INSTANCE;
                    function0A = companion8.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var4, companion8.e());
                    q3.b(composerA, c0VarI4, companion8.g());
                    q3.b(composerA, modifierE4, companion8.f());
                    function2B = companion8.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(hVar)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (composerD.x(f7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                        j0Var2 = j0Var;
                    } else {
                        j0Var2 = j0Var;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i19 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = y1.e.INSTANCE.e();
                        } else {
                            eVarE = eVar2;
                        }
                        if (i11 != 0) {
                            hVarE = u2.h.INSTANCE.e();
                            i17 = i13;
                        } else {
                            i17 = i13;
                            hVarE = hVar;
                        }
                        if (i17 != 0) {
                            f7 = 1.0f;
                        }
                        if (i15 != 0) {
                            j0Var4 = null;
                        } else {
                            j0Var4 = j0Var2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            composerD.v(1899234820);
                            Modifier.Companion companion9 = Modifier.INSTANCE;
                            if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            i18 = 0;
                            modifierF = p004d3.u.f(companion9, false, (Function1) objO2, 1, null);
                            composerD.t();
                        } else {
                            i18 = 0;
                            composerD.v(1899393602);
                            composerD.t();
                            modifierF = Modifier.INSTANCE;
                        }
                        Modifier modifierB5 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = a.f2924a;
                            composerD.I(objO);
                        }
                        u2.d0 d0Var5 = (u2.d0) objO;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierB5);
                        p008k1.c0 c0VarI5 = composerD.i();
                        w2.g.Companion companion10 = w2.g.INSTANCE;
                        function0A = companion10.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0Var5, companion10.e());
                        q3.b(composerA, c0VarI5, companion10.g());
                        q3.b(composerA, modifierE5, companion10.f());
                        function2B = companion10.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        eVar3 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        composerD.r();
                        j0Var3 = j0Var2;
                        eVar3 = eVar2;
                        hVar2 = hVar;
                    }
                    modifier3 = modifier2;
                    f8 = f7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion11 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion11, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB6 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var6 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierB6);
                    p008k1.c0 c0VarI6 = composerD.i();
                    w2.g.Companion companion12 = w2.g.INSTANCE;
                    function0A = companion12.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var6, companion12.e());
                    q3.b(composerA, c0VarI6, companion12.g());
                    q3.b(composerA, modifierE6, companion12.f());
                    function2B = companion12.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion13 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion13, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB7 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var7 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierB7);
                    p008k1.c0 c0VarI7 = composerD.i();
                    w2.g.Companion companion14 = w2.g.INSTANCE;
                    function0A = companion14.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var7, companion14.e());
                    q3.b(composerA, c0VarI7, companion14.g());
                    q3.b(composerA, modifierE7, companion14.f());
                    function2B = companion14.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
                j0Var2 = j0Var;
            } else {
                j0Var2 = j0Var;
                if ((i6 & 1572864) == 0) {
                    if (composerD.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i19 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = y1.e.INSTANCE.e();
                } else {
                    eVarE = eVar2;
                }
                if (i11 != 0) {
                    hVarE = u2.h.INSTANCE.e();
                    i17 = i13;
                } else {
                    i17 = i13;
                    hVarE = hVar;
                }
                if (i17 != 0) {
                    f7 = 1.0f;
                }
                if (i15 != 0) {
                    j0Var4 = null;
                } else {
                    j0Var4 = j0Var2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    composerD.v(1899234820);
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    i18 = 0;
                    modifierF = p004d3.u.f(companion15, false, (Function1) objO2, 1, null);
                    composerD.t();
                } else {
                    i18 = 0;
                    composerD.v(1899393602);
                    composerD.t();
                    modifierF = Modifier.INSTANCE;
                }
                Modifier modifierB8 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = a.f2924a;
                    composerD.I(objO);
                }
                u2.d0 d0Var8 = (u2.d0) objO;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierB8);
                p008k1.c0 c0VarI8 = composerD.i();
                w2.g.Companion companion16 = w2.g.INSTANCE;
                function0A = companion16.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var8, companion16.e());
                q3.b(composerA, c0VarI8, companion16.g());
                q3.b(composerA, modifierE8, companion16.f());
                function2B = companion16.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                eVar3 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                composerD.r();
                j0Var3 = j0Var2;
                eVar3 = eVar2;
                hVar2 = hVar;
            }
            modifier3 = modifier2;
            f8 = f7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                if (composerD.changed(eVar2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(hVar)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (composerD.x(f7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                        j0Var2 = j0Var;
                    } else {
                        j0Var2 = j0Var;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i19 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = y1.e.INSTANCE.e();
                        } else {
                            eVarE = eVar2;
                        }
                        if (i11 != 0) {
                            hVarE = u2.h.INSTANCE.e();
                            i17 = i13;
                        } else {
                            i17 = i13;
                            hVarE = hVar;
                        }
                        if (i17 != 0) {
                            f7 = 1.0f;
                        }
                        if (i15 != 0) {
                            j0Var4 = null;
                        } else {
                            j0Var4 = j0Var2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            composerD.v(1899234820);
                            Modifier.Companion companion17 = Modifier.INSTANCE;
                            if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.d(str, (p004d3.f0) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            i18 = 0;
                            modifierF = p004d3.u.f(companion17, false, (Function1) objO2, 1, null);
                            composerD.t();
                        } else {
                            i18 = 0;
                            composerD.v(1899393602);
                            composerD.t();
                            modifierF = Modifier.INSTANCE;
                        }
                        Modifier modifierB9 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = a.f2924a;
                            composerD.I(objO);
                        }
                        u2.d0 d0Var9 = (u2.d0) objO;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierB9);
                        p008k1.c0 c0VarI9 = composerD.i();
                        w2.g.Companion companion18 = w2.g.INSTANCE;
                        function0A = companion18.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0Var9, companion18.e());
                        q3.b(composerA, c0VarI9, companion18.g());
                        q3.b(composerA, modifierE9, companion18.f());
                        function2B = companion18.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        eVar3 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        composerD.r();
                        j0Var3 = j0Var2;
                        eVar3 = eVar2;
                        hVar2 = hVar;
                    }
                    modifier3 = modifier2;
                    f8 = f7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion19 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion19, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB10 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var10 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierB10);
                    p008k1.c0 c0VarI10 = composerD.i();
                    w2.g.Companion companion110 = w2.g.INSTANCE;
                    function0A = companion110.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var10, companion110.e());
                    q3.b(composerA, c0VarI10, companion110.g());
                    q3.b(composerA, modifierE10, companion110.f());
                    function2B = companion110.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion111 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion111, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB11 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var11 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierB11);
                    p008k1.c0 c0VarI11 = composerD.i();
                    w2.g.Companion companion112 = w2.g.INSTANCE;
                    function0A = companion112.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var11, companion112.e());
                    q3.b(composerA, c0VarI11, companion112.g());
                    q3.b(composerA, modifierE11, companion112.f());
                    function2B = companion112.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
                j0Var2 = j0Var;
            } else {
                j0Var2 = j0Var;
                if ((i6 & 1572864) == 0) {
                    if (composerD.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i19 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = y1.e.INSTANCE.e();
                } else {
                    eVarE = eVar2;
                }
                if (i11 != 0) {
                    hVarE = u2.h.INSTANCE.e();
                    i17 = i13;
                } else {
                    i17 = i13;
                    hVarE = hVar;
                }
                if (i17 != 0) {
                    f7 = 1.0f;
                }
                if (i15 != 0) {
                    j0Var4 = null;
                } else {
                    j0Var4 = j0Var2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    composerD.v(1899234820);
                    Modifier.Companion companion113 = Modifier.INSTANCE;
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    i18 = 0;
                    modifierF = p004d3.u.f(companion113, false, (Function1) objO2, 1, null);
                    composerD.t();
                } else {
                    i18 = 0;
                    composerD.v(1899393602);
                    composerD.t();
                    modifierF = Modifier.INSTANCE;
                }
                Modifier modifierB12 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = a.f2924a;
                    composerD.I(objO);
                }
                u2.d0 d0Var12 = (u2.d0) objO;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierB12);
                p008k1.c0 c0VarI12 = composerD.i();
                w2.g.Companion companion114 = w2.g.INSTANCE;
                function0A = companion114.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var12, companion114.e());
                q3.b(composerA, c0VarI12, companion114.g());
                q3.b(composerA, modifierE12, companion114.f());
                function2B = companion114.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                eVar3 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                composerD.r();
                j0Var3 = j0Var2;
                eVar3 = eVar2;
                hVar2 = hVar;
            }
            modifier3 = modifier2;
            f8 = f7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                if (composerD.changed(hVar)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                    j0Var2 = j0Var;
                } else {
                    j0Var2 = j0Var;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i19 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = y1.e.INSTANCE.e();
                    } else {
                        eVarE = eVar2;
                    }
                    if (i11 != 0) {
                        hVarE = u2.h.INSTANCE.e();
                        i17 = i13;
                    } else {
                        i17 = i13;
                        hVarE = hVar;
                    }
                    if (i17 != 0) {
                        f7 = 1.0f;
                    }
                    if (i15 != 0) {
                        j0Var4 = null;
                    } else {
                        j0Var4 = j0Var2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        composerD.v(1899234820);
                        Modifier.Companion companion115 = Modifier.INSTANCE;
                        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.d(str, (p004d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        i18 = 0;
                        modifierF = p004d3.u.f(companion115, false, (Function1) objO2, 1, null);
                        composerD.t();
                    } else {
                        i18 = 0;
                        composerD.v(1899393602);
                        composerD.t();
                        modifierF = Modifier.INSTANCE;
                    }
                    Modifier modifierB13 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = a.f2924a;
                        composerD.I(objO);
                    }
                    u2.d0 d0Var13 = (u2.d0) objO;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierB13);
                    p008k1.c0 c0VarI13 = composerD.i();
                    w2.g.Companion companion116 = w2.g.INSTANCE;
                    function0A = companion116.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var13, companion116.e());
                    q3.b(composerA, c0VarI13, companion116.g());
                    q3.b(composerA, modifierE13, companion116.f());
                    function2B = companion116.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    eVar3 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    composerD.r();
                    j0Var3 = j0Var2;
                    eVar3 = eVar2;
                    hVar2 = hVar;
                }
                modifier3 = modifier2;
                f8 = f7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
                j0Var2 = j0Var;
            } else {
                j0Var2 = j0Var;
                if ((i6 & 1572864) == 0) {
                    if (composerD.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i19 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = y1.e.INSTANCE.e();
                } else {
                    eVarE = eVar2;
                }
                if (i11 != 0) {
                    hVarE = u2.h.INSTANCE.e();
                    i17 = i13;
                } else {
                    i17 = i13;
                    hVarE = hVar;
                }
                if (i17 != 0) {
                    f7 = 1.0f;
                }
                if (i15 != 0) {
                    j0Var4 = null;
                } else {
                    j0Var4 = j0Var2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    composerD.v(1899234820);
                    Modifier.Companion companion117 = Modifier.INSTANCE;
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    i18 = 0;
                    modifierF = p004d3.u.f(companion117, false, (Function1) objO2, 1, null);
                    composerD.t();
                } else {
                    i18 = 0;
                    composerD.v(1899393602);
                    composerD.t();
                    modifierF = Modifier.INSTANCE;
                }
                Modifier modifierB14 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = a.f2924a;
                    composerD.I(objO);
                }
                u2.d0 d0Var14 = (u2.d0) objO;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierB14);
                p008k1.c0 c0VarI14 = composerD.i();
                w2.g.Companion companion118 = w2.g.INSTANCE;
                function0A = companion118.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var14, companion118.e());
                q3.b(composerA, c0VarI14, companion118.g());
                q3.b(composerA, modifierE14, companion118.f());
                function2B = companion118.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                eVar3 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                composerD.r();
                j0Var3 = j0Var2;
                eVar3 = eVar2;
                hVar2 = hVar;
            }
            modifier3 = modifier2;
            f8 = f7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                f7 = f6;
                if (composerD.x(f7)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
                j0Var2 = j0Var;
            } else {
                j0Var2 = j0Var;
                if ((i6 & 1572864) == 0) {
                    if (composerD.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i19 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = y1.e.INSTANCE.e();
                } else {
                    eVarE = eVar2;
                }
                if (i11 != 0) {
                    hVarE = u2.h.INSTANCE.e();
                    i17 = i13;
                } else {
                    i17 = i13;
                    hVarE = hVar;
                }
                if (i17 != 0) {
                    f7 = 1.0f;
                }
                if (i15 != 0) {
                    j0Var4 = null;
                } else {
                    j0Var4 = j0Var2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    composerD.v(1899234820);
                    Modifier.Companion companion119 = Modifier.INSTANCE;
                    if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.d(str, (p004d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    i18 = 0;
                    modifierF = p004d3.u.f(companion119, false, (Function1) objO2, 1, null);
                    composerD.t();
                } else {
                    i18 = 0;
                    composerD.v(1899393602);
                    composerD.t();
                    modifierF = Modifier.INSTANCE;
                }
                Modifier modifierB15 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = a.f2924a;
                    composerD.I(objO);
                }
                u2.d0 d0Var15 = (u2.d0) objO;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierB15);
                p008k1.c0 c0VarI15 = composerD.i();
                w2.g.Companion companion1110 = w2.g.INSTANCE;
                function0A = companion1110.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var15, companion1110.e());
                q3.b(composerA, c0VarI15, companion1110.g());
                q3.b(composerA, modifierE15, companion1110.f());
                function2B = companion1110.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                eVar3 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                composerD.r();
                j0Var3 = j0Var2;
                eVar3 = eVar2;
                hVar2 = hVar;
            }
            modifier3 = modifier2;
            f8 = f7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        f7 = f6;
        i15 = i7 & 64;
        if (i15 != 0) {
            i8 |= 1572864;
            j0Var2 = j0Var;
        } else {
            j0Var2 = j0Var;
            if ((i6 & 1572864) == 0) {
                if (composerD.changed(j0Var2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
        }
        if ((i8 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i19 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                eVarE = y1.e.INSTANCE.e();
            } else {
                eVarE = eVar2;
            }
            if (i11 != 0) {
                hVarE = u2.h.INSTANCE.e();
                i17 = i13;
            } else {
                i17 = i13;
                hVarE = hVar;
            }
            if (i17 != 0) {
                f7 = 1.0f;
            }
            if (i15 != 0) {
                j0Var4 = null;
            } else {
                j0Var4 = j0Var2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
            }
            if (str != null) {
                composerD.v(1899234820);
                Modifier.Companion companion1111 = Modifier.INSTANCE;
                if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO2 = composerD.O();
                if (z7) {
                    objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                        public final Object invoke(Object obj) {
                            return d1.d(str, (p004d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: androidx.compose.foundation.a1
                        public final Object invoke(Object obj) {
                            return d1.d(str, (p004d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                i18 = 0;
                modifierF = p004d3.u.f(companion1111, false, (Function1) objO2, 1, null);
                composerD.t();
            } else {
                i18 = 0;
                composerD.v(1899393602);
                composerD.t();
                modifierF = Modifier.INSTANCE;
            }
            Modifier modifierB16 = androidx.compose.ui.draw.d.b(c2.e.b(modifier2.then(modifierF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = a.f2924a;
                composerD.I(objO);
            }
            u2.d0 d0Var16 = (u2.d0) objO;
            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
            Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierB16);
            p008k1.c0 c0VarI16 = composerD.i();
            w2.g.Companion companion1112 = w2.g.INSTANCE;
            function0A = companion1112.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0Var16, companion1112.e());
            q3.b(composerA, c0VarI16, companion1112.g());
            q3.b(composerA, modifierE16, companion1112.f());
            function2B = companion1112.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            eVar3 = eVarE;
            hVar2 = hVarE;
            j0Var3 = j0Var4;
        } else {
            composerD.r();
            j0Var3 = j0Var2;
            eVar3 = eVar2;
            hVar2 = hVar;
        }
        modifier3 = modifier2;
        f8 = f7;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.e(dVar, str, modifier3, eVar3, hVar2, f8, j0Var3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, p004d3.f0 f0Var) {
        p004d3.d0.d0(f0Var, str);
        p004d3.d0.m0(f0Var, p004d3.j.INSTANCE.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(i2.d dVar, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f6, androidx.compose.ui.graphics.j0 j0Var, int i6, int i7, Composer composer, int i8) {
        c(dVar, str, modifier, eVar, hVar, f6, j0Var, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f(androidx.compose.ui.graphics.z0 z0Var, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f6, androidx.compose.ui.graphics.j0 j0Var, int i6, Composer composer, int i7, int i8) {
        Modifier modifier2 = (i8 & 4) != 0 ? Modifier.INSTANCE : modifier;
        y1.e eVarE = (i8 & 8) != 0 ? y1.e.INSTANCE.e() : eVar;
        u2.h hVarE = (i8 & 16) != 0 ? u2.h.INSTANCE.e() : hVar;
        float f7 = (i8 & 32) != 0 ? 1.0f : f6;
        androidx.compose.ui.graphics.j0 j0Var2 = (i8 & 64) != 0 ? null : j0Var;
        int iB = (i8 & 128) != 0 ? g2.f.INSTANCE.b() : i6;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1396260732, i7, -1, "androidx.compose.foundation.Image (Image.kt:156)");
        }
        boolean zChanged = composer.changed(z0Var);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = i2.b.b(z0Var, 0L, 0L, iB, 6, null);
            composer.I(objO);
        }
        c((BitmapPainter) objO, str, modifier2, eVarE, hVarE, f7, j0Var2, composer, i7 & 4194288, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
    }
}
