package com.disney.wdpro.eservices_ui.olci.ui.components;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.f9;
import i1.gd;
import i1.jg;
import i1.o9;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u001aQ\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "", "options", "Lkotlin/Function1;", "", "onOptionSelected", "Landroidx/compose/ui/e;", "modifier", "Li1/gd;", "sheetState", "selected", "CheckInBottomSheet", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Li1/gd;Ljava/lang/String;Ln1/m;II)V", "option", "", "index", "total", "OptionRow", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;IILjava/lang/String;Ln1/m;II)V", "CheckInBottomSheetPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInBottomSheet.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInBottomSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,132:1\n1282#2,6:133\n1282#2,6:179\n1282#2,6:232\n113#3:139\n113#3:177\n113#3:222\n113#3:227\n87#4:140\n84#4,9:141\n94#4:231\n80#5,6:150\n87#5,3:165\n90#5,2:174\n80#5,6:195\n87#5,3:210\n90#5,2:219\n94#5:225\n94#5:230\n391#6,9:156\n400#6:176\n391#6,9:201\n400#6:221\n401#6,2:223\n401#6,2:228\n4360#7,6:168\n4360#7,6:213\n75#8:178\n99#9:185\n96#9,9:186\n106#9:226\n204#10,13:238\n*S KotlinDebug\n*F\n+ 1 CheckInBottomSheet.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInBottomSheetKt\n*L\n52#1:133,6\n92#1:179,6\n55#1:232,6\n80#1:139\n86#1:177\n101#1:222\n108#1:227\n77#1:140\n77#1:141,9\n77#1:231\n77#1:150,6\n77#1:165,3\n77#1:174,2\n82#1:195,6\n82#1:210,3\n82#1:219,2\n82#1:225\n77#1:230\n77#1:156,9\n77#1:176\n82#1:201,9\n82#1:221\n82#1:223,2\n77#1:228,2\n77#1:168,6\n82#1:213,6\n90#1:178\n82#1:185\n82#1:186,9\n82#1:226\n56#1:238,13\n*E\n"})
public final class CheckInBottomSheetKt {
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x0139  */
    /* JADX WARN: Code duplicated, block: B:84:0x0140  */
    /* JADX WARN: Code duplicated, block: B:87:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void CheckInBottomSheet(@NotNull final List<String> list, @NotNull final Function1<? super String, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable gd gdVar, @Nullable String str, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        gd gdVarT;
        int i4;
        String str2;
        int i5;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final gd gdVar2;
        final String str3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        gd gdVar3;
        androidx.compose.ui.e eVar5;
        int i6;
        final String str4;
        Object objN;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onOptionSelected");
        n1.m mVarA = mVar.A(-1352779425);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    gdVarT = gdVar;
                    int i8 = mVarA.changed(gdVarT) ? 2048 : 1024;
                    i3 |= i8;
                } else {
                    gdVarT = gdVar;
                }
                i3 |= i8;
            } else {
                gdVarT = gdVar;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (mVarA.changed(str2)) {
                        i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i7 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                        }
                        if (i4 != 0) {
                            gdVar3 = gdVarT;
                            eVar5 = eVar4;
                            i6 = i3;
                            str4 = null;
                        } else {
                            gdVar3 = gdVarT;
                            eVar5 = eVar4;
                            i6 = i3;
                            str4 = str2;
                        }
                    } else {
                        mVarA.n();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        i6 = i3;
                        gdVar3 = gdVarT;
                        str4 = str2;
                        eVar5 = eVar2;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1352779425, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheet (CheckInBottomSheet.kt:45)");
                    }
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    int i9 = i6 >> 3;
                    mVar2 = mVarA;
                    f9.s((Function0) objN, eVar5, gdVar3, ResortKeyFragment.ALPHA_INVISIBLE, false, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, ComposableSingletons$CheckInBottomSheetKt.INSTANCE.getLambda$1907982538$resort_olci_release(), (Function2) null, (o9) null, v1.v.e(1479754429, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1(list, function1, str4, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVar2, (i9 & 112) | 6 | (i9 & 896), 3078, 7160);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    eVar3 = eVar5;
                    gdVar2 = gdVar3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    gdVar2 = gdVarT;
                    str3 = str2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInBottomSheetKt.CheckInBottomSheet$lambda$2(list, function1, eVar3, gdVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                    }
                    if (i4 != 0) {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = null;
                    } else {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = str2;
                    }
                } else {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                    }
                    if (i4 != 0) {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = null;
                    } else {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = str2;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1352779425, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheet (CheckInBottomSheet.kt:45)");
                }
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                int i10 = i6 >> 3;
                mVar2 = mVarA;
                f9.s((Function0) objN, eVar5, gdVar3, ResortKeyFragment.ALPHA_INVISIBLE, false, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, ComposableSingletons$CheckInBottomSheetKt.INSTANCE.getLambda$1907982538$resort_olci_release(), (Function2) null, (o9) null, v1.v.e(1479754429, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1(list, function1, str4, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, (i10 & 112) | 6 | (i10 & 896), 3078, 7160);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                eVar3 = eVar5;
                gdVar2 = gdVar3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                str3 = str2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInBottomSheetKt.CheckInBottomSheet$lambda$2(list, function1, eVar3, gdVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                gdVarT = gdVar;
                if (mVarA.changed(gdVarT)) {
                }
                i3 |= i8;
            } else {
                gdVarT = gdVar;
            }
            i3 |= i8;
        } else {
            gdVarT = gdVar;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                str2 = str;
                if (mVarA.changed(str2)) {
                    i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                    }
                    if (i4 != 0) {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = null;
                    } else {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = str2;
                    }
                } else {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                    }
                    if (i4 != 0) {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = null;
                    } else {
                        gdVar3 = gdVarT;
                        eVar5 = eVar4;
                        i6 = i3;
                        str4 = str2;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1352779425, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheet (CheckInBottomSheet.kt:45)");
                }
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                int i11 = i6 >> 3;
                mVar2 = mVarA;
                f9.s((Function0) objN, eVar5, gdVar3, ResortKeyFragment.ALPHA_INVISIBLE, false, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, ComposableSingletons$CheckInBottomSheetKt.INSTANCE.getLambda$1907982538$resort_olci_release(), (Function2) null, (o9) null, v1.v.e(1479754429, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1(list, function1, str4, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, (i11 & 112) | 6 | (i11 & 896), 3078, 7160);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                eVar3 = eVar5;
                gdVar2 = gdVar3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                gdVar2 = gdVarT;
                str3 = str2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInBottomSheetKt.CheckInBottomSheet$lambda$2(list, function1, eVar3, gdVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                }
                if (i4 != 0) {
                    gdVar3 = gdVarT;
                    eVar5 = eVar4;
                    i6 = i3;
                    str4 = null;
                } else {
                    gdVar3 = gdVarT;
                    eVar5 = eVar4;
                    i6 = i3;
                    str4 = str2;
                }
            } else {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    gdVarT = f9.T(false, (Function1) null, mVarA, 0, 3);
                }
                if (i4 != 0) {
                    gdVar3 = gdVarT;
                    eVar5 = eVar4;
                    i6 = i3;
                    str4 = null;
                } else {
                    gdVar3 = gdVarT;
                    eVar5 = eVar4;
                    i6 = i3;
                    str4 = str2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1352779425, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheet (CheckInBottomSheet.kt:45)");
            }
            objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            int i12 = i6 >> 3;
            mVar2 = mVarA;
            f9.s((Function0) objN, eVar5, gdVar3, ResortKeyFragment.ALPHA_INVISIBLE, false, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, ComposableSingletons$CheckInBottomSheetKt.INSTANCE.getLambda$1907982538$resort_olci_release(), (Function2) null, (o9) null, v1.v.e(1479754429, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1(list, function1, str4, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, (i12 & 112) | 6 | (i12 & 896), 3078, 7160);
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str4;
            eVar3 = eVar5;
            gdVar2 = gdVar3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            gdVar2 = gdVarT;
            str3 = str2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInBottomSheetKt.CheckInBottomSheet$lambda$2(list, function1, eVar3, gdVar2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInBottomSheet$lambda$1(final List list, final Function1 function1, final String str, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheet");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1479754429, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheet.<anonymous> (CheckInBottomSheet.kt:54)");
            }
            boolean zP = mVar.P(list) | mVar.changed(function1) | mVar.changed(str);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b
                    public final Object invoke(Object obj) {
                        return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1$0$0(list, function1, str, (LazyListScope) obj);
                    }
                };
                mVar.G(objN);
            }
            LazyDslKt.LazyColumn((androidx.compose.ui.e) null, (LazyListState) null, (androidx.compose.foundation.layout.s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar, 0, 511);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInBottomSheet$lambda$1$0$0(final List list, final Function1 function1, final String str, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h
            public final Object invoke(Object obj, Object obj2) {
                return CheckInBottomSheetKt.CheckInBottomSheet$lambda$1$0$0$0(((Integer) obj).intValue(), (String) obj2);
            }
        };
        lazyListScope.items(list.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheetKt$CheckInBottomSheet$lambda$1$0$0$$inlined$itemsIndexed$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return function2.invoke(Integer.valueOf(i), list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheetKt$CheckInBottomSheet$lambda$1$0$0$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, v1.v.c(2039820996, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheetKt$CheckInBottomSheet$lambda$1$0$0$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                Object obj = list.get(i);
                int i4 = i3 & WebSocketProtocol.PAYLOAD_SHORT;
                mVar.s(2099690205);
                CheckInBottomSheetKt.OptionRow((String) obj, function1, i, list.size(), str, mVar, (i4 << 3) & 896, 0);
                mVar.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CheckInBottomSheet$lambda$1$0$0$0(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "option");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInBottomSheet$lambda$2(List list, Function1 function1, androidx.compose.ui.e eVar, gd gdVar, String str, int i, int i2, n1.m mVar, int i3) {
        CheckInBottomSheet(list, function1, eVar, gdVar, str, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInBottomSheetPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1738162094);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1738162094, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInBottomSheetPreview (CheckInBottomSheet.kt:117)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInBottomSheetKt.INSTANCE.getLambda$1835442423$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInBottomSheetKt.CheckInBottomSheetPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInBottomSheetPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInBottomSheetPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:108:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:113:0x030b  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x016b  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0270  */
    /* JADX WARN: Code duplicated, block: B:95:0x027a  */
    /* JADX WARN: Code duplicated, block: B:98:0x028c  */
    public static final void OptionRow(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, int i, final int i2, @Nullable String str2, @Nullable n1.m mVar, final int i3, final int i4) {
        int i5;
        String str3;
        boolean z;
        int i6;
        final String str4;
        n1.w3 w3VarC;
        String str5;
        androidx.compose.ui.e.a aVar;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        boolean z2;
        boolean z3;
        Object objN;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        String str6;
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(str, "option");
        Intrinsics.checkNotNullParameter(function1, "onOptionSelected");
        n1.m mVarA3 = mVar.A(1110099195);
        if ((i3 & 6) == 0) {
            i5 = (mVarA3.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= mVarA3.P(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= mVarA3.w(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= mVarA3.w(i2) ? 2048 : 1024;
        }
        int i7 = i4 & 16;
        if (i7 == 0) {
            if ((i3 & 24576) == 0) {
                str3 = str2;
                i5 |= mVarA3.changed(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i5 & 1)) {
                if (i7 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (n1.w.P()) {
                    n1.w.Y(1110099195, i5, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.OptionRow (CheckInBottomSheet.kt:75)");
                }
                aVar = androidx.compose.ui.e.a;
                float f = 16;
                androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), 1, (Object) null);
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                b2.e.a aVar2 = b2.e.a;
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarP);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = n1.z4.a(mVarA3);
                n1.z4.b(mVarA, d0VarA, aVar3.e());
                n1.z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                b2.e.c cVarI = aVar2.i();
                androidx.compose.ui.e eVarP2 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                boolean zAreEqual = Intrinsics.areEqual(str, str5);
                androidx.compose.foundation.e1 e1Var = (androidx.compose.foundation.e1) mVarA3.l(androidx.compose.foundation.h1.c());
                g3.j jVarJ = g3.j.j(g3.j.b.d());
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i8 = i5 & 14;
                z3 = z2 | (i8 == 4);
                objN = mVarA3.N();
                if (z3 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f
                        public final Object invoke() {
                            return CheckInBottomSheetKt.OptionRow$lambda$0$0$0(function1, str);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarB = androidx.compose.foundation.selection.a.b(eVarP2, zAreEqual, (f0.m) null, e1Var, false, jVarJ, (Function0) objN, 8, (Object) null);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), cVarI, mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF2 = mVarA3.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarB);
                function0A2 = aVar3.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = n1.z4.a(mVarA3);
                n1.z4.b(mVarA2, d0VarB, aVar3.e());
                n1.z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                str6 = str5;
                jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA3, i8, 0, 131070);
                mVarA3 = mVarA3;
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), mVarA3, 0);
                if (str6 != null) {
                    lowerCase = str6.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                lowerCase2 = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                    mVarA3.s(-1186200668);
                    i1.p7.e(e3.i.b(m2.d.k, R.drawable.icon_check, mVarA3, 6), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(12)), e3.a.a(R.color.vista_on_primary_container, mVarA3, 0), mVarA3, 432, 0);
                    mVarA3 = mVarA3;
                } else {
                    mVarA3.s(-1189807487);
                }
                mVarA3.q();
                mVarA3.i();
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(8)), mVarA3, 6);
                i6 = i;
                if (i6 != i2 - 1) {
                    mVarA3.s(-1798326030);
                    i1.f6.c((androidx.compose.ui.e) null, ResortKeyFragment.ALPHA_INVISIBLE, 0L, mVarA3, 0, 7);
                } else {
                    mVarA3.s(-1802313219);
                }
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                str4 = str6;
            } else {
                i6 = i;
                mVarA3.n();
                str4 = str3;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final int i9 = i6;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInBottomSheetKt.OptionRow$lambda$1(str, function1, i9, i2, str4, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        str3 = str2;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i5 & 1)) {
            if (i7 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (n1.w.P()) {
                n1.w.Y(1110099195, i5, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.OptionRow (CheckInBottomSheet.kt:75)");
            }
            aVar = androidx.compose.ui.e.a;
            float f2 = 16;
            androidx.compose.ui.e eVarP3 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f2), 1, (Object) null);
            androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
            b2.e.a aVar4 = b2.e.a;
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(mVarK2, aVar4.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarP3);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = n1.z4.a(mVarA3);
            n1.z4.b(mVarA, d0VarA2, aVar5.e());
            n1.z4.b(mVarA, i0VarF3, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE3, aVar5.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            b2.e.c cVarI2 = aVar4.i();
            androidx.compose.ui.e eVarP4 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            boolean zAreEqual2 = Intrinsics.areEqual(str, str5);
            androidx.compose.foundation.e1 e1Var2 = (androidx.compose.foundation.e1) mVarA3.l(androidx.compose.foundation.h1.c());
            g3.j jVarJ2 = g3.j.j(g3.j.b.d());
            if ((i5 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i10 = i5 & 14;
            z3 = z2 | (i10 == 4);
            objN = mVarA3.N();
            if (z3) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f
                    public final Object invoke() {
                        return CheckInBottomSheetKt.OptionRow$lambda$0$0$0(function1, str);
                    }
                };
                mVarA3.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f
                    public final Object invoke() {
                        return CheckInBottomSheetKt.OptionRow$lambda$0$0$0(function1, str);
                    }
                };
                mVarA3.G(objN);
            }
            androidx.compose.ui.e eVarB2 = androidx.compose.foundation.selection.a.b(eVarP4, zAreEqual2, (f0.m) null, e1Var2, false, jVarJ2, (Function0) objN, 8, (Object) null);
            x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(jVar2.j(), cVarI2, mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF4 = mVarA3.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarB2);
            function0A2 = aVar5.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = n1.z4.a(mVarA3);
            n1.z4.b(mVarA2, d0VarB2, aVar5.e());
            n1.z4.b(mVarA2, i0VarF4, aVar5.g());
            function2B2 = aVar5.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE4, aVar5.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            str6 = str5;
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA3, i10, 0, 131070);
            mVarA3 = mVarA3;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var2, aVar, 1.0f, false, 2, (Object) null), mVarA3, 0);
            if (str6 != null) {
                lowerCase = str6.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            lowerCase2 = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                mVarA3.s(-1186200668);
                i1.p7.e(e3.i.b(m2.d.k, R.drawable.icon_check, mVarA3, 6), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(12)), e3.a.a(R.color.vista_on_primary_container, mVarA3, 0), mVarA3, 432, 0);
                mVarA3 = mVarA3;
            } else {
                mVarA3.s(-1189807487);
            }
            mVarA3.q();
            mVarA3.i();
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(8)), mVarA3, 6);
            i6 = i;
            if (i6 != i2 - 1) {
                mVarA3.s(-1798326030);
                i1.f6.c((androidx.compose.ui.e) null, ResortKeyFragment.ALPHA_INVISIBLE, 0L, mVarA3, 0, 7);
            } else {
                mVarA3.s(-1802313219);
            }
            mVarA3.q();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            str4 = str6;
        } else {
            i6 = i;
            mVarA3.n();
            str4 = str3;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            final int i11 = i6;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInBottomSheetKt.OptionRow$lambda$1(str, function1, i11, i2, str4, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionRow$lambda$0$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionRow$lambda$1(String str, Function1 function1, int i, int i2, String str2, int i3, int i4, n1.m mVar, int i5) {
        OptionRow(str, function1, i, i2, str2, mVar, n1.b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
