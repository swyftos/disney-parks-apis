package b80;

import android.content.Context;
import androidx.compose.ui.viewinterop.o;
import com.disney.wdpro.support.radial_spinner.LoaderReportModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/radial_spinner/g;", "model", "Lcom/disney/wdpro/support/radial_spinner/a;", "loaderReportingModel", "", "isAnimating", "Landroidx/compose/ui/e;", "modifier", "", "e", "(Lcom/disney/wdpro/support/radial_spinner/g;Lcom/disney/wdpro/support/radial_spinner/a;ZLandroidx/compose/ui/e;Ln1/m;II)V", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaRadialLoaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaRadialLoaderCompose.kt\ncom/disney/wdpro/support/radial_spinner/compose/VistaRadialLoaderComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,86:1\n1282#2,6:87\n1282#2,6:93\n1282#2,6:99\n1282#2,6:105\n*S KotlinDebug\n*F\n+ 1 VistaRadialLoaderCompose.kt\ncom/disney/wdpro/support/radial_spinner/compose/VistaRadialLoaderComposeKt\n*L\n64#1:87,6\n71#1:93,6\n73#1:99,6\n74#1:105,6\n*E\n"})
public final class e {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R:\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"b80/e$a", "", "Lkotlin/Triple;", "Lcom/disney/wdpro/support/radial_spinner/g;", "Lcom/disney/wdpro/support/radial_spinner/a;", "", "previousKey", "Lkotlin/Triple;", "a", "()Lkotlin/Triple;", "b", "(Lkotlin/Triple;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private Triple<VistaRadialLoaderModel, LoaderReportModel, Boolean> previousKey;

        a() {
        }

        public final Triple<VistaRadialLoaderModel, LoaderReportModel, Boolean> a() {
            return this.previousKey;
        }

