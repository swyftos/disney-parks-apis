package tk;

import ab.v;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.u;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.v2;
import bb.y;
import bb.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStream;
import java.util.Map;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Ltk/f;", "model", "Lu3/h;", "size", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "g", "(Ltk/f;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", C4Constants.LogDomain.DEFAULT, "networkUrl", "fallbackAssetPath", "h", "(Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "assetPath", "Landroid/graphics/Bitmap;", "n", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroid/graphics/Bitmap;", "e", "(Ljava/lang/String;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", C4Constants.LogDomain.DEFAULT, "showFallback", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nVistaIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaIcon.kt\ncom/disney/components/atoms/VistaIconKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,278:1\n1#2:279\n75#3:280\n75#3:352\n1282#4,6:281\n1282#4,6:287\n1282#4,6:293\n1282#4,6:299\n1282#4,6:305\n1282#4,6:353\n70#5:311\n67#5,9:312\n77#5:351\n80#6,6:321\n87#6,3:336\n90#6,2:345\n94#6:350\n391#7,9:327\n400#7,3:347\n4360#8,6:339\n85#9:359\n117#9,2:360\n*S KotlinDebug\n*F\n+ 1 VistaIcon.kt\ncom/disney/components/atoms/VistaIconKt\n*L\n149#1:280\n240#1:352\n150#1:281,6\n155#1:287,6\n160#1:293,6\n175#1:299,6\n184#1:305,6\n241#1:353,6\n194#1:311\n194#1:312,9\n194#1:351\n194#1:321,6\n194#1:336,3\n194#1:345,2\n194#1:350\n194#1:327,9\n194#1:347,3\n194#1:339,6\n175#1:359\n175#1:360,2\n*E\n"})
public final class e {
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void e(final String str, final float f, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Bitmap bitmapN;
        Modifier modifier5;
        Intrinsics.checkNotNullParameter(str, "assetPath");
        Composer composerD = composer.D(-1425591955);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1425591955, i3, -1, "com.disney.components.atoms.VistaAssetImage (VistaIcon.kt:266)");
                }
                bitmapN = n(str, composerD, i3 & 14);
                if (bitmapN != null) {
                    composerD.v(-1173134552);
                    modifier5 = modifier4;
                    d1.f(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, g3.r(modifier4, f), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
                } else {
                    modifier5 = modifier4;
                    composerD.v(-1184159051);
                }
                composerD.t();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: tk.a
                    public final Object invoke(Object obj, Object obj2) {
                        return e.f(str, f, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1425591955, i3, -1, "com.disney.components.atoms.VistaAssetImage (VistaIcon.kt:266)");
            }
            bitmapN = n(str, composerD, i3 & 14);
            if (bitmapN != null) {
                composerD.v(-1173134552);
                modifier5 = modifier4;
                d1.f(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, g3.r(modifier4, f), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
            } else {
                modifier5 = modifier4;
                composerD.v(-1184159051);
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.a
                public final Object invoke(Object obj, Object obj2) {
                    return e.f(str, f, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        e(str, f, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void g(final VistaMoleculeIconModel vistaMoleculeIconModel, final float f, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(vistaMoleculeIconModel, "model");
        Composer composerD = composer.D(-1138833233);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(vistaMoleculeIconModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.changed(modifier) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1138833233, i3, -1, "com.disney.components.atoms.VistaIcon (VistaIcon.kt:41)");
            }
            String networkUrl = vistaMoleculeIconModel.getNetworkUrl();
            String str = (networkUrl == null || StringsKt.isBlank(networkUrl)) ? null : networkUrl;
            Modifier modifierA = v2.a(modifier, "vista-icon");
            if (str != null) {
                composerD.v(-1033411000);
                h(str, vistaMoleculeIconModel.getFallbackAssetPath(), f, modifierA, composerD, (i3 << 3) & 896, 0);
                composerD = composerD;
                composerD.t();
            } else {
                composerD.v(-1033205253);
                e(vistaMoleculeIconModel.getFallbackAssetPath(), f, modifierA, composerD, i3 & 112, 0);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.m(vistaMoleculeIconModel, f, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:111:0x0207  */
    /* JADX WARN: Code duplicated, block: B:114:0x0228  */
    /* JADX WARN: Code duplicated, block: B:115:0x0237  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:87:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x017a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0187  */
    public static final void h(final String str, final String str2, final float f, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Context context;
        Object objO;
        Composer.a aVar;
        ab.s sVar;
        int i4;
        boolean z2;
        Object objO2;
        mb.d.b bVar;
        boolean z3;
        Object objO3;
        mb.d dVarF;
        mb.d.c cVarA;
        ab.n nVarB;
        Bitmap bitmap;
        Modifier modifier5;
        boolean z4;
        Object objO4;
        o1 o1Var;
        boolean z5;
        Object objO5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        u uVar;
        Bitmap bitmapN;
        final o1 o1Var2;
        u uVar2;
        Modifier modifier6;
        boolean z6;
        Intrinsics.checkNotNullParameter(str, "networkUrl");
        Intrinsics.checkNotNullParameter(str2, "fallbackAssetPath");
        Composer composerD = composer.D(537668504);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.x(f) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(537668504, i3, -1, "com.disney.components.atoms.VistaIconWithFallback (VistaIcon.kt:147)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = uk.b.a.b(context);
                    composerD.I(objO);
                }
                sVar = (ab.s) objO;
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == aVar.a()) {
                    objO2 = new mb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                    composerD.I(objO2);
                }
                bVar = (mb.d.b) objO2;
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO3 = composerD.O();
                if (z3 || objO3 == aVar.a()) {
                    dVarF = sVar.f();
                    if (dVarF != null || (cVarA = dVarF.a(bVar)) == null || (nVarB = cVarA.b()) == null) {
                        objO3 = null;
                    } else {
                        objO3 = v.g(nVarB, 0, 0, 3, (Object) null);
                    }
                    composerD.I(objO3);
                }
                bitmap = (Bitmap) objO3;
                if (bitmap != null) {
                    composerD.v(1750362731);
                    d1.f(androidx.compose.ui.graphics.j.c(bitmap), (String) null, g3.r(modifier4, f), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
                    composerD.t();
                    modifier6 = modifier4;
                } else {
                    modifier5 = modifier4;
                    composerD.v(1750801226);
                    if (i4 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO4 = composerD.O();
                    if (z4 || objO4 == aVar.a()) {
                        objO4 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO4);
                    }
                    o1Var = (o1) objO4;
                    if (i(o1Var)) {
                        composerD.v(1750916515);
                        e(str2, f, modifier5, composerD, (i3 >> 3) & 1022, 0);
                        composerD.t();
                        modifier6 = modifier5;
                    } else {
                        composerD.v(1751136429);
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO5 = composerD.O();
                        if (z5 || objO5 == aVar.a()) {
                            objO5 = new rb.f.a(context).c(str).k(bVar).a();
                            composerD.I(objO5);
                        }
                        rb.f fVar = (rb.f) objO5;
                        Modifier modifierR = g3.r(modifier5, f);
                        u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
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
                        uVar = androidx.compose.foundation.layout.v.a;
                        bitmapN = n(str2, composerD, (i3 >> 3) & 14);
                        if (bitmapN == null) {
                            composerD.v(1091738319);
                            composerD.t();
                            modifier6 = modifier5;
                            uVar2 = uVar;
                            o1Var2 = o1Var;
                            z6 = true;
                        } else {
                            composerD.v(1091738320);
                            o1Var2 = o1Var;
                            uVar2 = uVar;
                            modifier6 = modifier5;
                            z6 = true;
                            d1.f(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, uVar.j(Modifier.a), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
                            composerD.t();
                        }
                        y.d(fVar, (String) null, sVar, uVar2.j(Modifier.a), (Function1) null, (Function1) null, (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, s1.v.e(-1971085144, z6, new Function3() { // from class: tk.b
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.k(o1Var2, (z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, 12582960, 384, 3952);
                        composerD = composerD;
                        composerD.l();
                        composerD.t();
                    }
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier6;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: tk.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.l(str, str2, f, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i5 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(537668504, i3, -1, "com.disney.components.atoms.VistaIconWithFallback (VistaIcon.kt:147)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = uk.b.a.b(context);
                composerD.I(objO);
            }
            sVar = (ab.s) objO;
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new mb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                composerD.I(objO2);
            } else {
                objO2 = new mb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                composerD.I(objO2);
            }
            bVar = (mb.d.b) objO2;
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO3 = composerD.O();
            if (z3) {
                dVarF = sVar.f();
                if (dVarF != null) {
                    objO3 = null;
                } else {
                    objO3 = null;
                }
                composerD.I(objO3);
            } else {
                dVarF = sVar.f();
                if (dVarF != null) {
                    objO3 = null;
                } else {
                    objO3 = null;
                }
                composerD.I(objO3);
            }
            bitmap = (Bitmap) objO3;
            if (bitmap != null) {
                composerD.v(1750362731);
                d1.f(androidx.compose.ui.graphics.j.c(bitmap), (String) null, g3.r(modifier4, f), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
                composerD.t();
                modifier6 = modifier4;
            } else {
                modifier5 = modifier4;
                composerD.v(1750801226);
                if (i4 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO4 = composerD.O();
                if (z4) {
                    objO4 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO4);
                } else {
                    objO4 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO4);
                }
                o1Var = (o1) objO4;
                if (i(o1Var)) {
                    composerD.v(1750916515);
                    e(str2, f, modifier5, composerD, (i3 >> 3) & 1022, 0);
                    composerD.t();
                    modifier6 = modifier5;
                } else {
                    composerD.v(1751136429);
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO5 = composerD.O();
                    if (z5) {
                        objO5 = new rb.f.a(context).c(str).k(bVar).a();
                        composerD.I(objO5);
                    } else {
                        objO5 = new rb.f.a(context).c(str).k(bVar).a();
                        composerD.I(objO5);
                    }
                    rb.f fVar2 = (rb.f) objO5;
                    Modifier modifierR2 = g3.r(modifier5, f);
                    u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR2);
                    w2.g.a aVar3 = w2.g.y0;
                    function0A = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI2, aVar3.e());
                    q3.b(composerA, c0VarI2, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar3.f());
                    uVar = androidx.compose.foundation.layout.v.a;
                    bitmapN = n(str2, composerD, (i3 >> 3) & 14);
                    if (bitmapN == null) {
                        composerD.v(1091738319);
                        composerD.t();
                        modifier6 = modifier5;
                        uVar2 = uVar;
                        o1Var2 = o1Var;
                        z6 = true;
                    } else {
                        composerD.v(1091738320);
                        o1Var2 = o1Var;
                        uVar2 = uVar;
                        modifier6 = modifier5;
                        z6 = true;
                        d1.f(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, uVar.j(Modifier.a), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, composerD, 24624, 232);
                        composerD.t();
                    }
                    y.d(fVar2, (String) null, sVar, uVar2.j(Modifier.a), (Function1) null, (Function1) null, (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, s1.v.e(-1971085144, z6, new Function3() { // from class: tk.b
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.k(o1Var2, (z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 12582960, 384, 3952);
                    composerD = composerD;
                    composerD.l();
                    composerD.t();
                }
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier6;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.l(str, str2, f, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean i(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void j(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(o1 o1Var, z zVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(zVar, "$this$SubcomposeAsyncImage");
        if ((i & 6) == 0) {
            i |= composer.changed(zVar) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1971085144, i, -1, "com.disney.components.atoms.VistaIconWithFallback.<anonymous>.<anonymous> (VistaIcon.kt:211)");
            }
            StateFlow stateFlowX = zVar.b().x();
            if (stateFlowX instanceof bb.e.c.d) {
                composer.v(195454789);
                y.f(zVar, (Modifier) null, (i2.d) null, (String) null, (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, false, composer, i & 14, 255);
                composer.t();
            } else if (stateFlowX instanceof bb.e.c.b) {
                composer.v(195599311);
                composer.t();
                j(o1Var, true);
            } else {
                composer.v(195786520);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, String str2, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        h(str, str2, f, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(VistaMoleculeIconModel vistaMoleculeIconModel, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        g(vistaMoleculeIconModel, f, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Bitmap n(String str, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1974590429, i, -1, "com.disney.components.atoms.rememberAssetBitmap (VistaIcon.kt:238)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4;
        Object objO = composer.O();
        if (z || objO == Composer.a.a()) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                    CloseableKt.closeFinally(inputStreamOpen, (Throwable) null);
                    objO = bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                objO = null;
            }
            composer.I(objO);
        }
        Bitmap bitmap = (Bitmap) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return bitmap;
    }
}
