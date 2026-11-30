package hj0;

import android.content.Context;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import d0.g2;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l0.c0;
import l0.h1;
import l0.r0;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aS\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Ljava/io/File;", "file", "Lkotlin/Function1;", "", "", "onZoomChanged", "Lkotlin/Function0;", "onClick", "", "contentDescription", "j", "(Landroidx/compose/ui/e;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ln1/m;II)V", "", "pageNumber", "h", "(Ljava/io/File;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ln1/m;II)V", "", "enablePager", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPdfPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdfPager.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/PdfPagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1282#2,6:78\n1282#2,6:84\n1282#2,6:90\n1282#2,6:96\n1282#2,6:106\n75#3:102\n85#4:103\n117#4,2:104\n1#5:112\n*S KotlinDebug\n*F\n+ 1 PdfPager.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/PdfPagerKt\n*L\n26#1:78,6\n27#1:84,6\n30#1:90,6\n34#1:96,6\n40#1:106,6\n59#1:102\n30#1:103\n30#1:104,2\n*E\n"})
public final class b0 {
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    private static final void h(final File file, final int i, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, String str, n1.m mVar, final int i2, final int i3) {
        int i4;
        String str2;
        boolean z;
        final String str3;
        w3 w3VarC;
        String str4;
        n1.m mVarA = mVar.A(-748455371);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.P(file) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.w(i) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function0) ? NewHope.SENDB_BYTES : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                str2 = str;
                i4 |= mVarA.changed(str2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i5 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-748455371, i4, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPage (PdfPager.kt:57)");
                }
                o.k(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), l2.y.g((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()), file, i), function1, function0, str4, mVarA, (i4 & 896) | 6 | (i4 & 7168) | (i4 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
            } else {
                mVarA.n();
                str3 = str2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: hj0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.i(file, i, function1, function0, str3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        str2 = str;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            if (i5 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (n1.w.P()) {
                n1.w.Y(-748455371, i4, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPage (PdfPager.kt:57)");
            }
            o.k(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), l2.y.g((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()), file, i), function1, function0, str4, mVarA, (i4 & 896) | 6 | (i4 & 7168) | (i4 & 57344), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str4;
        } else {
            mVarA.n();
            str3 = str2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hj0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return b0.i(file, i, function1, function0, str3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(File file, int i, Function1 function1, Function0 function0, String str, int i2, int i3, n1.m mVar, int i4) {
        h(file, i, function1, function0, str, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:86:0x011a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:93:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:0x0191  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a1  */
    public static final void j(@Nullable androidx.compose.ui.e eVar, @NotNull final File file, @Nullable Function1<? super Float, Unit> function1, @Nullable Function0<Unit> function0, @Nullable String str, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function1<? super Float, Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        int i6;
        String str2;
        int i7;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function1<? super Float, Unit> function4;
        final Function0<Unit> function5;
        final String str3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final Function1<? super Float, Unit> function6;
        Function0<Unit> function7;
        final String str4;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        final int iIntValue;
        final Function0<Unit> function8;
        boolean zW;
        Object objN2;
        Object objN3;
        Object objN4;
        Intrinsics.checkNotNullParameter(file, "file");
        n1.m mVarA = mVar.A(-1377834911);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(file) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function2 = function1;
                i3 |= mVarA.P(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function0;
                    if (mVarA.P(function3)) {
                        i5 = NewHope.SENDB_BYTES;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        str2 = str;
                        if (mVarA.changed(str2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: hj0.u
                                    public final Object invoke(Object obj) {
                                        return b0.k(((Float) obj).floatValue());
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function6 = (Function1) objN4;
                        } else {
                            function6 = function2;
                        }
                        if (i4 != 0) {
                            objN3 = mVarA.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: hj0.v
                                    public final Object invoke() {
                                        return b0.l();
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function7 = (Function0) objN3;
                        } else {
                            function7 = function3;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                        }
                        objN = mVarA.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        Integer numI = l2.y.i(file);
                        iIntValue = numI != null ? numI.intValue() : 0;
                        if (iIntValue > 0) {
                            mVarA.s(-77066613);
                            zW = mVarA.w(iIntValue);
                            objN2 = mVarA.N();
                            if (zW || objN2 == aVar.a()) {
                                objN2 = new Function0() { // from class: hj0.w
                                    public final Object invoke() {
                                        return Integer.valueOf(b0.o(iIntValue));
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function8 = function7;
                            c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                                }
                            }, mVarA, 54), mVarA, 0, 24576, 16124);
                            mVarA = mVarA;
                        } else {
                            function8 = function7;
                            mVarA.s(-78438239);
                        }
                        mVarA.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str3 = str4;
                        eVar3 = eVar4;
                        function5 = function8;
                        function4 = function6;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        function4 = function2;
                        function5 = function3;
                        str3 = str2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: hj0.y
                            public final Object invoke(Object obj, Object obj2) {
                                return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str2 = str;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: hj0.u
                                public final Object invoke(Object obj) {
                                    return b0.k(((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function6 = (Function1) objN4;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: hj0.v
                                public final Object invoke() {
                                    return b0.l();
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function7 = (Function0) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    Integer numI2 = l2.y.i(file);
                    iIntValue = numI2 != null ? numI2.intValue() : 0;
                    if (iIntValue > 0) {
                        mVarA.s(-77066613);
                        zW = mVarA.w(iIntValue);
                        objN2 = mVarA.N();
                        if (zW) {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function8 = function7;
                        c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                            }
                        }, mVarA, 54), mVarA, 0, 24576, 16124);
                        mVarA = mVarA;
                    } else {
                        function8 = function7;
                        mVarA.s(-78438239);
                    }
                    mVarA.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    eVar3 = eVar4;
                    function5 = function8;
                    function4 = function6;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    function4 = function2;
                    function5 = function3;
                    str3 = str2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: hj0.y
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (mVarA.changed(str2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: hj0.u
                                public final Object invoke(Object obj) {
                                    return b0.k(((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function6 = (Function1) objN4;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: hj0.v
                                public final Object invoke() {
                                    return b0.l();
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function7 = (Function0) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    Integer numI3 = l2.y.i(file);
                    iIntValue = numI3 != null ? numI3.intValue() : 0;
                    if (iIntValue > 0) {
                        mVarA.s(-77066613);
                        zW = mVarA.w(iIntValue);
                        objN2 = mVarA.N();
                        if (zW) {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function8 = function7;
                        c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                            }
                        }, mVarA, 54), mVarA, 0, 24576, 16124);
                        mVarA = mVarA;
                    } else {
                        function8 = function7;
                        mVarA.s(-78438239);
                    }
                    mVarA.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    eVar3 = eVar4;
                    function5 = function8;
                    function4 = function6;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    function4 = function2;
                    function5 = function3;
                    str3 = str2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: hj0.y
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str2 = str;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: hj0.u
                            public final Object invoke(Object obj) {
                                return b0.k(((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function6 = (Function1) objN4;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: hj0.v
                            public final Object invoke() {
                                return b0.l();
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function7 = (Function0) objN3;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                Integer numI4 = l2.y.i(file);
                iIntValue = numI4 != null ? numI4.intValue() : 0;
                if (iIntValue > 0) {
                    mVarA.s(-77066613);
                    zW = mVarA.w(iIntValue);
                    objN2 = mVarA.N();
                    if (zW) {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function8 = function7;
                    c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                        }
                    }, mVarA, 54), mVarA, 0, 24576, 16124);
                    mVarA = mVarA;
                } else {
                    function8 = function7;
                    mVarA.s(-78438239);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                eVar3 = eVar4;
                function5 = function8;
                function4 = function6;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function4 = function2;
                function5 = function3;
                str3 = str2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: hj0.y
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function2 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function0;
                if (mVarA.P(function3)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (mVarA.changed(str2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: hj0.u
                                public final Object invoke(Object obj) {
                                    return b0.k(((Float) obj).floatValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function6 = (Function1) objN4;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: hj0.v
                                public final Object invoke() {
                                    return b0.l();
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function7 = (Function0) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    Integer numI5 = l2.y.i(file);
                    iIntValue = numI5 != null ? numI5.intValue() : 0;
                    if (iIntValue > 0) {
                        mVarA.s(-77066613);
                        zW = mVarA.w(iIntValue);
                        objN2 = mVarA.N();
                        if (zW) {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function0() { // from class: hj0.w
                                public final Object invoke() {
                                    return Integer.valueOf(b0.o(iIntValue));
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function8 = function7;
                        c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                            }
                        }, mVarA, 54), mVarA, 0, 24576, 16124);
                        mVarA = mVarA;
                    } else {
                        function8 = function7;
                        mVarA.s(-78438239);
                    }
                    mVarA.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    eVar3 = eVar4;
                    function5 = function8;
                    function4 = function6;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    function4 = function2;
                    function5 = function3;
                    str3 = str2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: hj0.y
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str2 = str;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: hj0.u
                            public final Object invoke(Object obj) {
                                return b0.k(((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function6 = (Function1) objN4;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: hj0.v
                            public final Object invoke() {
                                return b0.l();
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function7 = (Function0) objN3;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                Integer numI6 = l2.y.i(file);
                iIntValue = numI6 != null ? numI6.intValue() : 0;
                if (iIntValue > 0) {
                    mVarA.s(-77066613);
                    zW = mVarA.w(iIntValue);
                    objN2 = mVarA.N();
                    if (zW) {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function8 = function7;
                    c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                        }
                    }, mVarA, 54), mVarA, 0, 24576, 16124);
                    mVarA = mVarA;
                } else {
                    function8 = function7;
                    mVarA.s(-78438239);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                eVar3 = eVar4;
                function5 = function8;
                function4 = function6;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function4 = function2;
                function5 = function3;
                str3 = str2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: hj0.y
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                str2 = str;
                if (mVarA.changed(str2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: hj0.u
                            public final Object invoke(Object obj) {
                                return b0.k(((Float) obj).floatValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function6 = (Function1) objN4;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: hj0.v
                            public final Object invoke() {
                                return b0.l();
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function7 = (Function0) objN3;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                Integer numI7 = l2.y.i(file);
                iIntValue = numI7 != null ? numI7.intValue() : 0;
                if (iIntValue > 0) {
                    mVarA.s(-77066613);
                    zW = mVarA.w(iIntValue);
                    objN2 = mVarA.N();
                    if (zW) {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: hj0.w
                            public final Object invoke() {
                                return Integer.valueOf(b0.o(iIntValue));
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function8 = function7;
                    c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                        }
                    }, mVarA, 54), mVarA, 0, 24576, 16124);
                    mVarA = mVarA;
                } else {
                    function8 = function7;
                    mVarA.s(-78438239);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                eVar3 = eVar4;
                function5 = function8;
                function4 = function6;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function4 = function2;
                function5 = function3;
                str3 = str2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: hj0.y
                    public final Object invoke(Object obj, Object obj2) {
                        return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str2 = str;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: hj0.u
                        public final Object invoke(Object obj) {
                            return b0.k(((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                function6 = (Function1) objN4;
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                objN3 = mVarA.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: hj0.v
                        public final Object invoke() {
                            return b0.l();
                        }
                    };
                    mVarA.G(objN3);
                }
                function7 = (Function0) objN3;
            } else {
                function7 = function3;
            }
            if (i6 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1377834911, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager (PdfPager.kt:28)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            Integer numI8 = l2.y.i(file);
            iIntValue = numI8 != null ? numI8.intValue() : 0;
            if (iIntValue > 0) {
                mVarA.s(-77066613);
                zW = mVarA.w(iIntValue);
                objN2 = mVarA.N();
                if (zW) {
                    objN2 = new Function0() { // from class: hj0.w
                        public final Object invoke() {
                            return Integer.valueOf(b0.o(iIntValue));
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: hj0.w
                        public final Object invoke() {
                            return Integer.valueOf(b0.o(iIntValue));
                        }
                    };
                    mVarA.G(objN2);
                }
                function8 = function7;
                c0.j(h1.n(0, 0.0f, (Function0) objN2, mVarA, 6, 2), androidx.compose.foundation.h.d(eVar4, i0.b.k(), (x1) null, 2, (Object) null), (s2) null, (l0.o) null, 0, 0.0f, (b2.e.b) null, (g2) null, m(b2Var), false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1175905707, true, new Function4() { // from class: hj0.x
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return b0.p(file, function6, function8, str4, b2Var, (r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                    }
                }, mVarA, 54), mVarA, 0, 24576, 16124);
                mVarA = mVarA;
            } else {
                function8 = function7;
                mVarA.s(-78438239);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str4;
            eVar3 = eVar4;
            function5 = function8;
            function4 = function6;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            function4 = function2;
            function5 = function3;
            str3 = str2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hj0.y
                public final Object invoke(Object obj, Object obj2) {
                    return b0.r(eVar3, file, function4, function5, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(float f) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l() {
        return Unit.INSTANCE;
    }

    private static final boolean m(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void n(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(File file, final Function1 function1, Function0 function0, String str, final b2 b2Var, r0 r0Var, int i, n1.m mVar, int i2) {
        String str2;
        Intrinsics.checkNotNullParameter(r0Var, "$this$VerticalPager");
        if (n1.w.P()) {
            n1.w.Y(1175905707, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.PdfPager.<anonymous> (PdfPager.kt:36)");
        }
        boolean zChanged = mVar.changed(function1);
        Object objN = mVar.N();
        if (zChanged || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: hj0.z
                public final Object invoke(Object obj) {
                    return b0.q(function1, b2Var, ((Float) obj).floatValue());
                }
            };
            mVar.G(objN);
        }
        Function1 function2 = (Function1) objN;
        if (str != null) {
            str2 = str + " - " + i;
        } else {
            str2 = null;
        }
        h(file, i, function2, function0, str2, mVar, i2 & 112, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function1 function1, b2 b2Var, float f) {
        n(b2Var, f == 1.0f);
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.e eVar, File file, Function1 function1, Function0 function0, String str, int i, int i2, n1.m mVar, int i3) {
        j(eVar, file, function1, function0, str, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
