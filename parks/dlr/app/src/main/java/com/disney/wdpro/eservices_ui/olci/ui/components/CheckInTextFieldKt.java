package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.gf;
import i1.jg;
import i1.nf;
import i1.qf;
import i1.uf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a³\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\u0003H\u0007¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\"\u0010!¨\u0006(²\u0006\u000e\u0010#\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChanged", "Landroidx/compose/ui/e;", "modifier", "label", "", "isError", "Lo3/e1;", "visualTransformation", "Lkotlin/Function0;", "supportingText", "readOnly", "trailingIcon", "Lp0/n2;", "keyboardOptions", "isEnabled", "onFocusLost", "onFocus", "CheckInTextField", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ljava/lang/String;ZLo3/e1;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lp0/n2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "error", "SupportingError", "(Ljava/lang/String;Ln1/m;II)V", "success", "SupportingSuccess", "(Ljava/lang/String;Ln1/m;I)V", "info", "SupportingInfo", "(Ljava/lang/String;Landroidx/compose/ui/e;Ln1/m;II)V", "CheckInTextFieldPreview", "(Ln1/m;I)V", "SupportingSuccessPreview", "isTextFieldFocused", "Landroidx/compose/ui/graphics/i0;", "borderColor", "Lx3/h;", "borderWidth", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInTextField.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,323:1\n1282#2,6:324\n1282#2,6:330\n1282#2,6:336\n1282#2,6:383\n1282#2,6:394\n1282#2,6:443\n1282#2,6:492\n1282#2,6:546\n113#3:342\n113#3:343\n113#3:344\n113#3:382\n113#3:389\n113#3:437\n113#3:438\n113#3:486\n113#3:487\n113#3:535\n113#3:536\n113#3:552\n87#4:345\n84#4,9:346\n94#4:393\n80#5,6:355\n87#5,3:370\n90#5,2:379\n94#5:392\n80#5,6:410\n87#5,3:425\n90#5,2:434\n94#5:441\n80#5,6:459\n87#5,3:474\n90#5,2:483\n94#5:490\n80#5,6:508\n87#5,3:523\n90#5,2:532\n94#5:539\n391#6,9:361\n400#6:381\n401#6,2:390\n391#6,9:416\n400#6:436\n401#6,2:439\n391#6,9:465\n400#6:485\n401#6,2:488\n391#6,9:514\n400#6:534\n401#6,2:537\n4360#7,6:373\n4360#7,6:428\n4360#7,6:477\n4360#7,6:526\n99#8:400\n96#8,9:401\n106#8:442\n99#8:449\n96#8,9:450\n106#8:491\n99#8:498\n96#8,9:499\n106#8:540\n85#9:541\n117#9,2:542\n85#9:544\n85#9:545\n*S KotlinDebug\n*F\n+ 1 CheckInTextField.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTextFieldKt\n*L\n58#1:324,6\n59#1:330,6\n61#1:336,6\n87#1:383,6\n155#1:394,6\n189#1:443,6\n223#1:492,6\n129#1:546,6\n75#1:342\n76#1:343\n77#1:344\n85#1:382\n143#1:389\n160#1:437\n177#1:438\n194#1:486\n209#1:487\n228#1:535\n246#1:536\n236#1:552\n81#1:345\n81#1:346,9\n81#1:393\n81#1:355,6\n81#1:370,3\n81#1:379,2\n81#1:392\n151#1:410,6\n151#1:425,3\n151#1:434,2\n151#1:441\n185#1:459,6\n185#1:474,3\n185#1:483,2\n185#1:490\n219#1:508,6\n219#1:523,3\n219#1:532,2\n219#1:539\n81#1:361,9\n81#1:381\n81#1:390,2\n151#1:416,9\n151#1:436\n151#1:439,2\n185#1:465,9\n185#1:485\n185#1:488,2\n219#1:514,9\n219#1:534\n219#1:537,2\n81#1:373,6\n151#1:428,6\n185#1:477,6\n219#1:526,6\n151#1:400\n151#1:401,9\n151#1:442\n185#1:449\n185#1:450,9\n185#1:491\n219#1:498\n219#1:499,9\n219#1:540\n61#1:541\n61#1:542,2\n63#1:544\n73#1:545\n*E\n"})
public final class CheckInTextFieldKt {
    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0137  */
    /* JADX WARN: Code duplicated, block: B:103:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:106:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x014d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0162  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:118:0x016f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0174  */
    /* JADX WARN: Code duplicated, block: B:123:0x017d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x018e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x0198  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:158:0x01de  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:168:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x020a  */
    /* JADX WARN: Code duplicated, block: B:172:0x020e  */
    /* JADX WARN: Code duplicated, block: B:174:0x021a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0227  */
    /* JADX WARN: Code duplicated, block: B:179:0x022f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0243  */
    /* JADX WARN: Code duplicated, block: B:183:0x0251  */
    /* JADX WARN: Code duplicated, block: B:186:0x025b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x026e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x0287  */
    /* JADX WARN: Code duplicated, block: B:194:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x029f  */
    /* JADX WARN: Code duplicated, block: B:198:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:207:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:210:0x0356  */
    /* JADX WARN: Code duplicated, block: B:213:0x0362  */
    /* JADX WARN: Code duplicated, block: B:214:0x0366  */
    /* JADX WARN: Code duplicated, block: B:217:0x0387  */
    /* JADX WARN: Code duplicated, block: B:219:0x0395  */
    /* JADX WARN: Code duplicated, block: B:222:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:225:0x042f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0439  */
    /* JADX WARN: Code duplicated, block: B:229:0x0458  */
    /* JADX WARN: Code duplicated, block: B:231:0x046a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0486  */
    /* JADX WARN: Code duplicated, block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    public static final void CheckInTextField(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @Nullable androidx.compose.ui.e eVar, @NotNull final String str2, boolean z, @Nullable o3.e1 e1Var, @Nullable Function2<? super n1.m, ? super Integer, Unit> function2, boolean z2, @Nullable Function2<? super n1.m, ? super Integer, Unit> function3, @Nullable p0.n2 n2Var, boolean z3, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function4, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        boolean z4;
        int i6;
        int i7;
        o3.e1 e1Var2;
        int i8;
        int i9;
        Function2<? super n1.m, ? super Integer, Unit> function5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z5;
        final boolean z6;
        final Function2<? super n1.m, ? super Integer, Unit> function6;
        final androidx.compose.ui.e eVar3;
        final boolean z7;
        final o3.e1 e1Var3;
        n1.m mVar2;
        final Function2<? super n1.m, ? super Integer, Unit> function7;
        final p0.n2 n2Var2;
        final boolean z8;
        final Function0<Unit> function8;
        final Function0<Unit> function9;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z9;
        final o3.e1 e1VarC;
        final boolean z10;
        final Function2<? super n1.m, ? super Integer, Unit> function10;
        p0.n2 n2VarA;
        boolean z11;
        Function0<Unit> function11;
        Function0<Unit> function12;
        Object objN;
        n1.m.a aVar;
        final n1.b2 b2Var;
        long jA;
        float fH;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN2;
        int i27;
        Object objN3;
        Object objN4;
        int i28;
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChanged");
        Intrinsics.checkNotNullParameter(str2, "label");
        n1.m mVarA2 = mVar.A(-1549221782);
        if ((i & 6) == 0) {
            i4 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i29 = i3 & 4;
        if (i29 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i4 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (mVarA2.changed(str2)) {
                    i28 = 2048;
                } else {
                    i28 = 1024;
                }
                i4 |= i28;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z;
                    if (mVarA2.t(z4)) {
                        i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 196608;
                    e1Var2 = e1Var;
                } else {
                    e1Var2 = e1Var;
                    if ((i & 196608) == 0) {
                        if (mVarA2.changed(e1Var2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    function5 = function2;
                } else {
                    function5 = function2;
                    if ((i & 1572864) == 0) {
                        if (mVarA2.P(function5)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (mVarA2.t(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    if ((i & 100663296) == 0) {
                        if (mVarA2.P(function3)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 512;
                    if (i15 != 0) {
                        if ((i & 805306368) == 0) {
                            if (mVarA2.changed(n2Var)) {
                                i16 = 536870912;
                            } else {
                                i16 = 268435456;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (mVarA2.t(z3)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (mVarA2.P(function0)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i25 = i22 | 384;
                        } else {
                            i24 = i22;
                            if ((i2 & 384) != 0) {
                                if (mVarA2.P(function4)) {
                                    i26 = 256;
                                } else {
                                    i26 = 128;
                                }
                                i24 |= i26;
                            }
                            i25 = i24;
                        }
                        if ((i4 & 306783379) == 306783378 || (i25 & 147) != 146) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i4 & 1)) {
                            if (i29 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i5 != 0) {
                                z9 = false;
                            } else {
                                z9 = z4;
                            }
                            if (i7 != 0) {
                                e1VarC = o3.e1.a.c();
                            } else {
                                e1VarC = e1Var2;
                            }
                            if (i9 != 0) {
                                function5 = null;
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z2;
                            }
                            if (i13 != 0) {
                                function10 = null;
                            } else {
                                function10 = function3;
                            }
                            if (i15 != 0) {
                                n2VarA = p0.n2.g.a();
                            } else {
                                n2VarA = n2Var;
                            }
                            if (i17 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i20 != 0) {
                                objN4 = mVarA2.N();
                                if (objN4 == n1.m.a.a()) {
                                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN4);
                                }
                                function11 = (Function0) objN4;
                            } else {
                                function11 = function0;
                            }
                            if (i23 != 0) {
                                objN3 = mVarA2.N();
                                if (objN3 == n1.m.a.a()) {
                                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN3);
                                }
                                function12 = (Function0) objN3;
                            } else {
                                function12 = function4;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                            }
                            objN = mVarA2.N();
                            aVar = n1.m.a;
                            if (objN == aVar.a()) {
                                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                                mVarA2.G(objN);
                            }
                            b2Var = (n1.b2) objN;
                            if (!CheckInTextField$lambda$3(b2Var) && !z9) {
                                mVarA2.s(1551542380);
                                jA = e3.a.a(R.color.vista_label, mVarA2, 0);
                                mVarA2.q();
                            } else if (!CheckInTextField$lambda$3(b2Var) && z9) {
                                mVarA2.s(1551544943);
                                jA = e3.a.a(R.color.vista_on_error, mVarA2, 0);
                                mVarA2.q();
                            } else if (CheckInTextField$lambda$3(b2Var) && z9) {
                                mVarA2.s(1551547631);
                                jA = e3.a.a(R.color.vista_on_error, mVarA2, 0);
                                mVarA2.q();
                            } else if (!CheckInTextField$lambda$3(b2Var) || z11) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551550419);
                                jA = e3.a.a(R.color.vista_info_surface, mVarA2, 0);
                                mVarA2.q();
                            }
                            n1.v4 v4VarB = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            if (!CheckInTextField$lambda$3(b2Var) && !z9) {
                                fH = x3.h.h(3);
                            } else if (z9) {
                                fH = x3.h.h(1);
                            } else {
                                fH = x3.h.h(1);
                            }
                            n1.v4 v4VarD = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar4);
                            z2.g.a aVar2 = z2.g.k0;
                            androidx.compose.ui.e eVar5 = eVar4;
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
                            mVarA = n1.z4.a(mVarA2);
                            final Function0<Unit> function13 = function12;
                            n1.z4.b(mVarA, d0VarA, aVar2.e());
                            n1.z4.b(mVarA, i0VarF, aVar2.g());
                            function2B = aVar2.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            n1.z4.b(mVarA, eVarE, aVar2.f());
                            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                            o0.g gVarD = o0.h.d(x3.h.h(12));
                            androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD), CheckInTextField$lambda$5(v4VarB));
                            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                            objN2 = mVarA2.N();
                            if (objN2 == aVar.a()) {
                                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                                    public final Object invoke(Object obj) {
                                        return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.b.a(aVar3, (Function1) objN2);
                            i27 = i4;
                            final p0.n2 n2Var3 = n2VarA;
                            final boolean z12 = z11;
                            final Function0<Unit> function14 = function11;
                            gf.c(eVarA, gVarD, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                                public final Object invoke(Object obj, Object obj2) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var3, z12, function14, function13, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, 12582912, 60);
                            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar3, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                            if (function5 == null) {
                                mVarA2.s(1836420793);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-356402616);
                                function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                                mVarA2.q();
                                Unit unit = Unit.INSTANCE;
                            }
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            n2Var2 = n2Var3;
                            z8 = z12;
                            e1Var3 = e1VarC;
                            mVar2 = mVarA2;
                            z7 = z9;
                            function8 = function14;
                            function6 = function10;
                            eVar3 = eVar5;
                            z6 = z10;
                            function7 = function5;
                            function9 = function13;
                        } else {
                            mVarA2.n();
                            z6 = z2;
                            function6 = function3;
                            eVar3 = eVar2;
                            z7 = z4;
                            e1Var3 = e1Var2;
                            mVar2 = mVarA2;
                            function7 = function5;
                            n2Var2 = n2Var;
                            z8 = z3;
                            function8 = function0;
                            function9 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                                public final Object invoke(Object obj, Object obj2) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA2.t(z3)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (mVarA2.P(function0)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i2 & 384) != 0) {
                            if (mVarA2.P(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i24 |= i26;
                        }
                        i25 = i24;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA2.e(z5, i4 & 1)) {
                        if (i29 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i7 != 0) {
                            e1VarC = o3.e1.a.c();
                        } else {
                            e1VarC = e1Var2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z2;
                        }
                        if (i13 != 0) {
                            function10 = null;
                        } else {
                            function10 = function3;
                        }
                        if (i15 != 0) {
                            n2VarA = p0.n2.g.a();
                        } else {
                            n2VarA = n2Var;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i20 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function0;
                        }
                        if (i23 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function12 = (Function0) objN3;
                        } else {
                            function12 = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (!CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    if (CheckInTextField$lambda$3(b2Var)) {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    } else {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    }
                                } else if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB2 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (z9) {
                                fH = x3.h.h(1);
                            } else {
                                fH = x3.h.h(1);
                            }
                        } else if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                        n1.v4 v4VarD2 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar4);
                        z2.g.a aVar4 = z2.g.k0;
                        androidx.compose.ui.e eVar6 = eVar4;
                        function0A = aVar4.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = n1.z4.a(mVarA2);
                        final Function0 function15 = function12;
                        n1.z4.b(mVarA, d0VarA2, aVar4.e());
                        n1.z4.b(mVarA, i0VarF2, aVar4.g());
                        function2B = aVar4.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        n1.z4.b(mVarA, eVarE2, aVar4.f());
                        androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                        o0.g gVarD2 = o0.h.d(x3.h.h(12));
                        androidx.compose.foundation.t tVarA2 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD2), CheckInTextField$lambda$5(v4VarB2));
                        androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                                public final Object invoke(Object obj) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        androidx.compose.ui.e eVarA2 = androidx.compose.ui.focus.b.a(aVar5, (Function1) objN2);
                        i27 = i4;
                        final p0.n2 n2Var4 = n2VarA;
                        final boolean z13 = z11;
                        final Function0 function16 = function11;
                        gf.c(eVarA2, gVarD2, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA2, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var4, z13, function16, function15, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 60);
                        androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar5, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                        if (function5 == null) {
                            mVarA2.s(1836420793);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-356402616);
                            function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                            mVarA2.q();
                            Unit unit2 = Unit.INSTANCE;
                        }
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        n2Var2 = n2Var4;
                        z8 = z13;
                        e1Var3 = e1VarC;
                        mVar2 = mVarA2;
                        z7 = z9;
                        function8 = function16;
                        function6 = function10;
                        eVar3 = eVar6;
                        z6 = z10;
                        function7 = function5;
                        function9 = function15;
                    } else {
                        mVarA2.n();
                        z6 = z2;
                        function6 = function3;
                        eVar3 = eVar2;
                        z7 = z4;
                        e1Var3 = e1Var2;
                        mVar2 = mVarA2;
                        function7 = function5;
                        n2Var2 = n2Var;
                        z8 = z3;
                        function8 = function0;
                        function9 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA2.changed(n2Var)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA2.t(z3)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (mVarA2.P(function0)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i2 & 384) != 0) {
                            if (mVarA2.P(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i24 |= i26;
                        }
                        i25 = i24;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA2.e(z5, i4 & 1)) {
                        if (i29 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i7 != 0) {
                            e1VarC = o3.e1.a.c();
                        } else {
                            e1VarC = e1Var2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z2;
                        }
                        if (i13 != 0) {
                            function10 = null;
                        } else {
                            function10 = function3;
                        }
                        if (i15 != 0) {
                            n2VarA = p0.n2.g.a();
                        } else {
                            n2VarA = n2Var;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i20 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function0;
                        }
                        if (i23 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function12 = (Function0) objN3;
                        } else {
                            function12 = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (!CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    if (CheckInTextField$lambda$3(b2Var)) {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    } else {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    }
                                } else if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB3 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (z9) {
                                fH = x3.h.h(1);
                            } else {
                                fH = x3.h.h(1);
                            }
                        } else if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                        n1.v4 v4VarD3 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVar4);
                        z2.g.a aVar6 = z2.g.k0;
                        androidx.compose.ui.e eVar7 = eVar4;
                        function0A = aVar6.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = n1.z4.a(mVarA2);
                        final Function0 function17 = function12;
                        n1.z4.b(mVarA, d0VarA3, aVar6.e());
                        n1.z4.b(mVarA, i0VarF3, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        n1.z4.b(mVarA, eVarE3, aVar6.f());
                        androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                        o0.g gVarD3 = o0.h.d(x3.h.h(12));
                        androidx.compose.foundation.t tVarA3 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD3), CheckInTextField$lambda$5(v4VarB3));
                        androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                                public final Object invoke(Object obj) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        androidx.compose.ui.e eVarA3 = androidx.compose.ui.focus.b.a(aVar7, (Function1) objN2);
                        i27 = i4;
                        final p0.n2 n2Var5 = n2VarA;
                        final boolean z14 = z11;
                        final Function0 function18 = function11;
                        gf.c(eVarA3, gVarD3, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA3, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var5, z14, function18, function17, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 60);
                        androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar7, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                        if (function5 == null) {
                            mVarA2.s(1836420793);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-356402616);
                            function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                            mVarA2.q();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        n2Var2 = n2Var5;
                        z8 = z14;
                        e1Var3 = e1VarC;
                        mVar2 = mVarA2;
                        z7 = z9;
                        function8 = function18;
                        function6 = function10;
                        eVar3 = eVar7;
                        z6 = z10;
                        function7 = function5;
                        function9 = function17;
                    } else {
                        mVarA2.n();
                        z6 = z2;
                        function6 = function3;
                        eVar3 = eVar2;
                        z7 = z4;
                        e1Var3 = e1Var2;
                        mVar2 = mVarA2;
                        function7 = function5;
                        n2Var2 = n2Var;
                        z8 = z3;
                        function8 = function0;
                        function9 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB4 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD4 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar8 = z2.g.k0;
                    androidx.compose.ui.e eVar8 = eVar4;
                    function0A = aVar8.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function19 = function12;
                    n1.z4.b(mVarA, d0VarA4, aVar8.e());
                    n1.z4.b(mVarA, i0VarF4, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE4, aVar8.f());
                    androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD4 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA4 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD4), CheckInTextField$lambda$5(v4VarB4));
                    androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA4 = androidx.compose.ui.focus.b.a(aVar9, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var6 = n2VarA;
                    final boolean z15 = z11;
                    final Function0 function110 = function11;
                    gf.c(eVarA4, gVarD4, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA4, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var6, z15, function110, function19, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar9, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var6;
                    z8 = z15;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function110;
                    function6 = function10;
                    eVar3 = eVar8;
                    z6 = z10;
                    function7 = function5;
                    function9 = function19;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            z4 = z;
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 196608;
                e1Var2 = e1Var;
            } else {
                e1Var2 = e1Var;
                if ((i & 196608) == 0) {
                    if (mVarA2.changed(e1Var2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                function5 = function2;
            } else {
                function5 = function2;
                if ((i & 1572864) == 0) {
                    if (mVarA2.P(function5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (mVarA2.t(z2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA2.P(function3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA2.changed(n2Var)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA2.t(z3)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (mVarA2.P(function0)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i2 & 384) != 0) {
                            if (mVarA2.P(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i24 |= i26;
                        }
                        i25 = i24;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA2.e(z5, i4 & 1)) {
                        if (i29 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i7 != 0) {
                            e1VarC = o3.e1.a.c();
                        } else {
                            e1VarC = e1Var2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z2;
                        }
                        if (i13 != 0) {
                            function10 = null;
                        } else {
                            function10 = function3;
                        }
                        if (i15 != 0) {
                            n2VarA = p0.n2.g.a();
                        } else {
                            n2VarA = n2Var;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i20 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function0;
                        }
                        if (i23 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function12 = (Function0) objN3;
                        } else {
                            function12 = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (!CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    if (CheckInTextField$lambda$3(b2Var)) {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    } else {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    }
                                } else if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB5 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (z9) {
                                fH = x3.h.h(1);
                            } else {
                                fH = x3.h.h(1);
                            }
                        } else if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                        n1.v4 v4VarD5 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVar4);
                        z2.g.a aVar10 = z2.g.k0;
                        androidx.compose.ui.e eVar9 = eVar4;
                        function0A = aVar10.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = n1.z4.a(mVarA2);
                        final Function0 function111 = function12;
                        n1.z4.b(mVarA, d0VarA5, aVar10.e());
                        n1.z4.b(mVarA, i0VarF5, aVar10.g());
                        function2B = aVar10.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        n1.z4.b(mVarA, eVarE5, aVar10.f());
                        androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                        o0.g gVarD5 = o0.h.d(x3.h.h(12));
                        androidx.compose.foundation.t tVarA5 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD5), CheckInTextField$lambda$5(v4VarB5));
                        androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                                public final Object invoke(Object obj) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        androidx.compose.ui.e eVarA5 = androidx.compose.ui.focus.b.a(aVar11, (Function1) objN2);
                        i27 = i4;
                        final p0.n2 n2Var7 = n2VarA;
                        final boolean z16 = z11;
                        final Function0 function112 = function11;
                        gf.c(eVarA5, gVarD5, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA5, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var7, z16, function112, function111, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 60);
                        androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar11, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                        if (function5 == null) {
                            mVarA2.s(1836420793);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-356402616);
                            function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                            mVarA2.q();
                            Unit unit5 = Unit.INSTANCE;
                        }
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        n2Var2 = n2Var7;
                        z8 = z16;
                        e1Var3 = e1VarC;
                        mVar2 = mVarA2;
                        z7 = z9;
                        function8 = function112;
                        function6 = function10;
                        eVar3 = eVar9;
                        z6 = z10;
                        function7 = function5;
                        function9 = function111;
                    } else {
                        mVarA2.n();
                        z6 = z2;
                        function6 = function3;
                        eVar3 = eVar2;
                        z7 = z4;
                        e1Var3 = e1Var2;
                        mVar2 = mVarA2;
                        function7 = function5;
                        n2Var2 = n2Var;
                        z8 = z3;
                        function8 = function0;
                        function9 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB6 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD6 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar12 = z2.g.k0;
                    androidx.compose.ui.e eVar10 = eVar4;
                    function0A = aVar12.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function113 = function12;
                    n1.z4.b(mVarA, d0VarA6, aVar12.e());
                    n1.z4.b(mVarA, i0VarF6, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE6, aVar12.f());
                    androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD6 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA6 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD6), CheckInTextField$lambda$5(v4VarB6));
                    androidx.compose.ui.e.a aVar13 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA6 = androidx.compose.ui.focus.b.a(aVar13, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var8 = n2VarA;
                    final boolean z17 = z11;
                    final Function0 function114 = function11;
                    gf.c(eVarA6, gVarD6, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA6, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var8, z17, function114, function113, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar13, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var8;
                    z8 = z17;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function114;
                    function6 = function10;
                    eVar3 = eVar10;
                    z6 = z10;
                    function7 = function5;
                    function9 = function113;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA2.changed(n2Var)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB7 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD7 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar14 = z2.g.k0;
                    androidx.compose.ui.e eVar11 = eVar4;
                    function0A = aVar14.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function115 = function12;
                    n1.z4.b(mVarA, d0VarA7, aVar14.e());
                    n1.z4.b(mVarA, i0VarF7, aVar14.g());
                    function2B = aVar14.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE7, aVar14.f());
                    androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD7 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA7 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD7), CheckInTextField$lambda$5(v4VarB7));
                    androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA7 = androidx.compose.ui.focus.b.a(aVar15, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var9 = n2VarA;
                    final boolean z18 = z11;
                    final Function0 function116 = function11;
                    gf.c(eVarA7, gVarD7, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA7, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var9, z18, function116, function115, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar15, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit7 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var9;
                    z8 = z18;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function116;
                    function6 = function10;
                    eVar3 = eVar11;
                    z6 = z10;
                    function7 = function5;
                    function9 = function115;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA2.t(z3)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA2.P(function0)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i2 & 384) != 0) {
                    if (mVarA2.P(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA2.e(z5, i4 & 1)) {
                if (i29 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z2;
                }
                if (i13 != 0) {
                    function10 = null;
                } else {
                    function10 = function3;
                }
                if (i15 != 0) {
                    n2VarA = p0.n2.g.a();
                } else {
                    n2VarA = n2Var;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i20 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function0;
                }
                if (i23 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function12 = (Function0) objN3;
                } else {
                    function12 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (!CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB8 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                } else if (z9) {
                    fH = x3.h.h(1);
                } else {
                    fH = x3.h.h(1);
                }
                n1.v4 v4VarD8 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar16 = z2.g.k0;
                androidx.compose.ui.e eVar12 = eVar4;
                function0A = aVar16.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = n1.z4.a(mVarA2);
                final Function0 function117 = function12;
                n1.z4.b(mVarA, d0VarA8, aVar16.e());
                n1.z4.b(mVarA, i0VarF8, aVar16.g());
                function2B = aVar16.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE8, aVar16.f());
                androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                o0.g gVarD8 = o0.h.d(x3.h.h(12));
                androidx.compose.foundation.t tVarA8 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD8), CheckInTextField$lambda$5(v4VarB8));
                androidx.compose.ui.e.a aVar17 = androidx.compose.ui.e.a;
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarA8 = androidx.compose.ui.focus.b.a(aVar17, (Function1) objN2);
                i27 = i4;
                final p0.n2 n2Var10 = n2VarA;
                final boolean z19 = z11;
                final Function0 function118 = function11;
                gf.c(eVarA8, gVarD8, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA8, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var10, z19, function118, function117, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 60);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar17, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                if (function5 == null) {
                    mVarA2.s(1836420793);
                    mVarA2.q();
                } else {
                    mVarA2.s(-356402616);
                    function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                    mVarA2.q();
                    Unit unit8 = Unit.INSTANCE;
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                n2Var2 = n2Var10;
                z8 = z19;
                e1Var3 = e1VarC;
                mVar2 = mVarA2;
                z7 = z9;
                function8 = function118;
                function6 = function10;
                eVar3 = eVar12;
                z6 = z10;
                function7 = function5;
                function9 = function117;
            } else {
                mVarA2.n();
                z6 = z2;
                function6 = function3;
                eVar3 = eVar2;
                z7 = z4;
                e1Var3 = e1Var2;
                mVar2 = mVarA2;
                function7 = function5;
                n2Var2 = n2Var;
                z8 = z3;
                function8 = function0;
                function9 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if (mVarA2.changed(str2)) {
                i28 = 2048;
            } else {
                i28 = 1024;
            }
            i4 |= i28;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                z4 = z;
                if (mVarA2.t(z4)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 196608;
                e1Var2 = e1Var;
            } else {
                e1Var2 = e1Var;
                if ((i & 196608) == 0) {
                    if (mVarA2.changed(e1Var2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                function5 = function2;
            } else {
                function5 = function2;
                if ((i & 1572864) == 0) {
                    if (mVarA2.P(function5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (mVarA2.t(z2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                if ((i & 100663296) == 0) {
                    if (mVarA2.P(function3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (mVarA2.changed(n2Var)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (mVarA2.t(z3)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (mVarA2.P(function0)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i25 = i22 | 384;
                    } else {
                        i24 = i22;
                        if ((i2 & 384) != 0) {
                            if (mVarA2.P(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i24 |= i26;
                        }
                        i25 = i24;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA2.e(z5, i4 & 1)) {
                        if (i29 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i7 != 0) {
                            e1VarC = o3.e1.a.c();
                        } else {
                            e1VarC = e1Var2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z2;
                        }
                        if (i13 != 0) {
                            function10 = null;
                        } else {
                            function10 = function3;
                        }
                        if (i15 != 0) {
                            n2VarA = p0.n2.g.a();
                        } else {
                            n2VarA = n2Var;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i20 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function0;
                        }
                        if (i23 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function12 = (Function0) objN3;
                        } else {
                            function12 = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (!CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    if (CheckInTextField$lambda$3(b2Var)) {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    } else {
                                        mVarA2.s(1551552416);
                                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                        mVarA2.q();
                                    }
                                } else if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                        n1.v4 v4VarB9 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (z9) {
                                fH = x3.h.h(1);
                            } else {
                                fH = x3.h.h(1);
                            }
                        } else if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                        n1.v4 v4VarD9 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                        x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVar4);
                        z2.g.a aVar18 = z2.g.k0;
                        androidx.compose.ui.e eVar13 = eVar4;
                        function0A = aVar18.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = n1.z4.a(mVarA2);
                        final Function0 function119 = function12;
                        n1.z4.b(mVarA, d0VarA9, aVar18.e());
                        n1.z4.b(mVarA, i0VarF9, aVar18.g());
                        function2B = aVar18.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        n1.z4.b(mVarA, eVarE9, aVar18.f());
                        androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                        o0.g gVarD9 = o0.h.d(x3.h.h(12));
                        androidx.compose.foundation.t tVarA9 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD9), CheckInTextField$lambda$5(v4VarB9));
                        androidx.compose.ui.e.a aVar19 = androidx.compose.ui.e.a;
                        objN2 = mVarA2.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                                public final Object invoke(Object obj) {
                                    return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        androidx.compose.ui.e eVarA9 = androidx.compose.ui.focus.b.a(aVar19, (Function1) objN2);
                        i27 = i4;
                        final p0.n2 n2Var11 = n2VarA;
                        final boolean z110 = z11;
                        final Function0 function1110 = function11;
                        gf.c(eVarA9, gVarD9, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA9, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var11, z110, function1110, function119, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, 12582912, 60);
                        androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar19, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                        if (function5 == null) {
                            mVarA2.s(1836420793);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-356402616);
                            function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                            mVarA2.q();
                            Unit unit9 = Unit.INSTANCE;
                        }
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        n2Var2 = n2Var11;
                        z8 = z110;
                        e1Var3 = e1VarC;
                        mVar2 = mVarA2;
                        z7 = z9;
                        function8 = function1110;
                        function6 = function10;
                        eVar3 = eVar13;
                        z6 = z10;
                        function7 = function5;
                        function9 = function119;
                    } else {
                        mVarA2.n();
                        z6 = z2;
                        function6 = function3;
                        eVar3 = eVar2;
                        z7 = z4;
                        e1Var3 = e1Var2;
                        mVar2 = mVarA2;
                        function7 = function5;
                        n2Var2 = n2Var;
                        z8 = z3;
                        function8 = function0;
                        function9 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB10 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD10 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar110 = z2.g.k0;
                    androidx.compose.ui.e eVar14 = eVar4;
                    function0A = aVar110.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function1111 = function12;
                    n1.z4.b(mVarA, d0VarA10, aVar110.e());
                    n1.z4.b(mVarA, i0VarF10, aVar110.g());
                    function2B = aVar110.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE10, aVar110.f());
                    androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD10 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA10 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD10), CheckInTextField$lambda$5(v4VarB10));
                    androidx.compose.ui.e.a aVar111 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA10 = androidx.compose.ui.focus.b.a(aVar111, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var12 = n2VarA;
                    final boolean z111 = z11;
                    final Function0 function1112 = function11;
                    gf.c(eVarA10, gVarD10, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA10, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var12, z111, function1112, function1111, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar111, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit10 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var12;
                    z8 = z111;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function1112;
                    function6 = function10;
                    eVar3 = eVar14;
                    z6 = z10;
                    function7 = function5;
                    function9 = function1111;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA2.changed(n2Var)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB11 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD11 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar112 = z2.g.k0;
                    androidx.compose.ui.e eVar15 = eVar4;
                    function0A = aVar112.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function1113 = function12;
                    n1.z4.b(mVarA, d0VarA11, aVar112.e());
                    n1.z4.b(mVarA, i0VarF11, aVar112.g());
                    function2B = aVar112.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE11, aVar112.f());
                    androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD11 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA11 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD11), CheckInTextField$lambda$5(v4VarB11));
                    androidx.compose.ui.e.a aVar113 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA11 = androidx.compose.ui.focus.b.a(aVar113, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var13 = n2VarA;
                    final boolean z112 = z11;
                    final Function0 function1114 = function11;
                    gf.c(eVarA11, gVarD11, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA11, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var13, z112, function1114, function1113, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar113, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit11 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var13;
                    z8 = z112;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function1114;
                    function6 = function10;
                    eVar3 = eVar15;
                    z6 = z10;
                    function7 = function5;
                    function9 = function1113;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA2.t(z3)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA2.P(function0)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i2 & 384) != 0) {
                    if (mVarA2.P(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA2.e(z5, i4 & 1)) {
                if (i29 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z2;
                }
                if (i13 != 0) {
                    function10 = null;
                } else {
                    function10 = function3;
                }
                if (i15 != 0) {
                    n2VarA = p0.n2.g.a();
                } else {
                    n2VarA = n2Var;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i20 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function0;
                }
                if (i23 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function12 = (Function0) objN3;
                } else {
                    function12 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (!CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB12 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                } else if (z9) {
                    fH = x3.h.h(1);
                } else {
                    fH = x3.h.h(1);
                }
                n1.v4 v4VarD12 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar114 = z2.g.k0;
                androidx.compose.ui.e eVar16 = eVar4;
                function0A = aVar114.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = n1.z4.a(mVarA2);
                final Function0 function1115 = function12;
                n1.z4.b(mVarA, d0VarA12, aVar114.e());
                n1.z4.b(mVarA, i0VarF12, aVar114.g());
                function2B = aVar114.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE12, aVar114.f());
                androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                o0.g gVarD12 = o0.h.d(x3.h.h(12));
                androidx.compose.foundation.t tVarA12 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD12), CheckInTextField$lambda$5(v4VarB12));
                androidx.compose.ui.e.a aVar115 = androidx.compose.ui.e.a;
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarA12 = androidx.compose.ui.focus.b.a(aVar115, (Function1) objN2);
                i27 = i4;
                final p0.n2 n2Var14 = n2VarA;
                final boolean z113 = z11;
                final Function0 function1116 = function11;
                gf.c(eVarA12, gVarD12, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA12, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var14, z113, function1116, function1115, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 60);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar115, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                if (function5 == null) {
                    mVarA2.s(1836420793);
                    mVarA2.q();
                } else {
                    mVarA2.s(-356402616);
                    function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                    mVarA2.q();
                    Unit unit12 = Unit.INSTANCE;
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                n2Var2 = n2Var14;
                z8 = z113;
                e1Var3 = e1VarC;
                mVar2 = mVarA2;
                z7 = z9;
                function8 = function1116;
                function6 = function10;
                eVar3 = eVar16;
                z6 = z10;
                function7 = function5;
                function9 = function1115;
            } else {
                mVarA2.n();
                z6 = z2;
                function6 = function3;
                eVar3 = eVar2;
                z7 = z4;
                e1Var3 = e1Var2;
                mVar2 = mVarA2;
                function7 = function5;
                n2Var2 = n2Var;
                z8 = z3;
                function8 = function0;
                function9 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        z4 = z;
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= 196608;
            e1Var2 = e1Var;
        } else {
            e1Var2 = e1Var;
            if ((i & 196608) == 0) {
                if (mVarA2.changed(e1Var2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i & 1572864) == 0) {
                if (mVarA2.P(function5)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (mVarA2.t(z2)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i4 |= i12;
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            if ((i & 100663296) == 0) {
                if (mVarA2.P(function3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA2.changed(n2Var)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA2.t(z3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA2.P(function0)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i25 = i22 | 384;
                } else {
                    i24 = i22;
                    if ((i2 & 384) != 0) {
                        if (mVarA2.P(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                if ((i4 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA2.e(z5, i4 & 1)) {
                    if (i29 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z2;
                    }
                    if (i13 != 0) {
                        function10 = null;
                    } else {
                        function10 = function3;
                    }
                    if (i15 != 0) {
                        n2VarA = p0.n2.g.a();
                    } else {
                        n2VarA = n2Var;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i20 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function0;
                    }
                    if (i23 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function12 = (Function0) objN3;
                    } else {
                        function12 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (!CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                if (CheckInTextField$lambda$3(b2Var)) {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1551552416);
                                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                    mVarA2.q();
                                }
                            } else if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                    n1.v4 v4VarB13 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (z9) {
                            fH = x3.h.h(1);
                        } else {
                            fH = x3.h.h(1);
                        }
                    } else if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                    n1.v4 v4VarD13 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                    x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVar4);
                    z2.g.a aVar116 = z2.g.k0;
                    androidx.compose.ui.e eVar17 = eVar4;
                    function0A = aVar116.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = n1.z4.a(mVarA2);
                    final Function0 function1117 = function12;
                    n1.z4.b(mVarA, d0VarA13, aVar116.e());
                    n1.z4.b(mVarA, i0VarF13, aVar116.g());
                    function2B = aVar116.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE13, aVar116.f());
                    androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                    o0.g gVarD13 = o0.h.d(x3.h.h(12));
                    androidx.compose.foundation.t tVarA13 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD13), CheckInTextField$lambda$5(v4VarB13));
                    androidx.compose.ui.e.a aVar117 = androidx.compose.ui.e.a;
                    objN2 = mVarA2.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                            public final Object invoke(Object obj) {
                                return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarA13 = androidx.compose.ui.focus.b.a(aVar117, (Function1) objN2);
                    i27 = i4;
                    final p0.n2 n2Var15 = n2VarA;
                    final boolean z114 = z11;
                    final Function0 function1118 = function11;
                    gf.c(eVarA13, gVarD13, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA13, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var15, z114, function1118, function1117, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, 12582912, 60);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar117, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                    if (function5 == null) {
                        mVarA2.s(1836420793);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-356402616);
                        function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                        mVarA2.q();
                        Unit unit13 = Unit.INSTANCE;
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    n2Var2 = n2Var15;
                    z8 = z114;
                    e1Var3 = e1VarC;
                    mVar2 = mVarA2;
                    z7 = z9;
                    function8 = function1118;
                    function6 = function10;
                    eVar3 = eVar17;
                    z6 = z10;
                    function7 = function5;
                    function9 = function1117;
                } else {
                    mVarA2.n();
                    z6 = z2;
                    function6 = function3;
                    eVar3 = eVar2;
                    z7 = z4;
                    e1Var3 = e1Var2;
                    mVar2 = mVarA2;
                    function7 = function5;
                    n2Var2 = n2Var;
                    z8 = z3;
                    function8 = function0;
                    function9 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA2.t(z3)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA2.P(function0)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i2 & 384) != 0) {
                    if (mVarA2.P(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA2.e(z5, i4 & 1)) {
                if (i29 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z2;
                }
                if (i13 != 0) {
                    function10 = null;
                } else {
                    function10 = function3;
                }
                if (i15 != 0) {
                    n2VarA = p0.n2.g.a();
                } else {
                    n2VarA = n2Var;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i20 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function0;
                }
                if (i23 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function12 = (Function0) objN3;
                } else {
                    function12 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (!CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB14 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                } else if (z9) {
                    fH = x3.h.h(1);
                } else {
                    fH = x3.h.h(1);
                }
                n1.v4 v4VarD14 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar118 = z2.g.k0;
                androidx.compose.ui.e eVar18 = eVar4;
                function0A = aVar118.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = n1.z4.a(mVarA2);
                final Function0 function1119 = function12;
                n1.z4.b(mVarA, d0VarA14, aVar118.e());
                n1.z4.b(mVarA, i0VarF14, aVar118.g());
                function2B = aVar118.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE14, aVar118.f());
                androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
                o0.g gVarD14 = o0.h.d(x3.h.h(12));
                androidx.compose.foundation.t tVarA14 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD14), CheckInTextField$lambda$5(v4VarB14));
                androidx.compose.ui.e.a aVar119 = androidx.compose.ui.e.a;
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarA14 = androidx.compose.ui.focus.b.a(aVar119, (Function1) objN2);
                i27 = i4;
                final p0.n2 n2Var16 = n2VarA;
                final boolean z115 = z11;
                final Function0 function11110 = function11;
                gf.c(eVarA14, gVarD14, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA14, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var16, z115, function11110, function1119, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 60);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar119, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                if (function5 == null) {
                    mVarA2.s(1836420793);
                    mVarA2.q();
                } else {
                    mVarA2.s(-356402616);
                    function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                    mVarA2.q();
                    Unit unit14 = Unit.INSTANCE;
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                n2Var2 = n2Var16;
                z8 = z115;
                e1Var3 = e1VarC;
                mVar2 = mVarA2;
                z7 = z9;
                function8 = function11110;
                function6 = function10;
                eVar3 = eVar18;
                z6 = z10;
                function7 = function5;
                function9 = function1119;
            } else {
                mVarA2.n();
                z6 = z2;
                function6 = function3;
                eVar3 = eVar2;
                z7 = z4;
                e1Var3 = e1Var2;
                mVar2 = mVarA2;
                function7 = function5;
                n2Var2 = n2Var;
                z8 = z3;
                function8 = function0;
                function9 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i15 = i3 & 512;
        if (i15 != 0) {
            if ((i & 805306368) == 0) {
                if (mVarA2.changed(n2Var)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i4 |= i16;
            }
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA2.t(z3)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA2.P(function0)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i25 = i22 | 384;
            } else {
                i24 = i22;
                if ((i2 & 384) != 0) {
                    if (mVarA2.P(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA2.e(z5, i4 & 1)) {
                if (i29 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z2;
                }
                if (i13 != 0) {
                    function10 = null;
                } else {
                    function10 = function3;
                }
                if (i15 != 0) {
                    n2VarA = p0.n2.g.a();
                } else {
                    n2VarA = n2Var;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i20 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function0;
                }
                if (i23 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function12 = (Function0) objN3;
                } else {
                    function12 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (!CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            if (CheckInTextField$lambda$3(b2Var)) {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1551552416);
                                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                                mVarA2.q();
                            }
                        } else if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (!CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
                n1.v4 v4VarB15 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (z9) {
                        fH = x3.h.h(1);
                    } else {
                        fH = x3.h.h(1);
                    }
                } else if (z9) {
                    fH = x3.h.h(1);
                } else {
                    fH = x3.h.h(1);
                }
                n1.v4 v4VarD15 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
                x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar1110 = z2.g.k0;
                androidx.compose.ui.e eVar19 = eVar4;
                function0A = aVar1110.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = n1.z4.a(mVarA2);
                final Function0 function11111 = function12;
                n1.z4.b(mVarA, d0VarA15, aVar1110.e());
                n1.z4.b(mVarA, i0VarF15, aVar1110.g());
                function2B = aVar1110.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE15, aVar1110.f());
                androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
                o0.g gVarD15 = o0.h.d(x3.h.h(12));
                androidx.compose.foundation.t tVarA15 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD15), CheckInTextField$lambda$5(v4VarB15));
                androidx.compose.ui.e.a aVar1111 = androidx.compose.ui.e.a;
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarA15 = androidx.compose.ui.focus.b.a(aVar1111, (Function1) objN2);
                i27 = i4;
                final p0.n2 n2Var17 = n2VarA;
                final boolean z116 = z11;
                final Function0 function11112 = function11;
                gf.c(eVarA15, gVarD15, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA15, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var17, z116, function11112, function11111, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582912, 60);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar1111, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
                if (function5 == null) {
                    mVarA2.s(1836420793);
                    mVarA2.q();
                } else {
                    mVarA2.s(-356402616);
                    function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                    mVarA2.q();
                    Unit unit15 = Unit.INSTANCE;
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                n2Var2 = n2Var17;
                z8 = z116;
                e1Var3 = e1VarC;
                mVar2 = mVarA2;
                z7 = z9;
                function8 = function11112;
                function6 = function10;
                eVar3 = eVar19;
                z6 = z10;
                function7 = function5;
                function9 = function11111;
            } else {
                mVarA2.n();
                z6 = z2;
                function6 = function3;
                eVar3 = eVar2;
                z7 = z4;
                e1Var3 = e1Var2;
                mVar2 = mVarA2;
                function7 = function5;
                n2Var2 = n2Var;
                z8 = z3;
                function8 = function0;
                function9 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i17 = i3 & 1024;
        if (i17 != 0) {
            i18 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (mVarA2.t(z3)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i2 | i19;
        } else {
            i18 = i2;
        }
        i20 = i3 & 2048;
        if (i20 != 0) {
            i18 |= 48;
        } else if ((i2 & 48) != 0) {
            if (mVarA2.P(function0)) {
                i21 = 32;
            } else {
                i21 = 16;
            }
            i18 |= i21;
        }
        i22 = i18;
        i23 = i3 & 4096;
        if (i23 != 0) {
            i25 = i22 | 384;
        } else {
            i24 = i22;
            if ((i2 & 384) != 0) {
                if (mVarA2.P(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i24 |= i26;
            }
            i25 = i24;
        }
        if ((i4 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (mVarA2.e(z5, i4 & 1)) {
            if (i29 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i5 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i7 != 0) {
                e1VarC = o3.e1.a.c();
            } else {
                e1VarC = e1Var2;
            }
            if (i9 != 0) {
                function5 = null;
            }
            if (i11 != 0) {
                z10 = false;
            } else {
                z10 = z2;
            }
            if (i13 != 0) {
                function10 = null;
            } else {
                function10 = function3;
            }
            if (i15 != 0) {
                n2VarA = p0.n2.g.a();
            } else {
                n2VarA = n2Var;
            }
            if (i17 != 0) {
                z11 = true;
            } else {
                z11 = z3;
            }
            if (i20 != 0) {
                objN4 = mVarA2.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g4
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN4);
                }
                function11 = (Function0) objN4;
            } else {
                function11 = function0;
            }
            if (i23 != 0) {
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h4
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN3);
                }
                function12 = (Function0) objN3;
            } else {
                function12 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(-1549221782, i4, i25, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField (CheckInTextField.kt:59)");
            }
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA2.G(objN);
            }
            b2Var = (n1.b2) objN;
            if (!CheckInTextField$lambda$3(b2Var)) {
                if (!CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        if (CheckInTextField$lambda$3(b2Var)) {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1551552416);
                            jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                            mVarA2.q();
                        }
                    } else if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
            } else if (!CheckInTextField$lambda$3(b2Var)) {
                if (CheckInTextField$lambda$3(b2Var)) {
                    if (CheckInTextField$lambda$3(b2Var)) {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1551552416);
                        jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                        mVarA2.q();
                    }
                } else if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
            } else if (CheckInTextField$lambda$3(b2Var)) {
                if (CheckInTextField$lambda$3(b2Var)) {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1551552416);
                    jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                    mVarA2.q();
                }
            } else if (CheckInTextField$lambda$3(b2Var)) {
                mVarA2.s(1551552416);
                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                mVarA2.q();
            } else {
                mVarA2.s(1551552416);
                jA = e3.a.a(R.color.vista_outline_text_field_stroke, mVarA2, 0);
                mVarA2.q();
            }
            n1.v4 v4VarB16 = z.t.b(jA, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            if (!CheckInTextField$lambda$3(b2Var)) {
                if (z9) {
                    fH = x3.h.h(1);
                } else {
                    fH = x3.h.h(1);
                }
            } else if (z9) {
                fH = x3.h.h(1);
            } else {
                fH = x3.h.h(1);
            }
            n1.v4 v4VarD16 = a0.e.d(fH, (a0.k) null, (String) null, (Function1) null, mVarA2, 0, 14);
            x2.d0 d0VarA16 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVar4);
            z2.g.a aVar1112 = z2.g.k0;
            androidx.compose.ui.e eVar110 = eVar4;
            function0A = aVar1112.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = n1.z4.a(mVarA2);
            final Function0 function11113 = function12;
            n1.z4.b(mVarA, d0VarA16, aVar1112.e());
            n1.z4.b(mVarA, i0VarF16, aVar1112.g());
            function2B = aVar1112.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE16, aVar1112.f());
            androidx.compose.foundation.layout.g0 g0Var16 = androidx.compose.foundation.layout.g0.a;
            o0.g gVarD16 = o0.h.d(x3.h.h(12));
            androidx.compose.foundation.t tVarA16 = androidx.compose.foundation.u.a(CheckInTextField$lambda$6(v4VarD16), CheckInTextField$lambda$5(v4VarB16));
            androidx.compose.ui.e.a aVar1113 = androidx.compose.ui.e.a;
            objN2 = mVarA2.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i4
                    public final Object invoke(Object obj) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$0$0((g2.q) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.ui.e eVarA16 = androidx.compose.ui.focus.b.a(aVar1113, (Function1) objN2);
            i27 = i4;
            final p0.n2 n2Var18 = n2VarA;
            final boolean z117 = z11;
            final Function0 function11114 = function11;
            gf.c(eVarA16, gVarD16, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, tVarA16, v1.v.e(-721021317, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.CheckInTextField$lambda$7$1(n2Var18, z117, function11114, function11113, str, function1, z10, function10, e1VarC, b2Var, str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 12582912, 60);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar1113, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA2, 6);
            if (function5 == null) {
                mVarA2.s(1836420793);
                mVarA2.q();
            } else {
                mVarA2.s(-356402616);
                function5.invoke(mVarA2, Integer.valueOf((i27 >> 18) & 14));
                mVarA2.q();
                Unit unit16 = Unit.INSTANCE;
            }
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            n2Var2 = n2Var18;
            z8 = z117;
            e1Var3 = e1VarC;
            mVar2 = mVarA2;
            z7 = z9;
            function8 = function11114;
            function6 = function10;
            eVar3 = eVar110;
            z6 = z10;
            function7 = function5;
            function9 = function11113;
        } else {
            mVarA2.n();
            z6 = z2;
            function6 = function3;
            eVar3 = eVar2;
            z7 = z4;
            e1Var3 = e1Var2;
            mVar2 = mVarA2;
            function7 = function5;
            n2Var2 = n2Var;
            z8 = z3;
            function8 = function0;
            function9 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.CheckInTextField$lambda$8(str, function1, eVar3, str2, z7, e1Var3, function7, z6, function6, n2Var2, z8, function8, function9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CheckInTextField$lambda$3(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckInTextField$lambda$4(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final long CheckInTextField$lambda$5(n1.v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    private static final float CheckInTextField$lambda$6(n1.v4<x3.h> v4Var) {
        return ((x3.h) v4Var.getValue()).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextField$lambda$7$0$0(g2.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public static final Unit CheckInTextField$lambda$7$1(p0.n2 n2Var, final boolean z, final Function0 function0, final Function0 function1, final String str, Function1 function2, boolean z2, Function2 function3, o3.e1 e1Var, final n1.b2 b2Var, final String str2, n1.m mVar, int i) {
        ?? r3;
        int i2;
        nf nfVarH;
        n1.m mVar2;
        long jK;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-721021317, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField.<anonymous>.<anonymous> (CheckInTextField.kt:88)");
            }
            j3.g3 g3VarC = TypeKt.getVistaTypography().c();
            p0.n2.a aVar = p0.n2.g;
            p0.n2 n2VarA = n2Var;
            if (Intrinsics.areEqual(n2VarA, aVar.a())) {
                n2VarA = null;
            }
            if (n2VarA == null) {
                n2VarA = aVar.a();
            }
            p0.n2 n2Var2 = n2VarA;
            if (z) {
                r3 = 1;
                i2 = 0;
                mVar.s(-813636901);
                nfVarH = qf.a.h(e3.a.a(R.color.vista_on_surface_variant, mVar, 0), e3.a.a(R.color.vista_on_surface_variant, mVar, 0), 0L, 0L, e3.a.a(R.color.vista_on_primary, mVar, 0), e3.a.a(R.color.vista_on_primary, mVar, 0), 0L, e3.a.a(R.color.vista_on_primary, mVar, 0), 0L, 0L, (b1.o2) null, e3.a.a(R.color.vista_on_primary, mVar, 0), e3.a.a(R.color.vista_on_primary, mVar, 0), 0L, e3.a.a(R.color.vista_on_primary, mVar, 0), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVar, 0, 0, 0, 0, 3072, 2147460940, 4095);
                mVar2 = mVar;
                mVar2.q();
            } else {
                mVar.s(-813885428);
                r3 = 1;
                i2 = 0;
                nfVarH = qf.a.h(0L, 0L, 0L, 0L, 0L, 0L, e3.a.a(R.color.vista_tertiary_gradient_top, mVar, 0), 0L, 0L, 0L, (b1.o2) null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVar, 0, 0, 0, 0, 3072, 2147483583, 4095);
                mVar2 = mVar;
                mVar2.q();
            }
            nf nfVar = nfVarH;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, (int) r3, (Object) null);
            if (z) {
                mVar2.s(-812549948);
                mVar2.q();
                jK = androidx.compose.ui.graphics.i0.b.k();
            } else {
                mVar2.s(-812659843);
                jK = e3.a.a(R.color.vista_tertiary_gradient_top, mVar2, i2);
                mVar2.q();
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVarH, jK, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            boolean zChanged = mVar2.changed(function0) | mVar2.changed(function1);
            Object objN = mVar2.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q4
                    public final Object invoke(Object obj) {
                        return CheckInTextFieldKt.CheckInTextField$lambda$7$1$1$0(function0, function1, b2Var, (g2.q) obj);
                    }
                };
                mVar2.G(objN);
            }
            uf.d(str, function2, androidx.compose.ui.focus.b.a(eVarD, (Function1) objN), z, z2, g3VarC, v1.v.e(-423783393, (boolean) r3, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.CheckInTextField$lambda$7$1$2(str, z, str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), (Function2) null, (Function2) null, function3, (Function2) null, (Function2) null, (Function2) null, false, e1Var, n2Var2, (p0.m2) null, false, 0, 0, (f0.m) null, (androidx.compose.ui.graphics.x1) null, nfVar, mVar2, 1572864, 0, 0, 4144512);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextField$lambda$7$1$1$0(Function0 function0, Function0 function1, n1.b2 b2Var, g2.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "focusState");
        if (CheckInTextField$lambda$3(b2Var) && !qVar.isFocused()) {
            function0.invoke();
        }
        if (!CheckInTextField$lambda$3(b2Var) && qVar.isFocused()) {
            function1.invoke();
        }
        CheckInTextField$lambda$4(b2Var, qVar.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextField$lambda$7$1$2(String str, boolean z, String str2, n1.m mVar, int i) {
        int i2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-423783393, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextField.<anonymous>.<anonymous>.<anonymous> (CheckInTextField.kt:91)");
            }
            j3.g3 g3VarG = str.length() > 0 ? TypeKt.getVistaTypography().g() : TypeKt.getVistaTypography().c();
            if (z) {
                mVar.s(766059764);
                i2 = R.color.vista_outline_text_field_label;
            } else {
                mVar.s(766061640);
                i2 = R.color.vista_info_surface;
            }
            long jA = e3.a.a(i2, mVar, 0);
            mVar.q();
            jg.j(str2, (androidx.compose.ui.e) null, jA, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarG, mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextField$lambda$8(String str, Function1 function1, androidx.compose.ui.e eVar, String str2, boolean z, o3.e1 e1Var, Function2 function2, boolean z2, Function2 function3, p0.n2 n2Var, boolean z3, Function0 function0, Function0 function4, int i, int i2, int i3, n1.m mVar, int i4) {
        CheckInTextField(str, function1, eVar, str2, z, e1Var, function2, z2, function3, n2Var, z3, function0, function4, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void CheckInTextFieldPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2064907204);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2064907204, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldPreview (CheckInTextField.kt:253)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTextFieldKt.INSTANCE.m324getLambda$324636155$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.CheckInTextFieldPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextFieldPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInTextFieldPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SupportingError(@Nullable String str, @Nullable n1.m mVar, final int i, final int i2) {
        String str2;
        int i3;
        final String str3;
        n1.m mVarA = mVar.A(2072184088);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = i | (mVarA.changed(str2) ? 4 : 2);
        } else {
            str2 = str;
            i3 = i;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            String str4 = i4 != 0 ? null : str2;
            if (n1.w.P()) {
                n1.w.Y(2072184088, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingError (CheckInTextField.kt:148)");
            }
            if (str4 != null) {
                mVarA.s(871329136);
                b2.e.a aVar = b2.e.a;
                b2.e.c cVarL = aVar.l();
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar2, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.SupportingError$lambda$0$0((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVarL, mVarA, 48);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = n1.z4.a(mVarA);
                n1.z4.b(mVarA2, d0VarB, aVar3.e());
                n1.z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                gf.c(androidx.compose.foundation.layout.i3.r(aVar2, x3.h.h(24)), o0.h.g(), e3.a.a(R.color.vista_error_container, mVarA, 0), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, ComposableSingletons$CheckInTextFieldKt.INSTANCE.getLambda$239276658$resort_olci_release(), mVarA, 12582918, 120);
                str3 = str4;
                jg.j(str3, androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.r(g3Var.b(aVar2, aVar.i()), x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_error_text, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA, i3 & 14, 0, 131064);
                mVarA = mVarA;
                mVarA.i();
            } else {
                str3 = str4;
                mVarA.s(864847594);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            str3 = str2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.SupportingError$lambda$2(str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingError$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingError$lambda$2(String str, int i, int i2, n1.m mVar, int i3) {
        SupportingError(str, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void SupportingInfo(@Nullable final String str, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        boolean z;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar3;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        String str2;
        n1.m mVarA2 = mVar.A(-1586971535);
        if ((i & 6) == 0) {
            i3 = i | (mVarA2.changed(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1586971535, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingInfo (CheckInTextField.kt:217)");
                }
                b2.e.a aVar = b2.e.a;
                b2.e.c cVarL = aVar.l();
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n4
                        public final Object invoke(Object obj) {
                            return CheckInTextFieldKt.SupportingInfo$lambda$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVarL, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarE);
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
                mVarA = n1.z4.a(mVarA2);
                n1.z4.b(mVarA, d0VarB, aVar2.e());
                n1.z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE2, aVar2.f());
                final androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                long jA = e3.a.a(R.color.vista_info_surface, mVarA2, 0);
                androidx.compose.ui.e eVar4 = eVar3;
                o0.g gVarG = o0.h.g();
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                gf.c(androidx.compose.foundation.layout.i3.r(aVar3, x3.h.h(24)), gVarG, jA, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-1654451664, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.SupportingInfo$lambda$1$0(g3Var, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 12582918, 120);
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                jg.j(str2, androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.r(g3Var.b(aVar3, aVar.i()), x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA2, 0, 0, 131064);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar4;
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTextFieldKt.SupportingInfo$lambda$2(str, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1586971535, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingInfo (CheckInTextField.kt:217)");
            }
            b2.e.a aVar4 = b2.e.a;
            b2.e.c cVarL2 = aVar4.l();
            androidx.compose.ui.e eVarH2 = androidx.compose.foundation.layout.i3.h(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n4
                    public final Object invoke(Object obj) {
                        return CheckInTextFieldKt.SupportingInfo$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarE3 = g3.u.e(eVarH2, true, (Function1) objN);
            x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVarL2, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarE3);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = n1.z4.a(mVarA2);
            n1.z4.b(mVarA, d0VarB2, aVar5.e());
            n1.z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE4, aVar5.f());
            final androidx.compose.foundation.layout.f3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            long jA2 = e3.a.a(R.color.vista_info_surface, mVarA2, 0);
            androidx.compose.ui.e eVar5 = eVar3;
            o0.g gVarG2 = o0.h.g();
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            gf.c(androidx.compose.foundation.layout.i3.r(aVar6, x3.h.h(24)), gVarG2, jA2, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-1654451664, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.SupportingInfo$lambda$1$0(g3Var2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 12582918, 120);
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            jg.j(str2, androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.r(g3Var2.b(aVar6, aVar4.i()), x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVarA2, 0, 0, 131064);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar5;
        } else {
            mVarA2.n();
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.SupportingInfo$lambda$2(str, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingInfo$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingInfo$lambda$1$0(androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1654451664, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingInfo.<anonymous>.<anonymous> (CheckInTextField.kt:229)");
            }
            i1.p7.e(e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_info_v2, mVar, 6), (String) null, androidx.compose.foundation.layout.p2.n(f3Var.b(androidx.compose.ui.e.a, b2.e.a.l()), x3.h.h(6)), e3.a.a(R.color.vista_label, mVar, 0), mVar, 48, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingInfo$lambda$2(String str, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        SupportingInfo(str, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SupportingSuccess(@NotNull final String str, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "success");
        n1.m mVarA = mVar.A(-1166439533);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1166439533, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingSuccess (CheckInTextField.kt:183)");
            }
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f4
                    public final Object invoke(Object obj) {
                        return CheckInTextFieldKt.SupportingSuccess$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarB, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            gf.c(androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(24)), o0.h.g(), e3.a.a(R.color.vista_success_surface, mVarA, 0), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, ComposableSingletons$CheckInTextFieldKt.INSTANCE.m321getLambda$10822510$resort_olci_release(), mVarA, 12582918, 120);
            mVar2 = mVarA;
            jg.j(str, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), e3.a.a(R.color.vista_on_primary_container, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, (i2 & 14) | 48, 0, 131064);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.SupportingSuccess$lambda$2(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingSuccess$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingSuccess$lambda$2(String str, int i, n1.m mVar, int i2) {
        SupportingSuccess(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SupportingSuccessPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2101152120);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2101152120, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.SupportingSuccessPreview (CheckInTextField.kt:305)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTextFieldKt.INSTANCE.getLambda$307642847$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTextFieldKt.SupportingSuccessPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportingSuccessPreview$lambda$0(int i, n1.m mVar, int i2) {
        SupportingSuccessPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
