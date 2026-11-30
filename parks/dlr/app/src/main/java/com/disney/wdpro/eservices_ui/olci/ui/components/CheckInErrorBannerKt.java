package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ShapeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.gf;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aK\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "title", "Landroidx/compose/ui/e;", "modifier", "description", "Lkotlin/Function0;", "", "onClose", "buttonDescription", "CheckInErrorBanner", "(Ljava/lang/String;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ln1/m;II)V", "ErrorBannerPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInErrorBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInErrorBanner.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInErrorBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,121:1\n113#2:122\n113#2:160\n113#2:161\n113#2:199\n113#2:204\n113#2:247\n99#3:123\n96#3,9:124\n106#3:208\n99#3:209\n95#3,10:210\n106#3:251\n80#4,6:133\n87#4,3:148\n90#4,2:157\n80#4,6:172\n87#4,3:187\n90#4,2:196\n94#4:202\n94#4:207\n80#4,6:220\n87#4,3:235\n90#4,2:244\n94#4:250\n391#5,9:139\n400#5:159\n391#5,9:178\n400#5:198\n401#5,2:200\n401#5,2:205\n391#5,9:226\n400#5:246\n401#5,2:248\n4360#6,6:151\n4360#6,6:190\n4360#6,6:238\n87#7:162\n84#7,9:163\n94#7:203\n*S KotlinDebug\n*F\n+ 1 CheckInErrorBanner.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInErrorBannerKt\n*L\n53#1:122\n58#1:160\n67#1:161\n78#1:199\n83#1:204\n86#1:247\n51#1:123\n51#1:124,9\n51#1:208\n84#1:209\n84#1:210,10\n84#1:251\n51#1:133,6\n51#1:148,3\n51#1:157,2\n67#1:172,6\n67#1:187,3\n67#1:196,2\n67#1:202\n51#1:207\n84#1:220,6\n84#1:235,3\n84#1:244,2\n84#1:250\n51#1:139,9\n51#1:159\n67#1:178,9\n67#1:198\n67#1:200,2\n51#1:205,2\n84#1:226,9\n84#1:246\n84#1:248,2\n51#1:151,6\n67#1:190,6\n84#1:238,6\n67#1:162\n67#1:163,9\n67#1:203\n*E\n"})
public final class CheckInErrorBannerKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void CheckInErrorBanner(@NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable String str2, @Nullable Function0<Unit> function0, @Nullable String str3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        String str4;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        String str5;
        int i9;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final String str6;
        final Function0<Unit> function2;
        final String str7;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final String str8;
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(-47854928);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    str4 = str2;
                    if (mVarA.changed(str4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function1 = function0;
                        if (mVarA.P(function1)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            str5 = str3;
                            if (mVarA.changed(str5)) {
                                i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA.e(z, i3 & 1)) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i4 != 0) {
                                str8 = null;
                            } else {
                                str8 = str4;
                            }
                            if (i6 != 0) {
                                function1 = null;
                            }
                            final String str9 = i8 == 0 ? str5 : null;
                            if (n1.w.P()) {
                                n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                            }
                            o0.a aVarE = ShapeKt.getVistaShapes().e();
                            final Function0<Unit> function3 = function1;
                            i1.b1 b1VarB = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                            mVarA = mVarA;
                            androidx.compose.ui.e eVar5 = eVar4;
                            i1.g1.c(eVar5, aVarE, b1VarB, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function3, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            str6 = str8;
                            eVar3 = eVar5;
                            str7 = str9;
                            function2 = function3;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            str6 = str4;
                            function2 = function1;
                            str7 = str5;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    str5 = str3;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            str8 = null;
                        } else {
                            str8 = str4;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                        }
                        o0.a aVarE2 = ShapeKt.getVistaShapes().e();
                        final Function0 function4 = function1;
                        i1.b1 b1VarB2 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                        mVarA = mVarA;
                        androidx.compose.ui.e eVar6 = eVar4;
                        i1.g1.c(eVar6, aVarE2, b1VarB2, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function4, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str6 = str8;
                        eVar3 = eVar6;
                        str7 = str9;
                        function2 = function4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        str6 = str4;
                        function2 = function1;
                        str7 = str5;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function1 = function0;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA.changed(str5)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            str8 = null;
                        } else {
                            str8 = str4;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                        }
                        o0.a aVarE3 = ShapeKt.getVistaShapes().e();
                        final Function0 function5 = function1;
                        i1.b1 b1VarB3 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                        mVarA = mVarA;
                        androidx.compose.ui.e eVar7 = eVar4;
                        i1.g1.c(eVar7, aVarE3, b1VarB3, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function5, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str6 = str8;
                        eVar3 = eVar7;
                        str7 = str9;
                        function2 = function5;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        str6 = str4;
                        function2 = function1;
                        str7 = str5;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE4 = ShapeKt.getVistaShapes().e();
                    final Function0 function6 = function1;
                    i1.b1 b1VarB4 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar8 = eVar4;
                    i1.g1.c(eVar8, aVarE4, b1VarB4, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function6, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar8;
                    str7 = str9;
                    function2 = function6;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            str4 = str2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA.changed(str5)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            str8 = null;
                        } else {
                            str8 = str4;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                        }
                        o0.a aVarE5 = ShapeKt.getVistaShapes().e();
                        final Function0 function7 = function1;
                        i1.b1 b1VarB5 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                        mVarA = mVarA;
                        androidx.compose.ui.e eVar9 = eVar4;
                        i1.g1.c(eVar9, aVarE5, b1VarB5, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function7, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str6 = str8;
                        eVar3 = eVar9;
                        str7 = str9;
                        function2 = function7;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        str6 = str4;
                        function2 = function1;
                        str7 = str5;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE6 = ShapeKt.getVistaShapes().e();
                    final Function0 function8 = function1;
                    i1.b1 b1VarB6 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar10 = eVar4;
                    i1.g1.c(eVar10, aVarE6, b1VarB6, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function8, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar10;
                    str7 = str9;
                    function2 = function8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA.changed(str5)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE7 = ShapeKt.getVistaShapes().e();
                    final Function0 function9 = function1;
                    i1.b1 b1VarB7 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar11 = eVar4;
                    i1.g1.c(eVar11, aVarE7, b1VarB7, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function9, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar11;
                    str7 = str9;
                    function2 = function9;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                }
                o0.a aVarE8 = ShapeKt.getVistaShapes().e();
                final Function0 function10 = function1;
                i1.b1 b1VarB8 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                mVarA = mVarA;
                androidx.compose.ui.e eVar12 = eVar4;
                i1.g1.c(eVar12, aVarE8, b1VarB8, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function10, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str8;
                eVar3 = eVar12;
                str7 = str9;
                function2 = function10;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str6 = str4;
                function2 = function1;
                str7 = str5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                str4 = str2;
                if (mVarA.changed(str4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA.changed(str5)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            str8 = null;
                        } else {
                            str8 = str4;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                        }
                        o0.a aVarE9 = ShapeKt.getVistaShapes().e();
                        final Function0 function11 = function1;
                        i1.b1 b1VarB9 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                        mVarA = mVarA;
                        androidx.compose.ui.e eVar13 = eVar4;
                        i1.g1.c(eVar13, aVarE9, b1VarB9, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function11, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str6 = str8;
                        eVar3 = eVar13;
                        str7 = str9;
                        function2 = function11;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        str6 = str4;
                        function2 = function1;
                        str7 = str5;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE10 = ShapeKt.getVistaShapes().e();
                    final Function0 function12 = function1;
                    i1.b1 b1VarB10 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar14 = eVar4;
                    i1.g1.c(eVar14, aVarE10, b1VarB10, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function12, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar14;
                    str7 = str9;
                    function2 = function12;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA.changed(str5)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE11 = ShapeKt.getVistaShapes().e();
                    final Function0 function13 = function1;
                    i1.b1 b1VarB11 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar15 = eVar4;
                    i1.g1.c(eVar15, aVarE11, b1VarB11, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function13, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar15;
                    str7 = str9;
                    function2 = function13;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                }
                o0.a aVarE12 = ShapeKt.getVistaShapes().e();
                final Function0 function14 = function1;
                i1.b1 b1VarB12 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                mVarA = mVarA;
                androidx.compose.ui.e eVar16 = eVar4;
                i1.g1.c(eVar16, aVarE12, b1VarB12, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function14, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str8;
                eVar3 = eVar16;
                str7 = str9;
                function2 = function14;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str6 = str4;
                function2 = function1;
                str7 = str5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str4 = str2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                if (mVarA.P(function1)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA.changed(str5)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                    }
                    o0.a aVarE13 = ShapeKt.getVistaShapes().e();
                    final Function0 function15 = function1;
                    i1.b1 b1VarB13 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                    mVarA = mVarA;
                    androidx.compose.ui.e eVar17 = eVar4;
                    i1.g1.c(eVar17, aVarE13, b1VarB13, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function15, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str8;
                    eVar3 = eVar17;
                    str7 = str9;
                    function2 = function15;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str6 = str4;
                    function2 = function1;
                    str7 = str5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                }
                o0.a aVarE14 = ShapeKt.getVistaShapes().e();
                final Function0 function16 = function1;
                i1.b1 b1VarB14 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                mVarA = mVarA;
                androidx.compose.ui.e eVar18 = eVar4;
                i1.g1.c(eVar18, aVarE14, b1VarB14, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function16, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str8;
                eVar3 = eVar18;
                str7 = str9;
                function2 = function16;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str6 = str4;
                function2 = function1;
                str7 = str5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                str5 = str3;
                if (mVarA.changed(str5)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
                }
                o0.a aVarE15 = ShapeKt.getVistaShapes().e();
                final Function0 function17 = function1;
                i1.b1 b1VarB15 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
                mVarA = mVarA;
                androidx.compose.ui.e eVar19 = eVar4;
                i1.g1.c(eVar19, aVarE15, b1VarB15, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function17, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str8;
                eVar3 = eVar19;
                str7 = str9;
                function2 = function17;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str6 = str4;
                function2 = function1;
                str7 = str5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str5 = str3;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                str8 = null;
            } else {
                str8 = str4;
            }
            if (i6 != 0) {
                function1 = null;
            }
            if (i8 == 0) {
            }
            if (n1.w.P()) {
                n1.w.Y(-47854928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner (CheckInErrorBanner.kt:42)");
            }
            o0.a aVarE16 = ShapeKt.getVistaShapes().e();
            final Function0 function18 = function1;
            i1.b1 b1VarB16 = i1.c1.a.b(e3.a.a(R.color.vista_on_error, mVarA, 0), 0L, 0L, 0L, mVarA, i1.c1.b << 12, 14);
            mVarA = mVarA;
            androidx.compose.ui.e eVar110 = eVar4;
            i1.g1.c(eVar110, aVarE16, b1VarB16, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-210662494, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0(function18, str, str8, str9, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 196608, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
            str6 = str8;
            eVar3 = eVar110;
            str7 = str9;
            function2 = function18;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            str6 = str4;
            function2 = function1;
            str7 = str5;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorBannerKt.CheckInErrorBanner$lambda$1(str, eVar3, str6, function2, str7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorBanner$lambda$0(final Function0 function0, String str, String str2, final String str3, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-210662494, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner.<anonymous> (CheckInErrorBanner.kt:50)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(aVar2, x3.h.h(f));
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), cVarL, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarB, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            gf.c(androidx.compose.foundation.layout.i3.r(aVar2, x3.h.h(24)), o0.h.g(), e3.a.a(R.color.vista_error_container, mVar, 0), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, ComposableSingletons$CheckInErrorBannerKt.INSTANCE.m313getLambda$1350497439$resort_olci_release(), mVar, 12582918, 120);
            androidx.compose.ui.e eVarB = g3Var.b(androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.foundation.layout.p2.r(aVar2, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), 1.0f, false, 2, (Object) null), aVar.i());
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarB);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = n1.z4.a(mVar);
            n1.z4.b(mVarA2, d0VarA, aVar3.e());
            n1.z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_primary, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().q(), mVar, 0, 0, 131066);
            n1.m mVar2 = mVar;
            if (str2 == null || str2.length() == 0) {
                mVar2.s(359044550);
            } else {
                mVar2.s(362112155);
                jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar2, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_primary, mVar2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().g(), mVar, 48, 0, 131064);
                mVar2 = mVar;
            }
            mVar2.q();
            mVar2.i();
            if (function0 != null) {
                mVar2.s(32588063);
                n1.h0.c(i1.w7.e().d(x3.h.e(x3.h.h(0))), v1.v.e(1808092641, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0$0$1(function0, str3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54), mVar2, n1.x2.i | 48);
            } else {
                mVar2.s(29177660);
            }
            mVar2.q();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorBanner$lambda$0$0$1(Function0 function0, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1808092641, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner.<anonymous>.<anonymous>.<anonymous> (CheckInErrorBanner.kt:83)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarB, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            i1.l7.c(function0, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(12)), false, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-1995709853, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorBannerKt.CheckInErrorBanner$lambda$0$0$1$0$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572912, 60);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorBanner$lambda$0$0$1$0$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1995709853, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInErrorBanner.kt:88)");
            }
            i1.p7.e(e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_close, mVar, 6), str, (androidx.compose.ui.e) null, androidx.compose.ui.graphics.i0.b.k(), mVar, 3072, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInErrorBanner$lambda$1(String str, androidx.compose.ui.e eVar, String str2, Function0 function0, String str3, int i, int i2, n1.m mVar, int i3) {
        CheckInErrorBanner(str, eVar, str2, function0, str3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ErrorBannerPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1779279517);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1779279517, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ErrorBannerPreview (CheckInErrorBanner.kt:103)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInErrorBannerKt.INSTANCE.m314getLambda$1765657228$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInErrorBannerKt.ErrorBannerPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerPreview$lambda$0(int i, n1.m mVar, int i2) {
        ErrorBannerPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
