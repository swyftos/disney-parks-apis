package androidx.compose.foundation;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.BitmapPainter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.w3;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aU\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/graphics/z0;", "bitmap", "", "contentDescription", "Landroidx/compose/ui/e;", "modifier", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "g", "(Landroidx/compose/ui/graphics/z0;Ljava/lang/String;Landroidx/compose/ui/e;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;ILn1/m;II)V", "Lm2/d;", "imageVector", "d", "(Lm2/d;Ljava/lang/String;Landroidx/compose/ui/e;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;Ln1/m;II)V", "Ll2/d;", "painter", "c", "(Ll2/d;Ljava/lang/String;Landroidx/compose/ui/e;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;Ln1/m;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,276:1\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n122#3,6:295\n129#3,4:310\n133#3:320\n135#3:323\n316#4,9:301\n325#4,2:321\n4360#5,6:314\n*S KotlinDebug\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n*L\n158#1:277,6\n251#1:283,6\n272#1:289,6\n261#1:295,6\n261#1:310,4\n261#1:320\n261#1:323\n261#1:301,9\n261#1:321,2\n261#1:314,6\n*E\n"})
public final class d1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements x2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3103a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.ui.layout.v.a aVar) {
            return Unit.INSTANCE;
        }

        @Override // x2.d0
        public final x2.e0 c(androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) {
            return androidx.compose.ui.layout.m.s1(mVar, x3.b.n(j6), x3.b.m(j6), null, new Function1() { // from class: androidx.compose.foundation.c1
                public final Object invoke(Object obj) {
                    return d1.a.b((androidx.compose.ui.layout.v.a) obj);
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
    public static final void c(@NotNull final l2.d dVar, @Nullable final String str, @Nullable androidx.compose.ui.e eVar, @Nullable b2.e eVar2, @Nullable x2.h hVar, float f6, @Nullable androidx.compose.ui.graphics.j0 j0Var, @Nullable p008n1.m mVar, final int i6, final int i7) {
        l2.d dVar2;
        int i8;
        androidx.compose.ui.e eVar3;
        int i9;
        b2.e eVar4;
        int i10;
        int i11;
        int i12;
        int i13;
        float f7;
        int i14;
        int i15;
        androidx.compose.ui.graphics.j0 j0Var2;
        int i16;
        boolean z5;
        final androidx.compose.ui.graphics.j0 j0Var3;
        final b2.e eVar5;
        final x2.h hVar2;
        final androidx.compose.ui.e eVar6;
        final float f8;
        w3 w3VarC;
        b2.e eVarE;
        int i17;
        x2.h hVarE;
        androidx.compose.ui.graphics.j0 j0Var4;
        int i18;
        androidx.compose.ui.e eVarF;
        Object objN;
        int iHashCode;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        boolean z6;
        Object objN2;
        p008n1.m mVarA2 = mVar.A(1142754848);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            if ((i6 & 6) == 0) {
                i8 = (mVarA2.P(dVar2) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA2.changed(str) ? 32 : 16;
        }
        int i19 = i7 & 4;
        if (i19 == 0) {
            if ((i6 & 384) == 0) {
                eVar3 = eVar;
                i8 |= mVarA2.changed(eVar3) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar4 = eVar2;
                    if (mVarA2.changed(eVar4)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA2.changed(hVar)) {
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
                            if (mVarA2.u(f7)) {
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
                                if (mVarA2.changed(j0Var2)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i8 |= i16;
                            }
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i19 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                eVarE = b2.e.INSTANCE.e();
                            } else {
                                eVarE = eVar4;
                            }
                            if (i11 != 0) {
                                hVarE = x2.h.INSTANCE.e();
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
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                            }
                            if (str != null) {
                                mVarA2.s(1899234820);
                                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                                if ((i8 & 112) == 32) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                objN2 = mVarA2.N();
                                if (z6 || objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                        public final Object invoke(Object obj) {
                                            return d1.e(str, (p002g3.g0) obj);
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                i18 = 0;
                                eVarF = p002g3.u.f(companion, false, (Function1) objN2, 1, null);
                                mVarA2.q();
                            } else {
                                i18 = 0;
                                mVarA2.s(1899393602);
                                mVarA2.q();
                                eVarF = androidx.compose.ui.e.INSTANCE;
                            }
                            androidx.compose.ui.e eVarB = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                            objN = mVarA2.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = a.f3103a;
                                mVarA2.G(objN);
                            }
                            x2.d0 d0Var = (x2.d0) objN;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarB);
                            p008n1.i0 i0VarF = mVarA2.f();
                            z2.g.Companion companion2 = z2.g.INSTANCE;
                            function0A = companion2.a();
                            if (mVarA2.B() == null) {
                                p008n1.h.d();
                            }
                            mVarA2.k();
                            if (mVarA2.getInserting()) {
                                mVarA2.T(function0A);
                            } else {
                                mVarA2.g();
                            }
                            mVarA = z4.a(mVarA2);
                            z4.b(mVarA, d0Var, companion2.e());
                            z4.b(mVarA, i0VarF, companion2.g());
                            z4.b(mVarA, eVarE2, companion2.f());
                            function2B = companion2.b();
                            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            eVar5 = eVarE;
                            hVar2 = hVarE;
                            j0Var3 = j0Var4;
                        } else {
                            mVarA2.n();
                            j0Var3 = j0Var2;
                            eVar5 = eVar4;
                            hVar2 = hVar;
                        }
                        eVar6 = eVar3;
                        f8 = f7;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                                public final Object invoke(Object obj, Object obj2) {
                                    return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                            if (mVarA2.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i19 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = b2.e.INSTANCE.e();
                        } else {
                            eVarE = eVar4;
                        }
                        if (i11 != 0) {
                            hVarE = x2.h.INSTANCE.e();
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
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            mVarA2.s(1899234820);
                            androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
                            if ((i8 & 112) == 32) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            i18 = 0;
                            eVarF = p002g3.u.f(companion3, false, (Function1) objN2, 1, null);
                            mVarA2.q();
                        } else {
                            i18 = 0;
                            mVarA2.s(1899393602);
                            mVarA2.q();
                            eVarF = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarB2 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objN = mVarA2.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = a.f3103a;
                            mVarA2.G(objN);
                        }
                        x2.d0 d0Var2 = (x2.d0) objN;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarB2);
                        p008n1.i0 i0VarF2 = mVarA2.f();
                        z2.g.Companion companion4 = z2.g.INSTANCE;
                        function0A = companion4.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0Var2, companion4.e());
                        z4.b(mVarA, i0VarF2, companion4.g());
                        z4.b(mVarA, eVarE3, companion4.f());
                        function2B = companion4.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        eVar5 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        mVarA2.n();
                        j0Var3 = j0Var2;
                        eVar5 = eVar4;
                        hVar2 = hVar;
                    }
                    eVar6 = eVar3;
                    f8 = f7;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (mVarA2.u(f7)) {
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
                            if (mVarA2.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i19 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = b2.e.INSTANCE.e();
                        } else {
                            eVarE = eVar4;
                        }
                        if (i11 != 0) {
                            hVarE = x2.h.INSTANCE.e();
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
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            mVarA2.s(1899234820);
                            androidx.compose.ui.e.Companion companion5 = androidx.compose.ui.e.INSTANCE;
                            if ((i8 & 112) == 32) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            i18 = 0;
                            eVarF = p002g3.u.f(companion5, false, (Function1) objN2, 1, null);
                            mVarA2.q();
                        } else {
                            i18 = 0;
                            mVarA2.s(1899393602);
                            mVarA2.q();
                            eVarF = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarB3 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objN = mVarA2.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = a.f3103a;
                            mVarA2.G(objN);
                        }
                        x2.d0 d0Var3 = (x2.d0) objN;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarB3);
                        p008n1.i0 i0VarF3 = mVarA2.f();
                        z2.g.Companion companion6 = z2.g.INSTANCE;
                        function0A = companion6.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0Var3, companion6.e());
                        z4.b(mVarA, i0VarF3, companion6.g());
                        z4.b(mVarA, eVarE4, companion6.f());
                        function2B = companion6.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        eVar5 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        mVarA2.n();
                        j0Var3 = j0Var2;
                        eVar5 = eVar4;
                        hVar2 = hVar;
                    }
                    eVar6 = eVar3;
                    f8 = f7;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion7 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion7, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB4 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var4 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarB4);
                    p008n1.i0 i0VarF4 = mVarA2.f();
                    z2.g.Companion companion8 = z2.g.INSTANCE;
                    function0A = companion8.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var4, companion8.e());
                    z4.b(mVarA, i0VarF4, companion8.g());
                    z4.b(mVarA, eVarE5, companion8.f());
                    function2B = companion8.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar4 = eVar2;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA2.changed(hVar)) {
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
                        if (mVarA2.u(f7)) {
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
                            if (mVarA2.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i19 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = b2.e.INSTANCE.e();
                        } else {
                            eVarE = eVar4;
                        }
                        if (i11 != 0) {
                            hVarE = x2.h.INSTANCE.e();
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
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            mVarA2.s(1899234820);
                            androidx.compose.ui.e.Companion companion9 = androidx.compose.ui.e.INSTANCE;
                            if ((i8 & 112) == 32) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            i18 = 0;
                            eVarF = p002g3.u.f(companion9, false, (Function1) objN2, 1, null);
                            mVarA2.q();
                        } else {
                            i18 = 0;
                            mVarA2.s(1899393602);
                            mVarA2.q();
                            eVarF = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarB5 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objN = mVarA2.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = a.f3103a;
                            mVarA2.G(objN);
                        }
                        x2.d0 d0Var5 = (x2.d0) objN;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarB5);
                        p008n1.i0 i0VarF5 = mVarA2.f();
                        z2.g.Companion companion10 = z2.g.INSTANCE;
                        function0A = companion10.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0Var5, companion10.e());
                        z4.b(mVarA, i0VarF5, companion10.g());
                        z4.b(mVarA, eVarE6, companion10.f());
                        function2B = companion10.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        eVar5 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        mVarA2.n();
                        j0Var3 = j0Var2;
                        eVar5 = eVar4;
                        hVar2 = hVar;
                    }
                    eVar6 = eVar3;
                    f8 = f7;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion11 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion11, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB6 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var6 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarB6);
                    p008n1.i0 i0VarF6 = mVarA2.f();
                    z2.g.Companion companion12 = z2.g.INSTANCE;
                    function0A = companion12.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var6, companion12.e());
                    z4.b(mVarA, i0VarF6, companion12.g());
                    z4.b(mVarA, eVarE7, companion12.f());
                    function2B = companion12.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (mVarA2.u(f7)) {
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion13 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion13, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB7 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var7 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarB7);
                    p008n1.i0 i0VarF7 = mVarA2.f();
                    z2.g.Companion companion14 = z2.g.INSTANCE;
                    function0A = companion14.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var7, companion14.e());
                    z4.b(mVarA, i0VarF7, companion14.g());
                    z4.b(mVarA, eVarE8, companion14.f());
                    function2B = companion14.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA2.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i19 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = b2.e.INSTANCE.e();
                } else {
                    eVarE = eVar4;
                }
                if (i11 != 0) {
                    hVarE = x2.h.INSTANCE.e();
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
                if (p008n1.w.P()) {
                    p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    mVarA2.s(1899234820);
                    androidx.compose.ui.e.Companion companion15 = androidx.compose.ui.e.INSTANCE;
                    if ((i8 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    i18 = 0;
                    eVarF = p002g3.u.f(companion15, false, (Function1) objN2, 1, null);
                    mVarA2.q();
                } else {
                    i18 = 0;
                    mVarA2.s(1899393602);
                    mVarA2.q();
                    eVarF = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarB8 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = a.f3103a;
                    mVarA2.G(objN);
                }
                x2.d0 d0Var8 = (x2.d0) objN;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarB8);
                p008n1.i0 i0VarF8 = mVarA2.f();
                z2.g.Companion companion16 = z2.g.INSTANCE;
                function0A = companion16.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var8, companion16.e());
                z4.b(mVarA, i0VarF8, companion16.g());
                z4.b(mVarA, eVarE9, companion16.f());
                function2B = companion16.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar5 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                mVarA2.n();
                j0Var3 = j0Var2;
                eVar5 = eVar4;
                hVar2 = hVar;
            }
            eVar6 = eVar3;
            f8 = f7;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar3 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                eVar4 = eVar2;
                if (mVarA2.changed(eVar4)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA2.changed(hVar)) {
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
                        if (mVarA2.u(f7)) {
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
                            if (mVarA2.changed(j0Var2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i19 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            eVarE = b2.e.INSTANCE.e();
                        } else {
                            eVarE = eVar4;
                        }
                        if (i11 != 0) {
                            hVarE = x2.h.INSTANCE.e();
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
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                        }
                        if (str != null) {
                            mVarA2.s(1899234820);
                            androidx.compose.ui.e.Companion companion17 = androidx.compose.ui.e.INSTANCE;
                            if ((i8 & 112) == 32) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                    public final Object invoke(Object obj) {
                                        return d1.e(str, (p002g3.g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            i18 = 0;
                            eVarF = p002g3.u.f(companion17, false, (Function1) objN2, 1, null);
                            mVarA2.q();
                        } else {
                            i18 = 0;
                            mVarA2.s(1899393602);
                            mVarA2.q();
                            eVarF = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarB9 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                        objN = mVarA2.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = a.f3103a;
                            mVarA2.G(objN);
                        }
                        x2.d0 d0Var9 = (x2.d0) objN;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarB9);
                        p008n1.i0 i0VarF9 = mVarA2.f();
                        z2.g.Companion companion18 = z2.g.INSTANCE;
                        function0A = companion18.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0Var9, companion18.e());
                        z4.b(mVarA, i0VarF9, companion18.g());
                        z4.b(mVarA, eVarE10, companion18.f());
                        function2B = companion18.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        eVar5 = eVarE;
                        hVar2 = hVarE;
                        j0Var3 = j0Var4;
                    } else {
                        mVarA2.n();
                        j0Var3 = j0Var2;
                        eVar5 = eVar4;
                        hVar2 = hVar;
                    }
                    eVar6 = eVar3;
                    f8 = f7;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                            public final Object invoke(Object obj, Object obj2) {
                                return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion19 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion19, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB10 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var10 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarB10);
                    p008n1.i0 i0VarF10 = mVarA2.f();
                    z2.g.Companion companion110 = z2.g.INSTANCE;
                    function0A = companion110.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var10, companion110.e());
                    z4.b(mVarA, i0VarF10, companion110.g());
                    z4.b(mVarA, eVarE11, companion110.f());
                    function2B = companion110.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (mVarA2.u(f7)) {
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion111 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion111, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB11 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var11 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarB11);
                    p008n1.i0 i0VarF11 = mVarA2.f();
                    z2.g.Companion companion112 = z2.g.INSTANCE;
                    function0A = companion112.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var11, companion112.e());
                    z4.b(mVarA, i0VarF11, companion112.g());
                    z4.b(mVarA, eVarE12, companion112.f());
                    function2B = companion112.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA2.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i19 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = b2.e.INSTANCE.e();
                } else {
                    eVarE = eVar4;
                }
                if (i11 != 0) {
                    hVarE = x2.h.INSTANCE.e();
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
                if (p008n1.w.P()) {
                    p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    mVarA2.s(1899234820);
                    androidx.compose.ui.e.Companion companion113 = androidx.compose.ui.e.INSTANCE;
                    if ((i8 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    i18 = 0;
                    eVarF = p002g3.u.f(companion113, false, (Function1) objN2, 1, null);
                    mVarA2.q();
                } else {
                    i18 = 0;
                    mVarA2.s(1899393602);
                    mVarA2.q();
                    eVarF = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarB12 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = a.f3103a;
                    mVarA2.G(objN);
                }
                x2.d0 d0Var12 = (x2.d0) objN;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarB12);
                p008n1.i0 i0VarF12 = mVarA2.f();
                z2.g.Companion companion114 = z2.g.INSTANCE;
                function0A = companion114.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var12, companion114.e());
                z4.b(mVarA, i0VarF12, companion114.g());
                z4.b(mVarA, eVarE13, companion114.f());
                function2B = companion114.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar5 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                mVarA2.n();
                j0Var3 = j0Var2;
                eVar5 = eVar4;
                hVar2 = hVar;
            }
            eVar6 = eVar3;
            f8 = f7;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar4 = eVar2;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                if (mVarA2.changed(hVar)) {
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
                    if (mVarA2.u(f7)) {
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
                        if (mVarA2.changed(j0Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i19 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        eVarE = b2.e.INSTANCE.e();
                    } else {
                        eVarE = eVar4;
                    }
                    if (i11 != 0) {
                        hVarE = x2.h.INSTANCE.e();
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
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                    }
                    if (str != null) {
                        mVarA2.s(1899234820);
                        androidx.compose.ui.e.Companion companion115 = androidx.compose.ui.e.INSTANCE;
                        if ((i8 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                                public final Object invoke(Object obj) {
                                    return d1.e(str, (p002g3.g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        i18 = 0;
                        eVarF = p002g3.u.f(companion115, false, (Function1) objN2, 1, null);
                        mVarA2.q();
                    } else {
                        i18 = 0;
                        mVarA2.s(1899393602);
                        mVarA2.q();
                        eVarF = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarB13 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = a.f3103a;
                        mVarA2.G(objN);
                    }
                    x2.d0 d0Var13 = (x2.d0) objN;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarB13);
                    p008n1.i0 i0VarF13 = mVarA2.f();
                    z2.g.Companion companion116 = z2.g.INSTANCE;
                    function0A = companion116.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0Var13, companion116.e());
                    z4.b(mVarA, i0VarF13, companion116.g());
                    z4.b(mVarA, eVarE14, companion116.f());
                    function2B = companion116.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar5 = eVarE;
                    hVar2 = hVarE;
                    j0Var3 = j0Var4;
                } else {
                    mVarA2.n();
                    j0Var3 = j0Var2;
                    eVar5 = eVar4;
                    hVar2 = hVar;
                }
                eVar6 = eVar3;
                f8 = f7;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA2.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i19 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = b2.e.INSTANCE.e();
                } else {
                    eVarE = eVar4;
                }
                if (i11 != 0) {
                    hVarE = x2.h.INSTANCE.e();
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
                if (p008n1.w.P()) {
                    p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    mVarA2.s(1899234820);
                    androidx.compose.ui.e.Companion companion117 = androidx.compose.ui.e.INSTANCE;
                    if ((i8 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    i18 = 0;
                    eVarF = p002g3.u.f(companion117, false, (Function1) objN2, 1, null);
                    mVarA2.q();
                } else {
                    i18 = 0;
                    mVarA2.s(1899393602);
                    mVarA2.q();
                    eVarF = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarB14 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = a.f3103a;
                    mVarA2.G(objN);
                }
                x2.d0 d0Var14 = (x2.d0) objN;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarB14);
                p008n1.i0 i0VarF14 = mVarA2.f();
                z2.g.Companion companion118 = z2.g.INSTANCE;
                function0A = companion118.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var14, companion118.e());
                z4.b(mVarA, i0VarF14, companion118.g());
                z4.b(mVarA, eVarE15, companion118.f());
                function2B = companion118.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar5 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                mVarA2.n();
                j0Var3 = j0Var2;
                eVar5 = eVar4;
                hVar2 = hVar;
            }
            eVar6 = eVar3;
            f8 = f7;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                f7 = f6;
                if (mVarA2.u(f7)) {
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
                    if (mVarA2.changed(j0Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i19 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    eVarE = b2.e.INSTANCE.e();
                } else {
                    eVarE = eVar4;
                }
                if (i11 != 0) {
                    hVarE = x2.h.INSTANCE.e();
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
                if (p008n1.w.P()) {
                    p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                }
                if (str != null) {
                    mVarA2.s(1899234820);
                    androidx.compose.ui.e.Companion companion119 = androidx.compose.ui.e.INSTANCE;
                    if ((i8 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                            public final Object invoke(Object obj) {
                                return d1.e(str, (p002g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    i18 = 0;
                    eVarF = p002g3.u.f(companion119, false, (Function1) objN2, 1, null);
                    mVarA2.q();
                } else {
                    i18 = 0;
                    mVarA2.s(1899393602);
                    mVarA2.q();
                    eVarF = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarB15 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = a.f3103a;
                    mVarA2.G(objN);
                }
                x2.d0 d0Var15 = (x2.d0) objN;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarB15);
                p008n1.i0 i0VarF15 = mVarA2.f();
                z2.g.Companion companion1110 = z2.g.INSTANCE;
                function0A = companion1110.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0Var15, companion1110.e());
                z4.b(mVarA, i0VarF15, companion1110.g());
                z4.b(mVarA, eVarE16, companion1110.f());
                function2B = companion1110.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar5 = eVarE;
                hVar2 = hVarE;
                j0Var3 = j0Var4;
            } else {
                mVarA2.n();
                j0Var3 = j0Var2;
                eVar5 = eVar4;
                hVar2 = hVar;
            }
            eVar6 = eVar3;
            f8 = f7;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                    public final Object invoke(Object obj, Object obj2) {
                        return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA2.changed(j0Var2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
        }
        if ((i8 & 599187) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i19 != 0) {
                eVar3 = androidx.compose.ui.e.INSTANCE;
            }
            if (i9 != 0) {
                eVarE = b2.e.INSTANCE.e();
            } else {
                eVarE = eVar4;
            }
            if (i11 != 0) {
                hVarE = x2.h.INSTANCE.e();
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
            if (p008n1.w.P()) {
                p008n1.w.Y(1142754848, i8, -1, "androidx.compose.foundation.Image (Image.kt:247)");
            }
            if (str != null) {
                mVarA2.s(1899234820);
                androidx.compose.ui.e.Companion companion1111 = androidx.compose.ui.e.INSTANCE;
                if ((i8 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN2 = mVarA2.N();
                if (z6) {
                    objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                        public final Object invoke(Object obj) {
                            return d1.e(str, (p002g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: androidx.compose.foundation.a1
                        public final Object invoke(Object obj) {
                            return d1.e(str, (p002g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                i18 = 0;
                eVarF = p002g3.u.f(companion1111, false, (Function1) objN2, 1, null);
                mVarA2.q();
            } else {
                i18 = 0;
                mVarA2.s(1899393602);
                mVarA2.q();
                eVarF = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVarB16 = androidx.compose.ui.draw.d.b(f2.e.b(eVar3.then(eVarF)), dVar2, false, eVarE, hVarE, f7, j0Var4, 2, null);
            objN = mVarA2.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = a.f3103a;
                mVarA2.G(objN);
            }
            x2.d0 d0Var16 = (x2.d0) objN;
            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
            androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA2, eVarB16);
            p008n1.i0 i0VarF16 = mVarA2.f();
            z2.g.Companion companion1112 = z2.g.INSTANCE;
            function0A = companion1112.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0Var16, companion1112.e());
            z4.b(mVarA, i0VarF16, companion1112.g());
            z4.b(mVarA, eVarE17, companion1112.f());
            function2B = companion1112.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            mVarA2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar5 = eVarE;
            hVar2 = hVarE;
            j0Var3 = j0Var4;
        } else {
            mVarA2.n();
            j0Var3 = j0Var2;
            eVar5 = eVar4;
            hVar2 = hVar;
        }
        eVar6 = eVar3;
        f8 = f7;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: androidx.compose.foundation.b1
                public final Object invoke(Object obj, Object obj2) {
                    return d1.f(dVar, str, eVar6, eVar5, hVar2, f8, j0Var3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(@NotNull m2.d dVar, @Nullable String str, @Nullable androidx.compose.ui.e eVar, @Nullable b2.e eVar2, @Nullable x2.h hVar, float f6, @Nullable androidx.compose.ui.graphics.j0 j0Var, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 4) != 0) {
            eVar = androidx.compose.ui.e.INSTANCE;
        }
        androidx.compose.ui.e eVar3 = eVar;
        if ((i7 & 8) != 0) {
            eVar2 = b2.e.INSTANCE.e();
        }
        b2.e eVar4 = eVar2;
        x2.h hVarE = (i7 & 16) != 0 ? x2.h.INSTANCE.e() : hVar;
        float f7 = (i7 & 32) != 0 ? 1.0f : f6;
        androidx.compose.ui.graphics.j0 j0Var2 = (i7 & 64) != 0 ? null : j0Var;
        if (p008n1.w.P()) {
            p008n1.w.Y(1595907091, i6, -1, "androidx.compose.foundation.Image (Image.kt:202)");
        }
        c(m2.r.g(dVar, mVar, i6 & 14), str, eVar3, eVar4, hVarE, f7, j0Var2, mVar, m2.q.f19302n | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6), 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, p002g3.g0 g0Var) {
        p002g3.d0.f0(g0Var, str);
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(l2.d dVar, String str, androidx.compose.ui.e eVar, b2.e eVar2, x2.h hVar, float f6, androidx.compose.ui.graphics.j0 j0Var, int i6, int i7, p008n1.m mVar, int i8) {
        c(dVar, str, eVar, eVar2, hVar, f6, j0Var, mVar, p008n1.b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void g(@NotNull androidx.compose.ui.graphics.z0 z0Var, @Nullable String str, @Nullable androidx.compose.ui.e eVar, @Nullable b2.e eVar2, @Nullable x2.h hVar, float f6, @Nullable androidx.compose.ui.graphics.j0 j0Var, int i6, @Nullable p008n1.m mVar, int i7, int i8) {
        androidx.compose.ui.e eVar3 = (i8 & 4) != 0 ? androidx.compose.ui.e.INSTANCE : eVar;
        b2.e eVarE = (i8 & 8) != 0 ? b2.e.INSTANCE.e() : eVar2;
        x2.h hVarE = (i8 & 16) != 0 ? x2.h.INSTANCE.e() : hVar;
        float f7 = (i8 & 32) != 0 ? 1.0f : f6;
        androidx.compose.ui.graphics.j0 j0Var2 = (i8 & 64) != 0 ? null : j0Var;
        int iB = (i8 & 128) != 0 ? j2.f.INSTANCE.b() : i6;
        if (p008n1.w.P()) {
            p008n1.w.Y(-1396260732, i7, -1, "androidx.compose.foundation.Image (Image.kt:156)");
        }
        boolean zChanged = mVar.changed(z0Var);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = l2.b.b(z0Var, 0L, 0L, iB, 6, null);
            mVar.G(objN);
        }
        c((BitmapPainter) objN, str, eVar3, eVarE, hVarE, f7, j0Var2, mVar, i7 & 4194288, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
    }
}
