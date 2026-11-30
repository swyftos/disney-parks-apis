package ln0;

import android.content.Context;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import bb.t;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.AsyncImageExKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.u;
import g1.af;
import g3.z2;
import jl.SectionDisplayModel;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import rb.f;
import rb.k;
import u2.d0;
import u2.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/r;", "sectionDisplayModel", C4Constants.LogDomain.DEFAULT, "i", "(Landroidx/compose/ui/Modifier;Ljl/r;Landroidx/compose/runtime/Composer;I)V", C4Constants.LogDomain.DEFAULT, "imageRes", C4Constants.LogDomain.DEFAULT, "imageContentDescription", "f", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Section.kt\ncom/disney/hkdlfulfillment/view/compose/SectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,112:1\n87#2:113\n84#2,9:114\n94#2:167\n80#3,6:123\n87#3,3:138\n90#3,2:147\n94#3:166\n80#3,6:177\n87#3,3:192\n90#3,2:201\n94#3:214\n391#4,9:129\n400#4:149\n401#4,2:164\n391#4,9:183\n400#4:203\n401#4,2:212\n4360#5,6:141\n4360#5,6:195\n1282#6,6:150\n1282#6,6:156\n1282#6,6:206\n113#7:162\n113#7:163\n70#8:168\n68#8,8:169\n77#8:215\n75#9:204\n75#9:205\n*S KotlinDebug\n*F\n+ 1 Section.kt\ncom/disney/hkdlfulfillment/view/compose/SectionKt\n*L\n36#1:113\n36#1:114,9\n36#1:167\n36#1:123,6\n36#1:138,3\n36#1:147,2\n36#1:166\n82#1:177,6\n82#1:192,3\n82#1:201,2\n82#1:214\n36#1:129,9\n36#1:149\n36#1:164,2\n82#1:183,9\n82#1:203\n82#1:212,2\n36#1:141,6\n82#1:195,6\n41#1:150,6\n57#1:156,6\n107#1:206,6\n69#1:162\n73#1:163\n82#1:168\n82#1:169,8\n82#1:215\n89#1:204\n93#1:205\n*E\n"})
public final class x0 {
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:62:0x018c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void f(final Object obj, String str, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        boolean z;
        final String str3;
        d3 d3VarF;
        final String str4;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        f.a aVarC;
        boolean z2;
        Object objO;
        Intrinsics.checkNotNullParameter(obj, "imageRes");
        Composer composerD = composer.D(-1712983194);
        if ((i & 6) == 0) {
            i3 = (composerD.R(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= composerD.changed(str2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (d.P()) {
                    d.Y(-1712983194, i3, -1, "com.disney.hkdlfulfillment.view.compose.ImageCard (Section.kt:80)");
                }
                Modifier.a aVar = Modifier.a;
                Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                d0 d0VarI = p.i(e.a.e(), false);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierH);
                w2.g.a aVar2 = w2.g.y0;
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
                q3.b(composerA, d0VarI, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                v vVar = v.a;
                if (obj instanceof String) {
                    composerD.v(811048548);
                    aVarC = AsyncImageExKt.getImageRequestFromCache((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), (String) obj);
                    composerD.t();
                } else {
                    composerD.v(811167960);
                    aVarC = new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(obj);
                    composerD.t();
                }
                f fVarA = k.g(k.e(k.u(rb.g.a(aVarC, true), j70.e.card_placeholder), j70.e.card_placeholder), j70.e.card_placeholder).a();
                Modifier modifierH2 = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ol.v0
                        public final Object invoke(Object obj2) {
                            return x0.g(str4, (f0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(modifierH2, false, (Function1) objO, 1, (Object) null);
                str3 = str4;
                t.a(fVarA, (String) null, modifierF, (Function1) null, (Function1) null, (e) null, (h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, composerD, 48, 0, 2040);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                str3 = str2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ol.w0
                    public final Object invoke(Object obj2, Object obj3) {
                        return x0.h(obj, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (d.P()) {
                d.Y(-1712983194, i3, -1, "com.disney.hkdlfulfillment.view.compose.ImageCard (Section.kt:80)");
            }
            Modifier.a aVar3 = Modifier.a;
            Modifier modifierH3 = g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            d0 d0VarI2 = p.i(e.a.e(), false);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierH3);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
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
            q3.b(composerA, d0VarI2, aVar4.e());
            q3.b(composerA, c0VarI2, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            v vVar2 = v.a;
            if (obj instanceof String) {
                composerD.v(811048548);
                aVarC = AsyncImageExKt.getImageRequestFromCache((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), (String) obj);
                composerD.t();
            } else {
                composerD.v(811167960);
                aVarC = new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(obj);
                composerD.t();
            }
            f fVarA2 = k.g(k.e(k.u(rb.g.a(aVarC, true), j70.e.card_placeholder), j70.e.card_placeholder), j70.e.card_placeholder).a();
            Modifier modifierH4 = g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: ol.v0
                    public final Object invoke(Object obj2) {
                        return x0.g(str4, (f0) obj2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: ol.v0
                    public final Object invoke(Object obj2) {
                        return x0.g(str4, (f0) obj2);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = u.f(modifierH4, false, (Function1) objO, 1, (Object) null);
            str3 = str4;
            t.a(fVarA2, (String) null, modifierF2, (Function1) null, (Function1) null, (e) null, (h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, composerD, 48, 0, 2040);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            str3 = str2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.w0
                public final Object invoke(Object obj2, Object obj3) {
                    return x0.h(obj, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Object obj, String str, int i, int i2, Composer composer, int i3) {
        f(obj, str, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void i(final Modifier modifier, final SectionDisplayModel sectionDisplayModel, Composer composer, final int i) {
        int i2;
        float f;
        Object obj;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(sectionDisplayModel, "sectionDisplayModel");
        Composer composerD = composer.D(675044122);
        if ((i & 6) == 0) {
            i2 = i | (composerD.changed(modifier) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(sectionDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(675044122, i2, -1, "com.disney.hkdlfulfillment.view.compose.Section (Section.kt:34)");
            }
            d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (sectionDisplayModel.getTitle() == null) {
                composerD.v(401809317);
                composerD.t();
                f = 0.0f;
                obj = null;
                i3 = 1;
            } else {
                composerD.v(401809318);
                Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                boolean z = (i2 & 112) == 32;
                Object objO = composerD.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ol.s0
                        public final Object invoke(Object obj2) {
                            return x0.j(sectionDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(modifierH, false, (Function1) objO, 1, (Object) null);
                f = 0.0f;
                obj = null;
                i3 = 1;
                af.g(sectionDisplayModel.getTitle(), modifierF, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(18), (y) null, k3.d0.b.c(), m.b(new k3.k[]{s.b(j70.f.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.f()), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
                composerD.t();
            }
            if (sectionDisplayModel.getContent() == null) {
                composerD.v(402528269);
                composerD.t();
                i4 = 6;
                i5 = 0;
            } else {
                composerD.v(402528270);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierH2 = g3.h(aVar2, f, i3, obj);
                int i6 = (i2 & 112) == 32 ? i3 : 0;
                Object objO2 = composerD.O();
                if (i6 != 0 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: ol.t0
                        public final Object invoke(Object obj2) {
                            return x0.k(sectionDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF2 = u.f(modifierH2, false, (Function1) objO2, i3, obj);
                String content = sectionDisplayModel.getContent();
                int iF = j.b.f();
                long jA = a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                k3.k[] kVarArr = new k3.k[i3];
                kVarArr[0] = s.b(j70.f.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                l lVarB = m.b(kVarArr);
                i4 = 6;
                Composer composer2 = composerD;
                i5 = 0;
                af.g(content, modifierF2, jA, (i3) null, w.f(16), (y) null, k3.d0.b.f(), lVarB, 0L, (r3.k) null, j.h(iF), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                composerD = composer2;
                j3.a(g3.i(aVar2, u3.h.h(2)), composerD, 6);
                composerD.t();
            }
            String imageUrl = sectionDisplayModel.getImageUrl();
            if (imageUrl == null) {
                composerD.v(403336873);
            } else {
                composerD.v(403336874);
                j3.a(g3.i(Modifier.a, u3.h.h(8)), composerD, i4);
                f(imageUrl, sectionDisplayModel.getImageUrlContentDescription(), composerD, i5, i5);
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.u0
                public final Object invoke(Object obj2, Object obj3) {
                    return x0.l(modifier, sectionDisplayModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(SectionDisplayModel sectionDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = sectionDisplayModel.getTitleContentDescription();
        if (titleContentDescription == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(SectionDisplayModel sectionDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String contentLabelContentDescription = sectionDisplayModel.getContentLabelContentDescription();
        if (contentLabelContentDescription == null) {
            contentLabelContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, contentLabelContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Modifier modifier, SectionDisplayModel sectionDisplayModel, int i, Composer composer, int i2) {
        i(modifier, sectionDisplayModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
