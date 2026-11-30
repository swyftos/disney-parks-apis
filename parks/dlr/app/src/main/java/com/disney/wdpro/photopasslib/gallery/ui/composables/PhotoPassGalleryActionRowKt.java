package com.disney.wdpro.photopasslib.gallery.ui.composables;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001ar\u0010\u0014\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"", "iconRes", "Lx3/h;", "iconSize", "", "accessibilityDescription", "Lkotlin/Function0;", "", "onClick", "startPadding", "endPadding", "arrowSize", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "content", "PhotoPassGalleryActionRow-1nPm5Vs", "(IFLjava/lang/String;Lkotlin/jvm/functions/Function0;FFFLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "PhotoPassGalleryActionRow", "PhotoPassGalleryActionRowGlueTextPreview", "(Ln1/m;I)V", "PhotoPassGalleryActionRowMultilinePreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryActionRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryActionRow.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryActionRowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,158:1\n1282#2,6:159\n99#3:165\n96#3,9:166\n106#3:205\n80#4,6:175\n87#4,3:190\n90#4,2:199\n94#4:204\n391#5,9:181\n400#5,3:201\n4360#6,6:193\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryActionRow.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryActionRowKt\n*L\n68#1:159,6\n64#1:165\n64#1:166,9\n64#1:205\n64#1:175,6\n64#1:190,3\n64#1:199,2\n64#1:204\n64#1:181,9\n64#1:201,3\n64#1:193,6\n*E\n"})
public final class PhotoPassGalleryActionRowKt {
    /* JADX WARN: Code duplicated, block: B:103:0x01be  */
    /* JADX WARN: Code duplicated, block: B:106:0x0219  */
    /* JADX WARN: Code duplicated, block: B:108:0x021f  */
    /* JADX WARN: Code duplicated, block: B:111:0x022b  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181  */
    /* JADX WARN: Code duplicated, block: B:97:0x018d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0191  */
    /* JADX INFO: renamed from: PhotoPassGalleryActionRow-1nPm5Vs, reason: not valid java name */
    public static final void m359PhotoPassGalleryActionRow1nPm5Vs(final int i, final float f, @NotNull final String str, @NotNull final Function0<Unit> function0, final float f2, final float f3, final float f4, @Nullable androidx.compose.ui.e eVar, @NotNull final Function3<? super f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z2;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i5;
        Intrinsics.checkNotNullParameter(str, "accessibilityDescription");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function3, "content");
        n1.m mVarA2 = mVar.A(-873123766);
        if ((i2 & 6) == 0) {
            i4 = (mVarA2.w(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA2.u(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA2.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA2.P(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA2.u(f2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA2.u(f3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= mVarA2.u(f4) ? 1048576 : 524288;
        }
        int i6 = i3 & 128;
        if (i6 == 0) {
            if ((12582912 & i2) == 0) {
                eVar2 = eVar;
                i4 |= mVarA2.changed(eVar2) ? 8388608 : 4194304;
            }
            if ((i2 & 100663296) == 0) {
                if (mVarA2.P(function3)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i4 |= i5;
            }
            if ((i4 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i4 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-873123766, i4, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryActionRow (PhotoPassGalleryActionRow.kt:62)");
                }
                b2.e.c cVarI = b2.e.a.i();
                androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                if ((i4 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA2.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.o1
                        public final Object invoke(Object obj) {
                            return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRow_1nPm5Vs$lambda$0$0(str, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVar5 = eVar4;
                int i7 = i4;
                androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.z.j(g3.u.e(eVarH, true, (Function1) objN), false, (String) null, (g3.j) null, (f0.m) null, function0, 15, (Object) null), f2, 0.0f, f3, 0.0f, 10, (Object) null);
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarR);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                g3 g3Var = g3.a;
                l2.d dVarC = e3.d.c(i, mVarA2, i7 & 14);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                mVar2 = mVarA2;
                androidx.compose.foundation.d1.c(dVarC, (String) null, i3.r(aVar2, f), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar2, 48, 120);
                function3.invoke(g3Var, mVar2, Integer.valueOf(((i7 >> 21) & 112) | 6));
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.missing_photos_banner_arrow, mVar2, 0), (String) null, i3.r(aVar2, f4), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar2, 48, 120);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRow_1nPm5Vs$lambda$2(i, f, str, function0, f2, f3, f4, eVar3, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 12582912;
        eVar2 = eVar;
        if ((i2 & 100663296) == 0) {
            if (mVarA2.P(function3)) {
                i5 = 67108864;
            } else {
                i5 = 33554432;
            }
            i4 |= i5;
        }
        if ((i4 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i4 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-873123766, i4, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryActionRow (PhotoPassGalleryActionRow.kt:62)");
            }
            b2.e.c cVarI2 = b2.e.a.i();
            androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
            if ((i4 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA2.N();
            if (z2) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.o1
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRow_1nPm5Vs$lambda$0$0(str, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.o1
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRow_1nPm5Vs$lambda$0$0(str, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVar6 = eVar4;
            int i8 = i4;
            androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.z.j(g3.u.e(eVarH2, true, (Function1) objN), false, (String) null, (g3.j) null, (f0.m) null, function0, 15, (Object) null), f2, 0.0f, f3, 0.0f, 10, (Object) null);
            x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI2, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarR2);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            g3 g3Var2 = g3.a;
            l2.d dVarC2 = e3.d.c(i, mVarA2, i8 & 14);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            mVar2 = mVarA2;
            androidx.compose.foundation.d1.c(dVarC2, (String) null, i3.r(aVar4, f), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar2, 48, 120);
            function3.invoke(g3Var2, mVar2, Integer.valueOf(((i8 >> 21) & 112) | 6));
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.missing_photos_banner_arrow, mVar2, 0), (String) null, i3.r(aVar4, f4), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar2, 48, 120);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.p1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRow_1nPm5Vs$lambda$2(i, f, str, function0, f2, f3, f4, eVar3, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PhotoPassGalleryActionRowGlueTextPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1536800151);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1536800151, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryActionRowGlueTextPreview (PhotoPassGalleryActionRow.kt:97)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryActionRowKt.INSTANCE.m310getLambda$1119233698$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.r1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRowGlueTextPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryActionRowGlueTextPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryActionRowGlueTextPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryActionRowMultilinePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1721085594);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1721085594, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryActionRowMultilinePreview (PhotoPassGalleryActionRow.kt:123)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryActionRowKt.INSTANCE.m312getLambda$1661427439$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.q1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryActionRowKt.PhotoPassGalleryActionRowMultilinePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryActionRowMultilinePreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryActionRowMultilinePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryActionRow_1nPm5Vs$lambda$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryActionRow_1nPm5Vs$lambda$2(int i, float f, String str, Function0 function0, float f2, float f3, float f4, androidx.compose.ui.e eVar, Function3 function3, int i2, int i3, n1.m mVar, int i4) {
        m359PhotoPassGalleryActionRow1nPm5Vs(i, f, str, function0, f2, f3, f4, eVar, function3, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
