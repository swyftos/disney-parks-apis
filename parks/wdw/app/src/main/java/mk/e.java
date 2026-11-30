package mk;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.v;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.x2;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ib.a0;
import ib.z;
import java.io.InputStream;
import java.util.Map;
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
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lmk/f;", "model", "Lx3/h;", "size", "Landroidx/compose/ui/e;", "modifier", C4Constants.LogDomain.DEFAULT, "g", "(Lmk/f;FLandroidx/compose/ui/e;Ln1/m;II)V", C4Constants.LogDomain.DEFAULT, "networkUrl", "fallbackAssetPath", "h", "(Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/ui/e;Ln1/m;II)V", "assetPath", "Landroid/graphics/Bitmap;", "n", "(Ljava/lang/String;Ln1/m;I)Landroid/graphics/Bitmap;", "e", "(Ljava/lang/String;FLandroidx/compose/ui/e;Ln1/m;II)V", C4Constants.LogDomain.DEFAULT, "showFallback", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    public static final void e(@NotNull final String str, final float f, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Bitmap bitmapN;
        androidx.compose.ui.e eVar5;
        Intrinsics.checkNotNullParameter(str, "assetPath");
        n1.m mVarA = mVar.A(-1425591955);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-1425591955, i3, -1, "com.disney.components.atoms.VistaAssetImage (VistaIcon.kt:266)");
                }
                bitmapN = n(str, mVarA, i3 & 14);
                if (bitmapN != null) {
                    mVarA.s(-1173134552);
                    eVar5 = eVar4;
                    d1.g(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, i3.r(eVar4, f), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA, 24624, 232);
                } else {
                    eVar5 = eVar4;
                    mVarA.s(-1184159051);
                }
                mVarA.q();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mk.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.f(str, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(-1425591955, i3, -1, "com.disney.components.atoms.VistaAssetImage (VistaIcon.kt:266)");
            }
            bitmapN = n(str, mVarA, i3 & 14);
            if (bitmapN != null) {
                mVarA.s(-1173134552);
                eVar5 = eVar4;
                d1.g(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, i3.r(eVar4, f), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA, 24624, 232);
            } else {
                eVar5 = eVar4;
                mVarA.s(-1184159051);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.b
                public final Object invoke(Object obj, Object obj2) {
                    return e.f(str, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, float f, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        e(str, f, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void g(@NotNull final VistaMoleculeIconModel vistaMoleculeIconModel, final float f, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(vistaMoleculeIconModel, "model");
        n1.m mVarA = mVar.A(-1138833233);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(vistaMoleculeIconModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(eVar) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(-1138833233, i3, -1, "com.disney.components.atoms.VistaIcon (VistaIcon.kt:41)");
            }
            String networkUrl = vistaMoleculeIconModel.getNetworkUrl();
            String str = (networkUrl == null || StringsKt.isBlank(networkUrl)) ? null : networkUrl;
            androidx.compose.ui.e eVarA = x2.a(eVar, "vista-icon");
            if (str != null) {
                mVarA.s(-1033411000);
                h(str, vistaMoleculeIconModel.getFallbackAssetPath(), f, eVarA, mVarA, (i3 << 3) & 896, 0);
                mVarA = mVarA;
                mVarA.q();
            } else {
                mVarA.s(-1033205253);
                e(vistaMoleculeIconModel.getFallbackAssetPath(), f, eVarA, mVarA, i3 & 112, 0);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final androidx.compose.ui.e eVar2 = eVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.a
                public final Object invoke(Object obj, Object obj2) {
                    return e.m(vistaMoleculeIconModel, f, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final void h(@NotNull final String str, @NotNull final String str2, final float f, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Context context;
        Object objN;
        n1.m.a aVar;
        hb.s sVar;
        int i4;
        boolean z2;
        Object objN2;
        tb.d.b bVar;
        boolean z3;
        Object objN3;
        tb.d dVarE;
        tb.d.c cVarA;
        hb.n nVarB;
        Bitmap bitmap;
        androidx.compose.ui.e eVar5;
        boolean z4;
        Object objN4;
        b2 b2Var;
        boolean z5;
        Object objN5;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        v vVar;
        Bitmap bitmapN;
        final b2 b2Var2;
        v vVar2;
        androidx.compose.ui.e eVar6;
        boolean z6;
        Intrinsics.checkNotNullParameter(str, "networkUrl");
        Intrinsics.checkNotNullParameter(str2, "fallbackAssetPath");
        n1.m mVarA2 = mVar.A(537668504);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.u(f) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(537668504, i3, -1, "com.disney.components.atoms.VistaIconWithFallback (VistaIcon.kt:147)");
                }
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = nk.b.a.b(context);
                    mVarA2.G(objN);
                }
                sVar = (hb.s) objN;
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA2.N();
                if (z2 || objN2 == aVar.a()) {
                    objN2 = new tb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                    mVarA2.G(objN2);
                }
                bVar = (tb.d.b) objN2;
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN3 = mVarA2.N();
                if (z3 || objN3 == aVar.a()) {
                    dVarE = sVar.e();
                    if (dVarE != null || (cVarA = dVarE.a(bVar)) == null || (nVarB = cVarA.b()) == null) {
                        objN3 = null;
                    } else {
                        objN3 = hb.v.g(nVarB, 0, 0, 3, (Object) null);
                    }
                    mVarA2.G(objN3);
                }
                bitmap = (Bitmap) objN3;
                if (bitmap != null) {
                    mVarA2.s(1750362731);
                    d1.g(androidx.compose.ui.graphics.j.c(bitmap), (String) null, i3.r(eVar4, f), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA2, 24624, 232);
                    mVarA2.q();
                    eVar6 = eVar4;
                } else {
                    eVar5 = eVar4;
                    mVarA2.s(1750801226);
                    if (i4 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN4 = mVarA2.N();
                    if (z4 || objN4 == aVar.a()) {
                        objN4 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                        mVarA2.G(objN4);
                    }
                    b2Var = (b2) objN4;
                    if (i(b2Var)) {
                        mVarA2.s(1750916515);
                        e(str2, f, eVar5, mVarA2, (i3 >> 3) & 1022, 0);
                        mVarA2.q();
                        eVar6 = eVar5;
                    } else {
                        mVarA2.s(1751136429);
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN5 = mVarA2.N();
                        if (z5 || objN5 == aVar.a()) {
                            objN5 = new yb.f.a(context).c(str).h(bVar).a();
                            mVarA2.G(objN5);
                        }
                        yb.f fVar = (yb.f) objN5;
                        androidx.compose.ui.e eVarR = i3.r(eVar5, f);
                        d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarR);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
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
                        z4.b(mVarA, d0VarI, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        vVar = androidx.compose.foundation.layout.w.a;
                        bitmapN = n(str2, mVarA2, (i3 >> 3) & 14);
                        if (bitmapN == null) {
                            mVarA2.s(1091738319);
                            mVarA2.q();
                            eVar6 = eVar5;
                            vVar2 = vVar;
                            b2Var2 = b2Var;
                            z6 = true;
                        } else {
                            mVarA2.s(1091738320);
                            b2Var2 = b2Var;
                            vVar2 = vVar;
                            eVar6 = eVar5;
                            z6 = true;
                            d1.g(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, vVar.i(androidx.compose.ui.e.a), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA2, 24624, 232);
                            mVarA2.q();
                        }
                        z.d(fVar, (String) null, sVar, vVar2.i(androidx.compose.ui.e.a), (Function1) null, (Function1) null, (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, false, v1.v.e(-1971085144, z6, new Function3() { // from class: mk.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return e.k(b2Var2, (a0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582960, 384, 3952);
                        mVarA2 = mVarA2;
                        mVarA2.i();
                        mVarA2.q();
                    }
                    mVarA2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar6;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mk.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.l(str, str2, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(537668504, i3, -1, "com.disney.components.atoms.VistaIconWithFallback (VistaIcon.kt:147)");
            }
            context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = nk.b.a.b(context);
                mVarA2.G(objN);
            }
            sVar = (hb.s) objN;
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN2 = mVarA2.N();
            if (z2) {
                objN2 = new tb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                mVarA2.G(objN2);
            } else {
                objN2 = new tb.d.b(str, (Map) null, 2, (DefaultConstructorMarker) null);
                mVarA2.G(objN2);
            }
            bVar = (tb.d.b) objN2;
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN3 = mVarA2.N();
            if (z3) {
                dVarE = sVar.e();
                if (dVarE != null) {
                    objN3 = null;
                } else {
                    objN3 = null;
                }
                mVarA2.G(objN3);
            } else {
                dVarE = sVar.e();
                if (dVarE != null) {
                    objN3 = null;
                } else {
                    objN3 = null;
                }
                mVarA2.G(objN3);
            }
            bitmap = (Bitmap) objN3;
            if (bitmap != null) {
                mVarA2.s(1750362731);
                d1.g(androidx.compose.ui.graphics.j.c(bitmap), (String) null, i3.r(eVar4, f), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA2, 24624, 232);
                mVarA2.q();
                eVar6 = eVar4;
            } else {
                eVar5 = eVar4;
                mVarA2.s(1750801226);
                if (i4 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN4 = mVarA2.N();
                if (z4) {
                    objN4 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA2.G(objN4);
                } else {
                    objN4 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA2.G(objN4);
                }
                b2Var = (b2) objN4;
                if (i(b2Var)) {
                    mVarA2.s(1750916515);
                    e(str2, f, eVar5, mVarA2, (i3 >> 3) & 1022, 0);
                    mVarA2.q();
                    eVar6 = eVar5;
                } else {
                    mVarA2.s(1751136429);
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN5 = mVarA2.N();
                    if (z5) {
                        objN5 = new yb.f.a(context).c(str).h(bVar).a();
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new yb.f.a(context).c(str).h(bVar).a();
                        mVarA2.G(objN5);
                    }
                    yb.f fVar2 = (yb.f) objN5;
                    androidx.compose.ui.e eVarR2 = i3.r(eVar5, f);
                    d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF2 = mVarA2.f();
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
                    z4.b(mVarA, d0VarI2, aVar3.e());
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
                    vVar = androidx.compose.foundation.layout.w.a;
                    bitmapN = n(str2, mVarA2, (i3 >> 3) & 14);
                    if (bitmapN == null) {
                        mVarA2.s(1091738319);
                        mVarA2.q();
                        eVar6 = eVar5;
                        vVar2 = vVar;
                        b2Var2 = b2Var;
                        z6 = true;
                    } else {
                        mVarA2.s(1091738320);
                        b2Var2 = b2Var;
                        vVar2 = vVar;
                        eVar6 = eVar5;
                        z6 = true;
                        d1.g(androidx.compose.ui.graphics.j.c(bitmapN), (String) null, vVar.i(androidx.compose.ui.e.a), (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, mVarA2, 24624, 232);
                        mVarA2.q();
                    }
                    z.d(fVar2, (String) null, sVar, vVar2.i(androidx.compose.ui.e.a), (Function1) null, (Function1) null, (b2.e) null, x2.h.a.e(), 0.0f, (j0) null, 0, false, v1.v.e(-1971085144, z6, new Function3() { // from class: mk.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return e.k(b2Var2, (a0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582960, 384, 3952);
                    mVarA2 = mVarA2;
                    mVarA2.i();
                    mVarA2.q();
                }
                mVarA2.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.l(str, str2, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean i(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void j(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(b2 b2Var, a0 a0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(a0Var, "$this$SubcomposeAsyncImage");
        if ((i & 6) == 0) {
            i |= mVar.changed(a0Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(-1971085144, i, -1, "com.disney.components.atoms.VistaIconWithFallback.<anonymous>.<anonymous> (VistaIcon.kt:211)");
            }
            StateFlow stateFlowX = a0Var.c().x();
            if (stateFlowX instanceof ib.e.c.d) {
                mVar.s(195454789);
                z.f(a0Var, (androidx.compose.ui.e) null, (l2.d) null, (String) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, false, mVar, i & 14, 255);
                mVar.q();
            } else if (stateFlowX instanceof ib.e.c.b) {
                mVar.s(195599311);
                mVar.q();
                j(b2Var, true);
            } else {
                mVar.s(195786520);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, String str2, float f, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        h(str, str2, f, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(VistaMoleculeIconModel vistaMoleculeIconModel, float f, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        g(vistaMoleculeIconModel, f, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Bitmap n(String str, n1.m mVar, int i) {
        if (w.P()) {
            w.Y(1974590429, i, -1, "com.disney.components.atoms.rememberAssetBitmap (VistaIcon.kt:238)");
        }
        Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        boolean z = (((i & 14) ^ 6) > 4 && mVar.changed(str)) || (i & 6) == 4;
        Object objN = mVar.N();
        if (z || objN == n1.m.a.a()) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                    CloseableKt.closeFinally(inputStreamOpen, (Throwable) null);
                    objN = bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                objN = null;
            }
            mVar.G(objN);
        }
        Bitmap bitmap = (Bitmap) objN;
        if (w.P()) {
            w.X();
        }
        return bitmap;
    }
}
