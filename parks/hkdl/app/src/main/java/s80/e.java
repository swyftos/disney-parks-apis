package s80;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lr80/g;", "model", "Lr80/a;", "loaderReportingModel", "", "isAnimating", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Lr80/g;Lr80/a;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaRadialLoaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaRadialLoaderCompose.kt\ncom/disney/wdpro/support/radial_spinner/compose/VistaRadialLoaderComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,86:1\n1282#2,6:87\n1282#2,6:93\n1282#2,6:99\n1282#2,6:105\n*S KotlinDebug\n*F\n+ 1 VistaRadialLoaderCompose.kt\ncom/disney/wdpro/support/radial_spinner/compose/VistaRadialLoaderComposeKt\n*L\n64#1:87,6\n71#1:93,6\n73#1:99,6\n74#1:105,6\n*E\n"})
public final class e {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R:\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"s80/e$a", "", "Lkotlin/Triple;", "Lr80/g;", "Lr80/a;", "", "previousKey", "Lkotlin/Triple;", "a", "()Lkotlin/Triple;", "b", "(Lkotlin/Triple;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public static final void e(VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        VistaRadialLoaderModel vistaRadialLoaderModel2;
        int i3;
        LoaderReportModel loaderReportModel2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z3;
        final VistaRadialLoaderModel vistaRadialLoaderModel3;
        final LoaderReportModel loaderReportModel3;
        final boolean z4;
        final Modifier modifier3;
        d3 d3VarF;
        LoaderReportModel loaderReportModel4;
        final boolean z5;
        Modifier modifier4;
        final Triple triple;
        Object objO;
        Composer.a aVar;
        final a aVar2;
        Object objO2;
        Object objO3;
        boolean z6;
        boolean zR;
        Object objO4;
        final VistaRadialLoaderModel vistaRadialLoaderModel4;
        final LoaderReportModel loaderReportModel5;
        Composer composerD = composer.D(-338925298);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
        } else if ((i & 6) == 0) {
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
            i3 = (composerD.changed(vistaRadialLoaderModel2) ? 4 : 2) | i;
        } else {
            vistaRadialLoaderModel2 = vistaRadialLoaderModel;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                loaderReportModel2 = loaderReportModel;
                i3 |= composerD.R(loaderReportModel2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerD.w(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        modifier2 = modifier;
                        if (composerD.changed(modifier2)) {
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
                    if (composerD.g(z3, i3 & 1)) {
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
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                        }
                        triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new a();
                            composerD.I(objO);
                        }
                        aVar2 = (a) objO;
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: s80.a
                                public final Object invoke(Object obj) {
                                    return e.f((Context) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Function1 function1 = (Function1) objO2;
                        objO3 = composerD.O();
                        if (objO3 == aVar.a()) {
                            objO3 = new Function1() { // from class: s80.b
                                public final Object invoke(Object obj) {
                                    return e.g((VistaRadialLoader) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Function1 function2 = (Function1) objO3;
                        boolean zR2 = composerD.R(triple) | composerD.R(aVar2);
                        if ((i3 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zR = z6 | zR2 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                        objO4 = composerD.O();
                        if (!zR || objO4 == aVar.a()) {
                            vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                            loaderReportModel5 = loaderReportModel4;
                            objO4 = new Function1() { // from class: s80.c
                                public final Object invoke(Object obj) {
                                    return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                            loaderReportModel5 = loaderReportModel4;
                        }
                        androidx.compose.ui.viewinterop.d.b(function1, modifier4, (Function1) null, function2, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                        loaderReportModel3 = loaderReportModel5;
                        z4 = z5;
                    } else {
                        composerD.r();
                        vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                        loaderReportModel3 = loaderReportModel2;
                        z4 = z2;
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: s80.d
                            public final Object invoke(Object obj, Object obj2) {
                                return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                modifier2 = modifier;
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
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
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new a();
                        composerD.I(objO);
                    }
                    aVar2 = (a) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: s80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function3 = (Function1) objO2;
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: s80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Function1 function4 = (Function1) objO3;
                    boolean zR3 = composerD.R(triple) | composerD.R(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zR = z6 | zR3 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                    objO4 = composerD.O();
                    if (zR) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.b(function3, modifier4, (Function1) null, function4, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    composerD.r();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: s80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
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
                if (composerD.g(z3, i3 & 1)) {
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
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new a();
                        composerD.I(objO);
                    }
                    aVar2 = (a) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: s80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function5 = (Function1) objO2;
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: s80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Function1 function6 = (Function1) objO3;
                    boolean zR4 = composerD.R(triple) | composerD.R(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zR = z6 | zR4 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                    objO4 = composerD.O();
                    if (zR) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.b(function5, modifier4, (Function1) null, function6, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    composerD.r();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: s80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            modifier2 = modifier;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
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
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new a();
                    composerD.I(objO);
                }
                aVar2 = (a) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: s80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function7 = (Function1) objO2;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: s80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function8 = (Function1) objO3;
                boolean zR5 = composerD.R(triple) | composerD.R(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zR = z6 | zR5 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                objO4 = composerD.O();
                if (zR) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.b(function7, modifier4, (Function1) null, function8, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                composerD.r();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: s80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.w(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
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
                if (composerD.g(z3, i3 & 1)) {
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
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                    }
                    triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new a();
                        composerD.I(objO);
                    }
                    aVar2 = (a) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: s80.a
                            public final Object invoke(Object obj) {
                                return e.f((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function9 = (Function1) objO2;
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: s80.b
                            public final Object invoke(Object obj) {
                                return e.g((VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Function1 function10 = (Function1) objO3;
                    boolean zR6 = composerD.R(triple) | composerD.R(aVar2);
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zR = z6 | zR6 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                    objO4 = composerD.O();
                    if (zR) {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                        loaderReportModel5 = loaderReportModel4;
                        objO4 = new Function1() { // from class: s80.c
                            public final Object invoke(Object obj) {
                                return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.b(function9, modifier4, (Function1) null, function10, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                    loaderReportModel3 = loaderReportModel5;
                    z4 = z5;
                } else {
                    composerD.r();
                    vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                    loaderReportModel3 = loaderReportModel2;
                    z4 = z2;
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: s80.d
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            modifier2 = modifier;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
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
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new a();
                    composerD.I(objO);
                }
                aVar2 = (a) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: s80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function11 = (Function1) objO2;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: s80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function12 = (Function1) objO3;
                boolean zR7 = composerD.R(triple) | composerD.R(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zR = z6 | zR7 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                objO4 = composerD.O();
                if (zR) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.b(function11, modifier4, (Function1) null, function12, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                composerD.r();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: s80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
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
            if (composerD.g(z3, i3 & 1)) {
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
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
                }
                triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new a();
                    composerD.I(objO);
                }
                aVar2 = (a) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: s80.a
                        public final Object invoke(Object obj) {
                            return e.f((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function13 = (Function1) objO2;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: s80.b
                        public final Object invoke(Object obj) {
                            return e.g((VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function14 = (Function1) objO3;
                boolean zR8 = composerD.R(triple) | composerD.R(aVar2);
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zR = z6 | zR8 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
                objO4 = composerD.O();
                if (zR) {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                    loaderReportModel5 = loaderReportModel4;
                    objO4 = new Function1() { // from class: s80.c
                        public final Object invoke(Object obj) {
                            return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.b(function13, modifier4, (Function1) null, function14, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
                loaderReportModel3 = loaderReportModel5;
                z4 = z5;
            } else {
                composerD.r();
                vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
                loaderReportModel3 = loaderReportModel2;
                z4 = z2;
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: s80.d
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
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
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-338925298, i3, -1, "com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose (VistaRadialLoaderCompose.kt:61)");
            }
            triple = new Triple(vistaRadialLoaderModel2, loaderReportModel4, Boolean.valueOf(z5));
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new a();
                composerD.I(objO);
            }
            aVar2 = (a) objO;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: s80.a
                    public final Object invoke(Object obj) {
                        return e.f((Context) obj);
                    }
                };
                composerD.I(objO2);
            }
            Function1 function15 = (Function1) objO2;
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: s80.b
                    public final Object invoke(Object obj) {
                        return e.g((VistaRadialLoader) obj);
                    }
                };
                composerD.I(objO3);
            }
            Function1 function16 = (Function1) objO3;
            boolean zR9 = composerD.R(triple) | composerD.R(aVar2);
            if ((i3 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zR = z6 | zR9 | composerD.R(loaderReportModel4) | ((i3 & 896) == 256);
            objO4 = composerD.O();
            if (zR) {
                vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                loaderReportModel5 = loaderReportModel4;
                objO4 = new Function1() { // from class: s80.c
                    public final Object invoke(Object obj) {
                        return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                vistaRadialLoaderModel4 = vistaRadialLoaderModel2;
                loaderReportModel5 = loaderReportModel4;
                objO4 = new Function1() { // from class: s80.c
                    public final Object invoke(Object obj) {
                        return e.h(triple, aVar2, vistaRadialLoaderModel4, loaderReportModel5, z5, (VistaRadialLoader) obj);
                    }
                };
                composerD.I(objO4);
            }
            androidx.compose.ui.viewinterop.d.b(function15, modifier4, (Function1) null, function16, (Function1) objO4, composerD, ((i3 >> 6) & 112) | 3078, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
            vistaRadialLoaderModel3 = vistaRadialLoaderModel4;
            loaderReportModel3 = loaderReportModel5;
            z4 = z5;
        } else {
            composerD.r();
            vistaRadialLoaderModel3 = vistaRadialLoaderModel2;
            loaderReportModel3 = loaderReportModel2;
            z4 = z2;
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: s80.d
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(vistaRadialLoaderModel3, loaderReportModel3, z4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            vistaRadialLoader.q(vistaRadialLoaderModel, loaderReportModel);
            if (z) {
                vistaRadialLoader.B();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        e(vistaRadialLoaderModel, loaderReportModel, z, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