        public final void b(Triple<VistaRadialLoaderModel, LoaderReportModel, Boolean> triple) {
            this.previousKey = triple;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:79:0x010c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x0122  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x0171  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0093, please report this as an issue */
    public static final void e(@Nullable VistaRadialLoaderModel vistaRadialLoaderModel, @Nullable LoaderReportModel loaderReportModel, boolean z, @Nullable androidx.compose.ui.e eVar, @Nullable m mVar, final int i, final int i2) {
        VistaRadialLoaderModel vistaRadialLoaderModel2;
        int i3;
        LoaderReportModel loaderReportModel2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        androidx.compose.ui.e eVar2;
        int i7;
        boolean z3;
        final VistaRadialLoaderModel vistaRadialLoaderModel3;
        final LoaderReportModel loaderReportModel3;
        final boolean z4;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        LoaderReportModel loaderReportModel4;
        final boolean z5;
        androidx.compose.ui.e eVar4;
        final Triple triple;
        Object objN;
        m.a aVar;
        final a aVar2;
        Object objN2;
        Object objN3;
        boolean z6;
        boolean zP;
        Object objN4;
        final VistaRadialLoaderModel vistaRadialLoaderModel4;
        final LoaderReportModel loaderReportModel5;
        m mVarA = mVar.A(-338925298);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
        } else if ((i & 6) == 0) {
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
            i3 = (mVarA.changed(vistaRadialLoaderModel2) ? 4 : 2) | i;
        } else {
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                loaderReportModel2 = loaderReportModel;
                i3 |= mVarA.P(loaderReportModel2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        eVar2 = eVar;
                        if (mVarA.changed(eVar2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (mVarA.e(z3, i3 & 1)) {
                        if (i8 != 0) {
                            vistaRadialLoaderModel2 = null;
                        }
                        loaderReportModel4 = i9 == 0 ? loaderReportModel2 : null;
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                        }
                        triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                        objN = mVarA.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = new a();
                            mVarA.G(objN);
                        }
                        aVar2 = (a) objN;
                        objN2 = mVarA.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: b80.a
                                public final Object invoke(Object obj) {
                                    return e.f((Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        Function1 function1 = (Function1) objN2;
                        objN3 = mVarA.N();
                        if (objN3 == aVar.a()) {
                            objN3 = new Function1() { // from class: b80.b
                                public final Object invoke(Object obj) {
                                    return e.g((VistaRadialLoader) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        Function1 function2 = (Function1) objN3;
                        boolean zP2 = mVarA.P(triple) | mVarA.P(aVar2);
                        if ((i3 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zP = z6 | zP2 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                        objN4 = mVarA.N();
                        if (!zP || objN4 == aVar.a()) {
                            vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                            loaderReportModel5 = loaderReportModel4;
                            objN4 = new Function1() { // from class: b80.c
                                public final Object invoke(Object obj) {
                                    return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                            loaderReportModel5 = loaderReportModel4;
                        }
                        o.a(function1, eVar4, (Function1) null, function2, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                        loaderReportModel3 = loaderReportModel5;
                        z4 = z5;
                    } else {
                        mVarA.n();
                        vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                        loaderReportModel3 = loaderReportModel2;
                        z4 = z2;
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: b80.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                eVar2 = eVar;
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        vistaRadialLoaderModel2 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objN = mVarA.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new a();
                        mVarA.G(objN);
                    }
                    aVar2 = (a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: b80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function3 = (Function1) objN2;
                    objN3 = mVarA.N();
                    if (objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: b80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function1 function4 = (Function1) objN3;
                    boolean zP3 = mVarA.P(triple) | mVarA.P(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zP = z6 | zP3 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                    objN4 = mVarA.N();
                    if (zP) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    o.a(function3, eVar4, (Function1) null, function4, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    mVarA.n();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: b80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        vistaRadialLoaderModel2 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objN = mVarA.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new a();
                        mVarA.G(objN);
                    }
                    aVar2 = (a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: b80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function5 = (Function1) objN2;
                    objN3 = mVarA.N();
                    if (objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: b80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function1 function6 = (Function1) objN3;
                    boolean zP4 = mVarA.P(triple) | mVarA.P(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zP = z6 | zP4 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                    objN4 = mVarA.N();
                    if (zP) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    o.a(function5, eVar4, (Function1) null, function6, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    mVarA.n();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: b80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            eVar2 = eVar;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    vistaRadialLoaderModel2 = null;
                }
                if (i9 == 0) {
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new a();
                    mVarA.G(objN);
                }
                aVar2 = (a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: b80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function7 = (Function1) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: b80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function8 = (Function1) objN3;
                boolean zP5 = mVarA.P(triple) | mVarA.P(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zP = z6 | zP5 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                objN4 = mVarA.N();
                if (zP) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                o.a(function7, eVar4, (Function1) null, function8, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                mVarA.n();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: b80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        loaderReportModel2 = loaderReportModel;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (mVarA.t(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        vistaRadialLoaderModel2 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objN = mVarA.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new a();
                        mVarA.G(objN);
                    }
                    aVar2 = (a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: b80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function9 = (Function1) objN2;
                    objN3 = mVarA.N();
                    if (objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: b80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function1 function10 = (Function1) objN3;
                    boolean zP6 = mVarA.P(triple) | mVarA.P(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zP = z6 | zP6 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                    objN4 = mVarA.N();
                    if (zP) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objN4 = new Function1() { // from class: b80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    o.a(function9, eVar4, (Function1) null, function10, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    mVarA.n();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: b80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            eVar2 = eVar;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    vistaRadialLoaderModel2 = null;
                }
                if (i9 == 0) {
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new a();
                    mVarA.G(objN);
                }
                aVar2 = (a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: b80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function11 = (Function1) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: b80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function12 = (Function1) objN3;
                boolean zP7 = mVarA.P(triple) | mVarA.P(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zP = z6 | zP7 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                objN4 = mVarA.N();
                if (zP) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                o.a(function11, eVar4, (Function1) null, function12, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                mVarA.n();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: b80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    vistaRadialLoaderModel2 = null;
                }
                if (i9 == 0) {
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new a();
                    mVarA.G(objN);
                }
                aVar2 = (a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: b80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function13 = (Function1) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: b80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function14 = (Function1) objN3;
                boolean zP8 = mVarA.P(triple) | mVarA.P(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zP = z6 | zP8 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
                objN4 = mVarA.N();
                if (zP) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objN4 = new Function1() { // from class: b80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                o.a(function13, eVar4, (Function1) null, function14, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                mVarA.n();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: b80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i8 != 0) {
                vistaRadialLoaderModel2 = null;
            }
            if (i9 == 0) {
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
            }
            triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = new a();
                mVarA.G(objN);
            }
            aVar2 = (a) objN;
            objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: b80.a
                    public final Object invoke(Object obj) {
                        return e.f((Context) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function15 = (Function1) objN2;
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: b80.b
                    public final Object invoke(Object obj) {
                        return e.g((VistaRadialLoader) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function16 = (Function1) objN3;
            boolean zP9 = mVarA.P(triple) | mVarA.P(aVar2);
            if ((i3 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zP = z6 | zP9 | mVarA.P(loaderReportModel4) | ((i3 & 896) == 256);
            objN4 = mVarA.N();
            if (zP) {
                vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                loaderReportModel5 = loaderReportModel4;
                objN4 = new Function1() { // from class: b80.c
                    public final Object invoke(Object obj) {
                        return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                loaderReportModel5 = loaderReportModel4;
                objN4 = new Function1() { // from class: b80.c
                    public final Object invoke(Object obj) {
                        return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                    }
                };
                mVarA.G(objN4);
            }
            o.a(function15, eVar4, (Function1) null, function16, (Function1) objN4, mVarA, ((i3 >> 6) & 112) | 3078, 4);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
            loaderReportModel3 = loaderReportModel5;
            z4 = z5;
        } else {
            mVarA.n();
            vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
            loaderReportModel3 = loaderReportModel2;
            z4 = z2;
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b80.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VistaRadialLoader f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new VistaRadialLoader(context, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(VistaRadialLoader vistaRadialLoader) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "view");
        vistaRadialLoader.stop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(Triple triple, a aVar, VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, boolean z, VistaRadialLoader vistaRadialLoader) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "view");
        if (!Intrinsics.areEqual(triple, aVar.a())) {
            aVar.b(triple);
            vistaRadialLoader.stop();
            vistaRadialLoader.i(vistaRadialLoaderModel, loaderReportModel);
            if (z) {
                vistaRadialLoader.u();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, boolean z, androidx.compose.ui.e eVar, int i, int i2, m mVar, int i3) {
        e(vistaRadialLoaderModel, loaderReportModel, z, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
