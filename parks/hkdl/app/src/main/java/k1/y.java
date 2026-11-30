package k1;

import ab.s;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.utils.StreamSearcher;
import cb.c;
import cb.m;
import coil3.compose.internal.SubcomposeContentPainterElement;
import g2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rb.ImageRequest;
import s1.v;
import sb.j;
import u2.d0;
import u2.h;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aº\u0001\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a \u0001\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0004\b \u0010!\u001ag\u0010$\u001a\u00020\u000b*\u00020\u00192\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"", "model", "", "contentDescription", "Lab/s;", "imageLoader", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lbb/e$c;", "transform", "", "onState", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "clipToBounds", "Lbb/z;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Ljava/lang/Object;Ljava/lang/String;Lab/s;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Lcb/c;", "state", "e", "(Lcb/c;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Li2/d;", "painter", "f", "(Lbb/z;Landroidx/compose/ui/Modifier;Li2/d;Ljava/lang/String;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ZLandroidx/compose/runtime/Composer;II)V", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt\n+ 2 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,325:1\n149#2:326\n149#2:328\n75#3:327\n75#3:329\n70#4,6:330\n77#4:366\n79#5,6:336\n86#5,3:351\n89#5,2:360\n93#5:365\n121#5,6:367\n128#5,4:382\n132#5:392\n134#5:395\n347#6,9:342\n356#6,3:362\n272#6,9:373\n281#6,2:393\n4206#7,6:354\n4206#7,6:386\n1#8:396\n*S KotlinDebug\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt\n*L\n84#1:326\n143#1:328\n84#1:327\n143#1:329\n189#1:330,6\n189#1:366\n189#1:336,6\n189#1:351,3\n189#1:360,2\n189#1:365\n277#1:367,6\n277#1:382,4\n277#1:392\n277#1:395\n189#1:342,9\n189#1:362,3\n277#1:373,9\n277#1:393,2\n189#1:354,6\n277#1:386,6\n*E\n"})
public final class y {
    public static final void d(Object obj, String str, s sVar, Modifier modifier, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, Function3<? super z, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i2, int i3, int i4) {
        Modifier modifier2 = (i4 & 8) != 0 ? Modifier.a : modifier;
        Function1<? super e.c, ? extends e.c> function1A = (i4 & 16) != 0 ? e.INSTANCE.a() : function1;
        Function1<? super e.c, Unit> function4 = (i4 & 32) != 0 ? null : function2;
        e eVarE = (i4 & 64) != 0 ? e.a.e() : eVar;
        h hVarE = (i4 & 128) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 256) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 512) != 0 ? null : j0Var;
        int iB = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? f.s0.b() : i;
        boolean z2 = (i4 & 2048) != 0 ? true : z;
        if (d.P()) {
            d.Y(-734720902, i2, i3, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:141)");
        }
        int i5 = i2 >> 3;
        e(new c(obj, (c) composer.p(g2.c()), sVar), str, modifier2, function1A, function4, eVarE, hVarE, f2, j0Var2, iB, z2, function3, composer, (i2 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (i5 & 234881024) | ((i3 << 27) & 1879048192), (i3 >> 3) & 126, 0);
        if (d.P()) {
            d.X();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:110:0x0175  */
    /* JADX WARN: Code duplicated, block: B:112:0x0198  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:123:0x0212  */
    /* JADX WARN: Code duplicated, block: B:126:0x024f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0254  */
    /* JADX WARN: Code duplicated, block: B:131:0x025f  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:99:0x011b  */
    private static final void e(final c cVar, final String str, Modifier modifier, final Function1<? super e.c, ? extends e.c> function1, final Function1<? super e.c, Unit> function2, final e eVar, final h hVar, final float f, final j0 j0Var, final int i, final boolean z, final Function3<? super z, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Function1<? super e.c, ? extends e.c> function4;
        int i6;
        int i7;
        boolean z2;
        final Modifier modifier2;
        d3 d3VarF;
        Modifier modifier3;
        int i8;
        int i9;
        final e eVarA;
        final j sizeResolver;
        Modifier modifier4;
        int iA;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Composer composerD = composer.D(-205779950);
        if ((i2 & 6) == 0) {
            i5 = (composerD.changed(cVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerD.changed(str) ? 32 : 16;
        }
        int i18 = i4 & 4;
        if (i18 == 0) {
            if ((i2 & 384) == 0) {
                i5 |= composerD.changed(modifier) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                function4 = function1;
                if (composerD.R(function4)) {
                    i17 = 2048;
                } else {
                    i17 = StreamSearcher.MAX_PATTERN_LENGTH;
                }
                i5 |= i17;
            } else {
                function4 = function1;
            }
            if ((i2 & 24576) != 0) {
                if (composerD.R(function2)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i5 |= i16;
            }
            if ((i2 & 196608) == 0) {
                if (composerD.changed(eVar)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i5 |= i15;
            }
            if ((i2 & 1572864) == 0) {
                if (composerD.changed(hVar)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i2 & 12582912) == 0) {
                if (composerD.x(f)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
            if ((i2 & 100663296) == 0) {
                if (composerD.changed(j0Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            if ((i2 & 805306368) == 0) {
                if (composerD.z(i)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            if ((i3 & 6) == 0) {
                if (composerD.w(z)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                i6 = i3 | i10;
            } else {
                i6 = i3;
            }
            if ((i3 & 48) == 0) {
                i6 |= composerD.R(function3) ? 32 : 16;
            }
            i7 = i6;
            if ((306783379 & i5) == 306783378 || (i7 & 19) != 18) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i5 & 1)) {
                if (i18 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (d.P()) {
                    d.Y(-205779950, i5, i7, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:170)");
                }
                ImageRequest imageRequestM = m.m(cVar.getModel(), hVar, composerD, (i5 >> 15) & 112);
                i8 = i5 >> 6;
                i9 = i5 >> 12;
                eVarA = f.a(imageRequestM, cVar.getImageLoader(), function4, function2, hVar, i, composerD, ((i5 >> 3) & 8064) | (i8 & 57344) | (i9 & 458752), 0);
                sizeResolver = imageRequestM.getSizeResolver();
                if (sizeResolver instanceof j) {
                    composerD.v(-1470550590);
                    composerD = composerD;
                    modifier4 = modifier3;
                    androidx.compose.foundation.layout.y.c(modifier4, eVar, true, v.e(-374957172, true, new Function3() { // from class: bb.v
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return y.h(sizeResolver, function3, eVarA, str, eVar, hVar, f, j0Var, z, (z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, (i8 & 14) | 3456 | (i9 & 112), 0);
                    composerD.t();
                } else {
                    composerD.v(-1471239317);
                    d0 d0VarI = p.i(eVar, true);
                    iA = g.a(composerD, 0);
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                    g.a aVar = g.y0;
                    function0A = aVar.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI, aVar.e());
                    q3.b(composerA, c0VarI, aVar.g());
                    function2B = aVar.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE, aVar.f());
                    function3.invoke(new RealSubcomposeAsyncImageScope(androidx.compose.foundation.layout.v.a, eVarA, str, eVar, hVar, f, j0Var, z), composerD, Integer.valueOf(i7 & 112));
                    composerD.l();
                    composerD.t();
                    composerD = composerD;
                    modifier4 = modifier3;
                }
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier4;
            } else {
                composerD.r();
                modifier2 = modifier;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: bb.w
                    public final Object invoke(Object obj, Object obj2) {
                        return y.i(cVar, str, modifier2, function1, function2, eVar, hVar, f, j0Var, i, z, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        if ((i2 & 3072) == 0) {
            function4 = function1;
            if (composerD.R(function4)) {
                i17 = 2048;
            } else {
                i17 = StreamSearcher.MAX_PATTERN_LENGTH;
            }
            i5 |= i17;
        } else {
            function4 = function1;
        }
        if ((i2 & 24576) != 0) {
            if (composerD.R(function2)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i5 |= i16;
        }
        if ((i2 & 196608) == 0) {
            if (composerD.changed(eVar)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i5 |= i15;
        }
        if ((i2 & 1572864) == 0) {
            if (composerD.changed(hVar)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i5 |= i14;
        }
        if ((i2 & 12582912) == 0) {
            if (composerD.x(f)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i5 |= i13;
        }
        if ((i2 & 100663296) == 0) {
            if (composerD.changed(j0Var)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i5 |= i12;
        }
        if ((i2 & 805306368) == 0) {
            if (composerD.z(i)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i5 |= i11;
        }
        if ((i3 & 6) == 0) {
            if (composerD.w(z)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            i6 = i3 | i10;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= composerD.R(function3) ? 32 : 16;
        }
        i7 = i6;
        if ((306783379 & i5) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (composerD.g(z2, i5 & 1)) {
            if (i18 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier;
            }
            if (d.P()) {
                d.Y(-205779950, i5, i7, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:170)");
            }
            ImageRequest imageRequestM2 = m.m(cVar.getModel(), hVar, composerD, (i5 >> 15) & 112);
            i8 = i5 >> 6;
            i9 = i5 >> 12;
            eVarA = f.a(imageRequestM2, cVar.getImageLoader(), function4, function2, hVar, i, composerD, ((i5 >> 3) & 8064) | (i8 & 57344) | (i9 & 458752), 0);
            sizeResolver = imageRequestM2.getSizeResolver();
            if (sizeResolver instanceof j) {
                composerD.v(-1471239317);
                d0 d0VarI2 = p.i(eVar, true);
                iA = g.a(composerD, 0);
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier3);
                g.a aVar2 = g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI2, aVar2.e());
                q3.b(composerA, c0VarI2, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE2, aVar2.f());
                function3.invoke(new RealSubcomposeAsyncImageScope(androidx.compose.foundation.layout.v.a, eVarA, str, eVar, hVar, f, j0Var, z), composerD, Integer.valueOf(i7 & 112));
                composerD.l();
                composerD.t();
                composerD = composerD;
                modifier4 = modifier3;
            } else {
                composerD.v(-1470550590);
                composerD = composerD;
                modifier4 = modifier3;
                androidx.compose.foundation.layout.y.c(modifier4, eVar, true, v.e(-374957172, true, new Function3() { // from class: bb.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return y.h(sizeResolver, function3, eVarA, str, eVar, hVar, f, j0Var, z, (z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, (i8 & 14) | 3456 | (i9 & 112), 0);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier4;
        } else {
            composerD.r();
            modifier2 = modifier;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: bb.w
                public final Object invoke(Object obj, Object obj2) {
                    return y.i(cVar, str, modifier2, function1, function2, eVar, hVar, f, j0Var, i, z, function3, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0107  */
    /* JADX WARN: Code duplicated, block: B:101:0x0109  */
    /* JADX WARN: Code duplicated, block: B:104:0x0112  */
    /* JADX WARN: Code duplicated, block: B:130:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x015e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0165  */
    /* JADX WARN: Code duplicated, block: B:137:0x0170  */
    /* JADX WARN: Code duplicated, block: B:140:0x017b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0186  */
    /* JADX WARN: Code duplicated, block: B:146:0x0191  */
    /* JADX WARN: Code duplicated, block: B:149:0x019c  */
    /* JADX WARN: Code duplicated, block: B:152:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:161:0x0202  */
    /* JADX WARN: Code duplicated, block: B:162:0x0206  */
    /* JADX WARN: Code duplicated, block: B:167:0x023c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0253  */
    /* JADX WARN: Code duplicated, block: B:172:0x025f  */
    /* JADX WARN: Code duplicated, block: B:175:0x026b  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00df  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fb  */
    public static final void f(final z zVar, Modifier modifier, i2.d dVar, String str, e eVar, h hVar, float f, j0 j0Var, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        i2.d painter;
        String contentDescription;
        e alignment;
        h contentScale;
        float alpha;
        j0 colorFilter;
        boolean clipToBounds;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final i2.d dVar2;
        final String str2;
        final e eVar2;
        final h hVar2;
        final float f2;
        final j0 j0Var2;
        final boolean z3;
        d3 d3VarF;
        int iA;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i4;
        Composer composerD = composer.D(-1375825518);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(zVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 1;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 2) == 0) {
                    painter = dVar;
                    int i6 = composerD.R(painter) ? 256 : 128;
                    i3 |= i6;
                } else {
                    painter = dVar;
                }
                i3 |= i6;
            } else {
                painter = dVar;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 4) == 0) {
                    contentDescription = str;
                    if (composerD.changed(contentDescription)) {
                        i4 = 2048;
                    }
                    i3 |= i4;
                } else {
                    contentDescription = str;
                }
                i4 = StreamSearcher.MAX_PATTERN_LENGTH;
                i3 |= i4;
            } else {
                contentDescription = str;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 8) == 0) {
                    alignment = eVar;
                    int i7 = composerD.changed(alignment) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    alignment = eVar;
                }
                i3 |= i7;
            } else {
                alignment = eVar;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 16) == 0) {
                    contentScale = hVar;
                    int i8 = composerD.changed(contentScale) ? 131072 : 65536;
                    i3 |= i8;
                } else {
                    contentScale = hVar;
                }
                i3 |= i8;
            } else {
                contentScale = hVar;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 32) == 0) {
                    alpha = f;
                    int i9 = composerD.x(alpha) ? 1048576 : 524288;
                    i3 |= i9;
                } else {
                    alpha = f;
                }
                i3 |= i9;
            } else {
                alpha = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 64) == 0) {
                    colorFilter = j0Var;
                    int i10 = composerD.changed(colorFilter) ? 8388608 : 4194304;
                    i3 |= i10;
                } else {
                    colorFilter = j0Var;
                }
                i3 |= i10;
            } else {
                colorFilter = j0Var;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & 128) == 0) {
                    clipToBounds = z;
                    int i11 = composerD.w(clipToBounds) ? 67108864 : 33554432;
                    i3 |= i11;
                } else {
                    clipToBounds = z;
                }
                i3 |= i11;
            } else {
                clipToBounds = z;
            }
            if ((38347923 & i3) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i5 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -897;
                        painter = zVar.getPainter();
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -7169;
                        contentDescription = zVar.getContentDescription();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                        alignment = zVar.getAlignment();
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -458753;
                        contentScale = zVar.getContentScale();
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -3670017;
                        alpha = zVar.getAlpha();
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -29360129;
                        colorFilter = zVar.getColorFilter();
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -234881025;
                        clipToBounds = zVar.getClipToBounds();
                    }
                } else {
                    composerD.r();
                    if ((i2 & 2) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -458753;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -3670017;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -29360129;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -234881025;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1375825518, i3, -1, "coil3.compose.SubcomposeAsyncImageContent (SubcomposeAsyncImage.kt:276)");
                }
                Modifier modifierThen = modifier2.then(new SubcomposeContentPainterElement(painter, alignment, contentScale, alpha, colorFilter, clipToBounds, contentDescription));
                d0 d0VarF = m.f();
                iA = g.a(composerD, 0);
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
                c0 c0VarI = composerD.i();
                g.a aVar = g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                composer2 = composerD;
                q3.b(composerA, d0VarF, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                q3.b(composerA, modifierE, aVar.f());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                composer2.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composer2 = composerD;
                composer2.r();
            }
            modifier3 = modifier2;
            dVar2 = painter;
            str2 = contentDescription;
            eVar2 = alignment;
            hVar2 = contentScale;
            f2 = alpha;
            j0Var2 = colorFilter;
            z3 = clipToBounds;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: bb.x
                    public final Object invoke(Object obj, Object obj2) {
                        return y.g(zVar, modifier3, dVar2, str2, eVar2, hVar2, f2, j0Var2, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 2) == 0) {
                painter = dVar;
                if (composerD.R(painter)) {
                }
                i3 |= i6;
            } else {
                painter = dVar;
            }
            i3 |= i6;
        } else {
            painter = dVar;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 4) == 0) {
                contentDescription = str;
                if (composerD.changed(contentDescription)) {
                    i4 = 2048;
                }
                i3 |= i4;
            } else {
                contentDescription = str;
            }
            i4 = StreamSearcher.MAX_PATTERN_LENGTH;
            i3 |= i4;
        } else {
            contentDescription = str;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 8) == 0) {
                alignment = eVar;
                if (composerD.changed(alignment)) {
                }
                i3 |= i7;
            } else {
                alignment = eVar;
            }
            i3 |= i7;
        } else {
            alignment = eVar;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 16) == 0) {
                contentScale = hVar;
                if (composerD.changed(contentScale)) {
                }
                i3 |= i8;
            } else {
                contentScale = hVar;
            }
            i3 |= i8;
        } else {
            contentScale = hVar;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 32) == 0) {
                alpha = f;
                if (composerD.x(alpha)) {
                }
                i3 |= i9;
            } else {
                alpha = f;
            }
            i3 |= i9;
        } else {
            alpha = f;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 64) == 0) {
                colorFilter = j0Var;
                if (composerD.changed(colorFilter)) {
                }
                i3 |= i10;
            } else {
                colorFilter = j0Var;
            }
            i3 |= i10;
        } else {
            colorFilter = j0Var;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & 128) == 0) {
                clipToBounds = z;
                if (composerD.w(clipToBounds)) {
                }
                i3 |= i11;
            } else {
                clipToBounds = z;
            }
            i3 |= i11;
        } else {
            clipToBounds = z;
        }
        if ((38347923 & i3) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerD.g(z2, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -897;
                    painter = zVar.getPainter();
                }
                if ((i2 & 4) != 0) {
                    i3 &= -7169;
                    contentDescription = zVar.getContentDescription();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -57345;
                    alignment = zVar.getAlignment();
                }
                if ((i2 & 16) != 0) {
                    i3 &= -458753;
                    contentScale = zVar.getContentScale();
                }
                if ((i2 & 32) != 0) {
                    i3 &= -3670017;
                    alpha = zVar.getAlpha();
                }
                if ((i2 & 64) != 0) {
                    i3 &= -29360129;
                    colorFilter = zVar.getColorFilter();
                }
                if ((i2 & 128) != 0) {
                    i3 &= -234881025;
                    clipToBounds = zVar.getClipToBounds();
                }
            } else {
                if (i5 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -897;
                    painter = zVar.getPainter();
                }
                if ((i2 & 4) != 0) {
                    i3 &= -7169;
                    contentDescription = zVar.getContentDescription();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -57345;
                    alignment = zVar.getAlignment();
                }
                if ((i2 & 16) != 0) {
                    i3 &= -458753;
                    contentScale = zVar.getContentScale();
                }
                if ((i2 & 32) != 0) {
                    i3 &= -3670017;
                    alpha = zVar.getAlpha();
                }
                if ((i2 & 64) != 0) {
                    i3 &= -29360129;
                    colorFilter = zVar.getColorFilter();
                }
                if ((i2 & 128) != 0) {
                    i3 &= -234881025;
                    clipToBounds = zVar.getClipToBounds();
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1375825518, i3, -1, "coil3.compose.SubcomposeAsyncImageContent (SubcomposeAsyncImage.kt:276)");
            }
            Modifier modifierThen2 = modifier2.then(new SubcomposeContentPainterElement(painter, alignment, contentScale, alpha, colorFilter, clipToBounds, contentDescription));
            d0 d0VarF2 = m.f();
            iA = g.a(composerD, 0);
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierThen2);
            c0 c0VarI2 = composerD.i();
            g.a aVar2 = g.y0;
            function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            composer2 = composerD;
            q3.b(composerA, d0VarF2, aVar2.e());
            q3.b(composerA, c0VarI2, aVar2.g());
            q3.b(composerA, modifierE2, aVar2.f());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        modifier3 = modifier2;
        dVar2 = painter;
        str2 = contentDescription;
        eVar2 = alignment;
        hVar2 = contentScale;
        f2 = alpha;
        j0Var2 = colorFilter;
        z3 = clipToBounds;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: bb.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.g(zVar, modifier3, dVar2, str2, eVar2, hVar2, f2, j0Var2, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(z zVar, Modifier modifier, i2.d dVar, String str, e eVar, h hVar, float f, j0 j0Var, boolean z, int i, int i2, Composer composer, int i3) {
        f(zVar, modifier, dVar, str, eVar, hVar, f, j0Var, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(j jVar, Function3 function3, e eVar, String str, e eVar2, h hVar, float f, j0 j0Var, boolean z, z zVar, Composer composer, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(zVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-374957172, i2, -1, "coil3.compose.SubcomposeAsyncImage.<anonymous> (SubcomposeAsyncImage.kt:215)");
            }
            ((j) jVar).w(zVar.c());
            function3.invoke(new RealSubcomposeAsyncImageScope(zVar, eVar, str, eVar2, hVar, f, j0Var, z), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(c cVar, String str, Modifier modifier, Function1 function1, Function1 function2, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, Function3 function3, int i2, int i3, int i4, Composer composer, int i5) {
        e(cVar, str, modifier, function1, function2, eVar, hVar, f, j0Var, i, z, function3, composer, k2.a(i2 | 1), k2.a(i3), i4);
        return Unit.INSTANCE;
    }
}
