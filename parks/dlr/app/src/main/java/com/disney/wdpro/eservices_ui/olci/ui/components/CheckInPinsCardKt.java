package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsValidationInput;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\u001aµ\u0001\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "userAvatar", "userName", "firstTextLabel", "secondTextLabel", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "resultLabel", "userPin", "userPinConfirmation", "pinSetLabel", "resetPinLabel", "", "isPinAvailable", "isError", "disablePinFields", "Lkotlin/Function1;", "", "onChangePin", "onChangeConfirmPin", "Lkotlin/Function0;", "onFocusLost", "CheckInPinsCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "CheckInPinsCardPreview", "(Ln1/m;I)V", "CheckInPinsCardPinSetPreview", "", "BRING_INTO_VIEW_DELAY_MS", "J", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInPinsCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInPinsCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInPinsCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,298:1\n1282#2,6:299\n1282#2,6:305\n1282#2,3:318\n1285#2,3:322\n1282#2,6:325\n1282#2,6:407\n1282#2,6:537\n1282#2,6:543\n1282#2,6:550\n1282#2,6:556\n1282#2,6:666\n1282#2,6:672\n1282#2,6:679\n1282#2,6:685\n1282#2,6:692\n1282#2,6:698\n1282#2,6:705\n1282#2,6:711\n1282#2,6:718\n1282#2,6:724\n1282#2,6:772\n1282#2,6:778\n607#3:311\n604#3,6:312\n605#4:321\n87#5:331\n84#5,9:332\n87#5:414\n84#5,9:415\n94#5:456\n87#5:461\n84#5,9:462\n94#5:611\n94#5:615\n87#5:628\n83#5,10:629\n94#5:733\n87#5:734\n83#5,10:735\n94#5:787\n80#6,6:341\n87#6,3:356\n90#6,2:365\n80#6,6:379\n87#6,3:394\n90#6,2:403\n80#6,6:424\n87#6,3:439\n90#6,2:448\n94#6:455\n94#6:459\n80#6,6:471\n87#6,3:486\n90#6,2:495\n80#6,6:509\n87#6,3:524\n90#6,2:533\n94#6:564\n80#6,6:577\n87#6,3:592\n90#6,2:601\n94#6:606\n94#6:610\n94#6:614\n80#6,6:639\n87#6,3:654\n90#6,2:663\n94#6:732\n80#6,6:745\n87#6,3:760\n90#6,2:769\n94#6:786\n391#7,9:347\n400#7:367\n391#7,9:385\n400#7:405\n391#7,9:430\n400#7:450\n401#7,2:453\n401#7,2:457\n391#7,9:477\n400#7:497\n391#7,9:515\n400#7:535\n401#7,2:562\n391#7,9:583\n400#7,3:603\n401#7,2:608\n401#7,2:612\n391#7,9:645\n400#7:665\n401#7,2:730\n391#7,9:751\n400#7:771\n401#7,2:784\n4360#8,6:359\n4360#8,6:397\n4360#8,6:442\n4360#8,6:489\n4360#8,6:527\n4360#8,6:595\n4360#8,6:657\n4360#8,6:763\n113#9:368\n113#9:406\n113#9:413\n113#9:451\n113#9:452\n113#9:498\n113#9:549\n113#9:566\n113#9:678\n113#9:691\n113#9:704\n113#9:717\n99#10:369\n96#10,9:370\n106#10:460\n99#10:499\n96#10,9:500\n106#10:565\n99#10:567\n96#10,9:568\n106#10:607\n1#11:536\n434#12:616\n507#12,5:617\n434#12:622\n507#12,5:623\n*S KotlinDebug\n*F\n+ 1 CheckInPinsCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInPinsCardKt\n*L\n68#1:299,6\n70#1:305,6\n71#1:318,3\n71#1:322,3\n80#1:325,6\n108#1:407,6\n150#1:537,6\n161#1:543,6\n167#1:550,6\n179#1:556,6\n218#1:666,6\n219#1:672,6\n229#1:679,6\n230#1:685,6\n239#1:692,6\n240#1:698,6\n250#1:705,6\n251#1:711,6\n268#1:718,6\n269#1:724,6\n290#1:772,6\n291#1:778,6\n71#1:311\n71#1:312,6\n71#1:321\n92#1:331\n92#1:332,9\n112#1:414\n112#1:415,9\n112#1:456\n137#1:461\n137#1:462,9\n137#1:611\n92#1:615\n210#1:628\n210#1:629,10\n210#1:733\n282#1:734\n282#1:735,10\n282#1:787\n92#1:341,6\n92#1:356,3\n92#1:365,2\n95#1:379,6\n95#1:394,3\n95#1:403,2\n112#1:424,6\n112#1:439,3\n112#1:448,2\n112#1:455\n95#1:459\n137#1:471,6\n137#1:486,3\n137#1:495,2\n142#1:509,6\n142#1:524,3\n142#1:533,2\n142#1:564\n182#1:577,6\n182#1:592,3\n182#1:601,2\n182#1:606\n137#1:610\n92#1:614\n210#1:639,6\n210#1:654,3\n210#1:663,2\n210#1:732\n282#1:745,6\n282#1:760,3\n282#1:769,2\n282#1:786\n92#1:347,9\n92#1:367\n95#1:385,9\n95#1:405\n112#1:430,9\n112#1:450\n112#1:453,2\n95#1:457,2\n137#1:477,9\n137#1:497\n142#1:515,9\n142#1:535\n142#1:562,2\n182#1:583,9\n182#1:603,3\n137#1:608,2\n92#1:612,2\n210#1:645,9\n210#1:665\n210#1:730,2\n282#1:751,9\n282#1:771\n282#1:784,2\n92#1:359,6\n95#1:397,6\n112#1:442,6\n137#1:489,6\n142#1:527,6\n182#1:595,6\n210#1:657,6\n282#1:763,6\n98#1:368\n107#1:406\n112#1:413\n125#1:451\n131#1:452\n145#1:498\n163#1:549\n183#1:566\n223#1:678\n233#1:691\n244#1:704\n256#1:717\n95#1:369\n95#1:370,9\n95#1:460\n142#1:499\n142#1:500,9\n142#1:565\n182#1:567\n182#1:568,9\n182#1:607\n151#1:616\n151#1:617,5\n168#1:622\n168#1:623,5\n*E\n"})
public final class CheckInPinsCardKt {
    private static final long BRING_INTO_VIEW_DELAY_MS = 250;

    /* JADX WARN: Code duplicated, block: B:100:0x015d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0167  */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0172  */
    /* JADX WARN: Code duplicated, block: B:109:0x017c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0184  */
    /* JADX WARN: Code duplicated, block: B:115:0x018a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01db  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:163:0x0202  */
    /* JADX WARN: Code duplicated, block: B:164:0x0204  */
    /* JADX WARN: Code duplicated, block: B:166:0x0208  */
    /* JADX WARN: Code duplicated, block: B:168:0x0214  */
    /* JADX WARN: Code duplicated, block: B:170:0x0220  */
    /* JADX WARN: Code duplicated, block: B:173:0x0228  */
    /* JADX WARN: Code duplicated, block: B:174:0x0233  */
    /* JADX WARN: Code duplicated, block: B:177:0x0241  */
    /* JADX WARN: Code duplicated, block: B:180:0x0256  */
    /* JADX WARN: Code duplicated, block: B:183:0x026b  */
    /* JADX WARN: Code duplicated, block: B:184:0x026d  */
    /* JADX WARN: Code duplicated, block: B:187:0x027e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0284  */
    /* JADX WARN: Code duplicated, block: B:192:0x0307  */
    /* JADX WARN: Code duplicated, block: B:194:0x0313  */
    /* JADX WARN: Code duplicated, block: B:197:0x032b  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0120  */
    /* JADX WARN: Code duplicated, block: B:83:0x0127  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x0140  */
    /* JADX WARN: Code duplicated, block: B:93:0x0147  */
    /* JADX WARN: Code duplicated, block: B:95:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX WARN: Code duplicated, block: B:98:0x0158  */
    public static final void CheckInPinsCard(@NotNull final String str, @NotNull final String str2, @NotNull final String str3, @NotNull final String str4, @NotNull final PinsValidationInput pinsValidationInput, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z, boolean z2, boolean z3, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        String str9;
        String str10;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z4;
        n1.m mVar2;
        final String str11;
        final String str12;
        final boolean z5;
        final Function0<Unit> function3;
        final String str13;
        final String str14;
        final boolean z6;
        final boolean z7;
        n1.w3 w3VarC;
        final String str15;
        final String str16;
        String str17;
        final String str18;
        boolean z8;
        boolean z9;
        boolean z10;
        Function0<Unit> function4;
        Object objN;
        n1.m.a aVar;
        final m0.a aVar2;
        Object objN2;
        final kotlinx.coroutines.p0 p0Var;
        boolean z11;
        boolean zP;
        Object objN3;
        Object objN4;
        Intrinsics.checkNotNullParameter(str, "userAvatar");
        Intrinsics.checkNotNullParameter(str2, "userName");
        Intrinsics.checkNotNullParameter(str3, "firstTextLabel");
        Intrinsics.checkNotNullParameter(str4, "secondTextLabel");
        Intrinsics.checkNotNullParameter(pinsValidationInput, "resultLabel");
        Intrinsics.checkNotNullParameter(function1, "onChangePin");
        Intrinsics.checkNotNullParameter(function2, "onChangeConfirmPin");
        n1.m mVarA = mVar.A(-841857413);
        if ((i & 6) == 0) {
            i4 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= mVarA.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= mVarA.changed(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= mVarA.changed(pinsValidationInput) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        int i15 = i3 & 32;
        if (i15 != 0) {
            i4 |= 196608;
            str9 = str5;
        } else {
            str9 = str5;
            if ((i & 196608) == 0) {
                i4 |= mVarA.changed(str9) ? 131072 : 65536;
            }
        }
        int i16 = i3 & 64;
        if (i16 != 0) {
            i4 |= 1572864;
            str10 = str6;
        } else {
            str10 = str6;
            if ((i & 1572864) == 0) {
                i4 |= mVarA.changed(str10) ? 1048576 : 524288;
            }
        }
        int i17 = i3 & 128;
        if (i17 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i4 |= mVarA.changed(str7) ? 8388608 : 4194304;
        }
        int i18 = i3 & 256;
        if (i18 == 0) {
            if ((i & 100663296) == 0) {
                i4 |= mVarA.changed(str8) ? 67108864 : 33554432;
            }
            i5 = i3 & 512;
            if (i5 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA.t(z)) {
                        i6 = 536870912;
                    } else {
                        i6 = 268435456;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 1024;
                if (i7 != 0) {
                    i8 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA.t(z2)) {
                        i9 = 4;
                    } else {
                        i9 = 2;
                    }
                    i8 = i2 | i9;
                } else {
                    i8 = i2;
                }
                i10 = i3 & 2048;
                if (i10 != 0) {
                    if ((i2 & 48) == 0) {
                        i8 |= mVarA.t(z3) ? 32 : 16;
                    }
                    if ((i2 & 384) == 0) {
                        i8 |= mVarA.P(function1) ? 256 : 128;
                    }
                    if ((i2 & 3072) == 0) {
                        i8 |= mVarA.P(function2) ? 2048 : 1024;
                    }
                    i11 = i8;
                    i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
                    if (i12 != 0) {
                        i14 = i11 | 24576;
                    } else {
                        i13 = i11;
                        if ((i2 & 24576) != 0) {
                            i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                        }
                        i14 = i13;
                    }
                    if ((i4 & 306783379) == 306783378 || (i14 & 9363) != 9362) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mVarA.e(z4, i4 & 1)) {
                        if (i15 != 0) {
                            str15 = "";
                        } else {
                            str15 = str9;
                        }
                        if (i16 != 0) {
                            str16 = "";
                        } else {
                            str16 = str10;
                        }
                        if (i17 != 0) {
                            str17 = "";
                        } else {
                            str17 = str7;
                        }
                        if (i18 != 0) {
                            str18 = "";
                        } else {
                            str18 = str8;
                        }
                        if (i5 != 0) {
                            z8 = false;
                        } else {
                            z8 = z;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        } else {
                            z9 = z2;
                        }
                        if (i10 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if (i12 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function4 = (Function0) objN4;
                        } else {
                            function4 = function0;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                        }
                        objN = mVarA.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = androidx.compose.foundation.relocation.c.a();
                            mVarA.G(objN);
                        }
                        aVar2 = (m0.a) objN;
                        objN2 = mVarA.N();
                        if (objN2 == aVar.a()) {
                            objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN2);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN2;
                        final String str19 = str17;
                        if ((57344 & i4) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                        objN3 = mVarA.N();
                        if (zP || objN3 == aVar.a()) {
                            objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                            mVarA.G(objN3);
                        }
                        n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                        androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        i1.b1 b1VarB = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                        final boolean z12 = z8;
                        final Function0<Unit> function5 = function4;
                        final boolean z13 = z9;
                        final boolean z14 = z10;
                        Function3 function6 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z12, aVar2, str, str2, str19, str18, str15, z13, z14, function1, str3, p0Var, str16, function2, str4, function5, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        };
                        String str20 = str16;
                        mVar2 = mVarA;
                        i1.g1.c(eVarD, (androidx.compose.ui.graphics.x1) null, b1VarB, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function6, mVar2, 54), mVar2, 196608, 26);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z7 = z13;
                        z5 = z14;
                        z6 = z12;
                        function3 = function5;
                        str11 = str19;
                        str12 = str18;
                        str14 = str15;
                        str13 = str20;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        str11 = str7;
                        str12 = str8;
                        z5 = z3;
                        function3 = function0;
                        str13 = str10;
                        str14 = str9;
                        z6 = z;
                        z7 = z2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                            public final Object invoke(Object obj, Object obj2) {
                                return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 48;
                if ((i2 & 384) == 0) {
                    i8 |= mVarA.P(function1) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i8 |= mVarA.P(function2) ? 2048 : 1024;
                }
                i11 = i8;
                i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i12 != 0) {
                    i14 = i11 | 24576;
                } else {
                    i13 = i11;
                    if ((i2 & 24576) != 0) {
                        i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                    }
                    i14 = i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (mVarA.e(z4, i4 & 1)) {
                    if (i15 != 0) {
                        str15 = "";
                    } else {
                        str15 = str9;
                    }
                    if (i16 != 0) {
                        str16 = "";
                    } else {
                        str16 = str10;
                    }
                    if (i17 != 0) {
                        str17 = "";
                    } else {
                        str17 = str7;
                    }
                    if (i18 != 0) {
                        str18 = "";
                    } else {
                        str18 = str8;
                    }
                    if (i5 != 0) {
                        z8 = false;
                    } else {
                        z8 = z;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    } else {
                        z9 = z2;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if (i12 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function0) objN4;
                    } else {
                        function4 = function0;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = androidx.compose.foundation.relocation.c.a();
                        mVarA.G(objN);
                    }
                    aVar2 = (m0.a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN2;
                    final String str110 = str17;
                    if ((57344 & i4) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                    objN3 = mVarA.N();
                    if (zP) {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    }
                    n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                    androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    i1.b1 b1VarB2 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                    final boolean z15 = z8;
                    final Function0 function7 = function4;
                    final boolean z16 = z9;
                    final boolean z17 = z10;
                    Function3 function8 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z15, aVar2, str, str2, str110, str18, str15, z16, z17, function1, str3, p0Var, str16, function2, str4, function7, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    String str21 = str16;
                    mVar2 = mVarA;
                    i1.g1.c(eVarD2, (androidx.compose.ui.graphics.x1) null, b1VarB2, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function8, mVar2, 54), mVar2, 196608, 26);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z7 = z16;
                    z5 = z17;
                    z6 = z15;
                    function3 = function7;
                    str11 = str110;
                    str12 = str18;
                    str14 = str15;
                    str13 = str21;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    str11 = str7;
                    str12 = str8;
                    z5 = z3;
                    function3 = function0;
                    str13 = str10;
                    str14 = str9;
                    z6 = z;
                    z7 = z2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i7 = i3 & 1024;
            if (i7 != 0) {
                i8 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.t(z2)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i8 = i2 | i9;
            } else {
                i8 = i2;
            }
            i10 = i3 & 2048;
            if (i10 != 0) {
                if ((i2 & 48) == 0) {
                    i8 |= mVarA.t(z3) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i8 |= mVarA.P(function1) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i8 |= mVarA.P(function2) ? 2048 : 1024;
                }
                i11 = i8;
                i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i12 != 0) {
                    i14 = i11 | 24576;
                } else {
                    i13 = i11;
                    if ((i2 & 24576) != 0) {
                        i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                    }
                    i14 = i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (mVarA.e(z4, i4 & 1)) {
                    if (i15 != 0) {
                        str15 = "";
                    } else {
                        str15 = str9;
                    }
                    if (i16 != 0) {
                        str16 = "";
                    } else {
                        str16 = str10;
                    }
                    if (i17 != 0) {
                        str17 = "";
                    } else {
                        str17 = str7;
                    }
                    if (i18 != 0) {
                        str18 = "";
                    } else {
                        str18 = str8;
                    }
                    if (i5 != 0) {
                        z8 = false;
                    } else {
                        z8 = z;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    } else {
                        z9 = z2;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if (i12 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function0) objN4;
                    } else {
                        function4 = function0;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = androidx.compose.foundation.relocation.c.a();
                        mVarA.G(objN);
                    }
                    aVar2 = (m0.a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN2;
                    final String str111 = str17;
                    if ((57344 & i4) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                    objN3 = mVarA.N();
                    if (zP) {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    }
                    n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                    androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    i1.b1 b1VarB3 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                    final boolean z18 = z8;
                    final Function0 function9 = function4;
                    final boolean z19 = z9;
                    final boolean z110 = z10;
                    Function3 function10 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z18, aVar2, str, str2, str111, str18, str15, z19, z110, function1, str3, p0Var, str16, function2, str4, function9, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    String str22 = str16;
                    mVar2 = mVarA;
                    i1.g1.c(eVarD3, (androidx.compose.ui.graphics.x1) null, b1VarB3, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function10, mVar2, 54), mVar2, 196608, 26);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z7 = z19;
                    z5 = z110;
                    z6 = z18;
                    function3 = function9;
                    str11 = str111;
                    str12 = str18;
                    str14 = str15;
                    str13 = str22;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    str11 = str7;
                    str12 = str8;
                    z5 = z3;
                    function3 = function0;
                    str13 = str10;
                    str14 = str9;
                    z6 = z;
                    z7 = z2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 48;
            if ((i2 & 384) == 0) {
                i8 |= mVarA.P(function1) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i8 |= mVarA.P(function2) ? 2048 : 1024;
            }
            i11 = i8;
            i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i12 != 0) {
                i14 = i11 | 24576;
            } else {
                i13 = i11;
                if ((i2 & 24576) != 0) {
                    i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                }
                i14 = i13;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (mVarA.e(z4, i4 & 1)) {
                if (i15 != 0) {
                    str15 = "";
                } else {
                    str15 = str9;
                }
                if (i16 != 0) {
                    str16 = "";
                } else {
                    str16 = str10;
                }
                if (i17 != 0) {
                    str17 = "";
                } else {
                    str17 = str7;
                }
                if (i18 != 0) {
                    str18 = "";
                } else {
                    str18 = str8;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z;
                }
                if (i7 != 0) {
                    z9 = false;
                } else {
                    z9 = z2;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if (i12 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function0) objN4;
                } else {
                    function4 = function0;
                }
                if (n1.w.P()) {
                    n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = androidx.compose.foundation.relocation.c.a();
                    mVarA.G(objN);
                }
                aVar2 = (m0.a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (kotlinx.coroutines.p0) objN2;
                final String str112 = str17;
                if ((57344 & i4) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                objN3 = mVarA.N();
                if (zP) {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                }
                n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                i1.b1 b1VarB4 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                final boolean z111 = z8;
                final Function0 function11 = function4;
                final boolean z112 = z9;
                final boolean z113 = z10;
                Function3 function12 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z111, aVar2, str, str2, str112, str18, str15, z112, z113, function1, str3, p0Var, str16, function2, str4, function11, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                };
                String str23 = str16;
                mVar2 = mVarA;
                i1.g1.c(eVarD4, (androidx.compose.ui.graphics.x1) null, b1VarB4, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function12, mVar2, 54), mVar2, 196608, 26);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z7 = z112;
                z5 = z113;
                z6 = z111;
                function3 = function11;
                str11 = str112;
                str12 = str18;
                str14 = str15;
                str13 = str23;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str11 = str7;
                str12 = str8;
                z5 = z3;
                function3 = function0;
                str13 = str10;
                str14 = str9;
                z6 = z;
                z7 = z2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i5 = i3 & 512;
        if (i5 != 0) {
            if ((i & 805306368) == 0) {
                if (mVarA.t(z)) {
                    i6 = 536870912;
                } else {
                    i6 = 268435456;
                }
                i4 |= i6;
            }
            i7 = i3 & 1024;
            if (i7 != 0) {
                i8 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA.t(z2)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i8 = i2 | i9;
            } else {
                i8 = i2;
            }
            i10 = i3 & 2048;
            if (i10 != 0) {
                if ((i2 & 48) == 0) {
                    i8 |= mVarA.t(z3) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i8 |= mVarA.P(function1) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i8 |= mVarA.P(function2) ? 2048 : 1024;
                }
                i11 = i8;
                i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i12 != 0) {
                    i14 = i11 | 24576;
                } else {
                    i13 = i11;
                    if ((i2 & 24576) != 0) {
                        i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                    }
                    i14 = i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (mVarA.e(z4, i4 & 1)) {
                    if (i15 != 0) {
                        str15 = "";
                    } else {
                        str15 = str9;
                    }
                    if (i16 != 0) {
                        str16 = "";
                    } else {
                        str16 = str10;
                    }
                    if (i17 != 0) {
                        str17 = "";
                    } else {
                        str17 = str7;
                    }
                    if (i18 != 0) {
                        str18 = "";
                    } else {
                        str18 = str8;
                    }
                    if (i5 != 0) {
                        z8 = false;
                    } else {
                        z8 = z;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    } else {
                        z9 = z2;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if (i12 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function0) objN4;
                    } else {
                        function4 = function0;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = androidx.compose.foundation.relocation.c.a();
                        mVarA.G(objN);
                    }
                    aVar2 = (m0.a) objN;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN2;
                    final String str113 = str17;
                    if ((57344 & i4) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                    objN3 = mVarA.N();
                    if (zP) {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                        mVarA.G(objN3);
                    }
                    n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                    androidx.compose.ui.e eVarD5 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    i1.b1 b1VarB5 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                    final boolean z114 = z8;
                    final Function0 function13 = function4;
                    final boolean z115 = z9;
                    final boolean z116 = z10;
                    Function3 function14 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z114, aVar2, str, str2, str113, str18, str15, z115, z116, function1, str3, p0Var, str16, function2, str4, function13, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    String str24 = str16;
                    mVar2 = mVarA;
                    i1.g1.c(eVarD5, (androidx.compose.ui.graphics.x1) null, b1VarB5, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function14, mVar2, 54), mVar2, 196608, 26);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z7 = z115;
                    z5 = z116;
                    z6 = z114;
                    function3 = function13;
                    str11 = str113;
                    str12 = str18;
                    str14 = str15;
                    str13 = str24;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    str11 = str7;
                    str12 = str8;
                    z5 = z3;
                    function3 = function0;
                    str13 = str10;
                    str14 = str9;
                    z6 = z;
                    z7 = z2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 48;
            if ((i2 & 384) == 0) {
                i8 |= mVarA.P(function1) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i8 |= mVarA.P(function2) ? 2048 : 1024;
            }
            i11 = i8;
            i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i12 != 0) {
                i14 = i11 | 24576;
            } else {
                i13 = i11;
                if ((i2 & 24576) != 0) {
                    i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                }
                i14 = i13;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (mVarA.e(z4, i4 & 1)) {
                if (i15 != 0) {
                    str15 = "";
                } else {
                    str15 = str9;
                }
                if (i16 != 0) {
                    str16 = "";
                } else {
                    str16 = str10;
                }
                if (i17 != 0) {
                    str17 = "";
                } else {
                    str17 = str7;
                }
                if (i18 != 0) {
                    str18 = "";
                } else {
                    str18 = str8;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z;
                }
                if (i7 != 0) {
                    z9 = false;
                } else {
                    z9 = z2;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if (i12 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function0) objN4;
                } else {
                    function4 = function0;
                }
                if (n1.w.P()) {
                    n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = androidx.compose.foundation.relocation.c.a();
                    mVarA.G(objN);
                }
                aVar2 = (m0.a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (kotlinx.coroutines.p0) objN2;
                final String str114 = str17;
                if ((57344 & i4) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                objN3 = mVarA.N();
                if (zP) {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                }
                n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                androidx.compose.ui.e eVarD6 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                i1.b1 b1VarB6 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                final boolean z117 = z8;
                final Function0 function15 = function4;
                final boolean z118 = z9;
                final boolean z119 = z10;
                Function3 function16 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z117, aVar2, str, str2, str114, str18, str15, z118, z119, function1, str3, p0Var, str16, function2, str4, function15, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                };
                String str25 = str16;
                mVar2 = mVarA;
                i1.g1.c(eVarD6, (androidx.compose.ui.graphics.x1) null, b1VarB6, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function16, mVar2, 54), mVar2, 196608, 26);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z7 = z118;
                z5 = z119;
                z6 = z117;
                function3 = function15;
                str11 = str114;
                str12 = str18;
                str14 = str15;
                str13 = str25;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str11 = str7;
                str12 = str8;
                z5 = z3;
                function3 = function0;
                str13 = str10;
                str14 = str9;
                z6 = z;
                z7 = z2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i7 = i3 & 1024;
        if (i7 != 0) {
            i8 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (mVarA.t(z2)) {
                i9 = 4;
            } else {
                i9 = 2;
            }
            i8 = i2 | i9;
        } else {
            i8 = i2;
        }
        i10 = i3 & 2048;
        if (i10 != 0) {
            if ((i2 & 48) == 0) {
                i8 |= mVarA.t(z3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i8 |= mVarA.P(function1) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i8 |= mVarA.P(function2) ? 2048 : 1024;
            }
            i11 = i8;
            i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i12 != 0) {
                i14 = i11 | 24576;
            } else {
                i13 = i11;
                if ((i2 & 24576) != 0) {
                    i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                }
                i14 = i13;
            }
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (mVarA.e(z4, i4 & 1)) {
                if (i15 != 0) {
                    str15 = "";
                } else {
                    str15 = str9;
                }
                if (i16 != 0) {
                    str16 = "";
                } else {
                    str16 = str10;
                }
                if (i17 != 0) {
                    str17 = "";
                } else {
                    str17 = str7;
                }
                if (i18 != 0) {
                    str18 = "";
                } else {
                    str18 = str8;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z;
                }
                if (i7 != 0) {
                    z9 = false;
                } else {
                    z9 = z2;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if (i12 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function0) objN4;
                } else {
                    function4 = function0;
                }
                if (n1.w.P()) {
                    n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = androidx.compose.foundation.relocation.c.a();
                    mVarA.G(objN);
                }
                aVar2 = (m0.a) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                p0Var = (kotlinx.coroutines.p0) objN2;
                final String str115 = str17;
                if ((57344 & i4) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
                objN3 = mVarA.N();
                if (zP) {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                    mVarA.G(objN3);
                }
                n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
                androidx.compose.ui.e eVarD7 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                i1.b1 b1VarB7 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
                final boolean z1110 = z8;
                final Function0 function17 = function4;
                final boolean z1111 = z9;
                final boolean z1112 = z10;
                Function3 function18 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z1110, aVar2, str, str2, str115, str18, str15, z1111, z1112, function1, str3, p0Var, str16, function2, str4, function17, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                };
                String str26 = str16;
                mVar2 = mVarA;
                i1.g1.c(eVarD7, (androidx.compose.ui.graphics.x1) null, b1VarB7, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function18, mVar2, 54), mVar2, 196608, 26);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z7 = z1111;
                z5 = z1112;
                z6 = z1110;
                function3 = function17;
                str11 = str115;
                str12 = str18;
                str14 = str15;
                str13 = str26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str11 = str7;
                str12 = str8;
                z5 = z3;
                function3 = function0;
                str13 = str10;
                str14 = str9;
                z6 = z;
                z7 = z2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        if ((i2 & 384) == 0) {
            i8 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i8 |= mVarA.P(function2) ? 2048 : 1024;
        }
        i11 = i8;
        i12 = i3 & Http2.INITIAL_MAX_FRAME_SIZE;
        if (i12 != 0) {
            i14 = i11 | 24576;
        } else {
            i13 = i11;
            if ((i2 & 24576) != 0) {
                i13 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
            }
            i14 = i13;
        }
        if ((i4 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (mVarA.e(z4, i4 & 1)) {
            if (i15 != 0) {
                str15 = "";
            } else {
                str15 = str9;
            }
            if (i16 != 0) {
                str16 = "";
            } else {
                str16 = str10;
            }
            if (i17 != 0) {
                str17 = "";
            } else {
                str17 = str7;
            }
            if (i18 != 0) {
                str18 = "";
            } else {
                str18 = str8;
            }
            if (i5 != 0) {
                z8 = false;
            } else {
                z8 = z;
            }
            if (i7 != 0) {
                z9 = false;
            } else {
                z9 = z2;
            }
            if (i10 != 0) {
                z10 = false;
            } else {
                z10 = z3;
            }
            if (i12 != 0) {
                objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN4);
                }
                function4 = (Function0) objN4;
            } else {
                function4 = function0;
            }
            if (n1.w.P()) {
                n1.w.Y(-841857413, i4, i14, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard (CheckInPinsCard.kt:68)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = androidx.compose.foundation.relocation.c.a();
                mVarA.G(objN);
            }
            aVar2 = (m0.a) objN;
            objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            p0Var = (kotlinx.coroutines.p0) objN2;
            final String str116 = str17;
            if ((57344 & i4) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            zP = z11 | mVarA.P(p0Var) | mVarA.P(aVar2);
            objN3 = mVarA.N();
            if (zP) {
                objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                mVarA.G(objN3);
            } else {
                objN3 = new CheckInPinsCardKt$CheckInPinsCard$2$1(pinsValidationInput, p0Var, aVar2, null);
                mVarA.G(objN3);
            }
            n1.z0.g(pinsValidationInput, (Function2) objN3, mVarA, (i4 >> 12) & 14);
            androidx.compose.ui.e eVarD8 = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            i1.b1 b1VarB8 = i1.c1.a.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i1.c1.b << 12) | 6, 14);
            final boolean z1113 = z8;
            final Function0 function19 = function4;
            final boolean z1114 = z9;
            final boolean z1115 = z10;
            Function3 function110 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInPinsCardKt.CheckInPinsCard$lambda$3(z1113, aVar2, str, str2, str116, str18, str15, z1114, z1115, function1, str3, p0Var, str16, function2, str4, function19, pinsValidationInput, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            };
            String str27 = str16;
            mVar2 = mVarA;
            i1.g1.c(eVarD8, (androidx.compose.ui.graphics.x1) null, b1VarB8, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(138250861, true, function110, mVar2, 54), mVar2, 196608, 26);
            if (n1.w.P()) {
                n1.w.X();
            }
            z7 = z1114;
            z5 = z1115;
            z6 = z1113;
            function3 = function19;
            str11 = str116;
            str12 = str18;
            str14 = str15;
            str13 = str27;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str11 = str7;
            str12 = str8;
            z5 = z3;
            function3 = function0;
            str13 = str10;
            str14 = str9;
            z6 = z;
            z7 = z2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinsCardKt.CheckInPinsCard$lambda$4(str, str2, str3, str4, pinsValidationInput, str14, str13, str11, str12, z6, z7, z5, function1, function2, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$3(boolean z, final m0.a aVar, String str, String str2, String str3, String str4, String str5, boolean z2, boolean z3, final Function1 function1, String str6, final kotlinx.coroutines.p0 p0Var, String str7, final Function1 function2, String str8, Function0 function0, PinsValidationInput pinsValidationInput, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        androidx.compose.ui.e eVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(138250861, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCard.<anonymous> (CheckInPinsCard.kt:91)");
            }
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(eVar2, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarH);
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
            n1.z4.b(mVarA, d0VarA, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 16;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.i3.h(eVar2, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), 4, (Object) null);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.i(), mVar, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarR);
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
            n1.z4.b(mVarA2, d0VarB, aVar3.e());
            n1.z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            l2.d dVarC = e3.d.c(R.drawable.defaut_avatar_selector, mVar, 0);
            l2.d dVarC2 = e3.d.c(R.drawable.defaut_avatar_selector, mVar, 0);
            androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.i3.r(eVar2, x3.h.h(64));
            Object objN = mVar.N();
            n1.m.a aVar4 = n1.m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCard$lambda$3$0$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            ib.t.b(str, (String) null, f2.e.a(g3.u.f(eVarR2, false, (Function1) objN, 1, (Object) null), o0.h.g()), dVarC, dVarC2, (l2.d) null, (Function1) null, (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, 0, false, mVar, 48, 6, 31712);
            androidx.compose.ui.e eVarR3 = androidx.compose.foundation.layout.p2.r(eVar2, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF3 = mVar.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar, eVarR3);
            Function0 function0A3 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A3);
            } else {
                mVar.g();
            }
            n1.m mVarA3 = n1.z4.a(mVar);
            n1.z4.b(mVarA3, d0VarA2, aVar3.e());
            n1.z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            n1.z4.b(mVarA3, eVarE3, aVar3.f());
            jg.j(str2, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().q(), mVar, 0, 0, 131066);
            n1.m mVar2 = mVar;
            if (z) {
                mVar2.s(-1725068225);
                float f2 = 4;
                jg.j(str3, androidx.compose.foundation.layout.p2.r(eVar2, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVar2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().e(), 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar2, 48, 0, 131064);
                eVar = eVar2;
                jg.j(str4, androidx.compose.foundation.layout.p2.r(eVar2, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVar2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVar2, 48, 0, 131064);
                mVar2 = mVar2;
            } else {
                eVar = eVar2;
                mVar2.s(-1729839931);
            }
            mVar2.q();
            mVar2.i();
            mVar2.i();
            if (z) {
                mVar2.s(1310063135);
            } else {
                mVar2.s(1315744908);
                androidx.compose.ui.e eVarB = androidx.compose.foundation.relocation.c.b(androidx.compose.foundation.layout.i3.h(eVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), aVar);
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar2, 0);
                int iHashCode4 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF4 = mVar2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar2, eVarB);
                Function0 function0A4 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A4);
                } else {
                    mVar2.g();
                }
                n1.m mVarA4 = n1.z4.a(mVar2);
                n1.z4.b(mVarA4, d0VarA3, aVar3.e());
                n1.z4.b(mVarA4, i0VarF4, aVar3.g());
                Function2 function2B4 = aVar3.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                n1.z4.b(mVarA4, eVarE4, aVar3.f());
                androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(eVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.l(), mVar2, 0);
                int iHashCode5 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF5 = mVar2.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVar2, eVarP);
                Function0 function0A5 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A5);
                } else {
                    mVar2.g();
                }
                n1.m mVarA5 = n1.z4.a(mVar2);
                n1.z4.b(mVarA5, d0VarB2, aVar3.e());
                n1.z4.b(mVarA5, i0VarF5, aVar3.g());
                Function2 function2B5 = aVar3.b();
                if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode5))) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                n1.z4.b(mVarA5, eVarE5, aVar3.f());
                androidx.compose.ui.e eVarD = androidx.compose.foundation.layout.f3.d(g3Var, eVar, 1.0f, false, 2, (Object) null);
                String str9 = !z3 ? str5 : null;
                if (str9 == null) {
                    str9 = "";
                }
                boolean z4 = z2 && !z3;
                o3.k0 k0Var = new o3.k0((char) 0, 1, (DefaultConstructorMarker) null);
                boolean z5 = !z3;
                o3.a0.a aVar5 = o3.a0.b;
                p0.n2 n2Var = new p0.n2(0, (Boolean) null, aVar5.d(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 123, (DefaultConstructorMarker) null);
                boolean zChanged = mVar2.changed(function1);
                Object objN2 = mVar2.N();
                if (zChanged || objN2 == aVar4.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l2
                        public final Object invoke(Object obj) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3$0$1$0$1$0(function1, (String) obj);
                        }
                    };
                    mVar2.G(objN2);
                }
                Function1 function3 = (Function1) objN2;
                boolean zP = mVar2.P(p0Var) | mVar2.P(aVar);
                Object objN3 = mVar2.N();
                if (zP || objN3 == aVar4.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m2
                        public final Object invoke() {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3$0$1$0$2$0(p0Var, aVar);
                        }
                    };
                    mVar2.G(objN3);
                }
                CheckInTextFieldKt.CheckInTextField(str9, function3, eVarD, str6, z4, k0Var, null, false, null, n2Var, z5, null, (Function0) objN3, mVar, 805306368, 0, 2496);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.w(eVar, x3.h.h(f)), mVar, 6);
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.layout.f3.d(g3Var, eVar, 1.0f, false, 2, (Object) null);
                String str10 = !z3 ? str7 : null;
                String str11 = str10 != null ? str10 : "";
                boolean z6 = z2 && !z3;
                o3.k0 k0Var2 = new o3.k0((char) 0, 1, (DefaultConstructorMarker) null);
                boolean z7 = !z3;
                p0.n2 n2Var2 = new p0.n2(0, (Boolean) null, aVar5.d(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 123, (DefaultConstructorMarker) null);
                boolean zChanged2 = mVar.changed(function2);
                Object objN4 = mVar.N();
                if (zChanged2 || objN4 == aVar4.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n2
                        public final Object invoke(Object obj) {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3$0$1$0$4$0(function2, (String) obj);
                        }
                    };
                    mVar.G(objN4);
                }
                Function1 function4 = (Function1) objN4;
                boolean zP2 = mVar.P(p0Var) | mVar.P(aVar);
                Object objN5 = mVar.N();
                if (zP2 || objN5 == aVar4.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o2
                        public final Object invoke() {
                            return CheckInPinsCardKt.CheckInPinsCard$lambda$3$0$1$0$5$0(p0Var, aVar);
                        }
                    };
                    mVar.G(objN5);
                }
                CheckInTextFieldKt.CheckInTextField(str11, function4, eVarD2, str8, z6, k0Var2, null, false, null, n2Var2, z7, function0, (Function0) objN5, mVar, 805306368, 0, 448);
                mVar2 = mVar;
                mVar2.i();
                androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(eVar, x3.h.h(f), x3.h.h(4));
                x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.l(), mVar2, 0);
                int iHashCode6 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF6 = mVar2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVar2, eVarO);
                Function0 function0A6 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A6);
                } else {
                    mVar2.g();
                }
                n1.m mVarA6 = n1.z4.a(mVar2);
                n1.z4.b(mVarA6, d0VarB3, aVar3.e());
                n1.z4.b(mVarA6, i0VarF6, aVar3.g());
                Function2 function2B6 = aVar3.b();
                if (mVarA6.z() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iHashCode6))) {
                    mVarA6.G(Integer.valueOf(iHashCode6));
                    mVarA6.c(Integer.valueOf(iHashCode6), function2B6);
                }
                n1.z4.b(mVarA6, eVarE6, aVar3.f());
                if (z3) {
                    mVar2.s(1089041363);
                } else {
                    mVar2.s(1097322083);
                    if (pinsValidationInput instanceof PinsValidationInput.SuccessPin) {
                        mVar2.s(1097399397);
                        CheckInTextFieldKt.SupportingSuccess(((PinsValidationInput.SuccessPin) pinsValidationInput).getMessage(), mVar2, 0);
                        mVar2.q();
                    } else if (pinsValidationInput instanceof PinsValidationInput.ErrorPin) {
                        mVar2.s(1097575911);
                        CheckInTextFieldKt.SupportingError(((PinsValidationInput.ErrorPin) pinsValidationInput).getMessage(), mVar2, 0, 0);
                        mVar2.q();
                    } else {
                        mVar2.s(1097720929);
                        mVar2.q();
                    }
                }
                mVar2.q();
                mVar2.i();
                mVar2.i();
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
    public static final Unit CheckInPinsCard$lambda$3$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$3$0$1$0$1$0(Function1 function1, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "pin");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        function1.invoke(StringsKt.take(sb.toString(), 4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$3$0$1$0$2$0(kotlinx.coroutines.p0 p0Var, m0.a aVar) {
        CheckInPinsCard$scrollPinSectionIntoView(p0Var, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$3$0$1$0$4$0(Function1 function1, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "pinConfirm");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        function1.invoke(StringsKt.take(sb.toString(), 4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$3$0$1$0$5$0(kotlinx.coroutines.p0 p0Var, m0.a aVar) {
        CheckInPinsCard$scrollPinSectionIntoView(p0Var, aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCard$lambda$4(String str, String str2, String str3, String str4, PinsValidationInput pinsValidationInput, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, Function1 function1, Function1 function2, Function0 function0, int i, int i2, int i3, n1.m mVar, int i4) {
        CheckInPinsCard(str, str2, str3, str4, pinsValidationInput, str5, str6, str7, str8, z, z2, z3, function1, function2, function0, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckInPinsCard$scrollPinSectionIntoView(kotlinx.coroutines.p0 p0Var, m0.a aVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1(aVar, null), 3, (Object) null);
    }

    public static final void CheckInPinsCardPinSetPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-438870973);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-438870973, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardPinSetPreview (CheckInPinsCard.kt:277)");
            }
            final String str = "Enter PIN";
            final String str2 = "Confirm PIN";
            ThemeKt.VistaTheme(v1.v.e(-341590644, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinsCardKt.CheckInPinsCardPinSetPreview$lambda$0(str, str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinsCardKt.CheckInPinsCardPinSetPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPinSetPreview$lambda$0(String str, String str2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-341590644, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardPinSetPreview.<anonymous> (CheckInPinsCard.kt:281)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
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
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            PinsValidationInput.SuccessPin successPin = new PinsValidationInput.SuccessPin("PINs Match!");
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPinSetPreview$lambda$0$0$0$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPinSetPreview$lambda$0$0$1$0((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            CheckInPinsCard("", "Dash Parr", str, str2, successPin, null, null, "PIN is set", "Reset PIN in My Profile", true, false, false, function1, (Function1) objN2, null, mVar, 918556086, 3456, 19552);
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
    public static final Unit CheckInPinsCardPinSetPreview$lambda$0$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPinSetPreview$lambda$0$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPinSetPreview$lambda$1(int i, n1.m mVar, int i2) {
        CheckInPinsCardPinSetPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinsCardPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(630463894);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(630463894, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardPreview (CheckInPinsCard.kt:205)");
            }
            final String str = "Enter PIN";
            final String str2 = "Confirm PIN";
            ThemeKt.VistaTheme(v1.v.e(-1888392801, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0(str, str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0(String str, String str2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1888392801, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardPreview.<anonymous> (CheckInPinsCard.kt:209)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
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
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            PinsValidationInput.Default r4 = PinsValidationInput.Default.INSTANCE;
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$0$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$1$0((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            CheckInPinsCard("", "Nathan Brigs", str, str2, r4, "1234", "1234", null, null, false, false, false, function1, (Function1) objN2, null, mVar, 1797558, 3462, 19328);
            float f = 16;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            PinsValidationInput.SuccessPin successPin = new PinsValidationInput.SuccessPin("PINs Match!");
            Object objN3 = mVar.N();
            if (objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$2$0((String) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar3.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a3
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$3$0((String) obj);
                    }
                };
                mVar.G(objN4);
            }
            CheckInPinsCard("", "Dash Parr", str, str2, successPin, null, null, null, null, false, false, false, function2, (Function1) objN4, null, mVar, 3510, 3456, 20448);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            PinsValidationInput.ErrorPin errorPin = new PinsValidationInput.ErrorPin("PINs don't match or meet criteria");
            Object objN5 = mVar.N();
            if (objN5 == aVar3.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b3
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$4$0((String) obj);
                    }
                };
                mVar.G(objN5);
            }
            Function1 function3 = (Function1) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar3.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c3
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$5$0((String) obj);
                    }
                };
                mVar.G(objN6);
            }
            CheckInPinsCard("", "Mom Parr", str, str2, errorPin, null, null, null, null, false, true, false, function3, (Function1) objN6, null, mVar, 3510, 3462, 19424);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            Object objN7 = mVar.N();
            if (objN7 == aVar3.a()) {
                objN7 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d3
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$6$0((String) obj);
                    }
                };
                mVar.G(objN7);
            }
            Function1 function4 = (Function1) objN7;
            Object objN8 = mVar.N();
            if (objN8 == aVar3.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e3
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$7$0((String) obj);
                    }
                };
                mVar.G(objN8);
            }
            CheckInPinsCard("", "Violet Parr", str, str2, r4, null, null, null, null, false, false, true, function4, (Function1) objN8, null, mVar, 28086, 3510, 17376);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            Object objN9 = mVar.N();
            if (objN9 == aVar3.a()) {
                objN9 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$8$0((String) obj);
                    }
                };
                mVar.G(objN9);
            }
            Function1 function5 = (Function1) objN9;
            Object objN10 = mVar.N();
            if (objN10 == aVar3.a()) {
                objN10 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j2
                    public final Object invoke(Object obj) {
                        return CheckInPinsCardKt.CheckInPinsCardPreview$lambda$0$0$9$0((String) obj);
                    }
                };
                mVar.G(objN10);
            }
            CheckInPinsCard("", "Violet Parr", str, str2, r4, null, null, "PIN is set", "Reset PIN in My Profile", true, false, true, function5, (Function1) objN10, null, mVar, 918580662, 3510, 16480);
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
    public static final Unit CheckInPinsCardPreview$lambda$0$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$3$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$4$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$5$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$6$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$7$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$8$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$0$0$9$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsCardPreview$lambda$1(int i, n1.m mVar, int i2) {
        CheckInPinsCardPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
